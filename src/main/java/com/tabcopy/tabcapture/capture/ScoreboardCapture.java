package com.tabcopy.tabcapture.capture;

import com.tabcopy.tabcapture.CaptureData;
import com.tabcopy.tabcapture.ScoreEntry;
import com.tabcopy.tabcapture.TabCaptureMod;
import com.tabcopy.tabcapture.util.TextFormatter;
import net.minecraft.client.Minecraft;
import net.minecraft.scoreboard.Score;
import net.minecraft.scoreboard.ScoreObjective;
import net.minecraft.scoreboard.ScorePlayerTeam;
import net.minecraft.scoreboard.Scoreboard;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextFormatting;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class ScoreboardCapture {

    private static final int SIDEBAR_SLOT = 1;

    public static void capture(CaptureData data) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.level == null || mc.getConnection() == null) {
            TabCaptureMod.LOGGER.warn("TabCapture: скорборд недоступен (нет активного подключения)");
            data.setScoreboardTitle(null);
            data.setScoreEntries(new ArrayList<>());
            return;
        }

        try {
            Scoreboard scoreboard = mc.level.getScoreboard();
            ScoreObjective sidebarObjective = scoreboard.getDisplayObjective(SIDEBAR_SLOT);

            if (sidebarObjective == null) {
                data.setScoreboardTitle(null);
                data.setScoreEntries(new ArrayList<>());
                return;
            }

            ITextComponent displayName = sidebarObjective.getDisplayName();
            data.setScoreboardTitle(TextFormatter.toFormattedString(displayName));

            Collection<Score> scores = scoreboard.getPlayerScores(sidebarObjective);
            List<ScoreEntry> scoreEntries = new ArrayList<>();
            for (Score score : scores) {
                if (score == null) {
                    continue;
                }
                String playerName = score.getOwner();
                if (playerName == null || playerName.startsWith("#")) {
                    continue;
                }

                String displayText = TextFormatter.stripScoreboardSuffix(formatPlayerName(scoreboard, playerName));
                scoreEntries.add(new ScoreEntry(displayText, score.getScore()));
            }

            scoreEntries.sort((a, b) -> Integer.compare(b.getScore(), a.getScore()));
            java.util.Collections.reverse(scoreEntries);
            data.setScoreEntries(scoreEntries);
        } catch (Exception e) {
            TabCaptureMod.LOGGER.error("TabCapture: ошибка при чтении скорборда", e);
            data.setScoreboardTitle(null);
            data.setScoreEntries(new ArrayList<>());
        }
    }

    private static String formatPlayerName(Scoreboard scoreboard, String playerName) {
        try {
            ScorePlayerTeam team = scoreboard.getPlayersTeam(playerName);
            if (team == null) {
                return playerName;
            }
            String prefix = TextFormatter.toFormattedString(team.getPlayerPrefix());
            String suffix = TextFormatter.toFormattedString(team.getPlayerSuffix());
            TextFormatting color = team.getColor();
            String colorCode = TextFormatter.formatCode(color);
            return prefix + colorCode + playerName + suffix;
        } catch (Exception e) {
            TabCaptureMod.LOGGER.warn("TabCapture: ошибка форматирования имени '{}': {}", playerName, e.getMessage());
            return playerName;
        }
    }
}
