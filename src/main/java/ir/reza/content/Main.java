package ir.reza.content;

import ir.reza.content.entity.Article;
import ir.reza.content.entity.Content;
import ir.reza.content.entity.Podcast;
import ir.reza.content.entity.Video;
import ir.reza.content.util.HibernateUtil;

import java.util.List;

public class Main {

    public static void main(String[] args) {

        HibernateUtil hibernateUtil =
                HibernateUtil.getInstance();

        hibernateUtil.executeInTransaction(entityManager -> {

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

            entityManager.persist(article);
            entityManager.persist(video);
            entityManager.persist(podcast);
        });

        List<Content> contents =
                hibernateUtil.execute(entityManager ->
                        entityManager
                                .createQuery(
                                        "SELECT c FROM Content c",
                                        Content.class
                                )
                                .getResultList()
                );

        contents.forEach(content ->
                System.out.println(
                        content.getClass().getSimpleName()
                                + " -> "
                                + content.getTitle()
                )
        );
    }
}