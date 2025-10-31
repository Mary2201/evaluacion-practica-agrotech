package com.agrotech;

import org.apache.camel.main.Main;

public class MainApp {
    public static void main(String[] args) throws Exception {
        Main main = new Main();
        main.configure().addRoutesBuilder(new SensDataRoute());
        main.configure().addRoutesBuilder(new AgroAnalyzerRoute());
        main.configure().addRoutesBuilder(new FieldControlRoute());
        main.run();
    }
}