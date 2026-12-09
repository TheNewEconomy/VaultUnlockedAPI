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


/**
 * Standard protection operations; providers must not infer unsupported permissions.
 * 
 * @author creatorfromhell
 * @since 2.21
 */
public enum ProtectionAction {

  /**
   * Build.
   */
  BUILD,

  /**
   * Block place.
   */
  BLOCK_PLACE,

  /**
   * Block break.
   */
  BLOCK_BREAK,

  /**
   * Block interact.
   */
  BLOCK_INTERACT,

  /**
   * Interact.
   */
  INTERACT,

  /**
   * Use.
   */
  USE,

  /**
   * Container access.
   */
  CONTAINER_ACCESS,

  /**
   * Entity interact.
   */
  ENTITY_INTERACT,

  /**
   * Entity damage.
   */
  ENTITY_DAMAGE,

  /**
   * Entity spawn.
   */
  ENTITY_SPAWN,

  /**
   * Entity remove.
   */
  ENTITY_REMOVE,

  /**
   * Item pickup.
   */
  ITEM_PICKUP,

  /**
   * Item drop.
   */
  ITEM_DROP,

  /**
   * Item use.
   */
  ITEM_USE,

  /**
   * Pvp.
   */
  PVP,

  /**
   * Enter.
   */
  ENTER,

  /**
   * Exit.
   */
  EXIT,

  /**
   * Teleport.
   */
  TELEPORT,

  /**
   * Vehicle enter.
   */
  VEHICLE_ENTER,

  /**
   * Vehicle use.
   */
  VEHICLE_USE,

  /**
   * Vehicle damage.
   */
  VEHICLE_DAMAGE,

  /**
   * Explosion.
   */
  EXPLOSION,

  /**
   * Fire spread.
   */
  FIRE_SPREAD,

  /**
   * Fluid flow.
   */
  FLUID_FLOW,

  /**
   * Piston move.
   */
  PISTON_MOVE,

  /**
   * Hanging place.
   */
  HANGING_PLACE,

  /**
   * Hanging break.
   */
  HANGING_BREAK,

  /**
   * Projectile launch.
   */
  PROJECTILE_LAUNCH,

  /**
   * Projectile impact.
   */
  PROJECTILE_IMPACT,

  /**
   * Automation.
   */
  AUTOMATION;
}
