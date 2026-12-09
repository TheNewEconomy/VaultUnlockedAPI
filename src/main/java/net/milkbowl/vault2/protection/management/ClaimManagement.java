package net.milkbowl.vault2.protection.management;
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
import net.milkbowl.vault2.protection.claim.*;

/**
 * Optional mutation service. Implementations must enforce native authorization, limits and costs for the initiating actor. Unsupported operations must return UNSUPPORTED.
 * 
 * @author creatorfromhell
 * @since 2.21
 */
public interface ClaimManagement {

  /**
   * Lists supported mutations.
   * @return supported operations
   */
  Set<ClaimOperation> supportedOperations();

  /**
   * Creates a claim.
   * @param actor initiating subject
   * @param bounds requested geometry
   * @param owner requested owner
   * @param name requested name, or null
   * @return mutation response
   */
  ClaimResponse create(final Subject actor, final ClaimBounds bounds, final Subject owner, final String name);

  /**
   * Deletes a claim.
   * @param actor initiating subject
   * @param identifier claim identifier
   * @return mutation response
   */
  ClaimResponse delete(final Subject actor, final String identifier);

  /**
   * Resizes a claim.
   * @param actor initiating subject
   * @param identifier claim identifier
   * @param bounds requested geometry
   * @return mutation response
   */
  ClaimResponse resize(final Subject actor, final String identifier, final ClaimBounds bounds);

  /**
   * Renames a claim.
   * @param actor initiating subject
   * @param identifier claim identifier
   * @param name new name
   * @return mutation response
   */
  ClaimResponse rename(final Subject actor, final String identifier, final String name);

  /**
   * Transfers ownership.
   * @param actor initiating subject
   * @param identifier claim identifier
   * @param owner new owner
   * @return mutation response
   */
  ClaimResponse transfer(final Subject actor, final String identifier, final Subject owner);

  /**
   * Adds a member.
   * @param actor initiating subject
   * @param identifier claim identifier
   * @param member member and roles
   * @return mutation response
   */
  ClaimResponse addMember(final Subject actor, final String identifier, final ClaimMember member);

  /**
   * Removes a member.
   * @param actor initiating subject
   * @param identifier claim identifier
   * @param member member identity
   * @return mutation response
   */
  ClaimResponse removeMember(final Subject actor, final String identifier, final Subject member);

}
