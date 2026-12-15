package io.github.mxiwbr.capturebiomes.registries;

import com.fren_gor.ultimateAdvancementAPI.AdvancementTab;
import com.fren_gor.ultimateAdvancementAPI.advancement.RootAdvancement;
import com.fren_gor.ultimateAdvancementAPI.advancement.display.AdvancementDisplay;
import com.fren_gor.ultimateAdvancementAPI.advancement.display.AdvancementFrameType;
import io.github.mxiwbr.capturebiomes.CaptureBiomes;
import io.github.mxiwbr.capturebiomes.advancements.BiomeHunterAdv;
import lombok.Getter;
import org.bukkit.Material;

public class AdvancementRegistry {

    @Getter
    private static AdvancementTab advancementTab;

    @Getter
    private static RootAdvancement rootAdvancement;

    @Getter
    private static BiomeHunterAdv biomeHunterAdv;

    public static void registerAdvancements() {

        advancementTab = CaptureBiomes.advancementAPI.createAdvancementTab("capturebiomes");

        // Create root adv
        AdvancementDisplay rootDispl = new AdvancementDisplay(
                Material.LINGERING_POTION,
                "Capture Biomes",
                AdvancementFrameType.TASK,
                false,
                false,
                0,
                0,
                "Capture biomes in bottles"
        );
        rootAdvancement = new RootAdvancement(advancementTab, "root", rootDispl, "textures/block/cherry_leaves.png");

        AdvancementDisplay biomeHunterDispl = new AdvancementDisplay(
                Material.EXPERIENCE_BOTTLE,
                "Biome Hunter",
                AdvancementFrameType.TASK,
                true,
                true,
                1,
                0,
                "Capture your first biome"
        );
        biomeHunterAdv = new BiomeHunterAdv("biome_hunter", biomeHunterDispl, rootAdvancement);

        advancementTab.registerAdvancements(rootAdvancement, biomeHunterAdv);

    }

}
