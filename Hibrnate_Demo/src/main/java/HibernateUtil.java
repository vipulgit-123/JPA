import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class HibernateUtil {

    private static SessionFactory sessionFactory;

    static {
        try{
            sessionFactory = new Configuration()
                    .configure()
                    .addAnnotatedClass(UserInfo.class).buildSessionFactory();
        } catch(Exception e){
            e.printStackTrace();
            throw new ExceptionInInitializerError(e);
        }
    }

    public static Session getSession(){
        return sessionFactory.getCurrentSession();
    }

    public static void closeSession(){
        if (sessionFactory != null && !sessionFactory.isClosed()) {
            sessionFactory.close();
        }
    }

}
