package com.gem.persistentparameter;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.Arrays;
import org.junit.jupiter.api.Test;

class PersistentChoiceParameterDefinitionTest
{
  @Test
  void preservesTrailingEmptyChoiceAfterDefault()
  {
    PersistentChoiceParameterDefinition parameter =
        new PersistentChoiceParameterDefinition("suffix", "-SNAPSHOT\n", false, null);

    assertEquals(Arrays.asList("-SNAPSHOT", ""), parameter.getChoices());
    assertEquals("-SNAPSHOT\n", parameter.getChoicesText());
    assertEquals("", parameter.createValue("").getValue());
  }

  @Test
  void preservesBlankLinesWhenBindingWindowsChoices()
  {
    PersistentChoiceParameterDefinition parameter =
        new PersistentChoiceParameterDefinition("suffix", null);
    parameter.setChoices("\r\nrelease\r\n\r\n");

    assertEquals(Arrays.asList("", "release", "", ""), parameter.getChoices());
    assertEquals("\nrelease\n\n", parameter.getChoicesText());
  }

  @Test
  void doesNotAddAnUnconfiguredEmptyChoice()
  {
    PersistentChoiceParameterDefinition parameter =
        new PersistentChoiceParameterDefinition("suffix", "release\n-SNAPSHOT", false, null);

    assertThrows(IllegalArgumentException.class, () -> parameter.createValue(""));
    assertFalse(PersistentChoiceParameterDefinition.areValidChoices("\r\n"));
  }
}
