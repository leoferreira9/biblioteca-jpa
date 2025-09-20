package dao;

import modelo.ItemPedido;

import javax.persistence.EntityManager;
import javax.persistence.TypedQuery;
import java.util.List;

public class ItemPedidoDAO {

    public void cadastrarItemPedido(EntityManager em, ItemPedido itemPedido){
        em.persist(itemPedido);
    }

    public ItemPedido buscarPorId(EntityManager em, Long id){
        return em.find(ItemPedido.class, id);
    }

    public List<ItemPedido> listarItensPedidos(EntityManager em){
        TypedQuery<ItemPedido> query = em.createQuery("SELECT ip From ItemPedido ip", ItemPedido.class);
        return query.getResultList();
    }

    public void removerItemPedido(EntityManager em, Long id){
        ItemPedido itemPedido = em.find(ItemPedido.class, id);
        if(itemPedido != null){
            em.remove(itemPedido);
        } else {
            System.out.println("Nenhum Item foi encontrado!");
        }
    }
}
