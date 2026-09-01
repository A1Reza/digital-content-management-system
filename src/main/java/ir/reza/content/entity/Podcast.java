package ir.reza.content.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "podcast")
public class Podcast extends Content {

    @Column(nullable = false)
    private int audioBitrate;

    @Column(nullable = false)
    private String hostName;

    protected Podcast() {
    }

    public Podcast(
            String title,
            int duration,
            int audioBitrate,
            String hostName
    ) {
        super(title, duration);
        this.audioBitrate = audioBitrate;
        this.hostName = hostName;
    }

    public int getAudioBitrate() {
        return audioBitrate;
    }

    public String getHostName() {
        return hostName;
    }
}