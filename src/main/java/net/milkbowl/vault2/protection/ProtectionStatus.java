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


import org.jetbrains.annotations.ApiStatus;

/**
 * Execution status independent of the protection decision.
 * 
 * @author creatorfromhell
 * @since 2.21
 */
@ApiStatus.Experimental
public enum ProtectionStatus {

  /**
   * Evaluation completed.
   */
  SUCCESS,

  /**
   * Operation is not supported.
   */
  UNSUPPORTED,

  /**
   * Required request information is invalid or absent.
   */
  INVALID_CONTEXT,

  /**
   * Provider is unavailable.
   */
  PROVIDER_DISABLED,

  /**
   * Evaluation failed.
   */
  ERROR;
}
