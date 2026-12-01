public class Main {
    public static void main(String[] args) {
        //region ASCII art
        System.out.println("""
                                                |>>>
                                                |
                                            _  _|_  _
                                           |;|_|;|_|;|
                                           \\\\.     .  /
                                            \\\\:   .  /
                                             ||:   |
                                             ||:.  |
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


        Vapen l1 = new Langsvard("St. Georges svärd", 55, 60);
        Vapen s1 = new Stridshammare("Tung Stridshammare", 50, 60, 15);
        Pilbage p1 = new Pilbage("Kumansk Båge", 67, 90, 3);

        System.out.println(l1.visa());
        System.out.println(s1.visa());
        System.out.println(p1.visa());

        attackera(l1);
        attackera(s1);



        System.out.println("--- BÅGSKYTTETÄVLING I RATTAY ---");
        int antalSkott = p1.getAntalPilar() + 1;
        for (int i = 1; i <= antalSkott; i++) {
            System.out.println("Runda " + i + ":");
            attackera(p1);
        }

        System.out.println("--- HENRY VID SMEDJANS SLIPSTEN ---");
        while (l1.getSkick() < 100) {
            System.out.println("Henry trampar på slipstenen... (Skick just nu: " + l1.getSkick() + " %)");
            l1.setSkick(l1.getSkick() + 10);
        }
        System.out.println(l1.getNamn() + " blänker nu i nyskick! (" + l1.getSkick() + " %)");
    }

    public static void attackera(Vapen vapen) {
        vapen.anfall();
    }
}