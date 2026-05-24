package Factory;

import Strategies.botplayingstrategy.BotPlayingStrategy;
import Strategies.botplayingstrategy.EasyBotPlayingStrategy;
import Strategies.botplayingstrategy.HardBotPlayingStrategy;
import Strategies.botplayingstrategy.MediumBotPlayingStrategy;
import models.BotDifficultyLevel;

public class BotPlayingStategyFactory {

    public static BotPlayingStrategy getBotPlayingStategyFactory(BotDifficultyLevel botDifficultyLevel)
    {
        if(botDifficultyLevel.equals(BotDifficultyLevel.EASY))
        {
            return new EasyBotPlayingStrategy();
        }else if(botDifficultyLevel.equals(botDifficultyLevel.MEDIUM))
        {
            return new MediumBotPlayingStrategy();
        }else
        {
            return new HardBotPlayingStrategy();
        }
    }
}
