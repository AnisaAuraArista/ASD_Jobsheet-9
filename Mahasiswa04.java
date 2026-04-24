public class Mahasiswa04 {
    String nim;
    String nama;
    String kelas;
    int nilai;
    Mahasiswa04() {}
    // Konstruktor berparameter
    Mahasiswa04(String nama, String nim, String kelas) {
        this.nama  = nama;
        this.nim   = nim;
        this.kelas = kelas;
        nilai = -1; 
    }
    // Method untuk mengeset nilai tugas
    void tugasDinilai(int nilai) {
        this.nilai = nilai;
    }
}