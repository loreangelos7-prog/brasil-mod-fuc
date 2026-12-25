package br.mod.entity;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.monster.zombie.Zombie;
import net.minecraft.world.level.Level;

public class Saci extends Zombie {
    public Saci(EntityType<? extends Saci> type, Level level) {
        super(type, level);
    }
}
