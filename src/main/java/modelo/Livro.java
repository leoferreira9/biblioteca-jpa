package modelo;

import javax.persistence.*;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Entity
public class Livro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 200)
    private String titulo;

    @Column(nullable = false, length = 120)
    private String autor;

    @Column(nullable = false, precision = 15, scale = 2)
    private BigDecimal preco;

    @OneToMany(mappedBy = "livro")
    private List<ItemPedido> itens = new ArrayList<>();

    public Livro(){}

    public Livro(String titulo, String autor, BigDecimal preco){
        this.titulo = titulo;
        this.autor = autor;
        this.preco = preco;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public BigDecimal getPreco() {
        return preco;
    }

    public void setPreco(BigDecimal preco) {
        this.preco = preco;
    }

    public List<ItemPedido> getItens() {
        return itens;
    }

    public void setItens(List<ItemPedido> itens) {
        this.itens = itens;
    }

    public void adicionarItem(ItemPedido item){
        if(item != null && !itens.contains(item)){
            itens.add(item);
            item.setLivro(this);
        }
    }

    public void removerItem(ItemPedido item){
        if(item != null && itens.contains(item)){
            itens.remove(item);
            item.setLivro(null);
        }
    }
}
