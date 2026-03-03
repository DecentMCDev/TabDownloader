package com.tabcopy.tabcapture.capture;

import com.tabcopy.tabcapture.CaptureData;
import com.tabcopy.tabcapture.PlayerEntry;
import com.tabcopy.tabcapture.util.TextFormatter;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.overlay.PlayerTabOverlayGui;
import net.minecraft.client.network.play.NetworkPlayerInfo;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.world.GameType;
import net.minecraftforge.fml.common.ObfuscationReflectionHelper;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class TabListCapture {

    private static final String FIELD_HEADER = "field_175256_i";
    private static final String FIELD_FOOTER = "field_175255_h";

    public static void capture(CaptureData data) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.getConnection() == null) {
            data.setPlayers(new ArrayList<>());
            data.setTabHeader("");
            data.setTabFooter("");
            return;
        }

        Collection<NetworkPlayerInfo> onlinePlayers = mc.getConnection().getOnlinePlayers();
        List<PlayerEntry> playerList = new ArrayList<>();
        for (NetworkPlayerInfo info : onlinePlayers) {
            ITextComponent displayName = info.getTabListDisplayName();
            String name;
            if (displayName != null) {
                name = TextFormatter.toFormattedString(displayName);
            } else {
                name = info.getProfile().getName();
            }
            int ping = info.getLatency();
            GameType gameType = info.getGameMode();
            String gameMode = (gameType != null) ? gameType.getName() : "unknown";
            playerList.add(new PlayerEntry(name, ping, gameMode));
        }
        data.setPlayers(playerList);

        PlayerTabOverlayGui tabOverlay = mc.gui.getTabList();
        data.setTabHeader(getComponentField(tabOverlay, FIELD_HEADER));
        data.setTabFooter(getComponentField(tabOverlay, FIELD_FOOTER));
    }

    private static String getComponentField(PlayerTabOverlayGui overlay, String srgFieldName) {
        try {
            Field field = ObfuscationReflectionHelper.findField(PlayerTabOverlayGui.class, srgFieldName);
            Object value = field.get(overlay);
            if (value instanceof ITextComponent) {
                return TextFormatter.toFormattedString((ITextComponent) value);
            }
            return "";
        } catch (Exception e) {
            return "";
        }
    }
}
