public class Nilai {
    double absen, tugas, uts, uas, nilaiAkhir;
    String nama, npm;

    public Nilai (String nama, String npm, int absen, int tugas, int uts, int uas){
        this.nama = nama;
        this.npm = npm;
        this.absen = (absen*0.1);
        this.tugas = (tugas*0.2);
        this.uts = (uts*0.3);
        this.uas = (uas*0.4);
        this.nilaiAkhir = (absen * 0.1) + (tugas * 0.2) + (uts * 0.3) + (uas * 0.4);

    }

    public void cetakNilai (){
        System.out.println("=====================================");
        System.out.println("=====Hasil Ujian Mata Kuliah PBO=====");
        System.out.println("=====================================");
        System.out.println("Nama              : " + nama);
        System.out.println("NPM               : " + npm);
        System.out.println("Nilai Absen [10%] : " + this.absen);
        System.out.println("Nilai Tugas [20%] : " + this.tugas);
        System.out.println("Nilai UTS [30%]   : " + this.uts);
        System.out.println("Nilai UAS [40%]   : " + this.uas);
        System.out.println("Nilai Akhir       : " + this.nilaiAkhir);
        System.out.println("=====================================");
        System.out.println("===fighting for the next semester!===");


    }
}
