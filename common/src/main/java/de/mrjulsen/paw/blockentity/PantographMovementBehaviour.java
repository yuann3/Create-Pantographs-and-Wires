package de.mrjulsen.paw.blockentity;

import org.joml.Vector3d;

import com.simibubi.create.api.behaviour.movement.MovementBehaviour;
import com.simibubi.create.content.contraptions.behaviour.MovementContext;
import net.createmod.catnip.math.VecHelper;

import net.minecraft.core.Direction;
import net.minecraft.core.Direction.Axis;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.phys.Vec3;

public class PantographMovementBehaviour implements MovementBehaviour {

	@Override
	public void tick(MovementContext context) {
        // TODO: In Create 6.0, presentBlockEntities was removed from Contraption
        // Need to find alternative way to access block entities in contraption
        // For now, we use blockEntityData from the context
        if (context.contraption.entity != null && context.contraption.entity.level().isClientSide()) {
            Direction dir = context.state.getValue(HorizontalDirectionalBlock.FACING);
            if (dir.getAxis() == Axis.X) {
                dir = dir.getOpposite();
            }
            // Pantograph functionality temporarily disabled until Create 6.0 API is properly integrated
        }
	}

    @Override
    public boolean disableBlockEntityRendering() {
        return false; // equivalent to old renderAsNormalBlockEntity() = true
    }
}
