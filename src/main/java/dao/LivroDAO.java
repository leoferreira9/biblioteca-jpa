package dao;
import modelo.Livro;

import javax.persistence.EntityManager;
import javax.persistence.TypedQuery;
import java.util.List;


public class LivroDAO {

    public void cadastrarLivro(EntityManager em, Livro livro){
        em.persist(livro);
    }

    public Livro buscarPorId(EntityManager em, Long id){
        return em.find(Livro.class, id);
    }

    public List<Livro> listarLivros(EntityManager em){
        TypedQuery<Livro> livros = em.createQuery("SELECT l FROM Livro l", Livro.class);
        return livros.getResultList();
    }

    public void removerLivro(EntityManager em, Long id){
        Livro livro = em.find(Livro.class, id);
        if(livro != null){
            em.remove(livro);
        } else {
            System.out.println("Livro não encontrado!");
        }
    }
}
