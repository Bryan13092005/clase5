package taller.ejercicio3;

public class Main {
    public static void main(String[] args){
        JuegoOnline  jugador1=new JuegoOnline();
        System.out.println("Tu nivel actual es: "+jugador1.getNivel());
        System.out.println("Vamos a subirlo a nivel 5");
        jugador1.setNivel(5);
        System.out.println("Tu nivel actual es: "+jugador1.getNivel());
        System.out.println("Vamos a bajarlo a nivel -5");
        jugador1.setNivel(-5);
        System.out.println("Tu nivel actual es: "+jugador1.getNivel());
    }
}
