package ir.reza.content;

import ir.reza.content.command.CommandInvoker;
import ir.reza.content.command.PublishCommand;
import ir.reza.content.command.UpdateTitleCommand;
import ir.reza.content.entity.Article;
import ir.reza.content.entity.Content;
import ir.reza.content.entity.Podcast;
import ir.reza.content.entity.Video;
import ir.reza.content.recommendation.MostViewedContentStrategy;
import ir.reza.content.recommendation.NewestContentStrategy;
import ir.reza.content.recommendation.RecommendationService;
import ir.reza.content.repository.ContentRepository;

import java.util.List;

public class Main {
    //REZA_ASADIPOUR_HW24_Maktab146

    public static void main(String[] args) {

        System.out.println("==============================================");
        System.out.println("   DIGITAL CONTENT MANAGEMENT SYSTEM");
        System.out.println("==============================================");


        // ==================================================
        // 1. Repository Initialization
        // ==================================================

        System.out.println("\n[1] Initializing Repository...");
        System.out.println("----------------------------------------------");

        ContentRepository repository =
                new ContentRepository();

        System.out.println("Repository initialized successfully.");


        // ==================================================
        // 2. Create Content
        // ==================================================

        System.out.println("\n[2] Creating Content...");
        System.out.println("----------------------------------------------");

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

        article.setViewCount(150);
        video.setViewCount(500);
        podcast.setViewCount(300);

        System.out.println(
                "Article created: "
                        + article.getTitle()
        );

        System.out.println(
                "Video created: "
                        + video.getTitle()
        );

        System.out.println(
                "Podcast created: "
                        + podcast.getTitle()
        );


        // ==================================================
        // 3. Persist Content
        // ==================================================

        System.out.println("\n[3] Persisting Content...");
        System.out.println("----------------------------------------------");

        repository.save(article);
        repository.save(video);
        repository.save(podcast);

        System.out.println(
                "All content persisted successfully."
        );


        // ==================================================
        // 4. Find Content By ID
        // ==================================================

        System.out.println("\n[4] Find Content By ID");
        System.out.println("----------------------------------------------");

        Content foundContent =
                repository.findById(article.getId())
                        .orElseThrow();

        System.out.println(
                foundContent.getClass().getSimpleName()
                        + " -> "
                        + foundContent.getTitle()
                        + " | ID: "
                        + foundContent.getId()
        );


        // ==================================================
        // 5. Polymorphic Query
        // ==================================================

        System.out.println("\n[5] Polymorphic Query");
        System.out.println("----------------------------------------------");

        List<Content> contents =
                repository.findAll();

        for (Content content : contents) {

            System.out.println(
                    content.getClass().getSimpleName()
                            + " -> "
                            + content.getTitle()
                            + " | Views: "
                            + content.getViewCount()
                            + " | Status: "
                            + content.getStatus()
            );
        }


        // ==================================================
        // 6. Recommendation - Newest Content
        // ==================================================

        System.out.println(
                "\n[6] Recommendation - Newest Content"
        );

        System.out.println("----------------------------------------------");

        RecommendationService recommendationService =
                new RecommendationService(
                        new NewestContentStrategy()
                );

        List<Content> newestContents =
                recommendationService.recommend(contents);

        for (Content content : newestContents) {

            System.out.println(
                    content.getClass().getSimpleName()
                            + " -> "
                            + content.getTitle()
                            + " | Created At: "
                            + content.getCreatedAt()
            );
        }


        // ==================================================
        // 7. Change Recommendation Strategy
        // ==================================================

        System.out.println(
                "\n[7] Changing Recommendation Strategy..."
        );

        System.out.println("----------------------------------------------");

        recommendationService.setStrategy(
                new MostViewedContentStrategy()
        );

        List<Content> mostViewedContents =
                recommendationService.recommend(contents);

        System.out.println(
                "Recommendation strategy changed to Most Viewed."
        );

        for (Content content : mostViewedContents) {

            System.out.println(
                    content.getClass().getSimpleName()
                            + " -> "
                            + content.getTitle()
                            + " | Views: "
                            + content.getViewCount()
            );
        }


        // ==================================================
        // 8. Command Pattern - Publish + Undo
        // ==================================================

        System.out.println(
                "\n[8] Command Pattern - Publish / Undo"
        );

        System.out.println("----------------------------------------------");

        CommandInvoker invoker =
                new CommandInvoker();

        System.out.println(
                "Before Publish: "
                        + article.getStatus()
        );

        PublishCommand publishCommand =
                new PublishCommand(article);

        invoker.setCommand(publishCommand);

        invoker.execute();

        repository.update(article);

        System.out.println(
                "After Publish: "
                        + article.getStatus()
        );

        invoker.undo();

        repository.update(article);

        System.out.println(
                "After Undo: "
                        + article.getStatus()
        );


        // ==================================================
        // 9. Command Pattern - Update Title + Undo
        // ==================================================

        System.out.println(
                "\n[9] Command Pattern - Update Title / Undo"
        );

        System.out.println("----------------------------------------------");

        System.out.println(
                "Before Title Update: "
                        + article.getTitle()
        );

        UpdateTitleCommand updateTitleCommand =
                new UpdateTitleCommand(
                        article,
                        "Advanced Java"
                );

        invoker.setCommand(updateTitleCommand);

        invoker.execute();

        repository.update(article);

        System.out.println(
                "After Title Update: "
                        + article.getTitle()
        );

        invoker.undo();

        repository.update(article);

        System.out.println(
                "After Title Undo: "
                        + article.getTitle()
        );


        // ==================================================
        // 10. State Pattern - Complete Lifecycle
        // ==================================================

        System.out.println(
                "\n[10] Content Lifecycle - State Pattern"
        );

        System.out.println("----------------------------------------------");

        Article lifecycleArticle =
                new Article(
                        "State Pattern in Java",
                        15,
                        2000,
                        "Programming"
                );

        System.out.println(
                "Initial State: "
                        + lifecycleArticle.getStatus()
        );


        // Draft -> Review

        lifecycleArticle.submitForReview();

        System.out.println(
                "After Submit For Review: "
                        + lifecycleArticle.getStatus()
        );


        // Review -> Published

        lifecycleArticle.approve();

        System.out.println(
                "After Approval: "
                        + lifecycleArticle.getStatus()
        );


        // Published -> Archived

        lifecycleArticle.archive();

        System.out.println(
                "After Archive: "
                        + lifecycleArticle.getStatus()
        );


        // ==================================================
        // Final
        // ==================================================

        System.out.println("\n==============================================");
        System.out.println("   APPLICATION EXECUTION COMPLETED");
        System.out.println("==============================================");
    }
}