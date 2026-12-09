package net.milkbowl.vault2.helper;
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
 * Locatable
 *
 * @author creatorfromhell
 * @since 2.21
 */
public class Locatable {

  private String world;
  private double x;
  private double y;
  private double z;
  private float pitch;
  private float yaw;

  public Locatable(final String world, final double x, final double y, final double z) {

    this.world = world;
    this.x = x;
    this.y = y;
    this.z = z;
  }

  public Locatable(final String world, final double x, final double y, final double z, final float pitch, final float yaw) {

    this.world = world;
    this.x = x;
    this.y = y;
    this.z = z;
    this.pitch = pitch;
    this.yaw = yaw;
  }

  public String world() {

    return world;
  }

  public void setWorld(final String world) {

    this.world = world;
  }

  public double x() {

    return x;
  }

  public void setX(final double x) {

    this.x = x;
  }

  public double y() {

    return y;
  }

  public void setY(final double y) {

    this.y = y;
  }

  public double z() {

    return z;
  }

  public void setZ(final double z) {

    this.z = z;
  }

  public float pitch() {

    return pitch;
  }

  public void setPitch(final float pitch) {

    this.pitch = pitch;
  }

  public float yaw() {

    return yaw;
  }

  public void setYaw(final float yaw) {

    this.yaw = yaw;
  }

  /**
   * Retrieves the floor-aligned blockX coordinate.
   * @return coordinate
   */
  public int blockX() {
    return (int)Math.floor(x);
  }

  /**
   * Retrieves the floor-aligned blockY coordinate.
   * @return coordinate
   */
  public int blockY() {
    return (int)Math.floor(y);
  }

  /**
   * Retrieves the floor-aligned blockZ coordinate.
   * @return coordinate
   */
  public int blockZ() {
    return (int)Math.floor(z);
  }

  /**
   * Retrieves the floor-aligned chunkX coordinate.
   * @return coordinate
   */
  public int chunkX() {
    return blockX() >> 4;
  }

  /**
   * Retrieves the floor-aligned chunkZ coordinate.
   * @return coordinate
   */
  public int chunkZ() {
    return blockZ() >> 4;
  }

  /**
   * Copies this mutable location.
   * @return independent location
   */
  public Locatable copy() {
    return new Locatable(world, x, y, z, pitch, yaw);
  }

}
