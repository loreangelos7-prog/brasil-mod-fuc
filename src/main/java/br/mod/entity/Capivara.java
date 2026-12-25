package br.mod.entity;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.animal.pig.Pig;
import net.minecraft.world.level.Level;

public class Capivara extends Pig {
    public Capivara(EntityType<? extends Capivara> type, Level level) {
        super(type, level);
    }
}
