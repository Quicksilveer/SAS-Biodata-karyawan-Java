interface Kinerja {
    void deskripsiKerja();
}

class Pegawai {
    private String nama;
    private int usia;
    private String jabatan;

    public Pegawai(String nama, int usia, String jabatan) {
        this.nama = nama;
        this.usia = usia;
        this.jabatan = jabatan;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public int getUsia() {
        return usia;
    }

    public void setUsia(int usia) {
        this.usia = usia;
    }

    public String getJabatan() {
        return jabatan;
    }

    public void setJabatan(String jabatan) {
        this.jabatan = jabatan;
    }

    @Override
    public String toString() {
        return String.format("Nama: %s\nUsia: %d\nJabatan: %s", nama, usia, jabatan);
    }
}

class PegawaiTetap extends Pegawai implements Kinerja {
    public PegawaiTetap(String nama, int usia, String jabatan) {
        super(nama, usia, jabatan);
    }

    @Override
    public void deskripsiKerja() {
        System.out.println("Pegawai tetap bekerja full-time dan memiliki tunjangan.");
    }
}

class PegawaiKontrak extends Pegawai implements Kinerja {
    public PegawaiKontrak(String nama, int usia, String jabatan) {
        super(nama, usia, jabatan);
    }

    @Override
    public void deskripsiKerja() {
        System.out.println("Pegawai kontrak bekerja sesuai durasi perjanjian.");
    }
}

public class Main {
    public static void main(String[] args) {
        PegawaiTetap tetap = new PegawaiTetap("Mikhael", 25, "Programmer");
        PegawaiKontrak kontrak = new PegawaiKontrak("Matthew", 25, "Designer");

        System.out.println("================= Pegawai Tetap =================");
        System.out.println(tetap);
        tetap.deskripsiKerja();

        System.out.println("================= Pegawai Kontrak ===============");
        System.out.println(kontrak);
        kontrak.deskripsiKerja();
    }
}