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

import java.util.*;
import net.milkbowl.vault2.helper.Locatable;
import net.milkbowl.vault2.helper.subject.Subject;

/**
 * Native role identity and portable classification.
 * 
 * @author creatorfromhell
 * @since 2.21
 */
public interface ClaimRole {

  /**
   * Retrieves the identifier.
   * @return identifier value
   */
  String identifier();

  /**
   * Retrieves the name.
   * @return name value
   */
  String name();

  /**
   * Retrieves the type.
   * @return type value
   */
  ClaimRoleType type();

}
