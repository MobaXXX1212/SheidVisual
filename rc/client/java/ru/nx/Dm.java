package ru.nx;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.Vec3d;
import java.util.*;
public final class Dm{public static boolean v=true;private static final Map<UUID,Float>dm=new HashMap<>();private static final Map<UUID,Long>tm=new HashMap<>();private Dm(){}
 public static void hit(Entity e,float amount){if(!v)return;dm.put(e.getUuid(),amount);tm.put(e.getUuid(),System.currentTimeMillis());}
 public static void r(){WorldRenderEvents.AFTER_ENTITIES.register(ctx->{if(!v)return;MinecraftClient mc=MinecraftClient.getInstance();if(mc.world==null)return;MatrixStack s=ctx.matrixStack();Vec3d cm=ctx.camera().getPos();long now=System.currentTimeMillis();
  for(UUID id:new HashSet<>(dm.keySet())){Entity e=mc.world.getEntityById(id.hashCode());if(e==null){dm.remove(id);tm.remove(id);continue;}long age=now-tm.getOrDefault(id,0L);if(age>2000){dm.remove(id);tm.remove(id);continue;}float a=1.0f-age/2000f;
  double x=e.getX()-cm.x,y=e.getY()+e.getHeight()+0.2-cm.y,z=e.getZ()-cm.z;
  mc.textRenderer.draw(s.peek().getPositionMatrix(),String.format("%.1f",dm.get(id)),(float)x,(float)y,(float)z,0xFFFF4444);}});}
}
