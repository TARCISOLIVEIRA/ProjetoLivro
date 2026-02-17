package projeto10;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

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
            
            this.autores.add(novo);
        }

    }

    @Override
    public int hashCode() {
        int hash = 7;
        hash = 29 * hash + Objects.hashCode(this.titulo);
        hash = 29 * hash + this.anoPublicacao;
        hash = 29 * hash + Objects.hashCode(this.autores);
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final Livro other = (Livro) obj;
        if (this.anoPublicacao != other.anoPublicacao) {
            return false;
        }
        if (!Objects.equals(this.titulo, other.titulo)) {
            return false;
        }
        return Objects.equals(this.autores, other.autores);
    }
    
    
    public void adcionarAutor(Autor autor){
        this.autores.add(autor);
    }

    public void removeAutor(String nomeautor){
        
        for (Autor a : this.autores){
            if( a.getNome().equals(nomeautor)){
                this.autores.remove(a);
            }
        }
        
    }
    
    public Autor findAutor(String nomeautor){
        for(Autor a : this.autores){
            if(a.getNome().equals(nomeautor)){
                return a;
            }
        }
                return null;
        
    }

    public List<Autor> pesquisarPorCidade(String nomeCidade){
        List<Autor> encontrados = new ArrayList();
        
        for(Autor a : this.autores){
            if(a.getNome().equals(nomeCidade)){
                encontrados.add(a);
            }
        }
                return encontrados;
    }




    
}