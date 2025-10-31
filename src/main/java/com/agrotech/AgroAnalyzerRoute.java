package com.agrotech;

import org.apache.camel.builder.RouteBuilder;
import org.apache.camel.model.dataformat.JsonLibrary;
import org.apache.commons.dbcp2.BasicDataSource;

public class AgroAnalyzerRoute extends RouteBuilder {
  @Override
  public void configure() throws Exception {
    var ds = new BasicDataSource();
    ds.setUrl("jdbc:mysql://localhost:3306/agrotech?useSSL=false&serverTimezone=UTC");
    ds.setUsername("root");
    ds.setPassword("Pillin12");
    ds.setDriverClassName("com.mysql.cj.jdbc.Driver");
    getContext().getRegistry().bind("myDataSource", ds);

    from("seda:toAgroAnalyzer")
      .routeId("shared-db")
      .log("📦 Recibido en AgroAnalyzer: ${body}")
      .unmarshal().json(JsonLibrary.Jackson, java.util.Map.class)
      .process(e -> {
        var m = (java.util.Map<?,?>) e.getIn().getBody();
        String sql = String.format(
          "INSERT INTO lecturas (id_sensor, fecha, humedad, temperatura) VALUES ('%s','%s',%s,%s)",
          m.get("id_sensor"), m.get("fecha"), m.get("humedad"), m.get("temperatura")
        );
        e.getIn().setBody(sql);
      })
      .to("jdbc:myDataSource")
      .log("✅ Insert OK en MySQL");
  }
}