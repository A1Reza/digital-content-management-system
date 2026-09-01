package ir.reza.content.state;

import ir.reza.content.entity.Content;

public class ArchivedState implements ContentState {

    @Override
    public void submitForReview(Content content) {

        throw new IllegalStateException(
                "Archived content cannot change state."
        );
    }

    @Override
    public void approve(Content content) {

        throw new IllegalStateException(
                "Archived content cannot change state."
        );
    }

    @Override
    public void reject(Content content) {

        throw new IllegalStateException(
                "Archived content cannot change state."
        );
    }

    @Override
    public void archive(Content content) {

        throw new IllegalStateException(
                "Content is already archived."
        );
    }
}