package com.kirisamey.tconguns.tools;

import com.kirisamey.tconguns.register.TicgModuleBase;
import com.kirisamey.tconguns.tools.tools.bullets.BulletTool;
import com.kirisamey.tconguns.tools.tools.bullets.impl.BaseBulletTool;
import com.kirisamey.tconguns.tools.tools.bullets.impl.BlastBulletTool;
import com.kirisamey.tconguns.tools.tools.guns.GunTool;
import com.kirisamey.tconguns.tools.tools.guns.impl.HandgunTool;
import io.vavr.Function2;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.registries.RegistryObject;
import slimeknights.mantle.registration.object.ItemObject;
import slimeknights.tconstruct.library.materials.RandomMaterial;
import slimeknights.tconstruct.library.tools.SlotType;
import slimeknights.tconstruct.library.tools.definition.ToolDefinition;
import slimeknights.tconstruct.library.tools.helper.ModifierLootingHandler;
import slimeknights.tconstruct.library.tools.helper.ToolBuildHandler;
import slimeknights.tconstruct.library.tools.item.IModifiable;
import slimeknights.tconstruct.library.tools.item.ModifiableItem;
import slimeknights.tconstruct.library.utils.BlockSideHitListener;
import slimeknights.tconstruct.tools.TinkerToolParts;
import slimeknights.tconstruct.tools.TinkerTools;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Supplier;

public final class TicgTools extends TicgModuleBase {
    public TicgTools() {
        SlotType.init();
        BlockSideHitListener.init();
        ModifierLootingHandler.init();
        RandomMaterial.init();
    }

    public static final List<ItemObject<GunTool>> GUNS = new ArrayList<>();
    public static final List<ItemObject<BulletTool>> BULLETS = new ArrayList<ItemObject<BulletTool>>();

    public static final ItemObject<GunTool> GUN_SMALL = gun(
            "gun_small", HandgunTool::new, () -> TicgToolDefinitions.GUN_SMALL);

    public static final ItemObject<BulletTool> BASE_BULLET = bullet(
            "base_bullet", BaseBulletTool::new, () -> TicgToolDefinitions.BASE_BULLET);
    public static final ItemObject<BulletTool> BLAST_BULLET = bullet(
            "blast_bullet", BlastBulletTool::new, () -> TicgToolDefinitions.BLAST_BULLET);


    public static final RegistryObject<CreativeModeTab> TAB_GUNS = CREATIVE_TABS.register(
            "guns", () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.tconguns.guns"))
                    .icon(() -> GUN_SMALL.get().getRenderTool())
                    .displayItems(TicgTools::addGunTabItems)
                    .withTabsBefore(TinkerTools.tabTools.getId(), TinkerToolParts.tabToolParts.getId())
                    .withSearchBar()
                    .build());
    public static final RegistryObject<CreativeModeTab> TAB_BULLETS = CREATIVE_TABS.register(
            "bullets", () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.tconguns.bullets"))
                    .icon(() -> BASE_BULLET.get().getRenderTool())
                    .displayItems(TicgTools::addBulletTabItems)
                    .withTabsBefore(TAB_GUNS.getId())
                    .withSearchBar()
                    .build());


    private static ItemObject<GunTool> gun(
            String id, Function2<Item.Properties, ToolDefinition, GunTool> factory, Supplier<ToolDefinition> def
    ) {
        var result = TIC_ITEMS.register(id, () -> factory.apply(UNSTACKABLE_PROPS, def.get()));
        GUNS.add(result);
        return result;
    }

    private static ItemObject<BulletTool> bullet(
            String id, Function2<Item.Properties, ToolDefinition, BulletTool> factory, Supplier<ToolDefinition> def
    ) {
        var result = TIC_ITEMS.register(id, () -> factory.apply(UNSTACKABLE_PROPS, def.get()));
        BULLETS.add(result);
        return result;
    }

    private static void addGunTabItems(CreativeModeTab.ItemDisplayParameters itemDisplayParameters, CreativeModeTab.Output tab) {
        Consumer<ItemStack> output = tab::accept;
        GUNS.forEach(gun -> acceptTool(output, gun));
    }

    private static void addBulletTabItems(CreativeModeTab.ItemDisplayParameters itemDisplayParameters, CreativeModeTab.Output tab) {
        Consumer<ItemStack> output = tab::accept;
        BULLETS.forEach(bullet -> acceptTool(output, bullet));
    }

    private static void acceptTool(Consumer<ItemStack> output, Supplier<? extends IModifiable> tool) {
        ToolBuildHandler.addVariants(output, tool.get(), "");
    }
}
