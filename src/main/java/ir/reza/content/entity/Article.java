package ir.reza.content.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "article")
public class Article extends Content {

    @Column(nullable = false)
    private int wordCount;

    @Column(nullable = false)
    private String category;

    protected Article() {
    }

    public Article(
            String title,
            int duration,
            int wordCount,
            String category
    ) {
        super(title, duration);
        this.wordCount = wordCount;
        this.category = category;
    }

    public int getWordCount() {
        return wordCount;
    }

    public String getCategory() {
        return category;
    }
}