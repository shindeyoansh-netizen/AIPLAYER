package com.aiplayer;

import java.io.IOException;
import java.nio.file.*;

public class ConfigManager {
    public static class Config { public String openai_api_key="PASTE_API_KEY_HERE"; public String model="gpt-4.1-mini"; public int max_tokens=300; public boolean danger_avoidance=true, auto_eat=true, auto_sleep=true, debug=true; }
    private final Path dir = Path.of("run/config/AIPlayer");
    private final Path file = dir.resolve("config.json");
    private Config config = new Config();
    public void load(){ try{Files.createDirectories(dir); if(Files.notExists(file)) save();}catch(Exception ignored){} }
    public void save() throws IOException { Files.writeString(file, "{\n\"openai_api_key\":\"PASTE_API_KEY_HERE\",\n\"model\":\"gpt-4.1-mini\",\n\"max_tokens\":300,\n\"danger_avoidance\":true,\n\"auto_eat\":true,\n\"auto_sleep\":true,\n\"debug\":true\n}\n"); }
    public Config getConfig(){return config;}
}
