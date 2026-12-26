package ru.nx;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.util.math.MatrixStack;
public final class Vm{public static boolean v=false;public static float px=0,py=-0.06f,pz=0.08f,ry=8,rp=0,sc=1.0f;private Vm(){}public static void r(){WorldRenderEvents.AFTER_ENTITIES.register(ctx->{if(!v)return;});}}
