package me.oczi.bukkit.internal.commandflow;

import team.unnamed.commandflow.CommandManager;
import team.unnamed.commandflow.command.Command;
import team.unnamed.commandflow.translator.Translator;

import java.util.Map;
import java.util.Set;

public interface CommandFlow {

  void init();

  Translator getTranslator();

  CommandManager getCommandManager();

  Set<Command> getSubCommandsOf(String commandName);

  Map<String, Set<Command>> getMapCommand();
}
