package ru.nx.mixin;
import net.minecraft.client.render.item.HeldItemRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
@Mixin(HeldItemRenderer.class)
public abstract class VMMixin{@Inject(method="renderItem",at=@At("HEAD"),cancellable=true)private void nxVm(float f,MatrixStack ms,CallbackInfo ci){if(!ru.nx.Vm.v)return;ms.push();ms.translate(ru.nx.Vm.px,ru.nx.Vm.py,ru.nx.Vm.pz);ms.scale(ru.nx.Vm.sc,ru.nx.Vm.sc,ru.nx.Vm.sc);ms.pop();}}
