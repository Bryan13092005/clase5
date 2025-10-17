package taller.ejercicio3;

public class JuegoOnline {
    private int nivel;

    public JuegoOnline(){
        nivel=1;
    }

    public void setNivel(int nivel) {
        if(nivel<0){
            System.out.println("El nivel ingresado es menor a 0, te bajaremos a 1");
            this.nivel=1;
        }else {
            this.nivel = nivel;
        }
    }

    public int getNivel() {
        return nivel;
    }
}
