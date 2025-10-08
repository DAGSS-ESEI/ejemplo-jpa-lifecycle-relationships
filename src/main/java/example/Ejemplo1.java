package example;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class Ejemplo1 {
    public static void main(String[] args) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("myPU");
        EntityManager em = emf.createEntityManager();

        em.getTransaction().begin();
        Usuario u = new Usuario("Ana");
        Pedido p1 = new Pedido("Pedido 1");
        Pedido p2 = new Pedido("Pedido 2");
        u.addPedido(p1);
        u.addPedido(p2);
        em.persist(u);
        em.getTransaction().commit();

        System.out.println("==> Usuario guardado\n");

        em.getTransaction().begin();
        System.out.println("Pedidos en BD:");
        em.createQuery("from Pedido", Pedido.class)
                .getResultList()
                .forEach(p -> System.out.println(" - " + p.getDescripcion()));
        em.getTransaction().commit();

        em.close();
        emf.close();
    }
}