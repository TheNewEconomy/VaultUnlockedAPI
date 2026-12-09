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

import java.util.*;
import net.milkbowl.vault2.helper.Locatable;
import net.milkbowl.vault2.helper.subject.Subject;
import net.milkbowl.vault2.helper.context.*;
import net.milkbowl.vault2.protection.ProtectionAction;
import net.milkbowl.vault2.protection.actor.ProtectionActor;

/**
 * Immutable protection request. The primary location is the target location; affected locations are additional targets.
 * 
 * @author creatorfromhell
 * @since 2.21
 */
public final class ProtectionContext {

  private final ProtectionAction action;
  private final ProtectionActor actor;
  private final Locatable location;
  private final Locatable source;
  private final ProtectionActor target;
  private final List<Locatable> affectedLocations;
  private final Context context;

  /**
   * Creates a request with defensive copies.
   * @param action operation
   * @param actor initiating actor
   * @param location primary target location
   * @param source optional source location, or null
   * @param target optional target actor, or null
   * @param affectedLocations additional target locations
   * @param context supplemental metadata
   * @throws IllegalArgumentException if context and target worlds differ
   */
  public ProtectionContext(final ProtectionAction action, final ProtectionActor actor, final Locatable location, final Locatable source, final ProtectionActor target, final Collection<Locatable> affectedLocations, final Context context) {

    this.action = Objects.requireNonNull(action);
    this.actor = Objects.requireNonNull(actor);
    this.location = copy(Objects.requireNonNull(location));
    this.source = copy(source);
    this.target = target;
    this.affectedLocations = new ArrayList<>();
    for(final Locatable affected : Objects.requireNonNull(affectedLocations)) {

      this.affectedLocations.add(copy(Objects.requireNonNull(affected)));
    }

    this.context = new Context(Objects.requireNonNull(context).asMap(), context.lookupMode());
    if(this.context.world().isPresent() && !this.context.world().get().equals(this.location.world())) {

      throw new IllegalArgumentException("Context world differs from target world");
    }
    this.context.asMap().put(ContextKeys.WORLD, this.location.world());
  }

  /**
   * Creates a simple subject-based request.
   * @param subject initiating subject
   * @param location target location
   * @param action operation
   * @return request
   */
  public static ProtectionContext of(final Subject subject, final Locatable location, final ProtectionAction action) {

    return new ProtectionContext(action, ProtectionActor.of(subject), location, null, null, Collections.emptyList(), new Context(location.world(), LookupMode.EXACT));
  }

  /**
   * Retrieves the action.
   * @return request action
   */
  public ProtectionAction action() {
    return action;
  }

  /**
   * Retrieves the actor.
   * @return request actor
   */
  public ProtectionActor actor() {
    return actor;
  }

  /**
   * Retrieves the location.
   * @return request location
   */
  public Locatable location() {
    return copy(location);
  }

  /**
   * Retrieves the source.
   * @return request source
   */
  public Optional<Locatable> source() {
    return Optional.ofNullable(copy(source));
  }

  /**
   * Retrieves the target.
   * @return request target
   */
  public Optional<ProtectionActor> target() {
    return Optional.ofNullable(target);
  }

  /**
   * Retrieves the context.
   * @return request context
   */
  public Context context() {
    return new Context(context.asMap(), context.lookupMode());
  }

  /**
   * Retrieves additional targets as defensive copies.
   * @return unmodifiable list of copied locations
   */
  public List<Locatable> affectedLocations() {

    final List<Locatable> result = new ArrayList<>();
    for(final Locatable affected : affectedLocations) {
      result.add(copy(affected));
    }
    return Collections.unmodifiableList(result);
  }

  private static Locatable copy(final Locatable value) {

    if(value == null) {
      return null;
    }

    Objects.requireNonNull(value.world());

    if(!Double.isFinite(value.x()) || !Double.isFinite(value.y()) || !Double.isFinite(value.z())) {

      throw new IllegalArgumentException("Non-finite coordinates");
    }
    return new Locatable(value.world(), value.x(), value.y(), value.z(), value.pitch(), value.yaw());
  }
}
