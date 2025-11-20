package epFanerozoico;

import epProterozoico.epSarcopterygii;

public class epLobeFinnedFishes extends epSarcopterygii implements epISaludar, epIComer {

    public epLobeFinnedFishes(int epNumeroCedula) {
        super(epNumeroCedula);
    }

    @Override
    public String epSaludar() {
        return "Saludos desde un Lobe-finned fish";
    }

    @Override
    public String epSaludar(String nombre) {
        return "Saludos " + nombre + " desde un Lobe-finned fish";
    }

    @Override
    public void epComer() {
        System.out.println("El Lobe-finned fish está comiendo.");
    }
}
