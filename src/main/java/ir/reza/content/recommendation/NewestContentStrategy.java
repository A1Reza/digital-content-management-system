package ir.reza.content.recommendation;

import ir.reza.content.entity.Content;

import java.util.Comparator;
import java.util.List;

public class NewestContentStrategy
        implements RecommendationStrategy {

//    Recommendation based on newest content
    @Override
    public List<Content> recommend(List<Content> contents) {

        return contents.stream()
                .sorted(
                        Comparator.comparing(
                                Content::getCreatedAt
                        ).reversed()
                )
                .toList();
    }
}