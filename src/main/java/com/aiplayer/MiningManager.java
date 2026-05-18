package com.aiplayer; public class MiningManager { private final BaritoneController b; public MiningManager(BaritoneController b){this.b=b;} public void mine(String id){b.mineBlock(id);} }
