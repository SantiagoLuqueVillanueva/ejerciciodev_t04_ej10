public class App {
    public static void main(String[] args) throws Exception {
        try {
            System.out.println("Este programa le dirá cuál es su horóscopo a partir de su fecha de nacimiento.");
            int mes = Integer.parseInt(System.console().readLine("Introduzca el número del mes en que nació: "));
            int dia = Integer.parseInt(System.console().readLine("Ahora introduzca el día: "));

            if ((mes == 3 && dia >= 21) || (mes == 4 && dia <= 19)) {
                System.out.println("Su horóscopo es aries");
            } else if ((mes == 4 && dia >= 20) || (mes == 5 && dia <= 20)){
                System.out.println("Su horóscopo es tauro");
            } else if ((mes == 5 && dia >= 21) || (mes == 6 && dia <= 20)){
                System.out.println("Su horóscopo es géminis");
            } else if ((mes == 6 && dia >= 21) || (mes == 7 && dia <= 22)){
                System.out.println("Su horóscopo es cáncer");
            } else if ((mes == 7 && dia >= 23) || (mes == 8 && dia <= 22)){
                System.out.println("Su horóscopo es leo");
            } else if ((mes == 8 && dia >= 23) || (mes == 9 && dia <= 22)){
                System.out.println("Su horóscopo es virgo");
            } else if ((mes == 9 && dia >= 23) || (mes == 10 && dia <= 22)){
                System.out.println("Su horóscopo es libra");
            } else if ((mes == 10 && dia >= 23) || (mes == 11 && dia <= 21)){
                System.out.println("Su horóscopo es escorpio");
            } else if ((mes == 11 && dia >= 22) || (mes == 12 && dia <= 21)){
                System.out.println("Su horóscopo es sagitario");
            } else if ((mes == 12 && dia >= 22) || (mes == 1 && dia <= 19)){
                System.out.println("Su horóscopo es capricornio");
            } else if ((mes == 1 && dia >= 20) || (mes == 2 && dia <= 18)){
                System.out.println("Su horóscopo es acuario");
            } else if ((mes == 2 && dia >= 19) || (mes == 3 && dia <= 20)){
                System.out.println("Su horóscopo es virgo");
            }

        } catch (NumberFormatException e) {
            System.err.println("Introduzca un número.");
            System.err.println(e);
        } catch (Exception e) {
            System.err.println("Ha ocurrido un error inesperado.");
            System.err.println(e);
        }
    }
}
