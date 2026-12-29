package adamsmods.adamsarsplus.datagen;

import adamsmods.adamsarsplus.AdamsArsPlus;
import com.hollingsworth.arsnouveau.api.registry.GlyphRegistry;
import com.hollingsworth.arsnouveau.api.registry.PerkRegistry;
import com.hollingsworth.arsnouveau.api.registry.RitualRegistry;
import com.hollingsworth.arsnouveau.api.spell.AbstractAugment;
import com.hollingsworth.arsnouveau.api.spell.AbstractSpellPart;
import com.hollingsworth.arsnouveau.common.items.Glyph;
import com.hollingsworth.arsnouveau.common.items.PerkItem;
import com.hollingsworth.arsnouveau.common.items.RitualTablet;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.common.data.LanguageProvider;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;

public class AdamLangProvider extends LanguageProvider {

    public AdamLangProvider(PackOutput output, String modid, String locale) {
        super(output, modid, locale);
    }

    @Override
    protected void addTranslations() {
        for (RitualTablet i : RitualRegistry.getRitualItemMap().values()) {
            if (i.ritual.getRegistryName().getNamespace().equals(AdamsArsPlus.MODID)) {
                add("adamsarsplus.ritual_desc." + i.ritual.getRegistryName().getPath(), i.ritual.getLangDescription());
                add("item.adamsarsplus." + i.ritual.getRegistryName().getPath(), i.ritual.getLangName());
            }
        }
        for (PerkItem i : PerkRegistry.getPerkItemMap().values()) {
            if (i.perk.getRegistryName().getNamespace().equals(AdamsArsPlus.MODID) && !i.perk.getRegistryName().getPath().equals("blank_thread")) {
                add("adamsarsplus.perk_desc." + i.perk.getRegistryName().getPath(), i.perk.getLangDescription());
                add("item.adamsarsplus." + i.perk.getRegistryName().getPath(), i.perk.getLangName());
            }
        }
        for (Supplier<Glyph> supplier : GlyphRegistry.getGlyphItemMap().values()) {
            Glyph glyph = supplier.get();
            AbstractSpellPart spellPart = glyph.spellPart;
            ResourceLocation registryName = glyph.spellPart.getRegistryName();
            if (registryName.getNamespace().equals(AdamsArsPlus.MODID)) {
                add("adamsarsplus.glyph_desc." + registryName.getPath(), spellPart.getBookDescription());
                add("adamsarsplus.glyph_name." + registryName.getPath(), spellPart.getName());

                Map<AbstractAugment, String> augmentDescriptions = new HashMap<>();
                spellPart.addAugmentDescriptions(augmentDescriptions);

                for (AbstractAugment augment : augmentDescriptions.keySet()) {
                    add("ars_nouveau.augment_desc." + registryName.getPath() + "_" + augment.getRegistryName().getPath(), augmentDescriptions.get(augment));
                }
            }
        }
    }
}

