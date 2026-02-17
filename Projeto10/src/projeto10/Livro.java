package projeto10;

import java.util.ArrayList;
import java.util.List;

public class Livro {

    private String titulo;
    private int anoPublicacao;
    private List<Autor> autores;
    
    
    public Livro (){
        this.titulo ="";
        this.anoPublicacao = 0;
        this.autores = new ArrayList();
    }

    public Livro(String titulo, int anoPublicacao) {
        this.titulo = titulo;
        this.anoPublicacao = anoPublicacao;
        this.autores = new ArrayList();
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public int getAnoPublicacao() {
        return anoPublicacao;
    }

    public void setAnoPublicacao(int anoPublicacao) {
        this.anoPublicacao = anoPublicacao;
    }

    public List<Autor> getAutores() {
        return autores;
    }

    public void setAutores(List<Autor> autores) {
        this.autores = autores;
    }
    
    
    
    
    public void imprimir(){
        System.out.println(this);
    }

    @Override
    public String toString() {
        return "Livro{" + "titulo=" + titulo + ", anoPublicacao=" + anoPublicacao + ", autores=" + autores + '}';
    }
    
    public void copiar(Livro outro){
        this.titulo = outro.getTitulo();
        this.anoPublicacao = outro.getAnoPublicacao();
        
        for( int i =0; i< outro.getAutores().size()-1;i++){
            Autor ai = outro.getAutores().get(i);
            
            Autor novo = new Autor();
            novo.copiar(ai);
        }

    }
    
    
    

    
}
