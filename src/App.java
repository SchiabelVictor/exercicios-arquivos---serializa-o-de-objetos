import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileInputStream;

import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        ArrayList<Pessoa> cadastrados = new ArrayList<>();

        Scanner sc = new Scanner(System.in);

          
        FileReader fr = new FileReader("arquivoEx.txt");

        BufferedWriter bw = new BufferedWriter(new FileWriter("arquivoEx.txt")
        );
         
        // E1
        String nome;    
        System.out.println("Digite o nome desejado:");
        nome = sc.nextLine();
        if (!nome.equals("0")) {
            bw.write(nome);
            bw.newLine();
        }
        
        
        while (!nome.equals("0")) {
            System.out.println("Digite o nome desejado:");
            nome = sc.nextLine();
            bw.write(nome);
            bw.newLine();
        }
        // E2
        int cont = 0;

        BufferedReader br = new BufferedReader(
            new FileReader("arquivo.txt")
        );

        String linha;
        while ((linha = br.readLine()) != null) {
            System.out.println(linha);
            cont++;
        }
        System.out.println("O arquivo tem: " + cont + " Linhas!");

        // E3
 try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream("pessoa.ser"))) {
            cadastrados = (ArrayList<Pessoa>) ois.readObject();
        } catch (Exception e) {
            System.out.println("Nenhum arquivo encontrado, começando novo cadastro.");
        }

        int opcao;
        do {
            System.out.println("===Menu===");
            System.out.println("[1] Cadastro");
            System.out.println("[2] Listar");
            System.out.println("[0] Sair");

            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {
                case 1:
                    System.out.print("Nome: ");
                    String nomeE3 = sc.nextLine();

                    System.out.print("Idade: ");
                    int idade = sc.nextInt();
                    sc.nextLine();

                
                    cadastrados.add(new Pessoa(nomeE3, idade));
                    break;

                case 2:
                    for (Pessoa p : cadastrados) {
                        System.out.println(p);
                    }
                    break;

                case 0:
                    System.out.println("Salvando e saindo...");
                    try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("pessoa.ser"))) {
                        oos.writeObject(cadastrados);
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                    break;

                default:
                    System.out.println("Opção inválida!");
            }

        } while (opcao != 0);

        // E4

        Produto p1 = new Produto("mouse", 20.00);
        Produto p2 = new Produto("teclado", 45.00);

        Pedido pedido1 = new Pedido(111);
        
        pedido1.addProd(p1);
        pedido1.addProd(p2);

        try (ObjectOutputStream oos4 = new ObjectOutputStream(new FileOutputStream("pedidos.ser"))) {
            oos4.writeObject(pedido1);
            System.out.println("Objeto pedido salvo com sucesso!");
        } catch (IOException e) {
            e.printStackTrace();
        }

        // 2. Desserializando (Lendo)
        Pedido pedidocarregado = null;
        try (ObjectInputStream ois4 = new ObjectInputStream(new FileInputStream("pedidos.ser"))) {
            pedidocarregado = (Pedido) ois4.readObject();
            System.out.println("Objeto Turma carregado!");
            pedidocarregado.toString();
        } catch (Exception e) {
            e.printStackTrace();
        br.close();
        sc.close();
        fr.close();
        bw.close();
    }
}
}