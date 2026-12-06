package com.kirisamey.tconguns.tools.tools.bullets.impl;

import com.kirisamey.tconguns.entity.TicgProjectileEntities;
import com.kirisamey.tconguns.entity.projectiles.BulletProjectile;
import com.kirisamey.tconguns.tools.tools.bullets.BulletTool;
import net.minecraft.world.level.Level;
import slimeknights.tconstruct.library.tools.definition.ToolDefinition;

public class BlastBulletTool extends BulletTool {
    public BlastBulletTool(Properties properties, ToolDefinition toolDefinition) {
        super(properties, toolDefinition);
    }

    @Override public BulletProjectile generateProjectile(Level level) {
        return TicgProjectileEntities.BLAST_BULLET.get().create(level);
    }
}
