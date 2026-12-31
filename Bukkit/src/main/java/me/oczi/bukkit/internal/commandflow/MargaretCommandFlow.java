package me.oczi.bukkit.internal.commandflow;

import me.oczi.bukkit.PluginCore;
import me.oczi.bukkit.commands.CommandMain;
import me.oczi.bukkit.internal.commandflow.components.MargaretCommandManager;
import me.oczi.bukkit.internal.commandflow.components.MargaretModule;
import me.oczi.bukkit.internal.commandflow.components.MargaretTranslator;
import me.oczi.bukkit.internal.commandflow.components.MargaretUsageBuilder;
import me.oczi.bukkit.internal.commandflow.parts.SingletonPart;
import me.oczi.bukkit.utils.Commands;
import org.bukkit.plugin.java.JavaPlugin;
import team.unnamed.commandflow.CommandManager;
import team.unnamed.commandflow.annotated.AnnotatedCommandTreeBuilder;
import team.unnamed.commandflow.annotated.part.PartInjector;
import team.unnamed.commandflow.command.Command;
import team.unnamed.commandflow.translator.Translator;

import java.util.Map;
import java.util.Set;

import static com.google.common.base.Preconditions.checkNotNull;

public class MargaretCommandFlow implements CommandFlow {
  private Map<String, Set<Command>> mapCommand;

  private final CommandManager commandManager;
  private final PartInjector injector;
  private final Translator translator;

  public MargaretCommandFlow(PluginCore core,
                             JavaPlugin plugin) {
    this.translator = new MargaretTranslator();
    this.commandManager = new MargaretCommandManager(plugin);
    this.commandManager.setUsageBuilder(new MargaretUsageBuilder());
    this.commandManager.setTranslator(translator);
    this.injector = MargaretModule.newInjector(core);
  }

  @Override
  public void init() {
    // Bind itself
    this.injector.bindPart(
        CommandFlow.class,
        SingletonPart.of(this));
    AnnotatedCommandTreeBuilder builder = AnnotatedCommandTreeBuilder
        .create(injector);
    this.commandManager.registerCommands(
        builder.fromClass(new CommandMain()));
    Command margaretCommand = commandManager
        .getCommand("margaret").orElse(null);
    this.mapCommand = Commands.getDeepSubCommandsOf(
        checkNotNull(margaretCommand,
            "Main command is null (Bad initialization?)"));
  }

  @Override
  public Translator getTranslator() {
    return translator;
  }

  @Override
  public CommandManager getCommandManager() {
    return commandManager;
  }

  @Override
  public Set<Command> getSubCommandsOf(String commandName) {
    return mapCommand.get(commandName.toLowerCase());
  }

  @Override
  public Map<String, Set<Command>> getMapCommand() {
    return mapCommand;
  }
}
