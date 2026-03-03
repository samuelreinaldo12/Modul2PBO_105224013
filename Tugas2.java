public class Tugas2 {
    public static void main(String[] args) throws Exception {
        java.util.Scanner input = new java.util.Scanner(System.in);

        System.out.print("Masukkan suhu dalam Celcius: ");
        double celcius = input.nextDouble();

        double fahrenheit = (celcius * 9.0 / 5.0) + 32.0;
        double kelvin = celcius + 273.15;
        double reamur = celcius * 4.0 / 5.0;

        System.out.printf("Fahrenheit: %.2f\n", fahrenheit);
        System.out.printf("Kelvin    : %.2f\n", kelvin);
        System.out.printf("Reamur    : %.2f\n", reamur);

        input.close();
    }
}