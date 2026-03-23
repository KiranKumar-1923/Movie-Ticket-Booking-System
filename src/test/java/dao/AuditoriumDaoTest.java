package dao;

import com.jspyder.dao.AuditoriumDaoimpl;
import com.jspyder.entity.AuditoriumEntity;

public class AuditoriumDaoTest {
    public static void main(String[] args) {
        auditoriumtest();

    }
    public static void auditoriumtest(){

        System.out.println("testing  add auditorium");
        try {
            AuditoriumDaoimpl auditoriumDaoimpl = new AuditoriumDaoimpl();
            AuditoriumEntity auditoriumEntity = new AuditoriumEntity();
            //
            System.out.println("audi added passed");
        }
        catch(Exception e){
            System.out.println("audi adding failed");
        }

    }
}
