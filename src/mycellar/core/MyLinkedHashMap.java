package mycellar.core;

import java.io.Serial;
import java.util.LinkedHashMap;

import static mycellar.MyCellarUtils.isDefined;

/**
 * <p>Titre : Cave &agrave; vin</p>
 * <p>Description : Votre description</p>
 * <p>Copyright : Copyright (c) 1998</p>
 * <p>Soci&eacute;t&eacute; : Seb Informatique</p>
 *
 * @author S&eacute;bastien Duch&eacute;
 * @version 1.0
 * @since 28/11/26
 */

public class MyLinkedHashMap extends LinkedHashMap<String, Object> {

  @Serial
  private static final long serialVersionUID = 8042502398856598188L;

  public MyLinkedHashMap() {
  }

  public String getStringOrDefault(String key, String _default) {
    if (super.containsKey(key)) {
      return get(key).toString();
    } else {
      if (isDefined(_default)) {
        put(key, _default);
      }
    }
    return _default;
  }

  public int getIntOrDefault(String key, int _default) {
    if (containsKey(key)) {
      try {
        return Integer.parseInt(get(key).toString());
      } catch (NumberFormatException nfe) {
        put(key, Integer.toString(_default));
        return _default;
      }
    } else {
      if (_default != -1) {
        put(key, Integer.toString(_default));
      }
    }
    return _default;
  }
}
