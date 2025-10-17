package taller.ejercicio4;

import taller.ejercicio3.JuegoOnline;

public class Juego {
    private String nickName;

    public Juego(String nickname){
        this.nickName=nickname;
    }

    public String getNickName() {
        return nickName;
    }

    public void setNickName(String nickName) {
        this.nickName = nickName;
    }
}
