package net.HearthianDev.redstoneoverpower.block.screen;

import net.minecraft.world.Container;
import net.minecraft.world.inventory.Slot;

public class DuctSlot extends Slot {
  private final DuctMenu ductMenu;

  public DuctSlot(Container inventory, int index, int x, int y, DuctMenu ductMenu) {
    super(inventory, index, x, y, Section.CONTAINER);
    this.ductMenu = ductMenu;
  }

  public void setChanged() {
    super.setChanged();
    this.ductMenu.slotsChanged(this.container);
  }
}
