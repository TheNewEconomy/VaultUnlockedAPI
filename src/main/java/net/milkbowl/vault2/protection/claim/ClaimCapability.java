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


/**
 * Optional claim query capabilities.
 * 
 * @author creatorfromhell
 * @since 2.21
 */
public enum ClaimCapability {

  /**
   * Location lookup.
   */
  LOCATION_LOOKUP,

  /**
   * Identifier lookup.
   */
  IDENTIFIER_LOOKUP,

  /**
   * Owner lookup.
   */
  OWNER_LOOKUP,

  /**
   * Member lookup.
   */
  MEMBER_LOOKUP,

  /**
   * World lookup.
   */
  WORLD_LOOKUP,

  /**
   * Intersection lookup.
   */
  INTERSECTION_LOOKUP,

  /**
   * Nested claims.
   */
  NESTED_CLAIMS,

  /**
   * Claim bounds.
   */
  CLAIM_BOUNDS,

  /**
   * Named claims.
   */
  NAMED_CLAIMS,

  /**
   * Multiple owners.
   */
  MULTIPLE_OWNERS,

  /**
   * Overlapping claims.
   */
  OVERLAPPING_CLAIMS,

  /**
   * Management.
   */
  MANAGEMENT;
}
