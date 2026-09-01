package ir.reza.content.recommendation;

import ir.reza.content.entity.Content;

import java.util.Comparator;
import java.util.List;

public class MostViewedContentStrategy
        implements RecommendationStrategy {

    @Override
    public List<Content> recommend(List<Content> contents) {

        return contents.stream()
                .sorted(
                        Comparator.comparingLong(
                                Content::getViewCount
                        ).reversed()
                )
                .toList();
    }
}