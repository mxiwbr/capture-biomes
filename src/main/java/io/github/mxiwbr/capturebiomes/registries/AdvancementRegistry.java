package io.github.mxiwbr.capturebiomes.registries;

import com.fren_gor.ultimateAdvancementAPI.AdvancementTab;
import com.fren_gor.ultimateAdvancementAPI.advancement.RootAdvancement;
import com.fren_gor.ultimateAdvancementAPI.advancement.display.AdvancementDisplay;
import com.fren_gor.ultimateAdvancementAPI.advancement.display.AdvancementDisplayBuilder;
import com.fren_gor.ultimateAdvancementAPI.advancement.display.AdvancementFrameType;
import com.fren_gor.ultimateAdvancementAPI.util.display.DefaultStyle;
import io.github.mxiwbr.capturebiomes.CaptureBiomes;
import io.github.mxiwbr.capturebiomes.advancements.BiomeHunterAdvancement;
import io.github.mxiwbr.capturebiomes.advancements.BiomeSmugglerAdvancement;
import lombok.Getter;
import net.md_5.bungee.api.chat.TextComponent;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;
import java.util.List;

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

        DefaultStyle defaultStyle = DefaultStyle.MINECRAFT_DEFAULTS;

        advancementTab = CaptureBiomes.advancementAPI.createAdvancementTab(
                "capturebiomes",
                "textures/block/cherry_leaves.png"
        );

        // Create root adv
        AdvancementDisplay rootDisplay = new AdvancementDisplayBuilder(Material.LINGERING_POTION, "Capture Biomes")
                .description("Capture biomes in bottles")
                .frame(AdvancementFrameType.TASK)
                .x(0)
                .y(0)
                .build();
        rootAdvancement = new RootAdvancement(advancementTab, "root", rootDisplay);

        AdvancementDisplay biomeHunterDisplay = new AdvancementDisplayBuilder(
                Material.EXPERIENCE_BOTTLE,
                "Biome Hunter"
        )
                .description("Capture your first biome")
                .frame(AdvancementFrameType.TASK)
                .showToast(true)
                .x(1)
                .y(0)
                .announceChat(true)
                .build();
        biomeHunterAdvancement = new BiomeHunterAdvancement("biome_hunter", biomeHunterDisplay, rootAdvancement);

        AdvancementDisplay biomeSmugglerDisplay = new AdvancementDisplayBuilder(
                Material.GLASS_BOTTLE,
                "Biome Smuggler"
        )
                .description("Release your first biome")
                .frame(AdvancementFrameType.TASK)
                .showToast(true)
                .x(1)
                .y(0)
                .announceChat(true)
                .build();
        biomeSmugglerAdvancement = new BiomeSmugglerAdvancement("biome_smuggler", biomeSmugglerDisplay, rootAdvancement);

        advancementTab.registerAdvancements(rootAdvancement, biomeHunterAdvancement, biomeSmugglerAdvancement);

    }

}
