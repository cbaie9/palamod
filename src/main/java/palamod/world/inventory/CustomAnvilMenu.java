package palamod.world.inventory;

import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.AnvilMenu;
import net.minecraft.world.inventory.ContainerLevelAccess;

public class CustomAnvilMenu extends AnvilMenu {

    public CustomAnvilMenu(int id, Inventory inventory) {
        super(id, inventory);
    }

    public CustomAnvilMenu(int id, Inventory inventory, ContainerLevelAccess access) {
        super(id, inventory, access);
    }

    @Override
    protected void createResultInternal() {
        super.createResultInternal();

        int cost = this.getCost();

        // Réduction de 35% (les coûts élevés ne sont plus bloqués par la limite de 40)
        int reducedCost = (int) Math.floor(cost * 0.65);

        if (reducedCost < 0) {
            reducedCost = 0;
        }

        this.setCost(reducedCost);
    }
}
