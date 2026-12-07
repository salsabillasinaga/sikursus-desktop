package model;

/**
 * Object user hasil autentikasi.
 * Sengaja TIDAK menyimpan password / password_hash (sesuai panduan P11).
 */
public class User {
    private final int idUser;
    private final String username;
    private final String role;
    private final boolean aktif;

    // Data profil (UAS I - Profil Saya)
    private String namaLengkap;
    private String email;
    private String noHp;
    private String foto;

    public User(int idUser, String username, String role, boolean aktif) {
        this.idUser = idUser;
        this.username = username;
        this.role = role;
        this.aktif = aktif;
    }

    public int getIdUser() {
        return idUser;
    }

    public String getUsername() {
        return username;
    }

    public String getRole() {
        return role;
    }

    public boolean isAktif() {
        return aktif;
    }

    public String getNamaLengkap() {
        return namaLengkap == null ? "" : namaLengkap;
    }

    public void setNamaLengkap(String namaLengkap) {
        this.namaLengkap = namaLengkap;
    }

    public String getEmail() {
        return email == null ? "" : email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getNoHp() {
        return noHp == null ? "" : noHp;
    }

    public void setNoHp(String noHp) {
        this.noHp = noHp;
    }

    public String getFoto() {
        return foto == null ? "" : foto;
    }

    public void setFoto(String foto) {
        this.foto = foto;
    }

    public boolean isAdmin() {
        return "ADMIN".equalsIgnoreCase(role);
    }
}