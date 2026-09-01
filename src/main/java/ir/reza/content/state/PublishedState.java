package ir.reza.content.state;

import ir.reza.content.entity.Content;
import ir.reza.content.entity.ContentStatus;

public class PublishedState implements ContentState {

    @Override
    public void submitForReview(Content content) {

        throw new IllegalStateException(
                "Published content cannot return to review."
        );
    }

    @Override
    public void approve(Content content) {

        throw new IllegalStateException(
                "Content is already published."
        );
    }

    @Override
    public void reject(Content content) {

        throw new IllegalStateException(
                "Published content cannot be rejected."
        );
    }

    @Override
    public void archive(Content content) {

        content.changeState(
                ContentStatus.ARCHIVED,
                new ArchivedState()
        );
    }
}