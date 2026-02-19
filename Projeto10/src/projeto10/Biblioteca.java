package projeto10;

import java.util.ArrayList;
import java.util.List;

public class Biblioteca {
    private List<Livro> lista;
    
    public Biblioteca(){
        this.lista = new ArrayList();
    } 
    
    
     public void addBook(Livro livro){
         lista.add(livro);
     }  
     
     public void removeBook(String titulo){
         
            Livro livro = this.findBookByTitle(titulo);
            this.lista.remove(livro);
         
            
     }  
     
      
     
     public Livro findBookByTitle(String titulo){
         for (Livro livro : lista){
             if(livro.getTitulo().equals(titulo)){
                 return livro;
             }
         }
                 return null;
     }
     
     public Livro findBookByAuthor(String nomeAutor){
         for(Livro livro : lista){
             Autor autor = livro.findAutor(nomeAutor);
             
             if(autor != null)
                 return livro;
             
         }
                 
                 return null; 
         }   
     
     
     public List<Autor> findAutorByCity(String cidade){
         List<Autor> complAutores = new ArrayList();
         
         for(Livro livro: lista){
             List<Autor> listaCompleta = livro.findAutorByCity(cidade);
             
             listaCompleta.addAll(complAutores);
         
         }
         return complAutores;
     }
     
     
     
        public List<Livro> findAllBooks(){
            return this.lista;
        }

    @Override
    public String toString() {
        return "Biblioteca{" + "lista=" + lista + '}';
    }
     
        
        
        
        
     }

