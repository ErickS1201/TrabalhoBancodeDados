package view;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import DAL.*;
import modelos.*;
import service.Service;

public class Menu {
	Scanner tc = new Scanner(System.in);
	int op;
	String nome, cpf;
	boolean logado = false;

	public void start() {
		do {
			System.out.println("\n-----------LOGIN-----------");
			System.out.println("1 - Login Cliente");
			System.out.println("2 - Criar conta Cliente");
			System.out.println("3 - Login Funcionario");
			System.out.println("4 - Criar conta Funcionario");
			System.out.println("0 - Sair");
			System.out.print("Escolha: ");
			op = tc.nextInt();
			tc.nextLine();

			if (op == 1) {
				System.out.println("Digite seu nome: ");
				nome = tc.nextLine();
				System.out.println("Digite seu cpf: ");
				cpf = tc.nextLine();
				Cliente cl = login(nome, cpf);
				if (cl != null) {
					logado = true;
					menuInicial(cl);
				} else {
					System.out.println("Cliente nao encontrado ou dados incorretos!");
				}
			} else if (op == 2) {
				criarConta();
			} else if (op == 3) {
				System.out.println("Digite seu CPF de funcionario: ");
				String cpfFunc = tc.nextLine();
				System.out.println("Digite sua senha: ");
				String senhaFunc = tc.nextLine();

				FuncionarioDAO funcDAO = new FuncionarioDAO();
				Funcionario func = funcDAO.login(cpfFunc, senhaFunc);

				if (func != null) {
					System.out.println("Login de funcionario efetuado com sucesso!");
					logado = true;
					menuAdmin(func);
				} else {
					System.out.println("CPF ou senha de funcionario invalidos!");
				}
			} else if (op == 4) {
				criarContaFuncionario();
			} else if (op == 0) {
				System.out.println("Saindo do sistema...");
				logado = false;
			} else {
				System.out.println("Opcao invalida!");
			}

		} while (op != 0);
	}

	private void criarConta() {
		ClienteDAO dao = new ClienteDAO();
		String cpf = "";
		Cliente cl = new Cliente();
		cl.setCod_cliente(1);

		System.out.println("Digite seu nome: ");
		String nome = tc.nextLine();
		while (cl.getCod_cliente() != 0) {
			System.out.println("Digite seu cpf: ");
			cpf = tc.nextLine();
			cl = dao.buscarPorCpf(cpf);
			if (cl.getCod_cliente() != 0)
				System.out.println("Cliente ja existe no sistema");
		}
		System.out.println("Digite seu email: ");
		String email = tc.nextLine();
		System.out.println("Digite seu telefone: ");
		String telefone = tc.nextLine();
		Cliente clientePersist = new Cliente(nome, cpf, email, telefone);
		if (!nome.trim().isEmpty() && !cpf.trim().isEmpty() && !email.trim().isEmpty() && !telefone.trim().isEmpty()) {
			dao.salvar(clientePersist);
			System.out.println("Cliente salvo com sucesso !!!\n Agora efetue o login");
		} else {
			System.out.println("Algo deu errado na criação de login");
		}
	}

	private void criarContaFuncionario() {
		System.out.println("\n--- CADASTRO DE FUNCIONARIO ---");
		System.out.println("Digite o nome do funcionario: ");
		String nome = tc.nextLine();
		System.out.println("Digite o CPF: ");
		String cpf = tc.nextLine();
		System.out.println("Digite o cargo: ");
		String cargo = tc.nextLine();
		System.out.println("Crie uma senha: ");
		String senha = tc.nextLine();

		if (!nome.trim().isEmpty() && !cpf.trim().isEmpty() && !senha.trim().isEmpty()) {
			Funcionario func = new Funcionario(0, nome, cpf, cargo, senha);
			FuncionarioDAO funcDAO = new FuncionarioDAO();
			funcDAO.salvar(func);
			System.out.println("Agora efetue o login pela opcao 3!");
		} else {
			System.out.println("Nome, CPF e senha sao obrigatorios!");
		}
	}

