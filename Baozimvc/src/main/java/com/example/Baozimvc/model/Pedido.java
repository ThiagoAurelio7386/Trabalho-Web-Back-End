package com.example.Baozimvc.model;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class Pedido {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Cliente cliente;

    @ManyToOne
    private Produto produto;

    private int quantidade;

	public void setCliente(Cliente cliente2) {
		// TODO Auto-generated method stub
		
	}

	public void setProduto(Produto produto2) {
		// TODO Auto-generated method stub
		
	}

	public void setQuantidade(int quantidade2) {
		// TODO Auto-generated method stub
		
	}

    // getters e setters
}
