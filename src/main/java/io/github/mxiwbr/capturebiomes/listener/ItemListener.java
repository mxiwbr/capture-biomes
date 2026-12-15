package io.github.mxiwbr.capturebiomes.listener;

import io.github.mxiwbr.capturebiomes.services.BeaconRitualService;
import io.github.mxiwbr.capturebiomes.CaptureBiomes;
import io.github.mxiwbr.capturebiomes.utils.ItemUtils;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.Beacon;
import org.bukkit.block.Block;
import org.bukkit.entity.Item;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.ItemSpawnEvent;

import java.util.UUID;

/**
 * Listener Class for Item Events
 */
public class ItemListener implements Listener {

    /**
     * Called when an item entity is created
     */
    @EventHandler
    public void onItemSpawn(ItemSpawnEvent event) {

        // cancel if plugin functionalities are disabled in the config
        if (!CaptureBiomes.CONFIG.isPluginEnabled()) { return; }

        // The item that triggered this event
        Item item = event.getEntity();

        // The player hat dropped the item
        UUID throwerId = event.getEntity().getThrower();
        Player thrower = (throwerId != null) ? Bukkit.getPlayer(throwerId) : null;

        // Cancel if the item is not the trigger item
        if (item.getItemStack().getType() != CaptureBiomes.CONFIG.getTriggerItem()) { return; }

        ItemUtils.checkItemOnGround(item, () -> {

            // The item's location
            Location location = item.getLocation();

            // The block on which the item is placed
            Block blockBelow = location.getBlock().getRelative(0, -1, 0);

            // Ensure the block below is a working Beacon
            if (blockBelow.getType() != Material.BEACON) { return; }
            if (!(blockBelow.getState() instanceof Beacon beacon) || beacon.getTier() == 0) { return; }

            // Get the beacon tier (1 - 4) to determine how much biome bottles the player should get (1 - 4)
            int tier  = beacon.getTier();

            // Required amount of xp-bottles per tier
            int requiredBottleAmount = switch (tier) {
                case 1 -> CaptureBiomes.CONFIG.getRequiredItemCount()[0];
                case 2 -> CaptureBiomes.CONFIG.getRequiredItemCount()[1];
                case 3 -> CaptureBiomes.CONFIG.getRequiredItemCount()[2];
                default -> CaptureBiomes.CONFIG.getRequiredItemCount()[3];
            };

            // Get amount of items on the beacon
            int itemAmount = item.getItemStack().getAmount();

            // Cancel if there are not enough xp-bottles
            if (itemAmount < requiredBottleAmount) { return; }

            BeaconRitualService.startBeaconRitual(thrower, location, item, requiredBottleAmount, beacon, tier);

        });
    }

}
