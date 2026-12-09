package net.milkbowl.vault2.protection.actor;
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
import net.milkbowl.vault2.helper.subject.SubjectType;

/**
 * Immutable description of an actor. Locations are defensively copied.
 * 
 * @author creatorfromhell
 * @since 2.21
 */
public final class ProtectionActor {

  private final ProtectionActorType type;
  private final Subject subject;
  private final UUID identifier;
  private final Locatable location;
  private final String sourceType;

  /**
   * Creates an actor.
   * @param type actor kind
   * @param subject optional subject, or null
   * @param identifier optional entity UUID, or null
   * @param location optional location, or null
   * @param sourceType optional native source key, or null
   */
  public ProtectionActor(final ProtectionActorType type, final Subject subject, final UUID identifier, final Locatable location, final String sourceType) {

    this.type = Objects.requireNonNull(type);
    this.subject = subject;
    this.identifier = identifier;
    this.location = copy(location);
    this.sourceType = sourceType;
  }

  /**
   * Creates an actor from an existing subject.
   * @param subject subject to represent
   * @return actor
   */
  public static ProtectionActor of(final Subject subject) {

    Objects.requireNonNull(subject);
    final boolean player = (subject.type() == SubjectType.PLAYER);
    return new ProtectionActor((player)? ProtectionActorType.PLAYER : ProtectionActorType.GROUP, subject, (player)? subject.asUUID() : null, null, null);
  }

  /**
   * Retrieves the type.
   * @return actor type
   */
  public ProtectionActorType type() {
    return type;
  }

  /**
   * Retrieves the subject.
   * @return actor subject
   */
  public Optional<Subject> subject() {
    return Optional.ofNullable(subject);
  }

  /**
   * Retrieves the identifier.
   * @return actor identifier
   */
  public Optional<UUID> identifier() {
    return Optional.ofNullable(identifier);
  }

  /**
   * Retrieves the location.
   * @return actor location
   */
  public Optional<Locatable> location() {
    return Optional.ofNullable(copy(location));
  }

  /**
   * Retrieves the sourceType.
   * @return actor sourceType
   */
  public Optional<String> sourceType() {
    return Optional.ofNullable(sourceType);
  }

  private static Locatable copy(final Locatable value) {
    return (value == null)? null : new Locatable(value.world(), value.x(), value.y(), value.z(), value.pitch(), value.yaw());
  }
}
