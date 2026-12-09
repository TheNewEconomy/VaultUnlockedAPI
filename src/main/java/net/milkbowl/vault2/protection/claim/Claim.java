package net.milkbowl.vault2.protection.claim;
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

import java.util.*;
import net.milkbowl.vault2.helper.Locatable;
import net.milkbowl.vault2.helper.subject.Subject;

/**
 * Read-only claim view. Identifiers must be unique within the provider, including across worlds.
 * 
 * @author creatorfromhell
 * @since 2.21
 */
public interface Claim {

  /**
   * Retrieves the identifier.
   * @return identifier value
   */
  String identifier();

  /**
   * Retrieves the provider.
   * @return provider value
   */
  String provider();

  /**
   * Retrieves the name.
   * @return name value
   */
  Optional<String> name();

  /**
   * Retrieves the world.
   * @return world value
   */
  String world();

  /**
   * Retrieves the type.
   * @return type value
   */
  ClaimType type();

  /**
   * Retrieves owners; collections and maps must be read-only snapshots.
   * @return owners value
   */
  Collection<Subject> owners();

  /**
   * Retrieves members; collections and maps must be read-only snapshots.
   * @return members value
   */
  Collection<ClaimMember> members();

  /**
   * Retrieves the bounds.
   * @return bounds value
   */
  Optional<ClaimBounds> bounds();

  /**
   * Retrieves the parentIdentifier.
   * @return parentIdentifier value
   */
  Optional<String> parentIdentifier();

  /**
   * Retrieves the priority.
   * @return priority value
   */
  OptionalInt priority();

  /**
   * Retrieves metadata; collections and maps must be read-only snapshots.
   * @return metadata value
   */
  Map<String, String> metadata();

  /**
   * Tests actual territory membership, not merely its bounding box.
   * @param locatable location to test
   * @return true if contained
   */
  boolean contains(final Locatable locatable);

}
