public class BankTurunan {

    public static void main(String[] args) {
        Tabungan tabungan = new Tabungan("101", "Ani", 1000000, 2.5);
        Giro giro = new Giro("201", "Budi", 200000, 500000);

        System.out.println("========== REKENING AWAL ==========");
        tabungan.cetakInfo();
        giro.cetakInfo();

        System.out.println();
        System.out.println("============ TRANSAKSI ============");
        cetakTransaksi("Tabungan tarik " + angka(1500000), tabungan.tarik(1500000));
        cetakTransaksi("Giro tarik " + angka(500000), giro.tarik(500000));
        cetakTransaksi("Giro tarik " + angka(300000), giro.tarik(300000));
        cetakTransaksi("Giro setor " + angka(100000), giro.setor(100000));
        int bunga = tabungan.tambahBunga();
        System.out.println(String.format("%-26s: %s", "Bunga tabungan", Rekening.formatRupiah(bunga)));

        System.out.println();
        System.out.println("========== REKENING AKHIR =========");
        tabungan.cetakInfo();
        giro.cetakInfo();
    }

    // Angka dengan titik ribuan tanpa awalan Rp, memakai formatRupiah milik Rekening
    private static String angka(int jumlah) {
        return Rekening.formatRupiah(jumlah).replace("Rp", "");
    }

    private static void cetakTransaksi(String keterangan, boolean berhasil) {
        String hasil;
        if (berhasil) {
            hasil = "Berhasil";
        } else {
            hasil = "Ditolak";
        }
        System.out.println(String.format("%-26s: %s", keterangan, hasil));
    }
}
