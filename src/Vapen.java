public abstract class Vapen {
    private static int antalVapen;
    private String namn;
    private int skada;
    private int skick;

    public Vapen (String namn, int skada, int skick) {
        this.namn = namn;
        this.skada = skada;
        this.skick = skick;
        antalVapen++;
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




}
