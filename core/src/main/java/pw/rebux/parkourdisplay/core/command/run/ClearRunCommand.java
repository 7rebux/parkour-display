package pw.rebux.parkourdisplay.core.command.run;

import net.labymod.api.client.chat.command.SubCommand;
import net.labymod.api.client.component.format.NamedTextColor;
import pw.rebux.parkourdisplay.core.ParkourDisplayAddon;
import pw.rebux.parkourdisplay.core.util.ChatMessage;

public final class ClearRunCommand extends SubCommand {

  private final ParkourDisplayAddon addon;

  public ClearRunCommand(ParkourDisplayAddon addon) {
    super("clearrun", "resetrun", "cr");
    this.addon = addon;
  }

  @Override
  public boolean execute(String prefix, String[] arguments) {
    this.addon.runState().clear();

    ChatMessage.of(this, "success")
        .withColor(NamedTextColor.RED)
        .send();

    return true;
  }
}
