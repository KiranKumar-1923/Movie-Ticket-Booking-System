package dao;

import com.jspyder.dao.AuditoriumDaoimpl;
import com.jspyder.dao.MovieDaoImpl;
import com.jspyder.dao.ShowDaoImpl;
import com.jspyder.entity.AuditoriumEntity;
import com.jspyder.entity.MovieEntity;
import com.jspyder.entity.ShowEntity;
import com.jspyder.enums.ShowStatus;

import java.time.LocalDate;

public class ShowDaoTests {
    public static void main(String[] args) {
        addShowTest();
    }
    public static void addShowTest()
    {
        System.out.println("Testing ADD Show");
        try {

            ShowDaoImpl showDaoImpl = new ShowDaoImpl();
            AuditoriumDaoimpl auditoriumDao = new AuditoriumDaoimpl();
            MovieDaoImpl movieDao = new MovieDaoImpl();

            ShowEntity showEntity = new ShowEntity();
            showEntity.setShowTime(LocalDate.now());
            showEntity.setEndTime(LocalDate.now());
            showEntity.setStatus(ShowStatus.OPEN);

            AuditoriumEntity auditoriumEntity = auditoriumDao.getAuditorium(1l);
            showEntity.setAuditorium(auditoriumEntity);//link audi to show

            MovieEntity movieEntity = movieDao.getMovie(1l);
            showEntity.setMovie(movieEntity);//link movie to show

            showDaoImpl.addShow(showEntity);//add show to table

            System.out.println("✅ADD Show Test PASSED");
        }
        catch (Exception ex) {
            System.err.println("❌ADD Show Test FAILED");
            ex.printStackTrace();
        }
    }
}
