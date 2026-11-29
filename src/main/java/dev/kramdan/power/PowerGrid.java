package dev.kramdan.power;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

import org.joml.Vector3i;
import org.joml.Vector3ic;

import com.hypixel.hytale.math.vector.Vector3iUtil;
import com.hypixel.hytale.server.core.universe.world.World;


public final class PowerGrid {
    
    private PowerGrid() {}
    
    /**
     * Recomputes power for the wire network that touches {@code changedPos}.
     * Call this after a lever toggles, or after a wire or device is placed or broken.
     */
     public static void recomputePower(World world, Vector3i changedPos) {
         int newPow = 0;
         var chunkStore = world.getChunkStore();
         HashSet<Vector3i> vector = new HashSet<>();
         vector.add(changedPos);
         List<Vector3i> neighbors = sixNeighbors(changedPos);
         
     }

   static List<Vector3i> sixNeighbors(Vector3i pos) {
      List <Vector3i> out = new ArrayList<>(6);
      for (Vector3ic side : Vector3iUtil.BLOCK_SIDES) {
         out.add(new Vector3i(pos).add(side));
      }
      return out;
   }     
}

