package app;

import dao.ClienteDAO;
import dao.ItemPedidoDAO;
import dao.LivroDAO;
import dao.PedidoDAO;
import infra.JPAUtil;
import modelo.Cliente;
import modelo.ItemPedido;
import modelo.Livro;
import modelo.Pedido;

import javax.persistence.EntityManager;
import java.math.BigDecimal;

public class MainTeste {

    public static void main(String[] args) {
        //EntityManager
        JPAUtil jpaUtil = new JPAUtil();
        EntityManager em = jpaUtil.getEntityManager();

        //DAOS
        ClienteDAO clienteDAO = new ClienteDAO();
        ItemPedidoDAO itemPedidoDAO = new ItemPedidoDAO();
        LivroDAO livroDAO = new LivroDAO();
        PedidoDAO pedidoDAO = new PedidoDAO();

        //Classes(Entidades)
        Cliente cliente = new Cliente("James Gosling", "james@email.com");
        Livro livro = new Livro("Effective Java", "Joshua Bloch", BigDecimal.valueOf(150));

        Pedido pedido = new Pedido();
        pedido.setCliente(cliente);

        ItemPedido itemPedido = new ItemPedido(2, pedido, livro);

        em.getTransaction().begin();

        //Cadastro
//        clienteDAO.cadastrar(em, cliente);
//        livroDAO.cadastrar(em, livro);
//        pedidoDAO.cadastrar(em, pedido);
//        itemPedidoDAO.cadastrar(em, itemPedido);

        //Consulta
//        Cliente clienteEncontrado = clienteDAO.buscarPorId(em, cliente.getId());
//        System.out.println(clienteEncontrado.getNome());

        //Listagem
//        livroDAO.listarTodos(em).forEach(l -> System.out.println(l.getTitulo()));

        //Remover
//        pedidoDAO.remover(em, pedido.getId());

        em.getTransaction().commit();

        em.close(); // Encerra EntityManager
        JPAUtil.fecharFactory(); // Encerra EntityManagerFactory

    }
}
