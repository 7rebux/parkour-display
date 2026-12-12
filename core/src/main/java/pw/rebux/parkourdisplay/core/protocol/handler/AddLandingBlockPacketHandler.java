package pw.rebux.parkourdisplay.core.protocol.handler;

import lombok.RequiredArgsConstructor;
import net.labymod.api.util.math.AxisAlignedBoundingBox;
import org.jspecify.annotations.NonNull;
import org.mcpk.protocol.client.common.PacketHandler;
import org.mcpk.protocol.core.packet.clientbound.AddLandingBlockPacket;
import pw.rebux.parkourdisplay.core.ParkourDisplayAddon;
import pw.rebux.parkourdisplay.core.ParkourDisplayConfiguration.ServerDataLoadMode;
import pw.rebux.parkourdisplay.core.landingblock.LandingBlock;
import pw.rebux.parkourdisplay.core.landingblock.LandingBlockMode;
import pw.rebux.parkourdisplay.core.landingblock.LandingBlockRegistry;
import pw.rebux.parkourdisplay.core.util.WorldUtils;

@RequiredArgsConstructor
public final class AddLandingBlockPacketHandler implements PacketHandler<AddLandingBlockPacket> {

  private static final String FALLBACK_LABEL = "Landing Block";

  private final ParkourDisplayAddon addon;

  @Override
  public void handle(@NonNull AddLandingBlockPacket packet) {
    if (this.addon.configuration().serverDataLoadMode().get() == ServerDataLoadMode.Never) {
      return;
    }

    var mode = switch (packet.getMode()) {
      case LAND -> LandingBlockMode.Land;
      case HIT -> LandingBlockMode.Hit;
      case ENTER -> LandingBlockMode.Enter;
      default -> null;
    };

    if (mode == null) {
      this.addon.logger().warn("Ignoring landing block {} with unsupported mode {}",
          packet.getId(), packet.getMode());
      return;
    }

    var box = packet.getBoundingBox();
    var aabb = new AxisAlignedBoundingBox(
        box.getMin().getX(), box.getMin().getY(), box.getMin().getZ(),
        box.getMax().getX(), box.getMax().getY(), box.getMax().getZ()
    );

    var landingBlock = new LandingBlock(packet.getId(), label(aabb), mode, aabb);
    landingBlock.fromServer(true);
    this.addon.landingBlockRegistry().register(landingBlock);
  }

  /// The block may not be loaded yet when the server sends the packet.
  private static String label(AxisAlignedBoundingBox aabb) {
    var block = WorldUtils.getInBlockState(aabb.getCenter()).block();
    return block.isAir() ? FALLBACK_LABEL : LandingBlockRegistry.label(block);
  }
}
