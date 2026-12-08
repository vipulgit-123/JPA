import jakarta.persistence.EntityManager;


public class JPACrudDemo {

   public static void main(String[] args) {
        EntityManager entityMAnager = JPAUtil.getEntityManager();

        try {
            UserInfo user1 = new UserInfo("Alice","alice@email.com");
            UserInfo user2 = new UserInfo("Alice","alice@email.com");

           entityMAnager.getTransaction().begin();
           entityMAnager.persist(user1);
           entityMAnager.persist(user2);
           entityMAnager.getTransaction().commit();

            System.out.println("Successfully added user "+user1.getId());
            System.out.println("Successfully added user "+user2.getId());
        }finally {
            entityMAnager.close();
            JPAUtil.closeEntityManager();
        }
    }
}
