package ir.reza.content.state;

import ir.reza.content.entity.Content;
import ir.reza.content.entity.ContentStatus;

public class DraftState implements ContentState {

    @Override
    public void submitForReview(Content content) {

        content.changeState(
                ContentStatus.REVIEW,
                new ReviewState()
        );
    }

    @Override
    public void approve(Content content) {

        throw new IllegalStateException(
                "Draft content cannot be approved."
        );
    }

    @Override
    public void reject(Content content) {

        throw new IllegalStateException(
                "Draft content cannot be rejected."
        );
    }

    @Override
    public void archive(Content content) {

        throw new IllegalStateException(
                "Draft content cannot be archived."
        );
    }
}