public class buah {
    private String nama;
    private int harga ;

    public buah(String nama ,int harga){
        this.nama =nama;
        this.harga=harga;
    }

    public void setnama(String nama){
        this.nama =nama;
    }

    public String getnama(){
        return nama;
    }

    public void setharga(int harga){
        this.harga =harga;
    }
    
    public int getharga(){
        return harga;
    }
}
