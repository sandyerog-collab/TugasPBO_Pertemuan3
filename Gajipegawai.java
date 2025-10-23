
package praktikum3;

public class Gajipegawai {
    String nik,nama,alamat; 
    String jabatan = "manajer";
    int gajipokok = 2000000, tunjanganjab = 300000,tunjanganistri = 200000, tunjanganank = 150000;
    int totalgaji = gajipokok+tunjanganjab+tunjanganistri+tunjanganank;
    double pajak = 0.1*totalgaji;
    double bersih = totalgaji-pajak;
}
