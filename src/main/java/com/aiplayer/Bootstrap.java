package com.aiplayer;

public class Bootstrap {
    public void initialize() {
        ConfigManager cfg = new ConfigManager();
        cfg.load();
        LoggerSystem log = new LoggerSystem(cfg.getConfig().debug);
        MemoryManager mem = new MemoryManager();
        mem.load();
        BaritoneController baritone = new BaritoneController(log);
        DangerHandler danger = new DangerHandler(log, baritone);
        OpenAIService openAI = new OpenAIService(cfg, log);
        TaskPlanner planner = new TaskPlanner(openAI, log);
        TaskExecutor exec = new TaskExecutor(log, danger, baritone, new MiningManager(baritone), new CraftingManager());
        AIManager ai = new AIManager(log, mem, planner, exec);
        new CommandRegistry(ai, cfg, mem, new InventoryManager()).registerDefaults();
        log.log("AIPlayer loaded");
    }
}
