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
 * Optional claim mutation operations.
 * 
 * @author creatorfromhell
 * @since 2.21
 */
public enum ClaimOperation {

  /**
   * Create a claim or its membership.
   */
  CREATE,

  /**
   * Delete a claim or its membership.
   */
  DELETE,

  /**
   * Resize a claim or its membership.
   */
  RESIZE,

  /**
   * Rename a claim or its membership.
   */
  RENAME,

  /**
   * Transfer a claim or its membership.
   */
  TRANSFER,

  /**
   * Add_member a claim or its membership.
   */
  ADD_MEMBER,

  /**
   * Remove_member a claim or its membership.
   */
  REMOVE_MEMBER;
}
