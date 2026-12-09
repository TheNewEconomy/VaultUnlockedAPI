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
import net.milkbowl.vault2.protection.claim.*;
import net.milkbowl.vault2.protection.management.ClaimManagement;

/**
 * Claim discovery service. Queries must not silently report empty results on failure. Call on the provider-required platform thread.
 * 
 * @author creatorfromhell
 * @since 2.21
 */
public interface ClaimUnlocked {

  /**
   * Lists supported claim operations.
   * @return capabilities
   */
  default Set<ClaimCapability> capabilities() {
    return Collections.singleton(ClaimCapability.LOCATION_LOOKUP);
  }

  /**
   * Checks capability support.
   * @param capability capability to check
   * @return true if supported
   */
  default boolean supports(final ClaimCapability capability) {
    return capabilities().contains(capability);
  }

  /**
   * Retrieves all applicable claims, including overlaps and subdivisions.
   * @param locatable location to query
   * @return read-only collection; empty only if none exist
   */
  Collection<Claim> getClaimsAt(final Locatable locatable);

  /**
   * Checks whether any claim exists.
   * @param locatable location to query
   * @return true if claimed
   */
  default boolean hasClaim(final Locatable locatable) {
    return !getClaimsAt(locatable).isEmpty();
  }

  /**
   * Performs getClaim lookup.
   * @param identifier provider-scoped identifier
   * @return matching claim data
   * @throws UnsupportedOperationException if lookup is unsupported
   */
  default Optional<Claim> getClaim(final String identifier) {
    throw new UnsupportedOperationException("getClaim");
  }

  /**
   * Performs getClaimsByOwner lookup.
   * @param owner owner identity
   * @return matching claim data
   * @throws UnsupportedOperationException if lookup is unsupported
   */
  default Collection<Claim> getClaimsByOwner(final Subject owner) {
    throw new UnsupportedOperationException("getClaimsByOwner");
  }

  /**
   * Performs getClaimsByMember lookup.
   * @param member member identity
   * @return matching claim data
   * @throws UnsupportedOperationException if lookup is unsupported
   */
  default Collection<Claim> getClaimsByMember(final Subject member) {
    throw new UnsupportedOperationException("getClaimsByMember");
  }

  /**
   * Performs getClaimsInWorld lookup.
   * @param world world identifier
   * @return matching claim data
   * @throws UnsupportedOperationException if lookup is unsupported
   */
  default Collection<Claim> getClaimsInWorld(final String world) {
    throw new UnsupportedOperationException("getClaimsInWorld");
  }

  /**
   * Performs getClaimsIntersecting lookup.
   * @param bounds actual query geometry
   * @return matching claim data
   * @throws UnsupportedOperationException if lookup is unsupported
   */
  default Collection<Claim> getClaimsIntersecting(final ClaimBounds bounds) {
    throw new UnsupportedOperationException("getClaimsIntersecting");
  }

  /**
   * Performs getParent lookup.
   * @param claim claim to query
   * @return matching claim data
   * @throws UnsupportedOperationException if lookup is unsupported
   */
  default Optional<Claim> getParent(final Claim claim) {
    throw new UnsupportedOperationException("getParent");
  }

  /**
   * Performs getChildren lookup.
   * @param claim claim to query
   * @return matching claim data
   * @throws UnsupportedOperationException if lookup is unsupported
   */
  default Collection<Claim> getChildren(final Claim claim) {
    throw new UnsupportedOperationException("getChildren");
  }

  /**
   * Retrieves optional mutation service.
   * @return optional management service
   */
  default Optional<ClaimManagement> management() {
    return Optional.empty();
  }

}
