package composite;

public class File implements FileSystemComponent{
    private String nome;
    private long tamanho;

    @Override
    public String getName(){
        return this.nome;
    }

    @Override
    public long getSize(){
        return this.tamanho;
    }

    @Override
    public void display(String identation){
        System.out.println(identation+this.nome);
    }

    @Override
    public void add(FileSystemComponent component){
        System.out.println("Arquivo não pode conter componentes!");
    }

    @Override
    public void remove(FileSystemComponent component){
        System.out.println("Arquivo n]ao pode conter componentes!");
    }

    public File(String nome, long tamanho) {
        this.nome = nome;
        this.tamanho = tamanho;
    }

    public long getTamanho() {
        return tamanho;
    }

    public void setTamanho(long tamanho) {
        this.tamanho = tamanho;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }
}