	private void menuAdmin(Funcionario funcionario) {
		System.out.println("\nBem-vindo, " + funcionario.getNome_funcionario() + " (" + funcionario.getCargo() + ")");
		int opcaoMenu = -1;
		do {
			System.out.println("\n--- MENU FUNCIONARIO ---");
			System.out.println("1 - Cadastrar produto");
			System.out.println("2 - Cadastrar fornecedor");
			System.out.println("3 - Cadastrar categoria de produtos");
			System.out.println("4 - Excluir produto");
			System.out.println("5 - Repor estoque");
			System.out.println("6 - Exibir resumo de pedidos(VIEW)");
			System.out.println("7 - Listar produtos cadastrados");
			System.out.println("8 - Listar pedidos cliente");
			System.out.println("0 - Sair");
			System.out.print("Selecione uma opcao: ");
			opcaoMenu = tc.nextInt();
			tc.nextLine();

			switch (opcaoMenu) {
			case 1:
				cadastrarProduto();
				break;
			case 2:
				cadastrarFornecedor();
				break;
			case 3:
				cadastrarCategoria();
				break;
			case 4:
				excluirProduto();
				break;
			case 5:
				reporEstoqueMenu();
				break;
			case 6:
				Service sc = new Service();
				sc.exibirResumoPedidos();
				break;
			case 7:
				listarProdutos();
				break;
			case 8:
				listarProdutosCliente();
			case 0:
				System.out.println("Saindo da area de funcionario...");
				break;
			default:
				System.out.println("Opcao invalida!");
				break;
			}
		} while (opcaoMenu != 0);
	}
	private void listarProdutosCliente() {
		ClienteDAO cldao = new ClienteDAO();
		List<Cliente> cls = cldao.listarClientes();
		for (Cliente cl : cls) {
			System.out.println("COD: "+ cl.getCod_cliente()+" | NOME: "+cl.getNome()+" | EMAIL: "+cl.getEmail());
		}
		System.out.println("Selecione o codigo do cliente ou aperte 0 para cancelar");
		int sel= 0;
		do {
		sel = tc.nextInt();
		if(sel == 0)return;
		for (Cliente cl : cls) {
			if(sel == cl.getCod_cliente()) {
				Service sc = new Service();
				sc.listarPedidosDoCliente(sel);
				return;
			}
			System.out.println("Digite um cliente valido !");
		}
		}while(sel !=0);
	}

	private void listarProdutos() {
		ProdutoDAO prodDAO = new ProdutoDAO();
		List<Produto> produtos = prodDAO.listarProdutos();
		
		if (produtos.isEmpty()) {
			System.out.println("Nenhum produto cadastrado no momento.");
			return;
		}
		
		System.out.println("\n--- LISTA DE PRODUTOS ---");
		for (Produto p : produtos) {
			System.out.println("ID: " + p.getCod_produto()
					+ " | Nome: " + p.getCod_produto()
					+ " | Preco: R$ " + p.getCod_produto()
					+ " | Estoque: " + p.getQtd_estoque());
		}
		System.out.println("-------------------------\n");
	}
	private void excluirProduto() {
		ProdutoDAO prodDAO = new ProdutoDAO();
		List<Produto> produtos = prodDAO.listarProdutos();

		if (produtos.isEmpty()) {
			System.out.println("Nenhum produto cadastrado para exclusao.");
			return;
		}

		System.out.println("--- PRODUTOS CADASTRADOS ---");
		for (Produto p : produtos) {
			System.out.println("ID: " + p.getCod_produto() + " | Nome: " + p.getNome_produto() + " | Estoque: "
					+ p.getQtd_estoque());
		}

		System.out.println("Digite o ID do produto que deseja excluir (ou 0 para cancelar): ");
		long id = tc.nextLong();
		tc.nextLine();

		if (id == 0) {
			System.out.println("Operacao cancelada.");
			return;
		}

		Produto produto = prodDAO.buscarPorCod(id);

		if (produto == null || produto.getCod_produto() == 0) {
			System.out.println("Produto nao encontrado.");
			return;
		}

		System.out.println("Tem certeza que deseja excluir o produto '" + produto.getNome_produto() + "'? (S/N)");
		String esc = tc.nextLine();

		if (esc.equalsIgnoreCase("sim") || esc.equalsIgnoreCase("s")) {
			prodDAO.deletarProduto(id);
		} else {
			System.out.println("Exclusao cancelada.");
		}
	}

