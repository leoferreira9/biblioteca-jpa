package infra;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

import java.util.Properties;

public class JPAUtil {
    private static EntityManagerFactory emf;

    static {
        try {
            Properties prop = new Properties();
            prop.load(JPAUtil.class.getClassLoader().getResourceAsStream("db.properties"));
            emf = Persistence.createEntityManagerFactory("biblioteca-jpa", prop);
        } catch (Exception e){
            e.printStackTrace();
            throw new RuntimeException("Erro ao inicializar EntityManagerFactory", e);
        }
    }

    public EntityManager getEntityManager(){
        return emf.createEntityManager();
    }

    public static void fecharFactory(){
        emf.close();
    }
}
