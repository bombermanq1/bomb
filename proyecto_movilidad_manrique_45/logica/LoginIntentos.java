import java.util.Scanner;

public class LoginIntentos {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        String usuarioCorrecto = "admin";
        String claveCorrecta = "1234";
        int intentos = 0;
        boolean acceso = false;

        while (intentos < 3 && acceso == false) {
            System.out.print("Ingrese usuario: ");
            String usuario = entrada.nextLine();

            System.out.print("Ingrese contraseña: ");
            String clave = entrada.nextLine();

            if (usuario.equals(usuarioCorrecto) && clave.equals(claveCorrecta)) {
                acceso = true;
                System.out.println("Bienvenido al sistema");
            } else {
                intentos++;
                System.out.println("Datos incorrectos. Intento " + intentos + " de 3");
            }
        }

        if (acceso == false) {
            System.out.println("Cuenta bloqueada por superar los 3 intentos");
        }

        entrada.close();
    }
}
