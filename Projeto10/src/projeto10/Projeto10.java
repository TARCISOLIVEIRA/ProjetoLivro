
package projeto10;

import java.util.List;
import java.util.Scanner;

public class Projeto10 {

        public static int imprimirMenu(){
        Scanner sc = new Scanner (System.in);
        
        
        
        System.out.println("\n\t---MENU----");
        System.out.println("\t1 - Inserir livro");
        System.out.println("\t2-  Remover livro");
        System.out.println("\t3 - Pesquisar livro(titulo)");
        System.out.println("\t4 - Pesquisar livro(autor)");
        System.out.println("\t5 - Pesquisar Autor(cidade natal)");
        System.out.println("\t6 - listar todos os livros");
        System.out.println("\t7 - Inserir livro");
        System.out.println("\t0 - Sair");
        System.out.println("\t------------");        
        System.out.println("\t---Escolha uma opcao----");
        
        return sc.nextInt();
        
        }
            public static void main(String[] args) {
                
                Biblioteca bbt = new Biblioteca();
                Scanner leitor = new Scanner(System.in);
                Livro livro = new Livro();

                int opcao = 0;
                do {
                    opcao = imprimirMenu();
                    switch(opcao){
                        
                        case 1:
                            
                            Livro novoLivro =  criarLivroComAutores(leitor);
                            bbt.addBook(novoLivro);
                            break;
                            
                        case 2:
                                System.out.println("Informe o titulo p remover ");
                                String tituloParaRemover = leitor.nextLine();
                                bbt.removeBook(tituloParaRemover);
                                
                            break;
                            
                        case 3:
                            System.out.println("Informe o titulo do livro pesquisar");
                            String tituloParaPesquisar = leitor.nextLine();
                            livro = bbt.findBookByTitle(tituloParaPesquisar);
                            livro.imprimir();
                            
                            break;
                        case 4:
                            System.out.println("Informe o nome do autor");
                            String nomeAutorParaBuscar = leitor.nextLine();
                            livro = bbt.findBookByAuthor(nomeAutorParaBuscar);
                            livro.imprimir();
                            break;
                        
                        case 5:
                            System.out.println("Informe nome da cidade");
                            String cidadeParaBuscar = leitor.nextLine();
                            List<Autor>lstAutores = bbt.findAutorByCity(cidadeParaBuscar);
                            
                            
                            for (Autor a: lstAutores){
                                System.out.println(a);
                            }
                            
                            break;
                         
                        case 6:
                            System.out.println(bbt.toString());
                            break;
                    }
                } while(opcao !=0);
                
                leitor.close();
                
    }
            
            private static Livro criarLivroComAutores(Scanner leitor){
                System.out.println("Informe os dados do libro");
                
                System.out.println("titulo");
                String titulo = leitor.nextLine();
                
                System.out.println("ano de Publicação");
                int ano = leitor.nextInt();
                leitor.nextLine();
                
                Livro livro = new Livro(titulo, ano);
                        
               String resposta ="n";
               
               do{
                   Autor a = criarAutor( leitor);
                   livro.addAutor(a);
                   
                   System.out.println("Existe mais autores");
                   resposta = leitor.nextLine();
                   
               }while(resposta.equals("s"));
               
               
              return livro;
    
    
            }
            
            private static Autor criarAutor(Scanner leitor){
                
                System.out.println("Informe dados do autor");   
                
                System.out.println("Nome");
                String nome = leitor.nextLine();
                
                System.out.println("cidade Natal");
                String cidadeNatal = leitor.nextLine();
                
                return new Autor(nome, cidadeNatal);
            
                
            }
    
}
