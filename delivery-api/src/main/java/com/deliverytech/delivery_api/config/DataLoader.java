package com.deliverytech.delivery_api.config;

import java.math.BigDecimal;
import java.util.Arrays;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.deliverytech.delivery_api.entity.Cliente;
import com.deliverytech.delivery_api.entity.Produto;
import com.deliverytech.delivery_api.entity.Restaurante;
import com.deliverytech.delivery_api.repository.ClienteRepository;
import com.deliverytech.delivery_api.repository.PedidoRepository;
import com.deliverytech.delivery_api.repository.ProdutoRepository;
import com.deliverytech.delivery_api.repository.RestauranteRepository;


@Component
public class DataLoader implements CommandLineRunner{
    @Autowired
    private ClienteRepository clienterepository;   

    @Autowired
    private ProdutoRepository produtorepository;   

    @Autowired
    private RestauranteRepository restauranterepository;   
    
    @Autowired
    private PedidoRepository pedidorepository;   

    @Override
    public void run(String... args) throws Exception{
        System.out.println("=== INICIANDO CARGA DE DADOS DE TESTE ===");
        // Limpar dados existentes
        pedidorepository.deleteAll();
        produtorepository.deleteAll();
        restauranterepository.deleteAll();
        clienterepository.deleteAll();
        // Inserir dados de teste
        inserirClientes();
        inserirRestaurantes();
        inserirProdutos();
        // inserirPedidos();
        // Executar testes das consultas
        testarConsultas();
        System.out.println("=== CARGA DE DADOS CONCLUÍDA ===");
    } 

    private void inserirClientes() {
        System.out.println("--- Inserindo Clientes ---");
        Cliente cliente1 = new Cliente();
        cliente1.setNome("João Silva");
        cliente1.setEmail("joao@email.com");
        cliente1.setTelefone("11999999999");
        cliente1.setEndereco("Rua A, 123");
        cliente1.setAtivo(true);
        Cliente cliente2 = new Cliente();
        cliente2.setNome("Maria Santos");
        cliente2.setEmail("maria@email.com");
        cliente2.setTelefone("11888888888");
        cliente2.setEndereco("Rua B, 456");
        cliente2.setAtivo(true);
        Cliente cliente3 = new Cliente();
        cliente3.setNome("Pedro Oliveira");
        cliente3.setEmail("pedro@email.com");
        cliente3.setTelefone("11777777777");
        cliente3.setEndereco("Rua C, 789");
        cliente3.setAtivo(false);
        clienterepository.saveAll(Arrays.asList(cliente1, cliente2, cliente3));
        System.out.println("✓ 3 clientes inseridos");
    }

    private void inserirRestaurantes() {
        System.out.println("Inserindo restaurantes de teste...");

        Restaurante restaurante1 = new Restaurante();
        restaurante1.setNome("Pizzaria da Mama");
        restaurante1.setCategoria("Italiana");
        restaurante1.setEndereco("Rua Universo Paralelo, 1000");
        restaurante1.setTelefone("15922443366");
        restaurante1.setTaxaEntrega(new java.math.BigDecimal("5.00"));
        restaurante1.setAtivo(true);

        Restaurante restaurante2 = new Restaurante();
        restaurante2.setNome("Sushi do Yoshi");
        restaurante2.setCategoria("Japonesa");
        restaurante2.setEndereco("Avenida Japão, 789");
        restaurante2.setTelefone("15922334455");
        restaurante2.setTaxaEntrega(new java.math.BigDecimal("7.50"));
        restaurante2.setAtivo(true);

        restauranterepository.save(restaurante1);
        restauranterepository.save(restaurante2);

        System.out.println("Restaurantes de teste inseridos.");
    }

