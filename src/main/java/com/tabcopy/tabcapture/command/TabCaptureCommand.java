package com.tabcopy.tabcapture.command;

import com.tabcopy.tabcapture.CaptureData;
import com.tabcopy.tabcapture.TabCaptureMod;
import com.tabcopy.tabcapture.capture.ScoreboardCapture;
import com.tabcopy.tabcapture.capture.TabListCapture;
import com.tabcopy.tabcapture.util.FileManager;
import com.tabcopy.tabcapture.util.YamlWriter;
import net.minecraft.client.Minecraft;
import net.minecraft.util.text.StringTextComponent;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.ClientChatEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Mod.EventBusSubscriber(value = Dist.CLIENT, bus = Mod.EventBusSubscriber.Bus.FORGE, modid = TabCaptureMod.MOD_ID)
public class TabCaptureCommand {

    private static final String COMMAND = "/tabcapture";

    private static final DateTimeFormatter TIMESTAMP_FORMAT =
            DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss");

    private static final DateTimeFormatter CAPTURED_AT_FORMAT =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    @SubscribeEvent
    public static void onClientChat(ClientChatEvent event) {
        String message = event.getMessage().trim();
        if (!message.equalsIgnoreCase(COMMAND)) {
            return;
        }
        TabCaptureMod.LOGGER.info("TabCapture: перехвачена команда {}", COMMAND);
        event.setCanceled(true);
        execute();
    }

    private static void execute() {
        Minecraft mc = Minecraft.getInstance();
        if (mc.getConnection() == null) {
            if (mc.player != null) {
                mc.player.sendMessage(
                        new StringTextComponent("Ошибка: нет активного подключения"),
                        mc.player.getUUID()
                );
            }
            return;
        }
        try {
            String serverAddress = FileManager.getServerAddress();
            LocalDateTime now = LocalDateTime.now();
            String timestamp = now.format(TIMESTAMP_FORMAT);

            CaptureData data = new CaptureData();
            data.setServer(serverAddress);
            data.setCapturedAt(now.format(CAPTURED_AT_FORMAT));

            TabListCapture.capture(data);
            ScoreboardCapture.capture(data);

            String yamlContent = YamlWriter.generate(data);

            Path outputPath = FileManager.resolveOutputPath(serverAddress, timestamp);
            FileManager.write(outputPath, yamlContent);

            String sanitizedServer = serverAddress.replaceAll("[\\\\/:*?\"<>|]", "_");
            String message = "Сохранено: tab downloaded/" + sanitizedServer + "/" + timestamp + ".yml";
            if (mc.player != null) {
                mc.player.sendMessage(new StringTextComponent(message), mc.player.getUUID());
            }
        } catch (Exception e) {
            TabCaptureMod.LOGGER.error("TabCapture: ошибка захвата", e);
            if (mc.player != null) {
                mc.player.sendMessage(
                        new StringTextComponent("Ошибка захвата: " + e.getMessage()),
                        mc.player.getUUID()
                );
            }
        }
    }
}
