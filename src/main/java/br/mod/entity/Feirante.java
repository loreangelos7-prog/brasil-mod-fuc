package br.mod.entity;

import br.mod.ModItems;
import net.minecraft.util.Prediction;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.npc.wanderingtrader.WanderingTrader;
import net.minecraft.world.level.Level;

public class Feirante extends WanderingTrader {
    public Feirante(EntityType<? extends Feirante> type, Level level) {
        super(type, level);
    }

    // Clique com uma esmeralda para comprar uma comida aleatória
    @Override
    public InteractionResult mobInteract(Player player, InteractionHand hand) {
        ItemStack held = player.getItemInHand(hand);
        if (!held.is(Items.EMERALD)) return InteractionResult.PASS;
        if (!level().isClientSide()) {
            var foods = new net.minecraft.world.item.Item[] {ModItems.PAO_DE_QUEIJO, ModItems.BRIGADEIRO, ModItems.ACAI};
            held.consume(1, player);
            player.getInventory().placeItemBackInInventory(new ItemStack(foods[random.nextInt(foods.length)], 3), Prediction.SERVER_ONLY);
        }
        return InteractionResult.SUCCESS;
    }
}