	private void cadastrarFornecedor() {
		boolean valido = false;
		FornecedorDAO fornDAO = new FornecedorDAO();
		Fornecedor forn = new Fornecedor();

		do {
			System.out.println("Digite a razao social do fornecedor: ");
			String razaoSocial = tc.nextLine();
			forn.setRazao_social(razaoSocial);

			System.out.println("Digite o CNPJ do fornecedor: ");
			String cnpj = tc.nextLine();
			forn.setCnpj(cnpj);

			System.out.println("Digite o telefone do fornecedor: ");
			String telefone = tc.nextLine();
			forn.setTelefone(telefone);

			System.out.println("Digite o email do fornecedor: ");
			String email = tc.nextLine();
			forn.setEmail(email);

			List<Fornecedor> fornecedores = fornDAO.listarFornecedores();
			boolean existe = false;

			for (Fornecedor f : fornecedores) {
				if (f.getCnpj().equalsIgnoreCase(forn.getCnpj())) {
					existe = true;
					break;
				}
			}

			if (!existe) {
				valido = true;
			} else {
				System.out.println("Fornecedor ja existe (CNPJ duplicado), cadastrar um novo? (S/N)");
				String esc = tc.nextLine();
				if (esc.equalsIgnoreCase("nao") || esc.equalsIgnoreCase("n") || esc.equalsIgnoreCase("não")) {
					return;
				}
			}
		} while (!valido);

		fornDAO.salvar(forn);
	}

	private void reporEstoqueMenu() {
		ProdutoDAO produtoDAO = new ProdutoDAO();
		List<Produto> produtos = produtoDAO.listarProdutos();

		System.out.println("\n--- PRODUTOS CADASTRADOS ---");
		for (Produto p : produtos) {
			System.out.println("COD: " + p.getCod_produto() + " | Nome: " + p.getNome_produto() + " | Estoque atual: "
					+ p.getQtd_estoque());
		}

		System.out.println("\nDigite o COD do produto para repor (ou 0 para cancelar): ");
		long codProd = tc.nextLong();
		tc.nextLine();

		if (codProd != 0) {
			System.out.println("Digite a quantidade a adicionar ao estoque: ");
			int qtdAdicionar = tc.nextInt();
			tc.nextLine();

			produtoDAO.reporEstoque(codProd, qtdAdicionar);
		}
	}

	private void cadastrarProduto() {
		CategoriaDAO cat = new CategoriaDAO();
		List<Categoria> categorias = cat.listarCategorias();
		System.out.println("Digite o nome do produto:");
		String nome = tc.nextLine();
		System.out.println("Selecione o codigo de uma categoria \nou digite -1 para criar uma nova: ");
		for (Categoria categoria : categorias) {
			System.out
					.println("COD:" + categoria.getCod_categoria() + " - CATEGORIA: " + categoria.getNome_categoria());
		}
		int cod = tc.nextInt();
		if (cod == -1) {
			cadastrarCategoria();
			for (Categoria categoria : categorias) {
				System.out.println(
						"COD:" + categoria.getCod_categoria() + " - CATEGORIA: " + categoria.getNome_categoria());
			}
			System.out.println("Selecione o codigo");
			cod = tc.nextInt();
		}
		Categoria categoria = cat.buscarPorCod(cod);
		System.out.println("Digite o preco do produto: ");
		double preco = tc.nextDouble();
		System.out.println("Digite a quantidade de produtos no estoque: ");
		int estoque = tc.nextInt();
		Produto prod = new Produto(categoria, nome, preco, estoque);
		ProdutoDAO pdao = new ProdutoDAO();
		pdao.salvarProduto(prod);
	}

