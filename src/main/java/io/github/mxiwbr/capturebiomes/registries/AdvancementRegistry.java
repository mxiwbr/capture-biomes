package io.github.mxiwbr.capturebiomes.registries;

import com.fren_gor.ultimateAdvancementAPI.AdvancementTab;
import com.fren_gor.ultimateAdvancementAPI.advancement.RootAdvancement;
import com.fren_gor.ultimateAdvancementAPI.advancement.display.AdvancementDisplay;
import com.fren_gor.ultimateAdvancementAPI.advancement.display.AdvancementFrameType;
import io.github.mxiwbr.capturebiomes.CaptureBiomes;
import io.github.mxiwbr.capturebiomes.advancements.BiomeHunterAdvancement;
import io.github.mxiwbr.capturebiomes.advancements.BiomeSmugglerAdvancement;
import lombok.Getter;
import org.bukkit.Material;

public class AdvancementRegistry {

    @Getter
    private static AdvancementTab advancementTab;

    @Getter
    private static RootAdvancement rootAdvancement;

    @Getter
    private static BiomeHunterAdvancement biomeHunterAdvancement;

    @Getter
    private static BiomeSmugglerAdvancement biomeSmugglerAdvancement;

    public static void registerAdvancements() {

        advancementTab = CaptureBiomes.advancementAPI.createAdvancementTab("capturebiomes");

        // Create root adv
        AdvancementDisplay rootDisplay = new AdvancementDisplay(
                Material.LINGERING_POTION,
                "Capture Biomes",
                AdvancementFrameType.TASK,
                false,
                false,
                0,
                0,
                "Capture biomes in bottles"
        );
        rootAdvancement = new RootAdvancement(advancementTab, "root", rootDisplay, "textures/block/cherry_leaves.png");

        AdvancementDisplay biomeHunterDisplay = new AdvancementDisplay(
                Material.EXPERIENCE_BOTTLE,
                "Biome Hunter",
                AdvancementFrameType.TASK,
                true,
                true,
                1,
                0,
                "Capture your first biome"
        );
        biomeHunterAdvancement = new BiomeHunterAdvancement("biome_hunter", biomeHunterDisplay, rootAdvancement);

        AdvancementDisplay biomeSmugglerDisplay = new AdvancementDisplay(
                Material.GLASS_BOTTLE,
                "Biome Smuggler",
                AdvancementFrameType.TASK,
                true,
                true,
                1,
                0,
                "Release your first biome"
        );
        biomeSmugglerAdvancement = new BiomeSmugglerAdvancement("biome_smuggler", biomeSmugglerDisplay, rootAdvancement);

        advancementTab.registerAdvancements(rootAdvancement, biomeHunterAdvancement, biomeSmugglerAdvancement);

    }

}
