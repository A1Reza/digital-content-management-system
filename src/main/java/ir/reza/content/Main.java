package ir.reza.content;

import ir.reza.content.entity.Article;
import ir.reza.content.entity.Content;
import ir.reza.content.entity.Podcast;
import ir.reza.content.entity.Video;
import jakarta.persistence.*;

import java.util.List;

public class Main {

    public static void main(String[] args) {

        EntityManagerFactory emf =
                Persistence.createEntityManagerFactory(
                        "digital-content-unit"
                );

        EntityManager em = emf.createEntityManager();

        EntityTransaction transaction = em.getTransaction();

        try {

            transaction.begin();

            Article article = new Article(
                    "Introduction to Java",
                    10,
                    1500,
                    "Technology"
            );

            Video video = new Video(
                    "Hibernate Tutorial",
                    45,
                    "1080p",
                    "MP4"
            );

            Podcast podcast = new Podcast(
                    "Java Podcast",
                    60,
                    320,
                    "Reza"
            );

            em.persist(article);
            em.persist(video);
            em.persist(podcast);

            transaction.commit();

            List<Content> contents =
                    em.createQuery(
                            "SELECT c FROM Content c",
                            Content.class
                    ).getResultList();

            for (Content content : contents) {
                System.out.println(
                        content.getClass().getSimpleName()
                                + " -> "
                                + content.getTitle()
                );
            }

        } catch (Exception e) {

            if (transaction.isActive()) {
                transaction.rollback();
            }

            e.printStackTrace();

        } finally {

            em.close();
            emf.close();
        }
    }
}