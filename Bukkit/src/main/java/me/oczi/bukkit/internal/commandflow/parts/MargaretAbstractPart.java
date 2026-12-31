package me.oczi.bukkit.internal.commandflow.parts;

import net.kyori.adventure.text.Component;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import team.unnamed.commandflow.CommandContext;
import team.unnamed.commandflow.exception.ArgumentParseException;
import team.unnamed.commandflow.part.CommandPart;
import team.unnamed.commandflow.stack.ArgumentStack;

import java.util.List;

public abstract class MargaretAbstractPart
    implements MargaretPart {
  protected final boolean component;
  protected final String name;
  protected final boolean optional;

  protected MargaretAbstractPart(boolean component,
                                 @NotNull String name,
                                 boolean optional) {
    this.component = component;
    this.name = name;
    this.optional = optional;
  }

  @Override
  public @Nullable Component getLineRepresentation() {
    return component
        ? null
        : Component.text("<" + name + ">");
  }

  protected String nextIfPresent(ArgumentStack stack) {
    return stack.hasNext() ? stack.next() : "";
  }

  @Override
  public String getName() {
    return name;
  }

  @Override
  public boolean isOptional() {
    return optional;
  }

  @Override
  public boolean isComponent() {
    return component;
  }

  @Override
  public List<?> parseValue(CommandContext context,
                            ArgumentStack stack,
                            CommandPart caller)
      throws ArgumentParseException {
    return parseValue(context, stack);
  }

  public abstract List<?> parseValue(CommandContext context,
                                     ArgumentStack stack)
      throws ArgumentParseException;
}
