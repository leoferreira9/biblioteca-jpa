package dao;

import modelo.Pedido;

import javax.persistence.EntityManager;
import javax.persistence.TypedQuery;
import java.util.List;

public class PedidoDAO {

    public void cadastrarPedido(EntityManager em, Pedido pedido){
        em.persist(pedido);
    }

    public Pedido buscarPorId(EntityManager em, Long id){
        return em.find(Pedido.class, id);
    }

    public List<Pedido> listarPedidos(EntityManager em){
        TypedQuery<Pedido> query = em.createQuery("SELECT p FROM Pedido p", Pedido.class);
        return query.getResultList();
    }

    public void removerPedido(EntityManager em, Long id){
        Pedido pedido = em.find(Pedido.class, id);
        if(pedido != null){
            em.remove(pedido);
        } else {
            System.out.println("Pedido não encontrado!");
        }
    }
}
