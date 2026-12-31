package me.oczi.bukkit.internal.commandflow.components;

import org.bukkit.command.CommandSender;
import org.bukkit.plugin.Plugin;
import team.unnamed.commandflow.Namespace;
import team.unnamed.commandflow.bukkit.BukkitCommandManager;
import team.unnamed.commandflow.bukkit.BukkitCommonConstants;
import team.unnamed.commandflow.bukkit.PluginBukkitCommandWrapper;
import team.unnamed.commandflow.command.Command;
import team.unnamed.commandflow.exception.CommandException;
import team.unnamed.commandflow.translator.Translator;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class MargaretCommandWrapper extends PluginBukkitCommandWrapper {
  public static final String ARGUMENT_LINE_NAMESPACE = "MARGARET_ARGUMENT_LINE";

  public MargaretCommandWrapper(Command command,
                                BukkitCommandManager dispatcher,
                                Translator translator,
                                Plugin plugin) {
    super(command, dispatcher, translator, plugin);
  }

  @Override
  public boolean execute(CommandSender commandSender, String label, String[] args) {
    List<String> argumentLine = new ArrayList<>();
    argumentLine.add(getLabel());
    argumentLine.addAll(Arrays.asList(args));

    Namespace namespace = Namespace.create();
    namespace.setObject(CommandSender.class, BukkitCommonConstants.SENDER_NAMESPACE, commandSender);
    namespace.setObject(String.class, "label", label);
    namespace.setObject(List.class, ARGUMENT_LINE_NAMESPACE, argumentLine);

    try {
      return commandManager.execute(namespace, argumentLine);
    } catch (CommandException e) {
      Throwable exceptionToSend = e;
      Throwable cause = e.getCause();
      if (cause instanceof org.bukkit.command.CommandException) {
        throw (org.bukkit.command.CommandException) cause;
      }
      if (cause != null) {
        exceptionToSend = cause;
      }
      throw new org.bukkit.command.CommandException(
          "An unexpected exception occurred while executing the command " + label,
          exceptionToSend);
    }
  }
}
