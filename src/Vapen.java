public abstract class Vapen {
    private static int antalVapen = 0;
    private final String namn;
    private int skada;
    private int skick;

    public Vapen (String namn, int skada, int skick) {
        this.namn = namn;
        this.skada = skada;
        setSkick(skick);
        antalVapen++;
    }

    public String visa(){
        return "Vapen: " + getNamn() +" | " + "Skada: " + getSkada() + " | " + "Skick: " + getSkick() + " %";
    }

    public String getNamn() {
        return namn;
    }

    public int getSkada() {
        return skada;
    }

    public int getSkick() {
        return skick;
    }

    public static int getAntalVapen() {
        return antalVapen;
    }

    public void setSkick(int nyttSkick) {
        if (nyttSkick < 0 || nyttSkick > 100) {
            System.out.println("Ogiltigt skick (" + nyttSkick + " %) för " + namn + "! Även en mästersmed i Böhmen kan bara hålla ett vapen mellan 0 och 100 %.");
            if (nyttSkick > 100) {
                nyttSkick = 100;
            } else {
                nyttSkick = 0;
            }
        }
        skick = nyttSkick;
    }

//    public void setSkada() {
//        if
//    }

    public abstract void anfall();

    public abstract void reparera();

}
