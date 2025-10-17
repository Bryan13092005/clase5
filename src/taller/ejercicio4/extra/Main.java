package taller.ejercicio4.extra;

import taller.ejercicio4.Juego;

public class Main {
    public static void main(String[] args){
        Juego jugador1=new Juego("brsm1309");
        System.out.println("Tu nickName es: "+jugador1.getNickName());
        System.out.println("VAMOS A CAMBIARLO POR ´BRYAN13´");
        jugador1.setNickName("BRYAN13");
        System.out.println("Tu nickName es: "+jugador1.getNickName());
    }
}
