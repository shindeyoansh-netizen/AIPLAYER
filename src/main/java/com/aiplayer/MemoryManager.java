package com.aiplayer;
import java.nio.file.*;import java.util.*;
public class MemoryManager { public static class Memory { public List<String> previousTasks=new ArrayList<>(); public String lastKnownTaskStatus="idle"; public Map<String,String> importantCoordinates=new HashMap<>(); public List<TaskPlan> recentAIPlans=new ArrayList<>();}
private final Path file=Path.of("run/config/AIPlayer/memory.json"); private Memory memory=new Memory(); public void load(){ try{Files.createDirectories(file.getParent()); if(Files.notExists(file)) save(); }catch(Exception ignored){} } public void save(){ try{Files.writeString(file,"{\"lastKnownTaskStatus\":\""+memory.lastKnownTaskStatus+"\"}");}catch(Exception ignored){}} public Memory getMemory(){return memory;}}
