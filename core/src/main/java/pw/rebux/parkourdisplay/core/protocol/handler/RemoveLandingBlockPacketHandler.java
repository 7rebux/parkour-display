package pw.rebux.parkourdisplay.core.protocol.handler;

import lombok.RequiredArgsConstructor;
import org.mcpk.protocol.client.common.PacketHandler;
import org.mcpk.protocol.core.packet.clientbound.RemoveLandingBlockPacket;
import pw.rebux.parkourdisplay.core.ParkourDisplayAddon;

@RequiredArgsConstructor
public final class RemoveLandingBlockPacketHandler implements PacketHandler<RemoveLandingBlockPacket> {

  private final ParkourDisplayAddon addon;

  @Override
  public void handle(RemoveLandingBlockPacket packet) {
    this.addon.landingBlockRegistry().remove(packet.getId());
  }
}
