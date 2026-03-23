package dao;

import com.jspyder.dao.MovieDao;
import com.jspyder.dao.MovieDaoImpl;
import com.jspyder.entity.MovieEntity;
import com.jspyder.enums.MovieStatus;

import java.util.List;

public class MovieDaoTests {
    public static void main(String[] args) {
       // testAddmovie();
      //  testGetMovieByStatus();
       testGetMovieByTitle();
    }
    public  static void testAddmovie(){

        System.out.println("testing add movie");
        try{
            MovieDao movieDao = new MovieDaoImpl();
            MovieEntity movieEntity = new MovieEntity();
            movieEntity.setTitle("Movie-2");
            movieEntity.setCertificate("U");
            movieEntity.setLanguage("ENG");
            movieEntity.setDuration(120);
            movieEntity.setStatus(MovieStatus.NOT_AVAILABLE);
            movieDao.addMovie(movieEntity);
            System.out.println("✅ADD MOVIE Test PASSED");

        }
        catch (Exception ex) {
            System.err.println("❌ADD MOVIE Test FAILED");
        }


    }

    public static void testGetMovieByStatus()
    {
        System.out.println("Testing Get Movie By Status");
        try {

            MovieDaoImpl movieDao = new MovieDaoImpl();
            List<MovieEntity> movieByStatusList = movieDao.getMovieByStatus(MovieStatus.NOT_AVAILABLE);

            for (MovieEntity mov: movieByStatusList)
            {
                System.out.println(mov);
            }
            System.out.println("✅Get Movie By Status Test PASSED");
        }
        catch (Exception ex) {
            System.err.println("❌Get Movie By Status Test FAILED");
            ex.printStackTrace();
        }
    }

    public static void testGetMovieByTitle()
    {
        System.out.println("Testing Get Movie By Title");
        try {

            MovieDaoImpl movieDao = new MovieDaoImpl();
            MovieEntity movieEntity = movieDao.getMovieByTitle("aaa");
            System.out.println(movieEntity);

            System.out.println("✅Get Get Movie By Title Test PASSED");
        }
        catch (Exception ex) {
            System.err.println("❌Get Get Movie By Title Test FAILED");
            ex.printStackTrace();
        }
    }

}
