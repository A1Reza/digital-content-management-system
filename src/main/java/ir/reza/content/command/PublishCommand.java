//package ir.reza.content.command;
//
//import ir.reza.content.entity.Content;
//import ir.reza.content.entity.ContentState;
//
//public class PublishCommand implements Command {
//
//    private final Content content;
//
//    private ContentState previousState;
//
//    public PublishCommand(Content content) {
//        this.content = content;
//    }
//
//    @Override
//    public void execute() {
//
//        previousState = content.getState();
//
//        content.publish();
//    }
//
//    @Override
//    public void undo() {
//
//        content.setState(previousState);
//    }
//}