	private void cadastrarCategoria() {
		boolean cadastrada = false;
		CategoriaDAO catDAO = new CategoriaDAO();
		Categoria cat = new Categoria();
		do {
			System.out.println("Digite o nome da categoria: ");
			String nome = tc.nextLine();
			cat.setNome_categoria(nome);
			System.out.println("Digite a descricao da categoria");
			String desc = tc.nextLine();
			cat.setDescricao(desc);
			List<Categoria> categorias = catDAO.listarCategorias();
			if (categorias.isEmpty())
				cadastrada = true;
			for (Categoria categoria : categorias) {
				if (!categoria.getNome_categoria().equalsIgnoreCase(cat.getNome_categoria())) {
					cadastrada = true;
				} else {
					System.out.println("Categoria ja existe, cadastrar uma nova ? (S/N)");
					String esc = tc.nextLine();
					if (esc.equalsIgnoreCase("nao") || esc.equalsIgnoreCase("n") || esc.equalsIgnoreCase("não"))
						return;
				}
			}
		} while (!cadastrada);
		catDAO.salvar(cat);
	}

	private void menuInicial(Cliente cliente) {
		System.out.println("Bem vindo, " + cliente.getNome());
		int opcaoMenu = -1;

		do {
			System.out.println("\nSelecione uma opcao: ");
			System.out.println("1: Comprar produto");
			System.out.println("2: Atualizar perfil");
			System.out.println("3: Mostrar pedidos");
			System.out.println("0: Sair");

			opcaoMenu = tc.nextInt();
			tc.nextLine();

			switch (opcaoMenu) {

			case 1:
				ProdutoDAO produtoDAO = new ProdutoDAO();
				produtoDAO.listarDisponiveis();

				System.out.println("\nDigite o COD do produto que deseja comprar (ou 0 para cancelar): ");
				long codProd = tc.nextLong();
				tc.nextLine();

				if (codProd != 0) {
					System.out.println("Digite a quantidade: ");
					int qtd = tc.nextInt();
					tc.nextLine();

					System.out.println("Forma de pagamento (1-PIX, 2-CREDITO, 3-DEBITO, 4-CARTEIRA): ");
					int forma = tc.nextInt();
					produtoDAO.realizarCompra(cliente, codProd, qtd, forma);

				}
				break;

			case 2:
				System.out.println("\n--- Atualizar Perfil ---");
				System.out.println("Nome atual: " + cliente.getNome() + " | Digite o novo nome: ");
				String novoNome = tc.nextLine();

				System.out.println("CPF atual: " + cliente.getCpf() + " | Digite o novo CPF (11 digitos): ");
				String novoCpf = tc.nextLine();

				System.out.println("Email atual: " + cliente.getEmail() + " | Digite o novo email: ");
				String novoEmail = tc.nextLine();

				System.out.println("Telefone atual: " + cliente.getTel() + " | Digite o novo telefone: ");
				String novoTel = tc.nextLine();

				cliente.setNome(novoNome);
				cliente.setCpf(novoCpf);
				cliente.setEmail(novoEmail);
				cliente.setTel(novoTel);

				ClienteDAO clienteDAO = new ClienteDAO();
				clienteDAO.atualizarCliente(cliente.getCod_cliente(), cliente);
				break;

			case 3:
				ProdutoDAO prodDAO = new ProdutoDAO();
				prodDAO.listarPedidosCliente(cliente.getCod_cliente());
				break;

			case 0:
				System.out.println("Saindo da conta...");
				break;
			default:
				System.out.println("Opcao invalida!");
				break;
			}
		} while (opcaoMenu != 0);
	}

	public Cliente login(String nome, String cpf) {
		ClienteDAO dao = new ClienteDAO();
		Cliente cl = dao.buscarPorCpf(cpf);
		if (cl.getNome() != null && cl.getNome().equalsIgnoreCase(nome)) {
			System.out.println("Login efetuado com sucesso");
			return cl;
		} else {
			return null;
		}
	}
}
