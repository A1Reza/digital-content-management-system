package ir.reza.content.repository;

import ir.reza.content.entity.Content;
import ir.reza.content.util.HibernateUtil;

import java.util.List;
import java.util.Optional;

public class ContentRepository {

    private final HibernateUtil hibernateUtil;

    public ContentRepository() {
        this.hibernateUtil = HibernateUtil.getInstance();
    }


    public void save(Content content) {

        hibernateUtil.executeInTransaction(entityManager -> {
            entityManager.persist(content);
        });
    }


    public Optional<Content> findById(Long id) {

        return hibernateUtil.execute(entityManager ->
                Optional.ofNullable(
                        entityManager.find(Content.class, id)
                )
        );
    }


    public List<Content> findAll() {

        return hibernateUtil.execute(entityManager ->
                entityManager.createQuery(
                        "SELECT c FROM Content c",
                        Content.class
                ).getResultList()
        );
    }


    public void update(Content content) {

        hibernateUtil.executeInTransaction(entityManager -> {
            entityManager.merge(content);
        });
    }


    public void delete(Content content) {

        hibernateUtil.executeInTransaction(entityManager -> {

            Content managedContent =
                    entityManager.merge(content);

            entityManager.remove(managedContent);
        });
    }
}