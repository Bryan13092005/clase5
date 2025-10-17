public class OperacionesMatematicas {
    private int valor1,valor2,valor3;

    public OperacionesMatematicas(int valor1,int valor2,int valor3){
        this.valor1=valor1;
        this.valor2=valor2;
        this.valor3=valor3;
    }

    public OperacionesMatematicas(int valor1){
        this.valor1=valor1;
        this.valor2=8;
    }

    public void setValor1(int valor1) {
        this.valor1 = valor1;
    }

    public void setValor2(int valor2) {
        this.valor2 = valor2;
    }

    public void setValor3(int valor3) {
        this.valor3 = valor3;
    }

    //    public int getValor1() {
//        return valor1;
//    }
//
//    public int getValor2(){
//        return valor2;
//    }
//
//    public int getValor3() {
//        return valor3;
//    }

//    public int calcular(){
//        int valor1= getValor1();
//        int valor2=getValor2();
//        int valor3=getValor3();
//        suma=valor1+valor2+valor3;
//        return suma;
//    }

    public void mostrarResultado(){
        int suma=valor1+valor2+valor3;
        System.out.println("La suma es: "+suma);
    }

    public void suma() {
        int suma=valor1+valor2+valor3;
        System.out.print("suma: "+suma);
    }
}
