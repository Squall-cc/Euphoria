package cc.squall.euphoria.features.impl.misc;


import cc.squall.euphoria.Client;
import cc.squall.euphoria.features.Feature;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;

import cc.squall.euphoria.events.EventChatSend;
import meteordevelopment.orbit.EventHandler;
//https://github.com/yxzeroo/openastralis/tree/main/src/main/java/astralis/command/impl
//astralis has it ithink
// figure out how 2 do custom color for commands
// no ai
// have fun david

public class ClientCommands extends Feature {
    public ClientCommands() {
        super("ClientCommands", "Enables dot commands for client", Feature.Category.Misc);
    }
    @EventHandler
    public void onChatSend(EventChatSend event) {
        String msg = event.getMessage();
        if (msg.length() < 2 || !msg.startsWith(".") || msg.charAt(1) == '.') return; // let "..." through
        event.cancel();
        onDotCommand(msg);
    }
    // bad port from kayasaka, which is a bad port from nebula

    public void onDotCommand(String command) {
        String[] args = command.substring(1).trim().split("\\s+");

        switch (args[0].toLowerCase()) {
            case "list":
                list();
                break;
            case "enable":
                setState(args, true);
                break;
            case "disable":
                setState(args, false);
                break;
            default:
                toggle(args[0]);
        }
    }

    private void list() {
        StringBuilder names = new StringBuilder();
        for (Feature m : Client.getInstance().getFeatman().getFeatures()) {
            if (!names.isEmpty()) names.append(", ");
            names.append(m.getName()).append(m.isEnabled() ? " [on]" : "");
        }
        print(names.toString());
    }

    private void setState(String[] args, boolean enabled) {
        Feature m = feature(args, 1, ".enable/.disable <feature>");
        if (m == null) return;
        if (m.isEnabled() != enabled) m.toggle();
        print(m.getName() + (enabled ? " enabled" : " disabled"));
    }

    private void toggle(String name) {
        Feature m = find(name);
        if (m == null) {
            print("unknown command: ." + name + " (list, enable, disable, settings, set, bind, or a feature name)");
            return;
        }
        m.toggle();
        print(m.getName() + (m.isEnabled() ? " enabled" : " disabled"));
    }
    private static Feature find(String name) {
        return Client.getInstance().getFeatman().getFeature(name);
    }

    private Feature feature(String[] args, int index, String usage) {
        if (args.length <= index) {
            print("usage: " + usage);
            return null;
        }
        Feature m = find(args[index]);
        if (m == null) print("feature not found: " + args[index]);
        return m;
    }

    private void print(String message) {
        mc.execute(() ->
                mc.gui.hud.getChat().addClientSystemMessage(
                        Component.literal("[euphoria] ").withStyle(ChatFormatting.AQUA)
                                .append(Component.literal(message).withStyle(ChatFormatting.WHITE))
                )
        );
    }
}