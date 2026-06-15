import composite.Directory;
import composite.File;

static void main() {
    Directory root = new Directory("root/");

    Directory docs = new Directory("docs/");

    Directory fotos = new Directory("Fotos");

    Directory familia = new Directory("familia/");

    File projeto = new File("projeto.pdf", 2000);
    File relatorio = new File("relatorio.docx", 1000);

    File vacacao = new File("vacacao.jpg", 3000);

    File casal = new File("casal.jpg", 2000);
    File filhos = new File("filhos.jpg", 1000);

    File readme = new File("readme.txt", 500);

    familia.add(casal);
    familia.add(filhos);

    fotos.add(familia);
    fotos.add(vacacao);

    docs.add(projeto);
    docs.add(relatorio);

    root.add(docs);
    root.add(fotos);
    root.add(readme);

    root.display("└──");

    System.out.println("Tamnanho em KB das pastas:");
    System.out.println("root: "+root.getSize());
    System.out.println("docs: "+docs.getSize());
    System.out.println("familia: "+familia.getSize());
}
