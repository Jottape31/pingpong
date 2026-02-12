public class PingPonh{
    public static void main(String[] args) {
        int contador = 1;
 
        while (contador <= 100) {
            if (contador % 3 == 0){
                System.out.println("Ping " + contador);
            } else if (contador % 5 == 0){
                System.out.println("Pong " + contador);
            } else if (contador % 3 == 0 && contador % 5 == 0){
                System.out.println("PingPong " + contador);
            } else {
                 System.out.println("Número: " + contador);
            }
            contador++;
        }
    }
}   