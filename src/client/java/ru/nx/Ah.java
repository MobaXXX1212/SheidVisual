package ru.nx;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.item.ItemStack;
public final class Ah{public static boolean v=true;private Ah(){}public static void r(){HudRenderCallback.EVENT.register((ms,tc)->{MinecraftClient mc=MinecraftClient.getInstance();if(!v||mc.player==null)return;TextRenderer f=mc.textRenderer;EquipmentSlot[]sl={EquipmentSlot.HEAD,EquipmentSlot.CHEST,EquipmentSlot.LEGS,EquipmentSlot.FEET};for(int i=0;i<4;i++){ItemStack st=mc.player.getEquippedStack(sl[i]);if(st.isEmpty())continue;int d=(int)((1.0-st.getDamage()/st.getMaxDamage())*100);int col=d<20?0xFFFF4444:(d<50?0xFFFFAA00:0xFF00FFFF);String n=st.getName().getString()+" "+d+"%";f.draw(ms,n,4,4+i*10,col);}});}}
