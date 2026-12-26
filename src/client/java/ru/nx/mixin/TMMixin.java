package ru.nx.mixin;
import net.minecraft.client.gui.DrawContext;import net.minecraft.client.gui.screen.TitleScreen;import org.spongepowered.asm.mixin.Mixin;import org.spongepowered.asm.mixin.injection.At;import org.spongepowered.asm.mixin.injection.Inject;import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
@Mixin(TitleScreen.class)
public abstract class TMMixin{@Inject(method="renderBackground",at=@At("HEAD"),cancellable=true)private void nxBg(DrawContext c,int mx,int my,float dt,CallbackInfo ci){c.fill(0,0,c.getScaledWindowWidth(),c.getScaledWindowHeight(),0xFF0A0A0A);ci.cancel();}}
