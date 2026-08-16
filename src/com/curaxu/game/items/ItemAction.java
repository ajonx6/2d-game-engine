package com.curaxu.game.items;

import com.curaxu.game.entity.Entity;
import com.curaxu.game.level.Level;

public interface ItemAction {
	void onLeftClick(ItemUseContext context);
	
	void onRightClick(ItemUseContext context);
}