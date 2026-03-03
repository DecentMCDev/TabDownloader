package com.tabcopy.tabcapture.util;

import net.minecraft.client.Minecraft;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public class FileManager {

    public static Path resolveOutputPath(String serverAddress, String timestamp) throws IOException {
        Path gameDir = Minecraft.getInstance().gameDirectory.toPath();
        Path root = gameDir.resolve("tab downloaded");
        Path serverDir = root.resolve(sanitize(serverAddress));
        Files.createDirectories(serverDir);
        return serverDir.resolve(timestamp + ".yml");
    }

    private static String sanitize(String address) {
        return address.replaceAll("[\\\\/:*?\"<>|]", "_");
    }

    public static void write(Path path, String content) throws IOException {
        Files.write(path, content.getBytes(StandardCharsets.UTF_8));
    }

    public static String getServerAddress() {
        Minecraft mc = Minecraft.getInstance();
        if (mc.getCurrentServer() != null) {
            return mc.getCurrentServer().ip;
        }
        return "singleplayer";
    }
}
