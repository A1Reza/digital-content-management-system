package ir.reza.content.state;

import ir.reza.content.entity.Content;

public interface ContentState {

    void submitForReview(Content content);

    void approve(Content content);

    void reject(Content content);

    void archive(Content content);
}