package pw.rebux.parkourdisplay.core.landingblock;

import java.util.ArrayList;
import java.util.UUID;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import net.labymod.api.Laby;
import net.labymod.api.client.world.block.Block;
import net.labymod.api.util.math.AxisAlignedBoundingBox;
import pw.rebux.parkourdisplay.core.ParkourDisplayAddon;
import pw.rebux.parkourdisplay.core.util.WorldUtils;

@Data
@RequiredArgsConstructor
public final class LandingBlockRegistry {

  private final ParkourDisplayAddon addon;
  private final ArrayList<LandingBlock> landingBlocks = new ArrayList<>();

  private double lastTotalLandingBlockOffset = 0;
  private double lastLandingBlockOffsetX = 0, lastLandingBlockOffsetZ = 0;

  public void register(Block block, AxisAlignedBoundingBox aabb, LandingBlockMode mode) {
    if (mode == LandingBlockMode.Enter && WorldUtils.isClimbable(block.defaultState())) {
      aabb = WorldUtils.ladderIntersectionBox(aabb);
    }

    this.landingBlocks.add(new LandingBlock(UUID.randomUUID(), label(block), mode, aabb));
  }

  /// Replaces any landing block with the same id.
  public void register(LandingBlock landingBlock) {
    this.remove(landingBlock.id());
    this.landingBlocks.add(landingBlock);
  }

  public boolean remove(UUID id) {
    return this.landingBlocks.removeIf(landingBlock -> landingBlock.id().equals(id));
  }

  public void removeServerBlocks() {
    this.landingBlocks.removeIf(LandingBlock::fromServer);
  }

  public static String label(Block block) {
    return Laby.labyAPI().minecraft().getTranslation(
        "block.minecraft.%s".formatted(block.id().getPath()));
  }
}
