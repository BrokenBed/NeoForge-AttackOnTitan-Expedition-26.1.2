package net.kay.expedition.item.custom.blades;

import it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.item.component.TooltipDisplay;

import java.util.SequencedSet;
import java.util.function.Consumer;

public class Blade extends Item {

    private double attackDamage;

    public Blade(Properties properties, double attack) {
        super(properties);
        this.attackDamage = attack;

    }

    public double getAttackDamage() {

        return this.attackDamage;

    }

    public static Properties withBladeStats(
            Properties properties,
            int maxDamage,
            double baseDamage,
            Identifier modifierId
    ) {

        ItemAttributeModifiers modifiers = ItemAttributeModifiers.builder()
                .add(
                        Attributes.ATTACK_DAMAGE,
                        new AttributeModifier(
                                modifierId,
                                baseDamage,
                                AttributeModifier.Operation.ADD_VALUE
                        ),
                        EquipmentSlotGroup.MAINHAND,
                        ItemAttributeModifiers.Display.hidden()
                )
                .build();

        SequencedSet<DataComponentType<?>> hiddenComponents = new ReferenceLinkedOpenHashSet<>();
        hiddenComponents.add(DataComponents.ATTRIBUTE_MODIFIERS);

        return properties
                .durability(maxDamage)
                .component(DataComponents.ATTRIBUTE_MODIFIERS, modifiers)
                .component(DataComponents.TOOLTIP_DISPLAY, new TooltipDisplay(false, hiddenComponents));

    }

    @Override
    public void appendHoverText(ItemStack itemStack, TooltipContext context, TooltipDisplay display, Consumer<Component> builder, TooltipFlag tooltipFlag) {

        int maxDurability = itemStack.getMaxDamage();
        int currentDurability = maxDurability - itemStack.getDamageValue();

        int color = 0x8ff7ab;
        float calculation = (maxDurability > 0) ? (float)currentDurability / maxDurability : 0f;

        if (calculation >= 0.7) {

            color = 0x8ff7ab;

        } else if (calculation > 0.3 && calculation < 0.7) {

            color = 0xffdf5e;

        } else if (calculation <= 0.3) {

            color = 0xf74a4a;

        }

        Component current = Component.literal(" " + currentDurability).withColor(color);
        Component slash = Component.literal("/").withColor(color);
        Component max = Component.literal( "" + maxDurability).withColor(color);

        builder.accept(Component.translatable("tooltip.expedition.durability", current, slash, max).withColor(0x6364db));

    }

    @Override
    public boolean isBarVisible(ItemStack stack) {
        return false;
    }

}
