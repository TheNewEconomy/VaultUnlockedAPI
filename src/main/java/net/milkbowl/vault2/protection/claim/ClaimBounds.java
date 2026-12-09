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
 * Spatial geometry of a claim. Extents are inclusive block coordinates and may enclose irregular geometry.
 * 
 * @author creatorfromhell
 * @since 2.21
 */
public interface ClaimBounds {

  /**
   * Retrieves the world.
   * @return world identifier
   */
  String world();

  /**
   * Tests actual geometry membership.
   * @param locatable location to test
   * @return true if contained
   */
  boolean contains(final Locatable locatable);

  /**
   * Checks whether vertical bounds apply.
   * @return true if vertically bounded
   */
  boolean isThreeDimensional();

  /**
   * Retrieves a defensive copy of the minimum bounding corner.
   * @return optional minimum corner
   */
  Optional<Locatable> minimum();

  /**
   * Retrieves a defensive copy of the maximum bounding corner.
   * @return optional maximum corner
   */
  Optional<Locatable> maximum();

}
