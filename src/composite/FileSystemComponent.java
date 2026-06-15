package composite;

public interface FileSystemComponent {
    String getName();
    long getSize();
    void display(String identation);
    void add( FileSystemComponent component);
    void remove(FileSystemComponent component);
}