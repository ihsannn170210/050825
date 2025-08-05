import java.util.Scanner;

public class belanjabarangihsan {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.println("masukkan nama barang1: ");
        String nama1 = input.next();
          System.out.println("masukkan harga barang1: ");
        double harga1 = input.nextDouble();
        System.out.println("masukkan nama barang2: ");
      String nama2= input.next();
         System.out.println("masukkan harga barang2 ");
        Double harga2 = input.nextDouble();
    
        System.out.println("=================");
        System.out.println("masukkan nama barang1: "+nama1);
        System.out.println("masukkan harga barang1: "+harga1);
        System.out.println("masukkan nama barang2: "+nama2);
        System.out.println("masukkan harga barang2: "+harga2);


}
}