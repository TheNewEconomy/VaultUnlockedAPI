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
import org.jetbrains.annotations.NotNull;

import java.util.Optional;
import java.util.UUID;

/**
 * ProtectionUnlocked
 *
 * @author creatorfromhell
 * @since 2.21
 */
public interface ProtectionUnlocked {

  /**
   * Checks if the protection feature is enabled.
   *
   * @return true if the protection is enabled, false otherwise.
   */
  boolean isEnabled();


  /**
   * Retrieves the name associated with this instance.
   *
   * @return a non-null String representing the name.
   */
  @NotNull
  String getName();

  /**
   * Determines if the claim feature is supported.
   *
   * @return true if claim functionality is supported; false otherwise.
   */
  boolean supportsClaim();

  /**
   * Attempts to retrieve a claim associated with this instance, if supported.
   *
   * @return an Optional containing the ClaimUnlocked instance if available; otherwise, an empty Optional.
   */
  Optional<ClaimUnlocked> claim();

  boolean canInteract(final UUID subject, final Locatable locatable);

  boolean canBuild(final UUID subject, final Locatable locatable);

  boolean canBreak(final UUID subject, final Locatable locatable);

  boolean canUse(final UUID subject, final Locatable locatable);

  boolean canPvp(final UUID subject, final UUID target);

  boolean canDamage(final UUID subject, final UUID target);
}