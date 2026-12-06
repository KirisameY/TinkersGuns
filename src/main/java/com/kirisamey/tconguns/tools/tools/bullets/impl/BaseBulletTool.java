package com.kirisamey.tconguns.tools.tools.bullets.impl;

import com.kirisamey.tconguns.entity.TicgProjectileEntities;
import com.kirisamey.tconguns.entity.projectiles.BasicBulletProjectile;
import com.kirisamey.tconguns.entity.projectiles.BulletProjectile;
import com.kirisamey.tconguns.tools.tools.bullets.BulletTool;
import net.minecraft.world.level.Level;
import slimeknights.tconstruct.library.tools.definition.ToolDefinition;

public class BaseBulletTool extends BulletTool {
    public BaseBulletTool(Properties properties, ToolDefinition toolDefinition) {
        super(properties, toolDefinition);
    }

    @Override public BulletProjectile generateProjectile(Level level) {
        return TicgProjectileEntities.BASIC_BULLET.get().create(level);
    }
}
