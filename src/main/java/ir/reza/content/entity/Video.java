package ir.reza.content.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "video")
public class Video extends Content {

    @Column(nullable = false)
    private String resolution;

    @Column(nullable = false)
    private String format;

    protected Video() {
    }

    public Video(
            String title,
            int duration,
            String resolution,
            String format
    ) {
        super(title, duration);
        this.resolution = resolution;
        this.format = format;
    }

    public String getResolution() {
        return resolution;
    }

    public String getFormat() {
        return format;
    }
}