package example;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class Ejemplo2 {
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

        System.out.println("==> Usuario y pedidos guardados\n");

        em.getTransaction().begin();
        Usuario managed = em.find(Usuario.class, u.getId());
        Pedido toRemove = managed.getPedidos().get(0);
        managed.removePedido(toRemove);
        em.getTransaction().commit();

        System.out.println("\n==> Pedido eliminado de la lista");

        em.getTransaction().begin();
        System.out.println("Pedidos restantes en BD:");
        em.createQuery("from Pedido", Pedido.class)
                .getResultList()
                .forEach(p -> System.out.println(" - " + p.getDescripcion()));
        em.getTransaction().commit();

        em.close();
        emf.close();
    }
}