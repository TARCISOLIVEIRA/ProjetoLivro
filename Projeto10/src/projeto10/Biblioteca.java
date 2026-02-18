package projeto10;

import java.util.ArrayList;
import java.util.List;

public class Biblioteca {
    private List<Livro> lista;
    
    public Biblioteca(){
        this.lista = new ArrayList();
    } 
     public void adicionarLivro(Livro livro){
         lista.add(livro);
     }  
     
     public void removeLivro(String titulo){
         for(Livro livro : this.lista){
             if(livro.getTitulo().equals(titulo)){
                 lista.remove(livro);
             }
         }
     }  
     
      
     
     public Livro pesquisarTitulo(String titulo){
         for (Livro livro : lista){
             if(livro.getTitulo().equals(titulo)){
                 return livro;
             }
         }
                 return null;
     }
     
     public Livro pesquisarAutor(String nomeAutor){
         for(Livro livro : lista){
             Autor autor = livro.findAutor(nomeAutor);
             
             if(autor != null)
                 return livro;
             
         }
                 
            return null; 
         }   
     
     
     public List<Autor> pesquisarAutorCidade(String cidade){
         List<Autor> complAutores = new ArrayList();
         
         for(Livro livro: lista){
             List<Autor> listaCompleta = livro.pesquisarPorCidade(cidade);
             
             listaCompleta.addAll(complAutores);
         
         }
         return complAutores;
     }
     
     
     
        public List<Livro> pesquisarTodosLivro(){
            return this.lista;
        }

    @Override
    public String toString() {
        return "Biblioteca{" + "lista=" + lista + '}';
    }
     
        
        
        
        
     }

