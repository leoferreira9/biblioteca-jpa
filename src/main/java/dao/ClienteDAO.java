package dao;

import modelo.Cliente;

import javax.persistence.EntityManager;
import javax.persistence.TypedQuery;
import java.util.List;

public class ClienteDAO {

    public void cadastrarCliente(EntityManager em, Cliente cliente){
        em.persist(cliente);
    }

    public Cliente buscarPorId(EntityManager em, Long id){
        return em.find(Cliente.class, id);
    }

    public List<Cliente> listarClientes(EntityManager em){
        TypedQuery<Cliente> query = em.createQuery("SELECT c FROM Cliente c", Cliente.class);
        return query.getResultList();
    }

    public void removerCliente(EntityManager em, Long id){
        Cliente cliente = em.find(Cliente.class, id);

        if(cliente != null){
            em.remove(cliente);
        } else {
            System.out.println("Cliente não encontrado!");
        }
    }
}
