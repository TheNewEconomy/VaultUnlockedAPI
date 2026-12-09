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


/**
 * Kind of actor initiating or receiving an action.
 * 
 * @author creatorfromhell
 * @since 2.21
 */
public enum ProtectionActorType {

  /**
   * Player actor.
   */
  PLAYER,

  /**
   * Group actor.
   */
  GROUP,

  /**
   * Entity actor.
   */
  ENTITY,

  /**
   * Block actor.
   */
  BLOCK,

  /**
   * Environment actor.
   */
  ENVIRONMENT,

  /**
   * System actor.
   */
  SYSTEM,

  /**
   * Unknown actor.
   */
  UNKNOWN;
}
