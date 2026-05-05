public class Paquete {
    private int numTrack;
    private float peso;
    private String origen, destino;
    private String destinatario;
    private String estado;

    public Paquete(String destinatario, String destino, String origen, float peso, int numTrack) {
        this.destinatario = destinatario;
        this.destino = destino;
        this.origen = origen;
        this.peso = peso;
        this.numTrack = numTrack;
        estado = "Regitrado";
    }

    public int getNumTrack() {
        return numTrack;
    }

    @Override
    public String toString() {
        return "Paquete " +
                "numTrack =" + numTrack +
                ", peso =" + peso +
                ", origen ='" + origen +
                ", destino ='" + destino +
                ", destinatario ='" + destinatario +
                ", estado ='" + estado + "\n";
    }
}
