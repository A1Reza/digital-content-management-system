package ir.reza.content.recommendation;

import ir.reza.content.entity.Content;

import java.util.List;

//The system must allow the recommendation algorithm to be changed at runtime.
public class RecommendationService {

    private RecommendationStrategy strategy;

    public RecommendationService(RecommendationStrategy strategy) {

        this.strategy = strategy;
    }

    public void setStrategy(RecommendationStrategy strategy) {

        this.strategy = strategy;
    }

    public List<Content> recommend(List<Content> contents) {

        return strategy.recommend(contents);
    }
}