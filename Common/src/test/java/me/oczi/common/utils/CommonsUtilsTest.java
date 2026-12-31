package me.oczi.common.utils;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CommonsUtilsTest {

  @Test
  void capitalizeHandlesNullEmptyAndWords() {
    assertNull(CommonsUtils.capitalize(null));
    assertEquals("", CommonsUtils.capitalize(""));
    assertEquals("Margaret", CommonsUtils.capitalize("margaret"));
    assertEquals("Diamond sword", CommonsUtils.capitalize("diamond sword"));
  }

  @Test
  void formatPlaceholderReplacesIndexedArguments() {
    assertEquals("Hello Steve and Alex",
        CommonsUtils.formatPlaceholder("Hello {0} and {1}", "Steve", "Alex"));
  }

  @Test
  void emptyArrayConstantsAreEmpty() {
    assertEquals(0, CommonsUtils.EMPTY_OBJECT_ARRAY.length);
    assertEquals(0, CommonsUtils.EMPTY_STRING_ARRAY.length);
  }
}
