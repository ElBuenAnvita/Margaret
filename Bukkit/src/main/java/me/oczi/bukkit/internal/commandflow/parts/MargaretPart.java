package me.oczi.bukkit.internal.commandflow.parts;

import team.unnamed.commandflow.CommandContext;
import team.unnamed.commandflow.part.ArgumentPart;
import team.unnamed.commandflow.stack.ArgumentStack;

import java.util.Collections;
import java.util.List;

public interface MargaretPart extends ArgumentPart {

  default boolean isOptional() {
    return false;
  }

  default boolean isComponent(){
    return false;
  }

  @Override
  default List<String> getSuggestions(CommandContext commandContext, ArgumentStack stack) {
    if (!isComponent()) {
      if (stack.hasNext()) {
        stack.next();
      }
    }
    return Collections.emptyList();
  }
}
