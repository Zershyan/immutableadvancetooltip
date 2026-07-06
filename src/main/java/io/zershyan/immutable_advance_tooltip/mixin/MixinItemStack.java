package io.zershyan.immutable_advance_tooltip.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraftforge.event.ForgeEventFactory;
import net.minecraftforge.event.entity.player.ItemTooltipEvent;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

import java.util.List;

@Mixin(ItemStack.class)
public class MixinItemStack {
    @WrapOperation(
            method = "getTooltipLines",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraftforge/event/ForgeEventFactory;onItemTooltip(Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/world/entity/player/Player;Ljava/util/List;Lnet/minecraft/world/item/TooltipFlag;)Lnet/minecraftforge/event/entity/player/ItemTooltipEvent;",
                    remap = false
            )
    )
    public ItemTooltipEvent cancelTooltipEvent(ItemStack itemStack, @Nullable Player entityPlayer, List<Component> list, TooltipFlag flags, Operation<ItemTooltipEvent> original) {
        return null;
    }

    @ModifyVariable(
            method = "getTooltipLines",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/TooltipFlag;isAdvanced()Z", ordinal = 2),
            index = 3
    )
    public List<Component> cancelTooltipEvent(List<Component> list, Player player, TooltipFlag pIsAdvanced) {
        return ForgeEventFactory.onItemTooltip(ItemStack.class.cast(this), player, list, pIsAdvanced).getToolTip();
    }
}
