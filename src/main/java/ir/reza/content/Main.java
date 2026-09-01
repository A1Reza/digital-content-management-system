package ir.reza.content;

import ir.reza.content.entity.Article;
import ir.reza.content.entity.Content;
import ir.reza.content.entity.Podcast;
import ir.reza.content.entity.Video;
import ir.reza.content.recommendation.MostViewedContentStrategy;
import ir.reza.content.recommendation.NewestContentStrategy;
import ir.reza.content.recommendation.RecommendationService;
import ir.reza.content.repository.ContentRepository;

import java.util.List;
import java.util.Optional;

public class Main {

    public static void main(String[] args) {

        ContentRepository repository =
                new ContentRepository();

        // =========================
        // Create Content
        // =========================

        Article article = new Article(
                "Introduction to Java",
                10,
                1500,
                "Technology"
        );

        article.setViewCount(100);


        Video video = new Video(
                "Hibernate Tutorial",
                45,
                "1080p",
                "MP4"
        );

        video.setViewCount(1000);


        Podcast podcast = new Podcast(
                "Java Podcast",
                60,
                320,
                "Reza"
        );

        podcast.setViewCount(500);


        // =========================
        // Persist Content
        // =========================

        repository.save(article);
        repository.save(video);
        repository.save(podcast);


        // =========================
        // Find By ID
        // =========================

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


        // =========================
        // Polymorphic Query
        // =========================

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


        // =========================
        // Recommendation
        // =========================

        RecommendationService recommendationService =
                new RecommendationService(
                        new NewestContentStrategy()
                );


        System.out.println(
                "\n=== Recommended: Newest ==="
        );

        recommendationService
                .recommend(contents)
                .forEach(content ->
                        System.out.println(
                                content.getClass()
                                        .getSimpleName()
                                        + " -> "
                                        + content.getTitle()
                        )
                );


        // =========================
        // Change Strategy
        // =========================

        recommendationService.setStrategy(
                new MostViewedContentStrategy()
        );


        System.out.println(
                "\n=== Recommended: Most Viewed ==="
        );

        recommendationService
                .recommend(contents)
                .forEach(content ->
                        System.out.println(
                                content.getClass()
                                        .getSimpleName()
                                        + " -> "
                                        + content.getTitle()
                                        + " | Views: "
                                        + content.getViewCount()
                        )
                );
    }
}