package net.kay.expedition.datagen;

import net.kay.expedition.AttackOnTitanExpedition;
import net.kay.expedition.data.ModDataComponents;
import net.kay.expedition.item.ModItems;
import net.kay.expedition.item.custom.odmg.HasLoadedBladeProperty;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.ModelProvider;
import net.minecraft.client.data.models.model.ItemModelUtils;
import net.minecraft.client.data.models.model.ModelLocationUtils;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.client.renderer.item.CompositeModel;
import net.minecraft.client.renderer.item.ItemModel;
import net.minecraft.data.PackOutput;

public class ModModelProvider extends ModelProvider {

    public ModModelProvider(PackOutput output) {

        super(output, AttackOnTitanExpedition.MOD_ID);

    }

    @Override
    protected void registerModels(BlockModelGenerators blockModels, ItemModelGenerators itemModels) {

        itemModels.generateFlatItem(ModItems.TAB_ICON.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.DEFAULT_BLADE.get(), ModelTemplates.FLAT_ITEM);

        ItemModel.Unbaked bladeHandle = ItemModelUtils.plainModel(
                ModelLocationUtils.getModelLocation(ModItems.BLADE_HANDLE.get())
        );

        ItemModel.Unbaked bladeHandleBlade = ItemModelUtils.plainModel(
                ModelLocationUtils.getModelLocation(ModItems.BLADE_HANDLE.get(), "_with_blade")
        );

        itemModels.itemModelOutput.accept(

                ModItems.BLADE_HANDLE.get(),
                ItemModelUtils.conditional(
                        new HasLoadedBladeProperty(),
                        bladeHandleBlade,
                        bladeHandle
                )

        );

    }
}
