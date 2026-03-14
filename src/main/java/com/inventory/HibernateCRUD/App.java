package com.inventory.HibernateCRUD;

import org.hibernate.Transaction;
//import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.boot.Metadata;
import org.hibernate.boot.MetadataSources;
import org.hibernate.boot.registry.StandardServiceRegistry;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;

public class App 
     
{
	
    public static void main(String[] args) {

        StandardServiceRegistry ssr =
                new StandardServiceRegistryBuilder()
                        .configure("hibernate.config.xml")
                        .build();

        Metadata md = new MetadataSources(ssr)
                .getMetadataBuilder()
                .build();

        SessionFactory sf = md.getSessionFactoryBuilder().build();
        Session session = sf.openSession();

        Transaction tx = session.beginTransaction();

        // INSERT
        Product p1 = new Product("Laptop","HP Laptop",5500,10);
        Product p2 = new Product("Mouse","Wireless Mouse",800,50);

        session.save(p1);
        
        session.save(p2);

        tx.commit();

        // FETCH AFTER INSERT
        session.beginTransaction();

        Product product = session.get(Product.class, 1);

        if(product != null)
        {
            System.out.println(product.getName());
        }else
        {
            System.out.println("Product not found");
        }

        session.getTransaction().commit();

        session.close();
        sf.close();
    }
}
