package infra;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

public class JPAUtil {
    private static EntityManagerFactory emf;

    static {
        try {
            emf = Persistence.createEntityManagerFactory("biblioteca-jpa");
        } catch (Exception e){
            e.printStackTrace();
        }
    }

    public EntityManager getEntityManager(){
        return emf.createEntityManager();
    }

    public static void fecharFactory(){
        emf.close();
    }
}
