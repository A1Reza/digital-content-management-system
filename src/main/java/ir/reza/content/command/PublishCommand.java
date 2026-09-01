package ir.reza.content.command;

import ir.reza.content.entity.Content;
import ir.reza.content.entity.ContentStatus;
import ir.reza.content.state.PublishedState;
import ir.reza.content.state.DraftState;
import ir.reza.content.state.ReviewState;

public class PublishCommand implements Command {

    private final Content content;
    private ContentStatus previousStatus;

    public PublishCommand(Content content) {
        this.content = content;
    }

    @Override
    public void execute() {

        previousStatus = content.getStatus();

        content.changeState(
                ContentStatus.PUBLISHED,
                new PublishedState()
        );
    }

    @Override
    public void undo() {

        if (previousStatus == ContentStatus.DRAFT) {

            content.changeState(
                    ContentStatus.DRAFT,
                    new DraftState()
            );

        } else if (previousStatus == ContentStatus.REVIEW) {

            content.changeState(
                    ContentStatus.REVIEW,
                    new ReviewState()
            );

        } else {

            throw new IllegalStateException(
                    "Cannot undo publish operation."
            );
        }
    }
}