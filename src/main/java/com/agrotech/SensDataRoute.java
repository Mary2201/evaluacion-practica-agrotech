package com.agrotech;

import org.apache.camel.builder.RouteBuilder;

public class SensDataRoute extends RouteBuilder {
  @Override
  public void configure() throws Exception {
    from("file:input?fileName=sensores.csv&move=../processed&autoCreate=true")
      .routeId("file-transfer")
      .convertBodyTo(String.class)
      .log("📥 Archivo recibido: ${header.CamelFileName}")
      // dividir por líneas
      .split(body().tokenize("\n")).streaming()
        // saltar cabecera (índice 0)
        .filter(exchangeProperty("CamelSplitIndex").isGreaterThan(0))
        .process(e -> {
          String line = e.getIn().getBody(String.class).trim();
          if (line.isEmpty()) {
            e.setProperty("skip", true);
            return;
          }
          // soportar CSV simple id,fecha,humedad,temperatura
          String[] t = line.split("\\s*,\\s*");
          if (t.length < 4) {
            throw new IllegalArgumentException("Línea CSV inválida: " + line);
          }
          String json = String.format(
            "{\"id_sensor\":\"%s\",\"fecha\":\"%s\",\"humedad\":%s,\"temperatura\":%s}",
            t[0], t[1], t[2], t[3]
          );
          e.getIn().setBody(json);
        })
        .filter(exchangeProperty("skip").isNull())
        .log("📤 JSON hacia AgroAnalyzer: ${body}")
        .to("seda:toAgroAnalyzer")
      .end()
      .log("✅ Todos los registros enviados a AgroAnalyzer");
  }
}