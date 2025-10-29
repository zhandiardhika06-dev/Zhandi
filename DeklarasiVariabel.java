import java.util.LinkedList;

public class DeklarasiVariabel {
    public static void main(String[]args) {
        //1. Integer
        int StrukturBaris = 0;

        //2.String
        String KataBaru = "Deklarasi tipe data string";

        //3. Array Satu Dimensi
        int[] empatAngka = {7,10,20,23};

        //4. Array Dua Dimensi
        String[][]Angka = {
            {"1","3","5"},
            {"14","19","20"},
            {"22","27","29"}
        };

        //5. LinkedList
        LinkedList<Integer> listAngka = new LinkedList<>();
        listAngka.add(22);
        listAngka.add(19);
        listAngka.add(44);
        listAngka.add(60);
        listAngka.add(72);

        //Output Yang Memastikan
        System.out.println("StrukturBaris:"+StrukturBaris);
        System.out.println("KataBaru:"+KataBaru);
        System.out.println("empatAngka:");
        for (int n: empatAngka) System.out.print(n+"");
        System.out.println("\nArray 2D Angka:");
        for (String[]row:Angka) {
            for (String col : row) System.out.print(col+"");
            System.out.println();
        }
        System.out.println("LinkedList listAngka:"+listAngka);
    }    
}
