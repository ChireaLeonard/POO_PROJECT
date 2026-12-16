package org.example;

import org.george.Functions_Interface;
import org.eduard.Testing_Interface;
import org.leonard.TenExamples;
import org.leonard.UserChoice;
import org.card.CardTest;

public class Main
{
    public static void main(String[] args)
    {
        //CERINTA 5: meniul principal cu interfetele grafice ale tuturor membrilor
        MainGUI.open();
    }

    //Nu sunt apelate implicit deoarece unele asteapta date de la tastatura. Se apeleaza din main daca e nevoie.
    public static void consoleDemos()
    {
        TenExamples.loadExamples();
        UserChoice.run();
        System.out.println("\n\n");
        Testing_Interface.testing();
        System.out.println("\n\n");
        Functions_Interface.testing();
        System.out.println("\n\n");
        CardTest.Test();
    }
}
