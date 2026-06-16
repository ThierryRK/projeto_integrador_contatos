package main;

import java.util.List;
import java.util.Scanner;

import contato.Contato;
import dao.AgendaTelefonica;

public class AgendaTeste {

	public static void main(String[] args) {
		int opcao = 0;
		
		Scanner entrada = new Scanner(System.in);
		AgendaTelefonica agenda = new AgendaTelefonica();
		
		do {
			System.out.println("\nAgenda de contatos");
			System.out.println("1. Mostrar todos os contatos.");
			System.out.println("2. Buscar contato pelo nome.");
			System.out.println("3. Adicionar novo contato.");
			System.out.println("4. Editar contato.");
			System.out.println("5. Remover contato.");
			System.out.println("6. Sair do programa.");
			System.out.print("Escolha uma opção de 1 a 6 (digite apenas números): ");
			
			try {
				opcao = Integer.parseInt(entrada.nextLine());
			}catch(NumberFormatException e) {
				System.out.println("\nPor favor, digite apenas números.");
				continue;
			}
			
			switch(opcao) {
			
			case 1:
				List<Contato> todosContatos = agenda.listarContatos();
				if (todosContatos.isEmpty()) {
					System.out.println("\nSem contatos");
				}else {
					System.out.println("\nLista de contatos");
					for (Contato c : todosContatos) {
						System.out.println("Nome: " + c.getNome() + " | Telefone: " + c.getTelefone() + " | E-mail: " + c.getEmail());
					}
				}
				break;
				
			case 2:
				String busca;
				do {
                    System.out.print("Digite o nome para buscar (ou 0 para voltar): ");
                    busca = entrada.nextLine().trim();
                } while (busca.isEmpty());
                
                if (busca.equals("0")) break;
				
				Contato contatoProcurado = agenda.buscarContato(busca);
				if (contatoProcurado != null) {
					System.out.println("\nContato Encontrado:");
					System.out.println("Nome: " + contatoProcurado.getNome());
					System.out.println("Telefone: " + contatoProcurado.getTelefone());
					System.out.println("E-mail: " + contatoProcurado.getEmail());
				} else {
                    System.out.println("\nContato não encontrado.");
                }
                break;
                
			case 3:
				System.out.println("\nAdicionar contato.");
				String nome, telefone, email;

                do {
                    System.out.print("Digite o nome (ou 0 a qualquer momento para voltar): ");
                    nome = entrada.nextLine().trim();
                } while (nome.isEmpty());
                if (nome.equals("0")) break;
                
                do {
                    System.out.print("Digite o telefone: ");
                    telefone = entrada.nextLine().trim();
                } while (telefone.isEmpty());
                if (telefone.equals("0")) break;
                
                do {
	                System.out.print("Digite o e-mail: ");
	                email = entrada.nextLine().trim();
                } while (email.isEmpty());
                if (email.equals("0")) break;
                
                Contato novoContato = new Contato(nome, telefone, email);
                agenda.adicionarContato(novoContato);
                break;
                
			case 4:
				System.out.print("Digite o nome do contato que deseja editar (ou 0 a qualquer momento para voltar): ");
				String nomeProcuradoEditar = entrada.nextLine().trim();
				if (nomeProcuradoEditar.equals("0")) break;
				
				Contato contatoAtual = agenda.buscarContato(nomeProcuradoEditar);
				
				if (contatoAtual != null) {
					System.out.println("\nContato encontrado. Deixe em branco para manter o valor atual.");
					System.out.print("Novo nome (atual: " + contatoAtual.getNome() + "): ");
                    String novoNome = entrada.nextLine().trim();
                    if (novoNome.equals("0")) break;
                    if (!novoNome.isEmpty()) {
                        contatoAtual.setNome(novoNome);
                    }
                    
                    System.out.print("Novo telefone (atual: " + contatoAtual.getTelefone() + "): ");
                    String novoTelefone = entrada.nextLine().trim();
                    if (novoTelefone.equals("0")) break;
                    if (!novoTelefone.isEmpty()) {
                        contatoAtual.setTelefone(novoTelefone);
                    }
                    
                    System.out.print("Novo e-mail (atual: " + contatoAtual.getEmail() + "): ");
                    String novoEmail = entrada.nextLine().trim();
                    if (novoEmail.equals("0")) break;
                    if (!novoEmail.isEmpty()) {
                        contatoAtual.setEmail(novoEmail);
                    }
                    
                    agenda.editarContato(contatoAtual, nomeProcuradoEditar);
                } else {
                    System.out.println("\nContato não encontrado.");
                }
                break;
                
			case 5:
				System.out.print("Digite o nome do contato que deseja remover (ou 0 para voltar): ");
                String nomeProcuradoRemover = entrada.nextLine().trim();
                if (nomeProcuradoRemover.equals("0")) break;
                
                agenda.removerContato(nomeProcuradoRemover);
                break;
                
			case 6:
				System.out.println("\nSaindo do programa.");
                break;
                
            default:
            	System.out.println("\nOpção inválida! Tente novamente.");
			}
		} while (opcao != 6);
		entrada.close();
	}
	
}
