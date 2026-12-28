package dev.violetss.totem.mixin;

import net.minecraft.client.particle.BillboardParticle;
import net.minecraft.client.particle.SpriteProvider;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.client.particle.TotemParticle;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(TotemParticle.class)
public abstract class TotemParticleMixin {
    @Inject(method = "<init>", at = @At("TAIL"))
    private void violetss$recolor(
            ClientWorld world,
            double x, double y, double z,
            double velocityX, double velocityY, double velocityZ,
            SpriteProvider spriteProvider,
            CallbackInfo ci
    ) {
        // Deep violet particles with occasional near-black charcoal motes.
        // Keep the dark shade slightly lifted so it remains visible in-game.
        BillboardParticle particle = (BillboardParticle) (Object) this;
        if (Math.random() < 0.28D) {
            particle.setColor(0.075F, 0.035F, 0.105F);
        } else {
            particle.setColor(0.68F, 0.16F, 0.92F);
        }
    }
}
