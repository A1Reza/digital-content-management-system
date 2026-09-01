package ir.reza.content.command;

import ir.reza.content.entity.Content;

public class UpdateTitleCommand implements Command {

    private final Content content;
    private final String newTitle;

    private String previousTitle;

    public UpdateTitleCommand(Content content, String newTitle) {
        this.content = content;
        this.newTitle = newTitle;
    }

    @Override
    public void execute() {

        previousTitle = content.getTitle();

        content.setTitle(newTitle);
    }

    @Override
    public void undo() {

        content.setTitle(previousTitle);
    }
}