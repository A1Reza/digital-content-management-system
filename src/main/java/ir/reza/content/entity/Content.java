package ir.reza.content.entity;

import ir.reza.content.state.ContentState;
import ir.reza.content.state.DraftState;
import jakarta.persistence.*;
import ir.reza.content.state.ReviewState;
import ir.reza.content.state.PublishedState;
import ir.reza.content.state.ArchivedState;

@Entity
@Table(name = "content")
@Inheritance(strategy = InheritanceType.JOINED)
public abstract class Content extends BaseEntity {

    @Column(nullable = false)
    private String title;

    @Column(nullable = false)
    private int duration;

    @Column(nullable = false)
    private long viewCount = 0;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ContentStatus status;

    @Transient
    private ContentState state;

    protected Content() {
    }

    protected Content(String title, int duration) {
        this.title = title;
        this.duration = duration;
        this.status = ContentStatus.DRAFT;
        this.state = new DraftState();
    }

    public void submitForReview() {
        state.submitForReview(this);
    }

    public void approve() {
        state.approve(this);
    }

    public void reject() {
        state.reject(this);
    }

    public void archive() {
        state.archive(this);
    }

    public void changeState(
            ContentStatus status,
            ContentState state) {

        this.status = status;
        this.state = state;
    }

    @PostLoad
    private void initializeState() {

        switch (status) {

            case DRAFT:
                state = new DraftState();
                break;

            case REVIEW:
                state = new ReviewState();
                break;

            case PUBLISHED:
                state = new PublishedState();
                break;

            case ARCHIVED:
                state = new ArchivedState();
                break;
        }
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getDuration() {
        return duration;
    }

    public long getViewCount() {
        return viewCount;
    }

    public void setViewCount(long viewCount) {
        this.viewCount = viewCount;
    }

    public ContentStatus getStatus() {
        return status;
    }

    public ContentState getState() {
        return state;
    }
}