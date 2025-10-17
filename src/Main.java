public class Main {
    public static void main(String[] args) {
        OperacionesMatematicas operacion1=new OperacionesMatematicas(1);
        //operacion1.calcular();
        operacion1.mostrarResultado();
//        System.out.println("VALOR 1: "+operacion1.getValor1());
//        System.out.println("VALOR 2: "+operacion1.getValor2());
//        System.out.println("VALOR 3: "+operacion1.getValor3());

        OperacionesMatematicas operacion2=new OperacionesMatematicas(1,4,9);
        //operacion2.calcular();
        operacion2.mostrarResultado();
        operacion2.suma();
//        System.out.println("VALOR 1: "+operacion2.getValor1());
//        System.out.println("VALOR 2: "+operacion2.getValor2());
//        System.out.println("VALOR 3: "+operacion2.getValor3());

    }
}