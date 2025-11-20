import java.util.Random;
import epProterozoico.epVertebrado;
import epFanerozoico.epLobeFinnedFishes;

public class epMutacion {

    private int epSemilla;
    private double epTasaFalla;
    public epMutacion() {
        this.epSemilla = new Random().nextInt(900) + 100;
        this.epTasaFalla = Math.random();
    }

   

        public epVertebrado epMutar(epVertebrado original) {

            if (epTasaFalla < 0.3) {
                System.out.println("Mutación fallida");
                return original;
            }

            System.out.println("MUTACIÓN EXITOSA");
            return new epLobeFinnedFishes(epSemilla);
        }
    }

