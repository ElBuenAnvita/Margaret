package me.oczi.bukkit.internal.commandflow.parts;

import team.unnamed.commandflow.CommandContext;
import team.unnamed.commandflow.exception.ArgumentParseException;
import team.unnamed.commandflow.stack.ArgumentStack;
import me.oczi.bukkit.other.exceptions.ConditionException;
import me.oczi.bukkit.utils.Commands;
import me.oczi.bukkit.utils.Messages;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

import java.lang.reflect.Type;
import java.util.Collections;
import java.util.List;

public class LocationSenderPart extends MargaretAbstractPart {

  public LocationSenderPart(@NotNull String name, boolean optional) {
    super(true, name, optional);
  }

  @Override
  public List<?> parseValue(CommandContext context, ArgumentStack stack) throws ArgumentParseException {
    Player player = Commands.toPlayer(context);
    if (player == null) {
      throw ConditionException
          .newException(Messages.ONLY_PLAYER);
    }
    return Collections.singletonList(player.getLocation());
  }

    public Type getType() {
    return Location.class;
  }
}
