package net.HearthianDev.redstoneoverpower.client.gui.screen.ingame;

import net.HearthianDev.redstoneoverpower.RedstoneOverpower;
import net.HearthianDev.redstoneoverpower.block.screen.DuctMenu;
import net.HearthianDev.redstoneoverpower.block.screen.DuctSlot;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.GuiPipeline;
import net.minecraft.client.gui.components.inventory.SlotWidget;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.inventory.Slot;
import org.jspecify.annotations.NonNull;

public class DuctScreen extends AbstractContainerScreen<DuctMenu> {
  private static final Component ENABLE_FILTER_TEXT = Component.translatable("gui.enable_filter");
  private static final Identifier TEXTURE = Identifier.fromNamespaceAndPath(RedstoneOverpower.MOD_ID, "textures/gui/container/duct.png");
  private static final Identifier FILTER_SLOT_TEXTURE = Identifier.fromNamespaceAndPath(RedstoneOverpower.MOD_ID, "textures/gui/sprites/container/duct/filter_slot.png");

  private final Player player;

  public DuctScreen(DuctMenu handler, Inventory playerInventory, Component title) {
    super(handler, playerInventory, title, 176, 133);
    this.inventoryLabelY = this.imageHeight - 94;
    this.player = playerInventory.player;
  }

  @Override
  public void extractRenderState(@NonNull GuiGraphicsExtractor graphics) {
    SlotWidget hoveredSlot = this.getHoveredSlot();

    super.extractRenderState(graphics);

    if (hoveredSlot != null) {
      Slot slot = hoveredSlot.slot();

      if (slot instanceof DuctSlot && this.menu.getCarried().isEmpty() && !slot.hasItem() && !this.menu.isSlotDisabled(slot.index)) {
        graphics.setTooltipForNextFrame(this.font, ENABLE_FILTER_TEXT, graphics.mouseX(), graphics.mouseY());
      }
    }
  }

  @Override
  public void extractBackground(@NonNull GuiGraphicsExtractor graphics) {
    super.extractBackground(graphics);
    int i = (this.width - this.imageWidth) / 2;
    int j = (this.height - this.imageHeight) / 2;
    graphics.blit(GuiPipeline.TEXTURED, TEXTURE, i, j, 0, 0, this.imageWidth, this.imageHeight, 256, 256);
  }

  protected void slotClicked(SlotWidget slotWidget, int slotId, int button, @NonNull ContainerInput actionType) {
    if (slotWidget != null) {
      Slot slot = slotWidget.slot();

      if (slot instanceof DuctSlot && !slot.hasItem() && !this.player.isSpectator()) {
        if (actionType == ContainerInput.PICKUP) {
          if (this.menu.getCarried().isEmpty() && !this.menu.getSlot(slotId).hasItem()) {
            this.toggleSlot(this.menu.isSlotDisabled(slotId));
          }
        }
      }
    }

    super.slotClicked(slotWidget, slotId, button, actionType);
  }

  private void toggleSlot(boolean enabled) {
    float f = enabled ? 1.0F : 0.75F;
    this.player.playSound(SoundEvents.UI_BUTTON_CLICK.value(), 0.4F, f);
  }

  public void extractSlots(@NonNull GuiGraphicsExtractor graphics) {
    Slot slot = this.menu.getSlot(0);

    if (slot instanceof DuctSlot ductSlot) {
      if (this.menu.isSlotDisabled(ductSlot.index)) {
        super.extractSlots(graphics);
        this.drawDisabledSlot(graphics, ductSlot);

        return;
      }
    }

    super.extractSlots(graphics);
  }

  private void drawDisabledSlot(GuiGraphicsExtractor graphics, DuctSlot slot) {
    int x = ((this.width - this.imageWidth) / 2) + slot.x;
    int y = ((this.height - this.imageHeight) / 2) + slot.y;

//    graphics.item(slot.getItem(), x, y);
    graphics.itemDecorations(this.font, slot.getItem(), x, y);
    graphics.blit(GuiPipeline.TEXTURED, FILTER_SLOT_TEXTURE, x - 1, y - 1, 18, 18, 18, 18, 18, 18);
  }
}
