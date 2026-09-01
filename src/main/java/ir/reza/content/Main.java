package ir.reza.content;

import ir.reza.content.command.CommandInvoker;
import ir.reza.content.command.PublishCommand;
import ir.reza.content.command.UpdateTitleCommand;
import ir.reza.content.entity.Article;
import ir.reza.content.entity.Content;
import ir.reza.content.repository.ContentRepository;

public class Main {

    public static void main(String[] args) {

        // =========================
        // Repository
        // =========================

        ContentRepository repository =
                new ContentRepository();


        // =========================
        // Create Content
        // =========================

        Content article = new Article(
                "Introduction to Java",
                10,
                1500,
                "Technology"
        );


        // =========================
        // Persist Content
        // =========================

        repository.save(article);

        System.out.println(
                "=== Content Created ==="
        );

        System.out.println(
                "Title: " + article.getTitle()
        );

        System.out.println(
                "Status: " + article.getStatus()
        );


        // =========================
        // State Pattern
        // =========================

        System.out.println(
                "\n=== State Pattern ==="
        );


        // Draft -> Review

        System.out.println(
                "Initial State: "
                        + article.getStatus()
        );

        article.submitForReview();

        System.out.println(
                "After Submit: "
                        + article.getStatus()
        );


        // Review -> Published

        article.approve();

        System.out.println(
                "After Approve: "
                        + article.getStatus()
        );


        // Published -> Archived

        article.archive();

        System.out.println(
                "After Archive: "
                        + article.getStatus()
        );


        // =========================
        // Load Content From Database
        // =========================

        System.out.println(
                "\n=== State After Loading From Database ==="
        );

        Content loadedContent =
                repository.findById(article.getId())
                        .orElseThrow();

        System.out.println(
                "Title: "
                        + loadedContent.getTitle()
        );

        System.out.println(
                "Status: "
                        + loadedContent.getStatus()
        );

        System.out.println(
                "State: "
                        + loadedContent.getState()
                        .getClass()
                        .getSimpleName()
        );


        // =========================
        // Command Pattern
        // =========================

        System.out.println(
                "\n=== Command Pattern ==="
        );


        // Create a new content
        // for Command testing

        Content commandArticle =
                new Article(
                        "Java Design Patterns",
                        20,
                        2500,
                        "Technology"
                );


        // =========================
        // Command Invoker
        // =========================

        CommandInvoker invoker =
                new CommandInvoker();


        // =========================
        // Publish Command
        // =========================

        PublishCommand publishCommand =
                new PublishCommand(commandArticle);

        invoker.setCommand(publishCommand);

        System.out.println(
                "Before Publish: "
                        + commandArticle.getStatus()
        );

        invoker.execute();

        System.out.println(
                "After Publish: "
                        + commandArticle.getStatus()
        );

        invoker.undo();

        System.out.println(
                "After Undo: "
                        + commandArticle.getStatus()
        );


        // =========================
        // Update Title Command
        // =========================

        UpdateTitleCommand updateTitleCommand =
                new UpdateTitleCommand(
                        commandArticle,
                        "Advanced Java Design Patterns"
                );

        invoker.setCommand(updateTitleCommand);

        System.out.println(
                "\nBefore Title Update: "
                        + commandArticle.getTitle()
        );

        invoker.execute();

        System.out.println(
                "After Title Update: "
                        + commandArticle.getTitle()
        );

        invoker.undo();

        System.out.println(
                "After Title Undo: "
                        + commandArticle.getTitle()
        );
    }
}