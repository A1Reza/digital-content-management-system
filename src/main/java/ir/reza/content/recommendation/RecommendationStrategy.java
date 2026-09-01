package ir.reza.content.recommendation;

import ir.reza.content.entity.Content;

import java.util.List;

public interface RecommendationStrategy {

    List<Content> recommend(List<Content> contents);
}