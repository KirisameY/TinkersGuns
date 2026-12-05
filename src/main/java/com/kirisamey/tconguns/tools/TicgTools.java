package com.kirisamey.tconguns.tools;

import com.kirisamey.tconguns.TconGuns;
import com.kirisamey.tconguns.datatype.LanguageEntry;
import com.kirisamey.tconguns.register.TicgModuleBase;
import com.kirisamey.tconguns.tools.tools.bullets.BulletTool;
import com.kirisamey.tconguns.tools.tools.bullets.impl.BaseBulletTool;
import com.kirisamey.tconguns.tools.tools.bullets.impl.BlastBulletTool;
import com.kirisamey.tconguns.tools.tools.guns.GunTool;
import com.kirisamey.tconguns.tools.tools.guns.impl.HandgunTool;
import io.vavr.Function2;
import io.vavr.Tuple;
import io.vavr.Tuple2;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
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
import slimeknights.tconstruct.library.utils.BlockSideHitListener;
import slimeknights.tconstruct.tools.TinkerToolParts;
import slimeknights.tconstruct.tools.TinkerTools;

import java.util.ArrayList;
import java.util.HashMap;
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

    public static final HashMap<ResourceLocation, Tuple2<LanguageEntry, LanguageEntry>> LANGUAGE_ENTRIES = new HashMap<>();

    public static final ItemObject<GunTool> GUN_SMALL = gun(
            "gun_small", HandgunTool::new, () -> TicgToolDefinitions.GUN_SMALL,
            new LanguageEntry("Tinker Handgun", "工匠手枪"),
            new LanguageEntry(
                    """
                            Lightweight tinker gun with a short barrel, causing bullets to lose velocity quickly after leaving the barrel. \
                            However, it is compact and lightweight, making it easy to dual-wield.
                            
                            Note: Requires tinker bullets to use properly. Hold the reload key to open the magazine GUI\
                             (default key: R; see Key Bindings for details).""",
                    """
                            小型的工匠枪械，枪膛较短故而弹药出膛后衰减较快。但小巧轻便，且可以轻易双持使用。
                            
                            注：需要在弹仓中装入工匠子弹才能正常使用，长按换弹键即可开启弹仓GUI(默认键位R，详见键位映射)。"""
            )
    );

    public static final ItemObject<BulletTool> BASE_BULLET = bullet(
            "base_bullet", BaseBulletTool::new, () -> TicgToolDefinitions.BASE_BULLET,
            new LanguageEntry("Basic Tinker Bullet", "基础工匠子弹"),
            new LanguageEntry(
                    """
                            Basic Tinker Bullet, used as ammo for Tinker firearms.
                            
                            Nothing special, and nothing flawed — just like us.""",
                    """
                            基础的工匠子弹，用作工匠枪械的弹药。
                            
                            没什么特点，也没什么缺陷，就像我们一样。"""
            )
    );
    public static final ItemObject<BulletTool> BLAST_BULLET = bullet(
            "blast_bullet", BlastBulletTool::new, () -> TicgToolDefinitions.BLAST_BULLET,
            new LanguageEntry("Blast Tinker Bullet", "爆破工匠子弹"),
            new LanguageEntry(
                    """
                            Tinker Bullet that causes an explosion upon hitting a surface, used as ammo for Tinker firearms.
                            
                            Get some Kuva!""",
                    """
                            击中物体表面后会引发爆炸的工匠子弹，用作工匠枪械的弹药。
                            
                            整点赤毒！"""
            )
    );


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
            String id, Function2<Item.Properties, ToolDefinition, GunTool> factory, Supplier<ToolDefinition> def,
            LanguageEntry name, LanguageEntry desc
    ) {
        var result = TIC_ITEMS.register(id, () -> factory.apply(UNSTACKABLE_PROPS, def.get()));
        GUNS.add(result);
        LANGUAGE_ENTRIES.put(ResourceLocation.fromNamespaceAndPath(TconGuns.MODID, id), Tuple.of(name, desc));
        return result;
    }

    private static ItemObject<BulletTool> bullet(
            String id, Function2<Item.Properties, ToolDefinition, BulletTool> factory, Supplier<ToolDefinition> def,
            LanguageEntry name, LanguageEntry desc
    ) {
        var result = TIC_ITEMS.register(id, () -> factory.apply(UNSTACKABLE_PROPS, def.get()));
        BULLETS.add(result);
        LANGUAGE_ENTRIES.put(ResourceLocation.fromNamespaceAndPath(TconGuns.MODID, id), Tuple.of(name, desc));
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
