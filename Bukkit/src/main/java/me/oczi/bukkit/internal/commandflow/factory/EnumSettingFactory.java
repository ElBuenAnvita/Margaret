package me.oczi.bukkit.internal.commandflow.factory;

import team.unnamed.commandflow.annotated.part.PartFactory;
import team.unnamed.commandflow.part.CommandPart;
import me.oczi.bukkit.internal.commandflow.parts.EnumSettingPart;

import java.lang.annotation.Annotation;
import java.util.List;

public class EnumSettingFactory implements PartFactory {
  @Override
  public CommandPart createPart(String name,
                                List<? extends Annotation> list) {
    return new EnumSettingPart(name);
  }
}
