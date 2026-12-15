package pw.rebux.parkourdisplay.core.protocol.handler;

import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.NonNull;
import org.mcpk.protocol.client.common.PacketHandler;
import org.mcpk.protocol.core.packet.clientbound.ParkourLeavePacket;
import pw.rebux.parkourdisplay.core.ParkourDisplayAddon;

/// Clears the run a server sent once the player leaves its parkour.
@RequiredArgsConstructor
public final class ParkourLeavePacketHandler implements PacketHandler<ParkourLeavePacket> {

  private final ParkourDisplayAddon addon;

  @Override
  public void handle(@NonNull ParkourLeavePacket packet) {
    var runState = this.addon.runState();
    if (!runState.loadedFromServer()) {
      return;
    }

    runState.clear();
  }
}
