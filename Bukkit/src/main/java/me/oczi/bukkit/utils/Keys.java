package me.oczi.bukkit.utils;

import team.unnamed.commandflow.annotated.annotation.Sender;
import team.unnamed.commandflow.annotated.part.Key;

import java.lang.reflect.Type;

public interface Keys {

  static Key senderOf(Type type) {
    return new Key(type, Sender.class);
  }
}
