package com.tabcopy.tabcapture.util;

import net.minecraft.client.resources.I18n;
import net.minecraft.util.text.Color;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.StringTextComponent;
import net.minecraft.util.text.Style;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.util.text.TranslationTextComponent;

import java.util.regex.Pattern;

public class TextFormatter {

    private static final Pattern SCOREBOARD_SUFFIX = Pattern.compile("(?:&[0-9a-fA-Fk-orK-OR]){2,}&r$");

    public static String toFormattedString(ITextComponent component) {
        if (component == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        appendStyleCodes(sb, component.getStyle());
        if (component instanceof StringTextComponent) {
            sb.append(convertSection(((StringTextComponent) component).getContents()));
        } else if (component instanceof TranslationTextComponent) {
            try {
                sb.append(convertSection(I18n.get(((TranslationTextComponent) component).getKey())));
            } catch (Exception e) {
                sb.append(((TranslationTextComponent) component).getKey());
            }
        }
        for (ITextComponent sibling : component.getSiblings()) {
            sb.append(toFormattedString(sibling));
        }
        return sb.toString();
    }

    private static String convertSection(String text) {
        if (text == null) return "";
        return text.replace("§", "&");
    }

    private static void appendStyleCodes(StringBuilder sb, Style style) {
        if (style == null) {
            return;
        }
        Color color = style.getColor();
        if (color != null) {
            String serialized = color.serialize();
            if (serialized.startsWith("#")) {
                int value = color.getValue();
                sb.append(String.format("&#%06X", value & 0xFFFFFF));
            } else {
                for (TextFormatting fmt : TextFormatting.values()) {
                    if (fmt.isColor()) {
                        Integer fmtColor = fmt.getColor();
                        if (fmtColor != null && fmtColor == color.getValue()) {
                            sb.append("&").append(fmt.toString().charAt(1));
                            break;
                        }
                    }
                }
            }
        }
        if (style.isBold()) sb.append("&l");
        if (style.isItalic()) sb.append("&o");
        if (style.isUnderlined()) sb.append("&n");
        if (style.isStrikethrough()) sb.append("&m");
        if (style.isObfuscated()) sb.append("&k");
    }

    public static String formatCode(TextFormatting formatting) {
        if (formatting == null || formatting == TextFormatting.RESET) {
            return "";
        }
        return "&" + formatting.toString().charAt(1);
    }

    public static String stripScoreboardSuffix(String text) {
        if (text == null) return "";
        return SCOREBOARD_SUFFIX.matcher(text).replaceAll("");
    }
}
