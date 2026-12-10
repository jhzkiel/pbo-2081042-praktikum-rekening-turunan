public class Giro extends Rekening {

    private int batasOverdraft;

    public Giro(String nomor, String pemilik, int saldo, int batasOverdraft) {
        super(nomor, pemilik, saldo);
        this.batasOverdraft = batasOverdraft;
    }

    // Menolak jumlah <= 0 atau jumlah yang membuat saldo lebih rendah dari -batasOverdraft
    @Override
    public boolean tarik(int jumlah) {
        if (jumlah <= 0 || saldo - jumlah < -batasOverdraft) {
            return false;
        }
        saldo -= jumlah;
        return true;
    }

    @Override
    public void cetakInfo() {
        // Eksperimen: System.out.println(nomor); di sini gagal dikompilasi dengan pesan:
        //   error: nomor has private access in Rekening
        // Sebabnya field nomor tetap private di Rekening, sedangkan hanya saldo yang dibuat protected.
        // Baris itu sudah dihapus supaya program bisa dikompilasi lagi.
        super.cetakInfo();
        System.out.println("      Giro, batas overdraft " + formatRupiah(batasOverdraft));
    }
}
