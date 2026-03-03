package com.tabcopy.tabcapture.util;

import com.tabcopy.tabcapture.CaptureData;
import com.tabcopy.tabcapture.PlayerEntry;
import com.tabcopy.tabcapture.ScoreEntry;

public class YamlWriter {

    public static String generate(CaptureData data) {
        StringBuilder yaml = new StringBuilder();

        yaml.append("header-footer:\n");
        yaml.append("  enabled: true\n");
        yaml.append("  header:\n");
        appendSingleQuotedLines(yaml, data.getTabHeader(), "  ");
        yaml.append("  footer:\n");
        appendSingleQuotedLines(yaml, data.getTabFooter(), "  ");

        yaml.append("scoreboard:\n");
        boolean hasScoreboard = data.getScoreboardTitle() != null;
        yaml.append("  enabled: ").append(hasScoreboard).append("\n");
        yaml.append("  toggle-command: /sb\n");
        yaml.append("  remember-toggle-choice: false\n");
        yaml.append("  use-numbers: false\n");
        yaml.append("  static-number: 0\n");
        yaml.append("  delay-on-join-milliseconds: 0\n");
        if (hasScoreboard) {
            yaml.append("  scoreboards:\n");
            yaml.append("    scoreboard1:\n");
            yaml.append("      title: '").append(escapeSingle(data.getScoreboardTitle())).append("'\n");
            yaml.append("      lines:\n");
            for (ScoreEntry e : data.getScoreEntries()) {
                yaml.append("      - \"").append(escapeDouble(e.getText().replace("§","&").substring(0,e.getText().length() - 8))).append("\"\n");
            }
        }
        yaml.append("players:\n");
        for (PlayerEntry p : data.getPlayers()) {
            yaml.append("  - name: \"").append(escapeDouble(p.getName())).append("\"\n");
            yaml.append("    ping: ").append(p.getPing()).append("\n");
        }

        return yaml.toString();
    }

    private static void appendSingleQuotedLines(StringBuilder yaml, String text, String indent) {
        if (text == null || text.isEmpty()) {
            yaml.append(indent).append("- ''\n");
            return;
        }
        String[] lines = text.split("\n", -1);
        for (String line : lines) {
            yaml.append(indent).append("- '").append(escapeSingle(line)).append("'\n");
        }
    }

    private static String escapeSingle(String s) {
        return s == null ? "" : s.replace("'", "''");
    }

    private static String escapeDouble(String s) {
        return s == null ? "" : s.replace("\\", "\\\\").replace("\"", "\\\"");
    }
}
