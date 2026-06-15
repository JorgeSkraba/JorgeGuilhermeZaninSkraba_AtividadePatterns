package composite;

import java.util.ArrayList;
import java.util.List;

public class Directory implements FileSystemComponent{
    private String nome;

    private List<FileSystemComponent> components = new ArrayList<>();

    @Override
    public void add(FileSystemComponent component){
        this.components.add(component);
    }

    @Override
    public void remove(FileSystemComponent component){
        this.components.remove(component);
    }

    @Override
    public long getSize(){
        long total = 0;

        for (FileSystemComponent component : components){
            total += component.getSize();
        }

        return total;
    }

    @Override
    public void display(String identantion){
        System.out.println(identantion+this.nome);
        for (FileSystemComponent component : components){
            component.display("     "+identantion);
        }
    }

    @Override
    public String getName() {
        return nome;
    }

    public Directory(String nome) {
        this.nome = nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public List<FileSystemComponent> getComponents() {
        return components;
    }

    public void setComponents(List<FileSystemComponent> components) {
        this.components = components;
    }
}
