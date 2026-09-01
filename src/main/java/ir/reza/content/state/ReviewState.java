package ir.reza.content.state;

import ir.reza.content.entity.Content;
import ir.reza.content.entity.ContentStatus;

public class ReviewState implements ContentState {

    @Override
    public void submitForReview(Content content) {

        throw new IllegalStateException(
                "Content is already in review."
        );
    }

    @Override
    public void approve(Content content) {

        content.changeState(
                ContentStatus.PUBLISHED,
                new PublishedState()
        );
    }

    @Override
    public void reject(Content content) {

        content.changeState(
                ContentStatus.DRAFT,
                new DraftState()
        );
    }

    @Override
    public void archive(Content content) {

        throw new IllegalStateException(
                "Content in review cannot be archived."
        );
    }
}