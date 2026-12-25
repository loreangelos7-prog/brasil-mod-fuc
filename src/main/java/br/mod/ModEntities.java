package br.mod;

import br.mod.entity.Lobisomem;
import br.mod.entity.Saci;
import br.mod.entity.Boitata;
import br.mod.entity.Capivara;
import br.mod.entity.Onca;
import br.mod.entity.Feirante;
import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.animal.pig.Pig;
import net.minecraft.world.entity.animal.wolf.Wolf;
import net.minecraft.world.entity.monster.Blaze;
import net.minecraft.world.entity.monster.zombie.Zombie;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.biome.Biomes;
import net.minecraft.world.level.levelgen.Heightmap;

public class ModEntities {
    public static final EntityType<Lobisomem> LOBISOMEM = register("lobisomem",
            EntityType.Builder.of(Lobisomem::new, MobCategory.MONSTER).sized(0.9f, 1.4f));
    public static final EntityType<Saci> SACI = register("saci",
            EntityType.Builder.of(Saci::new, MobCategory.MONSTER).sized(0.6f, 1.95f));
    public static final EntityType<Boitata> BOITATA = register("boitata",
            EntityType.Builder.of(Boitata::new, MobCategory.MONSTER).sized(0.6f, 1.8f));
    public static final EntityType<Capivara> CAPIVARA = register("capivara",
            EntityType.Builder.of(Capivara::new, MobCategory.CREATURE).sized(0.9f, 0.9f));
    public static final EntityType<Onca> ONCA = register("onca",
            EntityType.Builder.of(Onca::new, MobCategory.CREATURE).sized(0.8f, 1.0f));
    public static final EntityType<Feirante> FEIRANTE = register("feirante",
            EntityType.Builder.of(Feirante::new, MobCategory.CREATURE).sized(0.6f, 1.95f));

    private static <T extends Entity> EntityType<T> register(String name, EntityType.Builder<T> builder) {
        ResourceKey<EntityType<?>> key = ResourceKey.create(Registries.ENTITY_TYPE,
                Identifier.fromNamespaceAndPath(BrasilMod.ID, name));
        return Registry.register(BuiltInRegistries.ENTITY_TYPE, key, builder.build(key));
    }

    public static void init() {
        FabricDefaultAttributeRegistry.register(LOBISOMEM, Wolf.createAttributes().add(Attributes.MAX_HEALTH,40).add(Attributes.ATTACK_DAMAGE,7).add(Attributes.SCALE,1.7));
        SpawnPlacements.register(LOBISOMEM, SpawnPlacementTypes.ON_GROUND,
                Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Mob::checkMobSpawnRules);
        BiomeModifications.addSpawn(BiomeSelectors.includeByKey(Biomes.FOREST, Biomes.DARK_FOREST, Biomes.TAIGA),
                MobCategory.MONSTER, LOBISOMEM, 20, 1, 1);
        FabricDefaultAttributeRegistry.register(SACI, Zombie.createAttributes().add(Attributes.SCALE,0.7).add(Attributes.MOVEMENT_SPEED,0.38));
        SpawnPlacements.register(SACI, SpawnPlacementTypes.ON_GROUND,
                Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Mob::checkMobSpawnRules);
        BiomeModifications.addSpawn(BiomeSelectors.includeByKey(Biomes.FOREST, Biomes.SAVANNA, Biomes.PLAINS),
                MobCategory.MONSTER, SACI, 40, 1, 1);
        FabricDefaultAttributeRegistry.register(BOITATA, Blaze.createAttributes().add(Attributes.MAX_HEALTH,300).add(Attributes.ATTACK_DAMAGE,10).add(Attributes.SCALE,2.5));
        FabricDefaultAttributeRegistry.register(CAPIVARA, Pig.createAttributes().add(Attributes.MAX_HEALTH,16));
        SpawnPlacements.register(CAPIVARA, SpawnPlacementTypes.ON_GROUND,
                Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Mob::checkMobSpawnRules);
        BiomeModifications.addSpawn(BiomeSelectors.includeByKey(Biomes.SWAMP, Biomes.JUNGLE, Biomes.RIVER),
                MobCategory.CREATURE, CAPIVARA, 30, 1, 3);
        FabricDefaultAttributeRegistry.register(ONCA, Wolf.createAttributes().add(Attributes.MAX_HEALTH,30).add(Attributes.ATTACK_DAMAGE,6).add(Attributes.SCALE,1.3));
        SpawnPlacements.register(ONCA, SpawnPlacementTypes.ON_GROUND,
                Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Mob::checkMobSpawnRules);
        BiomeModifications.addSpawn(BiomeSelectors.includeByKey(Biomes.JUNGLE, Biomes.SAVANNA),
                MobCategory.CREATURE, ONCA, 8, 1, 1);
        FabricDefaultAttributeRegistry.register(FEIRANTE, Mob.createMobAttributes().add(Attributes.MOVEMENT_SPEED,0.25).add(Attributes.MAX_HEALTH,20));
        SpawnPlacements.register(FEIRANTE, SpawnPlacementTypes.ON_GROUND,
                Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Mob::checkMobSpawnRules);
        BiomeModifications.addSpawn(BiomeSelectors.includeByKey(Biomes.PLAINS, Biomes.SAVANNA, Biomes.DESERT),
                MobCategory.CREATURE, FEIRANTE, 4, 1, 1);
    }
}
