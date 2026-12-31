package pl.kurs.personinfo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import pl.kurs.personinfo.onetomany.dao.DriverDao;
import pl.kurs.personinfo.onetomany.models.Car;
import pl.kurs.personinfo.onetomany.models.Driver;
import pl.kurs.personinfo.onetoone.dao.PersonDao;
import pl.kurs.personinfo.onetoone.models.Person;
import pl.kurs.personinfo.onetoone.models.PersonDetails;

import java.util.List;

@SpringBootApplication
public class PersonInfoApplication {

    public static void main(String[] args) {

        ConfigurableApplicationContext ctx = SpringApplication.run(PersonInfoApplication.class, args);

        System.out.println("\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\");
        //                        ONE TO ONE

        Person seba = new Person("seba", "kozak", new PersonDetails("123", "email", "123-123-123"));

        PersonDao personDao = ctx.getBean(PersonDao.class);


        personDao.save(seba);

        System.out.println("------------------------------------------");

        Person loadedPerson = personDao.get(1L);

        System.out.println("------------------------------------------");


        personDao.delete(loadedPerson);

        System.out.println("\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\");

        //                                      ONE TO MANY

        DriverDao driverDao = ctx.getBean(DriverDao.class);


        Car mercedes = new Car("Mercedes", "Vito", "2.0");
        Car fiat = new Car("Fiat", "frimont", "2.0D");
        Driver michal = new Driver("michal", "malyKutas");

        michal.getCars().add(mercedes);
        michal.getCars().add(fiat);

        driverDao.add(michal);

        System.out.println("----------------------------------------------------------");


        driverDao.remove(michal);

    }












    //napisz metode która sprawdzi czy na przekazanej liscie dodatnich integerow mozna przeprowadzic wyszukiwanie binarne

    public static boolean binarySearchCanBeApplied(List<Integer> ints){
        checkList(ints);
        for (int i = 0; i < ints.size(); i++) {
            if(i+1 <= ints.size() - 1) {
                if (ints.get(i) > ints.get(i + 1)) return false;
            }
        }
        return true;
    }

    private static void checkList(List<Integer> integers){
        if(integers == null) throw new IllegalArgumentException("Null list!");
        for (Integer integer : integers) {
            if (integer == null || integer < 0) {
                throw new IllegalStateException("Illegal argument in list!");
            }
        }
    }
}

