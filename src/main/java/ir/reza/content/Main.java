package ir.reza.content;

import ir.reza.content.entity.Article;
import ir.reza.content.entity.Content;
import ir.reza.content.entity.Podcast;
import ir.reza.content.entity.Video;
import ir.reza.content.repository.ContentRepository;

import java.util.List;
import java.util.Optional;

public class Main {

    public static void main(String[] args) {

        ContentRepository repository =
                new ContentRepository();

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

        // Create
        repository.save(article);
        repository.save(video);
        repository.save(podcast);

        System.out.println("\n=== Created Content ===");

        System.out.println(article.getId());
        System.out.println(video.getId());
        System.out.println(podcast.getId());

        // Find by ID
        System.out.println("\n=== Find By ID ===");

        Optional<Content> found =
                repository.findById(article.getId());

        found.ifPresent(content ->
                System.out.println(
                        content.getClass().getSimpleName()
                                + " -> "
                                + content.getTitle()
                )
        );

        // Polymorphic query
        System.out.println("\n=== All Content ===");

        List<Content> contents =
                repository.findAll();

        contents.forEach(content ->
                System.out.println(
                        content.getClass().getSimpleName()
                                + " -> "
                                + content.getTitle()
                )
        );
    }
}