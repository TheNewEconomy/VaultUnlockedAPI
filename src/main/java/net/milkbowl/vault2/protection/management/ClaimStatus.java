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


/**
 * Outcome of a claim mutation.
 * 
 * @author creatorfromhell
 * @since 2.21
 */
public enum ClaimStatus {

  /**
   * Mutation completed.
   */
  SUCCESS,

  /**
   * Operation is unavailable.
   */
  UNSUPPORTED,

  /**
   * Native authorization rejected the request.
   */
  DENIED,

  /**
   * Request is incomplete or invalid.
   */
  INVALID_REQUEST,

  /**
   * Claim does not exist.
   */
  NOT_FOUND,

  /**
   * Mutation conflicts with existing state.
   */
  CONFLICT,

  /**
   * Mutation failed; state may require verification.
   */
  ERROR;
}
