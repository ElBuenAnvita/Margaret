package me.oczi.bukkit.internal.commandflow.components;

import com.google.common.base.CaseFormat;
import me.oczi.bukkit.utils.Commands;
import me.oczi.bukkit.utils.MessageUtils;
import me.oczi.bukkit.utils.Messages;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.TextComponent;
import team.unnamed.commandflow.CommandContext;
import team.unnamed.commandflow.command.Command;
import team.unnamed.commandflow.usage.UsageBuilder;

import java.util.Arrays;

public class MargaretUsageBuilder implements UsageBuilder {

  @Override
  public Component getUsage(CommandContext commandContext) {
    Command command = commandContext.getCommand();

    String label = String.join(
        " ",
        commandContext.getLabels());

    String labelComponent = MessageUtils
        .getMessageTranslated(Messages.USAGE_ENTRY, true);
    Component partComponents = command
        .getPart().getLineRepresentation();
    Component description = Commands.getTranslatedDescription(command);

    if (partComponents == null) {
      partComponents = Component.empty();
    }
    if (MessageUtils.isNullOrEmpty(description)) {
      description = MessageUtils.messageOf(Messages.UNKNOWN_DESC);
    }
    TextComponent component = Component.text()
        .content(label)
        .append(Component.text(" "))
        .append(formatPart(partComponents))
        .build();
    return MessageUtils.composeComponent(labelComponent,
        Arrays.asList(component, description),
        false);
  }

  private Component formatPart(Component component) {
    if (MessageUtils.componentIsEmpty(component)) {
      return component;
    }
    String[] parts = MessageUtils.toLegacy(component).split("<");
    TextComponent.Builder builder = Component.text();
    for (int i = 0; i < parts.length; i++) {
      String part = parts[i];
      if (i > 0) {
        part = "<" + part;
      }
      builder.append(
          MessageUtils.fromLegacy(
              CaseFormat.LOWER_CAMEL.to(
                  CaseFormat.LOWER_HYPHEN, part)));
    }
    return builder.build();
  }
}
