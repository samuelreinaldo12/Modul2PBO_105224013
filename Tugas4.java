public class Tugas4 {
    public static void main(String[] args) throws Exception {
        java.util.Scanner input = new java.util.Scanner(System.in);
        
        System.out.print("Masukkan total detik: ");
        int totalDetik = input.nextInt();
        
        int jam = totalDetik / 3600;
        int sisaDetik = totalDetik % 3600;
        int menit = sisaDetik / 60;
        int detik = sisaDetik % 60;
        
        System.out.println("Hasil konversi: " + jam + " Jam, " + menit + " Menit, " + detik + " Detik.");
        
        input.close();
    }
}