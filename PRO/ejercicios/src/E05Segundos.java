public class E05Segundos {
    public static void main(String[] args) {
        int total = 3725;
        int horas = total / 3600;
        int resto = total % 3600;
        int minutos = resto / 60;
        int segundos = resto % 60;
        System.out.println("3725 son " + horas + " hora, " + minutos + " minutos y " + segundos + " segundos");


    }
}
