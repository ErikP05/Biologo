package epProterozoico;

public class epVertebrado {

    protected int epNumeroCedula;

    public epVertebrado(int epNumeroCedula) {
        this.epNumeroCedula = epNumeroCedula;
    }

    public void epImprimirJerarquia() {
        System.out.println("ÁRBOL FILOGENÉTICO:");
        System.out.println(" │");
        System.out.println(" ├── Vertebrado");
        System.out.println(" │   ├── Sarcopterygii");
        System.out.println(" │   │   ├── Lobe-finned fishes");
        System.out.println(" │   │   │   ├── Coelacanth");
        System.out.println(" │   │   │   └── Lungfish");
    }

    public boolean epEsHombre() {
        int dig = epNumeroCedula % 10;
        return dig % 2 != 0;
    }

    public boolean epEsMujer() {
        int dig = epNumeroCedula % 10;
        return dig % 2 == 0;
    }
}
