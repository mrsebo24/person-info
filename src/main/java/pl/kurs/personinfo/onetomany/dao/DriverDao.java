package pl.kurs.personinfo.onetomany.dao;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import pl.kurs.personinfo.onetomany.models.Driver;

@Repository
@Transactional
public class DriverDao {

    @PersistenceContext
    private final EntityManager entityManager;

    public DriverDao(EntityManager entityManager) {
        this.entityManager = entityManager;
    }

    public void add(Driver driver){
        entityManager.persist(driver);
    }

    public void remove(Driver driver){
        entityManager.remove(entityManager.find(Driver.class, driver.getId()));
    }

    public Driver get(Driver driver){
        return entityManager.find(Driver.class, driver.getId());
    }
}
