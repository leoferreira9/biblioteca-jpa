package infra;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import java.io.FileInputStream;
import java.util.Properties;

public class JPAUtil {
    private static EntityManagerFactory emf;

    static {
        try {
            Properties prop = new Properties();
            prop.load(new FileInputStream("db.properties"));
            emf = Persistence.createEntityManagerFactory("biblioteca-jpa", prop);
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
