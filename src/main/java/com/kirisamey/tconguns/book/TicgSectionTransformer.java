package com.kirisamey.tconguns.book;

import com.google.gson.JsonObject;
import com.kirisamey.tconguns.book.content.BulletMaterialContent;
import com.kirisamey.tconguns.book.content.GunMaterialContent;
import com.kirisamey.tconguns.toolparts.TicgToolParts;
import io.vavr.collection.Stream;
import lombok.extern.log4j.Log4j2;
import net.minecraft.client.resources.language.I18n;
import slimeknights.mantle.client.book.data.BookData;
import slimeknights.mantle.client.book.data.SectionData;
import slimeknights.mantle.client.book.data.element.IngredientData;
import slimeknights.mantle.client.book.transformer.BookTransformer;
import slimeknights.tconstruct.TConstruct;
import slimeknights.tconstruct.library.materials.definition.Material;
import slimeknights.tconstruct.library.materials.definition.MaterialId;
import slimeknights.tconstruct.library.tools.helper.ToolBuildHandler;
import slimeknights.tconstruct.tools.data.material.MaterialIds;

import java.util.HashMap;

@Log4j2
public class TicgSectionTransformer extends BookTransformer {
    private TicgSectionTransformer() {
    }

    public static final TicgSectionTransformer Instance = new TicgSectionTransformer();

    @Override public void transform(BookData bookData) {
        var sections = bookData.sections;
        var ammoMatIndex = Stream.ofAll(sections).indexWhere(sectionData -> sectionData.name.equals("materials_ammo"));
        if (ammoMatIndex < 0) return;

        {
            var section = new SectionData(true);
            section.name = "materials_ticg_gun";
            section.data = "no-load";
            section.extraData = new HashMap<>(1);
            var tier = new JsonObject();
            tier.addProperty("type", GunMaterialContent.ID.toString());
            tier.addProperty("detailed", true);
            section.extraData.put(TConstruct.getResource("material_tier"), tier);
            var iconItem = TicgToolParts.MAGAZINE.get().withMaterialForDisplay(MaterialIds.roseGold);
            section.icon.item = IngredientData.getItemStackData(iconItem);
            sections.add(ammoMatIndex + 1, section);
        }
        {
            var section = new SectionData(true);
            section.name = "materials_ticg_bullet";
            section.data = "no-load";
            section.extraData = new HashMap<>(1);
            var tier = new JsonObject();
            tier.addProperty("type", BulletMaterialContent.ID.toString());
            tier.addProperty("detailed", true);
            section.extraData.put(TConstruct.getResource("material_tier"), tier);
            var iconItem = TicgToolParts.BASE_BULLET_HEAD.get().withMaterialForDisplay(MaterialIds.blazingBone);
            section.icon.item = IngredientData.getItemStackData(iconItem);
            sections.add(ammoMatIndex + 2, section);
        }

        TicgBookExtendedLangModule.LANG.forEach(p -> {
            var bookKey = p.first;
            var langKey = TicgBookExtendedLangModule.EXT_KEY_PREFIX.concat(bookKey);
            bookData.strings.put(bookKey, I18n.get(langKey));
        });

        log.info("Appended TiCG sections to a book successfully!");
    }
}
