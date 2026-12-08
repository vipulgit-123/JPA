import org.hibernate.Session;

public class HibernateCrudDemo {

    static void main(String[] args) {
        Session session = HibernateUtil.getSession();

        try {
            UserInfo user1 = new UserInfo("Alice","alice@email.com");
            UserInfo user2 = new UserInfo("Alice","alice@email.com");

            session.beginTransaction();
            session.persist(user1);
            session.persist(user2);
            session.getTransaction().commit();

            System.out.println("Successfully added user "+user1.getId());
            System.out.println("Successfully added user "+user2.getId());
        }finally {
            HibernateUtil.closeSession();
        }
    }
}
