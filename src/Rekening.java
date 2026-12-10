import java.util.Locale;

public class Rekening {

    private String nomor;
    private String pemilik;
    protected int saldo;   // protected: bisa diakses class turunan

    public Rekening(String nomor, String pemilik, int saldo) {
        this.nomor = nomor;
        this.pemilik = pemilik;
        this.saldo = saldo;
    }

    // Saldo read-only: hanya ada getter, tidak ada setSaldo
    public int getSaldo() {
        return saldo;
    }

    // Menolak jumlah <= 0; kalau ditolak, saldo tidak berubah
    public boolean setor(int jumlah) {
        if (jumlah <= 0) {
            return false;
        }
        saldo += jumlah;
        return true;
    }

    // Menolak jumlah <= 0 dan jumlah yang melebihi saldo; kalau ditolak, saldo tidak berubah
    public boolean tarik(int jumlah) {
        if (jumlah <= 0 || jumlah > saldo) {
            return false;
        }
        saldo -= jumlah;
        return true;
    }

    // Mencetak satu baris, misalnya: 101 | Ani    |  Rp1.000.000
    public void cetakInfo() {
        System.out.println(String.format("%s | %-6s | %12s", nomor, pemilik, formatRupiah(saldo)));
    }

    // Uang diformat dengan titik pemisah ribuan: 120000 -> Rp120.000
    protected static String formatRupiah(int jumlah) {
        return "Rp" + String.format(Locale.forLanguageTag("id-ID"), "%,d", jumlah);
    }
}
