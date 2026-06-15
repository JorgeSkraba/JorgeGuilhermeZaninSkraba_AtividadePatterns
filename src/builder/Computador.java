package builder;

public class Computador {
    private String processador;
    private int memoriaRam;
    private int armazenamento;
    private String placaDeVideo;
    private String sistemaOperacional;

    public Computador(String processador,
                      int memoriaRam,
                      int armazenamento,
                      String placaDeVideo,
                      String sistemaOperacional) {
        this.processador = processador;
        this.sistemaOperacional = sistemaOperacional;
        this.placaDeVideo = placaDeVideo;
        this.armazenamento = armazenamento;
        this.memoriaRam = memoriaRam;
    }

    public int getArmazenamento() {
        return armazenamento;
    }

    public void setArmazenamento(int armazenamento) {
        this.armazenamento = armazenamento;
    }

    public int getMemoriaRam() {
        return memoriaRam;
    }

    public void setMemoriaRam(int memoriaRam) {
        this.memoriaRam = memoriaRam;
    }

    public String getProcessador() {
        return processador;
    }

    public void setProcessador(String processador) {
        this.processador = processador;
    }

    public String getSistemaOperacional() {
        return sistemaOperacional;
    }

    public void setSistemaOperacional(String sistemaOperacional) {
        this.sistemaOperacional = sistemaOperacional;
    }

    public String getPlacaDeVideo() {
        return placaDeVideo;
    }

    public void setPlacaDeVideo(String placaDeVideo) {
        this.placaDeVideo = placaDeVideo;
    }

    @Override
    public String toString(){
        if(this.placaDeVideo == null){
            this.placaDeVideo = "não tem";
        }
        if(this.sistemaOperacional == null){
            this.sistemaOperacional = "não tem";
        }
        return("processador: "+processador+" - memória ram: "+memoriaRam+"GB - armazenamento: "+armazenamento+"GB - placa de video: "+placaDeVideo+" - sistema operacional: "+sistemaOperacional);
    }
}
