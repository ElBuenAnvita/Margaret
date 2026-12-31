package me.oczi.bukkit.internal.commandflow.components;

import me.oczi.bukkit.utils.Commands;
import me.oczi.bukkit.utils.MessageUtils;
import net.kyori.adventure.text.Component;
import org.bukkit.command.CommandSender;
import org.bukkit.plugin.Plugin;
import team.unnamed.commandflow.Namespace;
import team.unnamed.commandflow.bukkit.BukkitCommandWrapper;
import team.unnamed.commandflow.bukkit.BukkitCommonConstants;
import team.unnamed.commandflow.bukkit.BukkitMapCommandManager;
import team.unnamed.commandflow.command.Command;
import team.unnamed.commandflow.exception.ArgumentParseException;
import team.unnamed.commandflow.exception.CommandException;
import team.unnamed.commandflow.exception.CommandUsage;
import team.unnamed.commandflow.exception.InvalidSubCommandException;
import team.unnamed.commandflow.exception.NoMoreArgumentsException;
import team.unnamed.commandflow.exception.NoPermissionsException;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class MargaretCommandManager extends BukkitMapCommandManager {

  public MargaretCommandManager(Plugin plugin) {
    super(plugin);
    setMessageSender(MessageUtils::sendMessage);
    configureErrorHandlers();
  }

  private void configureErrorHandlers() {
    getErrorHandler().addExceptionHandler(CommandUsage.class, (namespace, ex) -> {
      CommandSender sender = namespace.getObject(
          CommandSender.class, BukkitCommonConstants.SENDER_NAMESPACE);
      if (ex.getCause() instanceof ArgumentParseException) {
        sendFormattedError((ArgumentParseException) ex.getCause(), sender, namespace);
        return true;
      }

      sendFormattedError(ex, sender, namespace);

      @SuppressWarnings("unchecked")
      List<String> argumentLine = namespace.getObject(
          List.class, MargaretCommandWrapper.ARGUMENT_LINE_NAMESPACE);
      List<String> suggestions = new ArrayList<>();
      if (argumentLine != null) {
        try {
          List<String> found = getSuggestions(namespace, argumentLine);
          if (found != null) {
            suggestions.addAll(found);
          }
        } catch (NoMoreArgumentsException ignored) {
        }
      }

      List<String> executionPath = getExecutionPathFromUsage(ex);
      Commands.composeHelpCommand(
          sender,
          ex.getCommand(),
          executionPath,
          suggestions);
      return true;
    });

    getErrorHandler().addExceptionHandler(InvalidSubCommandException.class, (namespace, ex) -> {
      CommandSender sender = namespace.getObject(
          CommandSender.class, BukkitCommonConstants.SENDER_NAMESPACE);
      sendFormattedError(ex, sender, namespace);
      return true;
    });

    getErrorHandler().addExceptionHandler(ArgumentParseException.class, (namespace, ex) -> {
      CommandSender sender = namespace.getObject(
          CommandSender.class, BukkitCommonConstants.SENDER_NAMESPACE);
      sendFormattedError(ex, sender, namespace);
      return true;
    });

    getErrorHandler().addExceptionHandler(NoMoreArgumentsException.class, (namespace, ex) -> {
      CommandSender sender = namespace.getObject(
          CommandSender.class, BukkitCommonConstants.SENDER_NAMESPACE);
      sendFormattedError(ex, sender, namespace);
      return true;
    });

    getErrorHandler().addExceptionHandler(NoPermissionsException.class, (namespace, ex) -> {
      CommandSender sender = namespace.getObject(
          CommandSender.class, BukkitCommonConstants.SENDER_NAMESPACE);
      String permission = ex.getCommand() != null ? ex.getCommand().getPermission() : "";
      sendFormattedError(ex, sender, namespace, permission);
      return true;
    });

    getErrorHandler().addExceptionHandler(CommandException.class, (namespace, ex) -> {
      CommandSender sender = namespace.getObject(
          CommandSender.class, BukkitCommonConstants.SENDER_NAMESPACE);
      CommandException exceptionToSend = ex;
      if (ex.getCause() instanceof CommandException) {
        exceptionToSend = (CommandException) ex.getCause();
      }
      sendFormattedError(exceptionToSend, sender, namespace);
      String label = namespace.getObject(String.class, "label");
      throw new org.bukkit.command.CommandException(
          "An unexpected exception occurred while executing the command " + label,
          exceptionToSend);
    });
  }

  private void sendFormattedError(CommandException exception,
                                  CommandSender sender,
                                  Namespace namespace,
                                  Object... objects) {
    if (sender == null) {
      return;
    }
    Component component = exception.getMessageComponent();
    if (component == null) {
      return;
    }
    Component translated = getTranslator().translate(component, namespace);
    MessageUtils.compose(sender, translated, true, objects);
  }

  private List<String> getExecutionPathFromUsage(CommandUsage usage) {
    Component messageComponent = usage.getMessageComponent();
    if (messageComponent == null) {
      return Collections.emptyList();
    }
    String message = MessageUtils.toLegacy(messageComponent);
    int commandSlash = message.indexOf('/');
    if (commandSlash == -1) {
      return Collections.emptyList();
    }
    int start = commandSlash + 1;
    int argStart = message.indexOf(" <", start);
    if (argStart == -1) {
      argStart = message.indexOf(" [", start);
    }
    if (argStart == -1) {
      argStart = message.indexOf(" -", start);
    }
    if (argStart == -1) {
      argStart = message.length();
    }
    String path = message.substring(start, argStart).trim();
    return path.isEmpty()
        ? Collections.emptyList()
        : Arrays.asList(path.split(" "));
  }

  @Override
  protected void _register(Command command) {
    BukkitCommandWrapper bukkitCommand = new MargaretCommandWrapper(
        command, this, getTranslator(), plugin);

    for (String alias : command.getAliases()) {
      registerCommand(fallbackPrefix + ":" + alias, command);
    }

    registerCommand(fallbackPrefix + ":" + command.getName(), command);

    wrapperMap.put(command.getName(), bukkitCommand);
    bukkitCommandMap.register(fallbackPrefix, bukkitCommand);
  }
}
