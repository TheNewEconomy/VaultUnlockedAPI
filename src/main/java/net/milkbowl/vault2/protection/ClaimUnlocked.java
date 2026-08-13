package net.milkbowl.vault2.protection;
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

import net.milkbowl.vault2.helper.Locatable;

import java.util.Optional;

/**
 * ClaimUnlocked
 *
 * @author creatorfromhell
 * @since 2.21
 */
public interface ClaimUnlocked {

  /**
   * Determines whether a claim is associated with the specified location.
   *
   * @param locatable the location to check for an associated claim; must not be null.
   * @return true if a claim exists for the specified location, false otherwise.
   */
  boolean hasClaim(final Locatable locatable);

  /**
   * Retrieves the name of the claim associated with this instance, if available.
   *
   * @return an Optional containing the claim name if present; otherwise, an empty Optional.
   */
  Optional<String> getClaimName();
}