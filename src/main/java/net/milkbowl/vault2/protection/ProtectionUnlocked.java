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

import java.util.*;
import net.milkbowl.vault2.helper.Locatable;
import net.milkbowl.vault2.helper.subject.Subject;
import net.milkbowl.vault2.helper.context.*;
import net.milkbowl.vault2.protection.actor.ProtectionActor;
import net.milkbowl.vault2.protection.context.ProtectionContext;

/**
 * Provider contract for non-mutating protection evaluation. No asynchronous safety is implied.
 * 
 * @author creatorfromhell
 * @since 2.21
 */
public interface ProtectionUnlocked {

  /**
   * Checks provider availability.
   * @return true if enabled
   */
  boolean isEnabled();

  /**
   * Retrieves provider identity.
   * @return stable provider name
   */
  String getName();

  /**
   * Lists supported actions; support may still depend on request context.
   * @return supported actions
   */
  Set<ProtectionAction> supportedActions();

  /**
   * Lists optional capabilities.
   * @return supported capabilities
   */
  default Set<ProtectionCapability> capabilities() {
    if (!supportsClaim()) {
      return Collections.emptySet();
    }
    return Collections.singleton(ProtectionCapability.CLAIMS);
  }

  /**
   * Checks action support.
   * @param action operation
   * @return true if supported
   */
  default boolean supports(final ProtectionAction action) {
    return supportedActions().contains(action);
  }

  /**
   * Retrieves optional claim service.
   * @return claim service if available
   */
  default Optional<ClaimUnlocked> claim() {
    return Optional.empty();
  }

  /**
   * Checks claim discovery availability.
   * @return true if available
   */
  default boolean supportsClaim() {
    return claim().isPresent();
  }

  /**
   * Evaluates without performing the action. Providers must honor all affected locations or return unsupported. Call on the platform thread required by the provider.
   * @param context complete request
   * @return non-null response
   */
  ProtectionResponse check(final ProtectionContext context);

  /**
   * Evaluates a simple subject action.
   * @param subject actor
   * @param locatable target location
   * @param action operation
   * @return response
   */
  default ProtectionResponse check(final Subject subject, final Locatable locatable, final ProtectionAction action) {
    return check(ProtectionContext.of(subject, locatable, action));
  }

  /**
   * Checks explicit permission for build.
   * @param subject actor
   * @param locatable target location
   * @return true only for explicit allowance
   */
  default boolean canBuild(final Subject subject, final Locatable locatable) {
    return check(subject, locatable, ProtectionAction.BUILD).allowed();
  }

  /**
   * Checks explicit permission using a player UUID.
   * @param subject player UUID
   * @param locatable target location
   * @return true only for explicit allowance
   */
  default boolean canBuild(final UUID subject, final Locatable locatable) {
    return canBuild(Subject.player(subject, subject.toString()), locatable);
  }

  /**
   * Checks explicit permission for block_break.
   * @param subject actor
   * @param locatable target location
   * @return true only for explicit allowance
   */
  default boolean canBreak(final Subject subject, final Locatable locatable) {
    return check(subject, locatable, ProtectionAction.BLOCK_BREAK).allowed();
  }

  /**
   * Checks explicit permission using a player UUID.
   * @param subject player UUID
   * @param locatable target location
   * @return true only for explicit allowance
   */
  default boolean canBreak(final UUID subject, final Locatable locatable) {
    return canBreak(Subject.player(subject, subject.toString()), locatable);
  }

  /**
   * Checks explicit permission for interact.
   * @param subject actor
   * @param locatable target location
   * @return true only for explicit allowance
   */
  default boolean canInteract(final Subject subject, final Locatable locatable) {
    return check(subject, locatable, ProtectionAction.INTERACT).allowed();
  }

  /**
   * Checks explicit permission using a player UUID.
   * @param subject player UUID
   * @param locatable target location
   * @return true only for explicit allowance
   */
  default boolean canInteract(final UUID subject, final Locatable locatable) {
    return canInteract(Subject.player(subject, subject.toString()), locatable);
  }

  /**
   * Checks explicit permission for use.
   * @param subject actor
   * @param locatable target location
   * @return true only for explicit allowance
   */
  default boolean canUse(final Subject subject, final Locatable locatable) {
    return check(subject, locatable, ProtectionAction.USE).allowed();
  }

  /**
   * Checks explicit permission using a player UUID.
   * @param subject player UUID
   * @param locatable target location
   * @return true only for explicit allowance
   */
  default boolean canUse(final UUID subject, final Locatable locatable) {
    return canUse(Subject.player(subject, subject.toString()), locatable);
  }

  /**
   * Checks explicit permission against a target at its location.
   * @param subject initiating subject
   * @param target target actor
   * @param locatable target location
   * @return true only for explicit allowance
   */
  default boolean canPvp(final Subject subject, final ProtectionActor target, final Locatable locatable) {
    return check(new ProtectionContext(ProtectionAction.PVP, ProtectionActor.of(subject), locatable, null, target, Collections.emptyList(), new Context(locatable.world(), LookupMode.EXACT))).allowed();
  }

  /**
   * Legacy location-free check; fails closed unless a provider overrides it with safe location resolution.
   * @param subject actor UUID
   * @param target target UUID
   * @return false by default
   */
  @Deprecated
  default boolean canPvp(final UUID subject, final UUID target) {
    return false;
  }

  /**
   * Checks explicit permission against a target at its location.
   * @param subject initiating subject
   * @param target target actor
   * @param locatable target location
   * @return true only for explicit allowance
   */
  default boolean canDamage(final Subject subject, final ProtectionActor target, final Locatable locatable) {
    return check(new ProtectionContext(ProtectionAction.ENTITY_DAMAGE, ProtectionActor.of(subject), locatable, null, target, Collections.emptyList(), new Context(locatable.world(), LookupMode.EXACT))).allowed();
  }

  /**
   * Legacy location-free check; fails closed unless a provider overrides it with safe location resolution.
   * @param subject actor UUID
   * @param target target UUID
   * @return false by default
   */
  @Deprecated
  default boolean canDamage(final UUID subject, final UUID target) {
    return false;
  }

}
