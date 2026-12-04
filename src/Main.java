public class Main {
    public static void main(String[] args) {
        //region ASCII art
        System.out.println("""
                                                        |>>>
                                                        |
                                                    _  _|_  _
                                                   |;|_|;|_|;|
               +-----------------------+           \\\\.      ./
               |     RATTAYS ARENA     |            \\\\:    ./
               | Svärd - Båge - Smedja |             ||:   |
               +-----------------------+             ||:.  |
                                                     ||:  .|
                                                     ||:   |       \\\\,/
                                                     ||: , |            /`\\\\
                                                     ||:   |
                                                     ||: . |
                      __                            _||_   |
             ____--`~    '--~~__            __ ----~    ~`---,              ___
        -~--~                   ~---__ ,--~'                  ~~----_____-~'   `~----~~
        """);
        //endregion

        Langsvard l1 = new Langsvard("St. Georges svärd", 55, 70);
        Stridshammare s1 = new Stridshammare("Tung Stridshammare", 50, 80, 15);
        Pilbage p1 = new Pilbage("Kumansk Båge", 67, 90, 3);

        System.out.println("""
        Henry från Skalitz har anlänt till Rattay. Dagens prövningar väntar:
        närstrid på övningsgården, bågskyttetävling och vård av klingorna.""");


        //region Rustkammaren
        System.out.println("\n--- [ RUSTKAMMAREN ] -----------------------------------------------");
        //endregion
        System.out.println("• " + l1.visa());
        System.out.println("• " + s1.visa());
        System.out.println("• " + p1.visa());
        System.out.println("\nAntal vapen i rustkammaren: " + Vapen.getAntalVapen());


        //region Närstridsträning
        System.out.println("""

        +--------------------------------------------------------------+
        |  --|====>     NÄRSTRIDSTRÄNING PÅ ÖVNINGSGÅRDEN     <====}-  |
        +--------------------------------------------------------------+
        """);
        //endregion
        attackera(l1);
        System.out.println();
        attackera(s1);


        //region Bågskyttetävling
        System.out.println("""

        +------------------------------------------------------------------+
        |  >>------->       BÅGSKYTTETÄVLING I RATTAY          (( (O) ))   |
        +------------------------------------------------------------------+
        """);
        //endregion
        int antalSkott = p1.getAntalPilar() + 1;
        for (int i = 1; i <= antalSkott; i++) {
            System.out.println("[ Runda " + i + " ]");
            attackera(p1);
            System.out.println();
        }



        //region Smedjan
        System.out.println("""

        +------------------------------------------------------------------+
        |  (O) ~ *         REPERATION VID SMEDJAN          * ~ (O)    |
        +------------------------------------------------------------------+
        """);
        //endregion
        l1.reparera();
        l1.setSkick(200);
        s1.reparera();
        p1.reparera();


        //region Rustkammaren
        System.out.println("\n--- [ RUSTKAMMAREN ] -----------------------------------------------");
        //endregion
        System.out.println("• " + l1.visa());
        System.out.println("• " + s1.visa());
        System.out.println("• " + p1.visa());
        System.out.println("\n Antal vapen i rustkammaren: " + Vapen.getAntalVapen());



    }

    public static void attackera(Vapen vapen) {
        vapen.anfall();
    }
}