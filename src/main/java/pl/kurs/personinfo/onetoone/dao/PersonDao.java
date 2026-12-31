package pl.kurs.personinfo.onetoone.dao;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import pl.kurs.personinfo.onetoone.models.Person;

@Repository
@Transactional
public class PersonDao {

    @PersistenceContext
    private final EntityManager entityManager;

    public PersonDao(EntityManager entityManager) {
        this.entityManager = entityManager;
    }

    public void save(Person person) {
        entityManager.persist(person);
    }

    public Person get(Long id) {
       return entityManager.find(Person.class, id);
    }

    public void update(Person person){
        entityManager.merge(person);
    }

    public void delete(Person person){
        entityManager.remove(entityManager.find(Person.class, person.getId()));
    }

}
