package com.reinathan.frontend.observer;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.scenes.scene2d.ui.Label;

public class GameHUD implements Observer {
    private Label scoreLabel;
    private Label sunLabel;
    private Label timeLabel;
    private Label warningLabel;
    private boolean warningEffectActive;

    public GameHUD(Label scoreLabel, Label sunLabel, Label timeLabel, Label warningLabel) {
        this.scoreLabel = scoreLabel;
        this.sunLabel = sunLabel;
        this.timeLabel = timeLabel;
        this.warningLabel = warningLabel;
        this.warningEffectActive = false;
    }

    @Override
    public void onNotify(EventType event, Object... params) {
        switch (event) {
            case SCORE_UPDATED:
                int newScore = (int) params[0];
                scoreLabel.setText("Score: " + newScore);
                break;

            case SUN_UPDATED:
                int newSun = (int) params[0];
                sunLabel.setText("Sun: " + newSun);
                break;

            case TIME_UPDATED:
                float time = (float) params[0];
                timeLabel.setText(String.format("Time: %.1f", time));
                if (warningEffectActive) {
                    toggleWarningColor(time);
                }
                break;

            case DANGER_ZONE_ENTERED:
                warningEffectActive = true;
                warningLabel.setVisible(true);
                warningLabel.setText("DANGER!");
                break;

            case DANGER_ZONE_EXITED:
                warningEffectActive = false;
                warningLabel.setVisible(false);
                scoreLabel.setColor(Color.WHITE);
                break;

            case ACHIEVEMENT_UNLOCKED:
                String achievementName = (String) params[0];
                System.out.println("UI POPUP: Unlocked " + achievementName);
                break;

            default:
                break;
        }
    }

    private void toggleWarningColor(float time) {
        if (((int)(time * 5)) % 2 == 0) {
            scoreLabel.setColor(Color.RED);
        } else {
            scoreLabel.setColor(Color.WHITE);
        }
    }
}
