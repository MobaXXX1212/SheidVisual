package ru.nx;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.item.Items;
public final class Th{public static boolean v=true;private Th(){}public static void r(){HudRenderCallback.EVENT.register((ms,tc)->{MinecraftClient mc=MinecraftClient.getInstance();if(!v||mc.player==null)return;int c=0;for(var s:mc.player.getInventory().main){if(s.getItem()==Items.TOTEM_OF_UNDYING)c+=s.getCount();}TextRenderer f=mc.textRenderer;f.draw(ms,"T "+c,4,150,0xFF00FFFF);});}}
