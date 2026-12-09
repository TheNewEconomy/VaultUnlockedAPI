package net.milkbowl.vault2.protection.context;
/* This file is part of Vault.

    Vault is free software: you can redistribute it and/or modify
    it under the terms of the GNU Lesser General Public License as published by
    the Free Software Foundation, either version 3 of the License, or
    (at your option) any later version.

    Vault is distributed in the hope that it will be useful,
    but WITHOUT ANY WARRANTY; without even the implied warranty of
    MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
    GNU Lesser General Public License for more details.

    You should have received a copy of the GNU Lesser General Public License
    along with Vault.  If not, see <http://www.gnu.org/licenses/>.
 */


/**
 * Standard supplemental string metadata keys; never substitutes for typed request fields.
 * 
 * @author creatorfromhell
 * @since 2.21
 */
public final class ProtectionContextKeys {
  /**
   * Metadata key for block type.
   */
  public static final String BLOCK_TYPE = "block_type";

  /**
   * Metadata key for item type.
   */
  public static final String ITEM_TYPE = "item_type";

  /**
   * Metadata key for entity type.
   */
  public static final String ENTITY_TYPE = "entity_type";

  /**
   * Metadata key for damage type.
   */
  public static final String DAMAGE_TYPE = "damage_type";

  /**
   * Metadata key for cause.
   */
  public static final String CAUSE = "cause";

  /**
   * Metadata key for hand.
   */
  public static final String HAND = "hand";

  /**
   * Metadata key for plugin.
   */
  public static final String PLUGIN = "plugin";

  /**
   * Metadata key for interaction type.
   */
  public static final String INTERACTION_TYPE = "interaction_type";

  private ProtectionContextKeys() {
  }
}
