public class Penyewa {
    private String namaPenyewa;
    private int member; // 1 = member, 2 = bukan member

    public Penyewa() { this("", 2); }
    public Penyewa(String namaPenyewa, int member) {
        this.namaPenyewa = namaPenyewa;
        this.member = member;
    }

    public void setNamaPenyewa(String namaPenyewa) { this.namaPenyewa = namaPenyewa; }
    public void setMember(int member) { this.member = member; }
    public String getNamaPenyewa() { return namaPenyewa; }
    public int getMember() { return member; }
}
