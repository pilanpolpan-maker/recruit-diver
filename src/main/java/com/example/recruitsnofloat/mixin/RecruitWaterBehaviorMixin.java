package com.example.recruitsnofloat.mixin;

import com.example.recruitsnofloat.DivingGearCheck;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.pathfinder.PathType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(targets = "com.talhanation.recruits.entities.AbstractRecruitEntity", remap = false)
public abstract class RecruitWaterBehaviorMixin extends TamableAnimal {

    protected RecruitWaterBehaviorMixin(EntityType<? extends TamableAnimal> type, Level level) {
        super(type, level);
    }

    @Inject(method = "tick", at = @At("TAIL"))
    private void onTickTail(CallbackInfo ci) {
        Mob self = (Mob) (Object) this;
        if (self.level().isClientSide) return;

        if (DivingGearCheck.hasDivingBoots(self)) {
            self.setPathfindingMalus(PathType.WATER, 0.0F);
            self.setPathfindingMalus(PathType.WATER_BORDER, 0.0F);
        }
    }

    @Override
    public boolean isPushedByFluid() {
        if (DivingGearCheck.hasDivingBoots(this)) {
            return false;
        }
        return super.isPushedByFluid();
    }
}
