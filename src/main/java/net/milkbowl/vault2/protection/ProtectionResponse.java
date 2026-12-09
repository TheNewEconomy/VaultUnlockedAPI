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
import net.milkbowl.vault2.helper.TriState;

/**
 * Immutable result of evaluating a protection request. Non-success results must be undefined.
 * 
 * @author creatorfromhell
 * @since 2.21
 */
public final class ProtectionResponse {

  private final TriState decision;
  private final ProtectionStatus status;
  private final String provider;
  private final String message;

  /**
   * Creates a response.
   * @param decision protection decision
   * @param status execution status
   * @param provider provider identifier
   * @param message optional explanation, or null
   * @throws IllegalArgumentException if a failed response has a defined decision
   */
  public ProtectionResponse(final TriState decision, final ProtectionStatus status, final String provider, final String message) {

    this.decision = Objects.requireNonNull(decision);
    this.status = Objects.requireNonNull(status);
    this.provider = Objects.requireNonNull(provider);
    this.message = message;

    if(status != ProtectionStatus.SUCCESS && decision != TriState.UNDEFINED) {

      throw new IllegalArgumentException("Failed decisions must be undefined");
    }
  }

  /**
   * Retrieves the decision.
   * @return decision
   */
  public TriState decision() {
    return decision;
  }

  /**
   * Retrieves execution status.
   * @return status
   */
  public ProtectionStatus status() {
    return status;
  }

  /**
   * Retrieves provider identity.
   * @return provider identifier
   */
  public String provider() {
    return provider;
  }

  /**
   * Retrieves the explanation.
   * @return optional explanation
   */
  public Optional<String> message() {
    return Optional.ofNullable(message);
  }

  /**
   * Checks whether evaluation completed.
   * @return true on success
   */
  public boolean successful() {
    return status == ProtectionStatus.SUCCESS;
  }

  /**
   * Checks explicit permission.
   * @return true only for explicit allowance
   */
  public boolean allowed() {
    return successful() && decision == TriState.TRUE;
  }

  /**
   * Checks explicit denial.
   * @return true only for explicit denial
   */
  public boolean denied() {
    return successful() && decision == TriState.FALSE;
  }

  /**
   * Checks whether a decision was reached.
   * @return true for a defined successful decision
   */
  public boolean defined() {
    return successful() && decision != TriState.UNDEFINED;
  }

}
