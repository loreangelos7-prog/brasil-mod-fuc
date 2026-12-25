package br.mod;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;
import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.*;

public class ModItems {
    private static final List<Item> ALL = new ArrayList<>();

    public static final Item ESPADA_PAU_BRASIL = register("espada_pau_brasil", p -> new Item(p.sword(ToolMaterial.IRON, 3, -2.4f)));
    public static final Item PICARETA_PAU_BRASIL = register("picareta_pau_brasil", p -> new Item(p.pickaxe(ToolMaterial.IRON, 1, -2.8f)));
    public static final Item MACHADO_PAU_BRASIL = register("machado_pau_brasil", p -> new Item(p.axe(ToolMaterial.IRON, 6, -3.1f)));
    public static final Item FACAO = register("facao", p -> new Item(p.sword(ToolMaterial.IRON, 4, -2.2f)));
    public static final Item PEIXEIRA = register("peixeira", p -> new Item(p.sword(ToolMaterial.IRON, 2, -1.6f)));
    public static final Item LANCA_INDIGENA = register("lanca_indigena", p -> new Item(p.sword(ToolMaterial.STONE, 6, -3.0f)));
    public static final Item ESPADA_BOITATA = register("espada_boitata", p -> new Item(p.sword(ToolMaterial.NETHERITE, 5, -2.4f).fireResistant()));
    public static final Item PAO_DE_QUEIJO = register("pao_de_queijo", p -> new Item(p.food(food(5, 0.6f))));
    public static final Item BRIGADEIRO = register("brigadeiro", p -> new Item(p.food(food(3, 0.3f))));
    public static final Item ACAI = register("acai", p -> new Item(p.food(food(6, 0.8f))));
    public static final Item CHAMA_BOITATA = register("chama_boitata", Item::new);
    public static final Item LOBISOMEM_OVO = register("lobisomem_ovo",
            p -> new SpawnEggItem(p.spawns(ModEntities.LOBISOMEM)));
    public static final Item SACI_OVO = register("saci_ovo",
            p -> new SpawnEggItem(p.spawns(ModEntities.SACI)));
    public static final Item BOITATA_OVO = register("boitata_ovo",
            p -> new SpawnEggItem(p.spawns(ModEntities.BOITATA)));
    public static final Item CAPIVARA_OVO = register("capivara_ovo",
            p -> new SpawnEggItem(p.spawns(ModEntities.CAPIVARA)));
    public static final Item ONCA_OVO = register("onca_ovo",
            p -> new SpawnEggItem(p.spawns(ModEntities.ONCA)));
    public static final Item FEIRANTE_OVO = register("feirante_ovo",
            p -> new SpawnEggItem(p.spawns(ModEntities.FEIRANTE)));

    private static FoodProperties food(int nutrition, float saturation) {
        return new FoodProperties.Builder().nutrition(nutrition).saturationModifier(saturation).build();
    }

    private static Item register(String name, Function<Item.Properties, Item> factory) {
        ResourceKey<Item> key = ResourceKey.create(Registries.ITEM,
                Identifier.fromNamespaceAndPath(BrasilMod.ID, name));
        Item item = Registry.register(BuiltInRegistries.ITEM, key, factory.apply(new Item.Properties().setId(key)));
        ALL.add(item);
        return item;
    }

    public static void init() {
        Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB,
                Identifier.fromNamespaceAndPath(BrasilMod.ID, "tab"),
                FabricCreativeModeTab.builder()
                        .title(Component.translatable("itemGroup.brasil"))
                        .icon(() -> new ItemStack(PAO_DE_QUEIJO))
                        .displayItems((params, out) -> ALL.forEach(out::accept))
                        .build());
    }
}
