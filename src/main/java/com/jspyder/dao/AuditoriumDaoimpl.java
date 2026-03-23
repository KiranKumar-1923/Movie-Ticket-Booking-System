package com.jspyder.dao;

import com.jspyder.config.DBConfig;
import com.jspyder.entity.AuditoriumEntity;
import org.hibernate.Session;
import org.hibernate.Transaction;

public class AuditoriumDaoimpl implements AuditoriumDao{


    @Override
    public void addAuditorium(AuditoriumEntity auditoriumEntity) {
        System.out.println("Adding Auditorium");

        Session session = DBConfig.getSession();

        Transaction transaction = session.beginTransaction();

        session.persist(auditoriumEntity);

        transaction.commit();

        session.close();
    }

    @Override
    public void addAuditorium() {

    }

    @Override
    public AuditoriumEntity getAuditorium(long audiId) {
        System.out.println("getting auditoium by Id");
        Session session=DBConfig.getSession();

        //logic
        session.close();
        return null;
    }

    @Override
    public void updateAuditorium(Long audiId) {
        System.out.println("updating auditoium by Id");
        Session session=DBConfig.getSession();

        //logic
        session.close();

    }

    @Override
    public void deleteAuditorium(Long audiId) {
        System.out.println("deleteing auditoium by Id");
        Session session=DBConfig.getSession();

        //logic
        session.close();

    }
}
