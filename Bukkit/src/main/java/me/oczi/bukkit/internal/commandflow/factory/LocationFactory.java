package me.oczi.bukkit.internal.commandflow.factory;

import team.unnamed.commandflow.annotated.annotation.OptArg;
import team.unnamed.commandflow.annotated.part.PartFactory;
import team.unnamed.commandflow.part.CommandPart;
import me.oczi.bukkit.internal.commandflow.parts.LocationPart;
import me.oczi.common.utils.CommonsUtils;

import java.lang.annotation.Annotation;
import java.util.List;

public class LocationFactory implements PartFactory {

  @Override
  public CommandPart createPart(String s, List<? extends Annotation> list) {
    boolean optional = CommonsUtils.findAnnotation(list, OptArg.class);
    return new LocationPart(s, optional);
  }
}