    private void inserirProdutos(){
        System.out.println("Adicionando Produtos aos restaurantes...");
        BigDecimal preco1 = new BigDecimal("54.01");
        BigDecimal preco2 = new BigDecimal("84.00");
        BigDecimal preco3 = new BigDecimal("40.50");
        BigDecimal preco4 = new BigDecimal("54.01");
        BigDecimal preco5 = new BigDecimal("56.00");

        Produto produto1 = new Produto();
        produto1.setNome("Spaguetti ou Fettuccini ou Penne");
        produto1.setDescricao("Molho a sua escolha: Ao sugo ou branco ou pomodoro");
        produto1.setDisponivel(true);
        produto1.setCategoria("Massas");
        produto1.setRestaurante(restauranterepository.findByNome("Pizzaria da Mama").orElseThrow(() -> new IllegalArgumentException("Restaurante não encontrado: " + 
produto1.getId())));
        produto1.setPreco(preco1);

        Produto produto2 = new Produto();
        produto2.setNome("Javali");
        produto2.setDescricao("Pizza de linguiça de javali, ricota romana, sobre uma base mussarela com tomatinho e alho poró");
        produto2.setDisponivel(true);
        produto2.setCategoria("Tradicionais");
        produto2.setRestaurante(restauranterepository.findByNome("Pizzaria da Mama").orElseThrow(() -> new IllegalArgumentException("Restaurante não encontrado: " + 
produto1.getId())));
        produto1.setPreco(preco2);

        Produto produto3 = new Produto();
        produto3.setNome("Quatro queijos");
        produto3.setDescricao("Pizza de Mussarela, gorgonzola, Catupiry e parmesão");
        produto3.setDisponivel(true);
        produto3.setCategoria("Tradicionais");
        produto3.setRestaurante(restauranterepository.findByNome("Pizzaria da Mama").orElseThrow(() -> new IllegalArgumentException("Restaurante não encontrado: " + 
produto1.getId())));
        produto3.setPreco(preco3);

        Produto produto4 = new Produto();
        produto4.setNome("Futomaki");
        produto4.setDescricao("Dashimaki (omelete doce), soboro, pepino, shitake doce, gengibre e kani.");
        produto4.setDisponivel(true);
        produto4.setCategoria("Rappi Promo");
        produto4.setRestaurante(restauranterepository.findByNome("Sushi do Yoshi").orElseThrow(() -> new IllegalArgumentException("Restaurante não encontrado: " + 
produto1.getId())));
        produto4.setPreco(preco4);

        Produto produto5 = new Produto();
        produto5.setNome("Niguiri Mista");
        produto5.setDescricao("Atum, camarão, salmão, saint peter maçaricado, crisp, negui toro, califórnia");
        produto5.setDisponivel(true);
        produto5.setCategoria("Sushis");
        produto5.setRestaurante(restauranterepository.findByNome("Sushi do Yoshi").orElseThrow(() -> new IllegalArgumentException("Restaurante não encontrado: " + 
produto1.getId())));
        produto5.setPreco(preco5);
    }

    private void testarConsultas() {
        System.out.println("\n== TESTANDO CONSULTAS DOS REPOSITORIES ==");

        // Teste ClienteRepository
        System.out.println("\nTestes ClienteRepository");

        var clientePorEmail = clienterepository.findByEmail("scarletjohn@outlook.com");
        System.out.println("Cliente por email: " +
                clientePorEmail.map(Cliente::getNome).orElse("Não encontrado"));

        var clientesAtivos = clienterepository.findByAtivoTrue();
        System.out.println("Clientes ativos: " + clientesAtivos.size());

        var clientesPorNome = clienterepository.findByNomeContainingIgnoreCase("silva");
        System.out.println("Clientes com 'silva' no nome: " +
                clientesPorNome.size());

        boolean existeEmail = clienterepository.existsByEmail("maria@email.com");
        System.out.println("Existe cliente com email: " + existeEmail);

        var restaurantesAtivos = restauranterepository.findByAtivoTrue();
        System.out.println("\nRestaurantes ativos: " + restaurantesAtivos.size());

        var restaurantesPorCategoria = restauranterepository.findByCategoriaAndAtivoTrue("Italiana");
        System.out.println("Restaurantes na categoria Italiana: " + restaurantesPorCategoria.size());

        var restaurantesPorTaxa = restauranterepository.findByTaxaEntregaLessThanEqual(new java.math.BigDecimal("6.00"));
        System.out.println("Restaurantes com taxa de entrega <= 6.00: " + restaurantesPorTaxa.size());
    }
}