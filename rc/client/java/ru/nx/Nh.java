package ru.nx;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.util.Window;
import net.minecraft.util.math.MathHelper;
public final class Nh{public static boolean v=true;public static int xx=4,yy=4;private Nh(){}public static void r(){HudRenderCallback.EVENT.register((ms,tc)->{MinecraftClient mc=MinecraftClient.getInstance();if(!v||mc.options.debugEnabled||mc.player==null)return;TextRenderer f=mc.textRenderer;Window w=mc.getWindow();float fps=MathHelper.floor(1.0/tc.getLastFrameDuration());int cnt=mc.world.getEntities().size();String l="FPS "+(int)fps+" X "+(int)mc.player.getX()+" Y "+(int)mc.player.getY()+" Z "+(int)mc.player.getZ()+" E "+cnt;int wd=f.getWidth(l)+8;mc.fill(ms,xx,yy,xx+wd,yy+16,0x80000000);f.draw(ms,l,xx+4,yy+6,0xFF00FFFF);});}}
