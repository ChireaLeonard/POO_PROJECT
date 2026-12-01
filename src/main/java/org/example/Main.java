package org.example;

import org.eduard.Testing_Interface;
import org.george.Functions_Interface;
import org.leonard.TenExamples;
import org.leonard.UserChoice;

public class Main {

    public static void main(String[] args) {
        TenExamples.loadExamples();
        UserChoice.run();
        Testing_Interface.testing();
        Functions_Interface.testing();
    }
}