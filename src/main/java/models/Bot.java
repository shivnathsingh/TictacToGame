package models;

import Factory.BotPlayingStategyFactory;
import Strategies.botplayingstrategy.BotPlayingStrategy;

public class Bot extends Player{

    private BotDifficultyLevel botDifficultyLevel;
    private BotPlayingStrategy botPlayingStrategy;

    public Bot(Symbol symbol, String name, PlayerType playerType, BotDifficultyLevel botDifficultyLevel) {
        super(symbol, name, playerType);
        this.botDifficultyLevel = botDifficultyLevel;
        this.botPlayingStrategy=BotPlayingStategyFactory.getBotPlayingStategyFactory(botDifficultyLevel);
        // this.botPlayingStrategy = botPlayingStrategy;
        // this we can take based on the difficulty user selscted
        // Factory design pattern
    }
/*

    Based on the on BotDifficultyLevel selected
    that type of BotPlayingStrategy will we selected
     */

    public BotDifficultyLevel getBotDifficultyLevel() {
        return botDifficultyLevel;
    }

    public void setBotDifficultyLevel(BotDifficultyLevel botDifficultyLevel) {
        this.botDifficultyLevel = botDifficultyLevel;
    }

    public BotPlayingStrategy getBotPlayingStrategy() {
        return botPlayingStrategy;
    }

    public void setBotPlayingStrategy(BotPlayingStrategy botPlayingStrategy) {
        this.botPlayingStrategy = botPlayingStrategy;
    }
}
