public class App {
    public static void main(String[] args) throws Exception {
        long num = Integer.parseInt(System.console().readLine("Por favor, introduzca un número entero positivo: "));
        int suma = 0;
        long invertido = 0;

        while (num != 0) {
            long digito = num % 10;
            invertido = invertido * 10 + digito;
            num /= 10;
        }

        System.out.print("Dígitos pares: ");
        while (invertido != 0) {
            long digito = invertido % 10;
            if (digito % 2 == 0) {
                System.out.print(digito + " ");
                suma += digito;
            }
            invertido /= 10;
        }
        System.out.println();
        System.out.printf("Suma de los dígitos pares: %d", suma);
    }
}
