package net.atos.alif.utils;

import org.hibernate.HibernateException;

import org.hibernate.engine.spi.SharedSessionContractImplementor;

import org.hibernate.id.IdentifierGenerator;




import java.io.Serializable;




public class CustomIdGenerator implements IdentifierGenerator {

    @Override

    public Serializable generate(SharedSessionContractImplementor session, Object object) throws HibernateException {

        try {

            return Helper.generateRandomID();

        } catch (Exception e) {

            e.printStackTrace();

        }

        return null;

    }




}
