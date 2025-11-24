package model;

import model.equipment.rings.Ring;
import model.equipment.weapons.Weapon;

public interface GameObserver {
    void onWeaponActivated(Weapon weapon);
    void onRingActivated(Ring ring);
    void onMatchEnded(boolean playerWon);
    void onDamageDealt(int amount);
    void onDamageReceived(int amount);
    void onFillCompleted();
}
