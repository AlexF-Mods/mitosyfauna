package io.github.alexf6.mitosyfauna.item;

import io.github.alexf6.mitosyfauna.haunt.Hauntings;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BonemealSource;
import net.minecraft.world.level.block.BonemealableBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;

import java.util.List;

/**
 * Habilidades activas de los reliquias de los mitos, separadas del registro de ítems.
 */
public final class ItemAbilities {

    private static final double EMBER_RADIUS = 5.0;
    private static final float EMBER_SECONDS = 6.0F;
    private static final int EMBER_COOLDOWN = 500;
    private static final int FLASK_TICKS = 600;
    private static final int FLASK_COOLDOWN = 1800;
    private static final int ORCHID_RANGE = 4;
    private static final int ORCHID_HEIGHT = 1;
    private static final int ORCHID_COOLDOWN = 1200;

    private ItemAbilities() {
    }

    public static InteractionResult useMohanAmulet(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (player.getCooldowns().isOnCooldown(stack)) {
            return InteractionResult.PASS;
        }
        if (level instanceof ServerLevel serverLevel) {
            player.extinguishFire();
            repelNearbyMonsters(serverLevel, player, 5.0, 0.7, 0.25, new MobEffectInstance(MobEffects.SLOWNESS, 100, 1));
            serverLevel.sendParticles(ParticleTypes.SPLASH, player.getX(), player.getY() + 0.9, player.getZ(),
                    28, 1.5, 0.5, 1.5, 0.1);
            serverLevel.playSound(null, player.getX(), player.getY(), player.getZ(),
                    SoundEvents.PLAYER_SPLASH_HIGH_SPEED, SoundSource.PLAYERS, 0.9F, 1.1F);
            player.getCooldowns().addCooldown(stack, 240);
        }
        return InteractionResult.SUCCESS;
    }

    public static InteractionResult usePatasolaClaw(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (player.getCooldowns().isOnCooldown(stack)) {
            return InteractionResult.PASS;
        }
        if (!level.isClientSide()) {
            Vec3 look = player.getLookAngle();
            player.push(look.x * 1.15, 0.32, look.z * 1.15);
            player.syncVelocity = true;
            player.addEffect(new MobEffectInstance(MobEffects.SPEED, 120, 1));
            player.addEffect(new MobEffectInstance(MobEffects.NIGHT_VISION, 220, 0));
            player.getCooldowns().addCooldown(stack, 160);
            level.playSound(null, player.getX(), player.getY(), player.getZ(),
                    SoundEvents.FOX_AGGRO, SoundSource.PLAYERS, 0.8F, 0.9F);
        }
        return InteractionResult.SUCCESS;
    }

    public static InteractionResult useLloronaTear(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (player.getCooldowns().isOnCooldown(stack)) {
            return InteractionResult.PASS;
        }
        if (level instanceof ServerLevel serverLevel) {
            player.removeEffect(MobEffects.BLINDNESS);
            player.removeEffect(MobEffects.DARKNESS);
            player.removeEffect(MobEffects.SLOWNESS);
            player.removeEffect(MobEffects.WEAKNESS);
            player.removeEffect(MobEffects.POISON);
            player.removeEffect(MobEffects.WITHER);
            player.removeEffect(MobEffects.NAUSEA);
            repelNearbyMonsters(serverLevel, player, 5.5, 0.9, 0.3, null);
            serverLevel.sendParticles(ParticleTypes.SOUL, player.getX(), player.getY() + 1.0, player.getZ(),
                    20, 1.4, 0.5, 1.4, 0.05);
            serverLevel.playSound(null, player.getX(), player.getY(), player.getZ(),
                    SoundEvents.ALLAY_ITEM_TAKEN, SoundSource.PLAYERS, 1.0F, 0.85F);
            player.getCooldowns().addCooldown(stack, 300);
        }
        return InteractionResult.SUCCESS;
    }

    /** Hace crecer una vez cada planta de los alrededores que admita harina de hueso. */
    public static InteractionResult useMadremonteOrchid(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (player.getCooldowns().isOnCooldown(stack)) {
            return InteractionResult.PASS;
        }
        if (level instanceof ServerLevel serverLevel) {
            BlockPos center = player.blockPosition();
            // Se copian antes de crecer: un retoño puede volverse árbol en medio del recorrido
            List<BlockPos> plants = BlockPos.betweenClosedStream(center.offset(-ORCHID_RANGE, -ORCHID_HEIGHT, -ORCHID_RANGE),
                            center.offset(ORCHID_RANGE, ORCHID_HEIGHT, ORCHID_RANGE))
                    .filter(pos -> canGrow(serverLevel, player, pos))
                    .map(BlockPos::immutable)
                    .toList();
            if (plants.isEmpty()) {
                return InteractionResult.FAIL;
            }
            for (BlockPos pos : plants) {
                BlockState state = level.getBlockState(pos);
                if (state.getBlock() instanceof BonemealableBlock plant
                        && plant.isBonemealSuccess(level, level.getRandom(), pos, state, BonemealSource.INTERACTION)) {
                    plant.performBonemeal(serverLevel, level.getRandom(), pos, state, BonemealSource.INTERACTION);
                }
                serverLevel.sendParticles(ParticleTypes.HAPPY_VILLAGER, pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5,
                        4, 0.3, 0.3, 0.3, 0.0);
            }
            level.playSound(null, center, SoundEvents.BONE_MEAL_USE, SoundSource.PLAYERS, 1.0F, 0.8F);
            player.getCooldowns().addCooldown(stack, ORCHID_COOLDOWN);
        }
        return InteractionResult.SUCCESS;
    }

    public static InteractionResult useCandilejaEmber(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (player.getCooldowns().isOnCooldown(stack)) {
            return InteractionResult.PASS;
        }
        if (level instanceof ServerLevel serverLevel) {
            player.addEffect(new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 600, 0));
            for (Monster mob : level.getEntitiesOfClass(Monster.class, player.getBoundingBox().inflate(EMBER_RADIUS))) {
                mob.igniteForSeconds(EMBER_SECONDS);
            }
            serverLevel.sendParticles(ParticleTypes.FLAME, player.getX(), player.getY() + 1.0, player.getZ(), 50, 1.8, 0.4, 1.8, 0.03);
            level.playSound(null, player.blockPosition(), SoundEvents.FIRECHARGE_USE, SoundSource.PLAYERS, 1.0F, 0.8F);
            player.getCooldowns().addCooldown(stack, EMBER_COOLDOWN);
        }
        return InteractionResult.SUCCESS;
    }

    /** Un trago de la pócima: piel de caimán por un rato, con la contraparte de caminar pesado. */
    public static InteractionResult useCaimanFlask(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (player.getCooldowns().isOnCooldown(stack)) {
            return InteractionResult.PASS;
        }
        if (!level.isClientSide()) {
            player.addEffect(new MobEffectInstance(MobEffects.RESISTANCE, FLASK_TICKS, 0));
            player.addEffect(new MobEffectInstance(MobEffects.STRENGTH, FLASK_TICKS, 0));
            player.addEffect(new MobEffectInstance(MobEffects.WATER_BREATHING, FLASK_TICKS, 0));
            player.addEffect(new MobEffectInstance(MobEffects.DOLPHINS_GRACE, FLASK_TICKS, 0));
            player.addEffect(new MobEffectInstance(MobEffects.SLOWNESS, FLASK_TICKS, 0));
            level.playSound(null, player.blockPosition(), SoundEvents.GENERIC_DRINK.value(), SoundSource.PLAYERS, 1.0F, 0.8F);
            player.getCooldowns().addCooldown(stack, FLASK_COOLDOWN);
        }
        return InteractionResult.SUCCESS;
    }

    /** Plantas que crecen, no el pasto, que llenaría todo de hierba y flores. */
    private static boolean canGrow(ServerLevel level, Player player, BlockPos pos) {
        BlockState state = level.getBlockState(pos);
        return state.getBlock() instanceof BonemealableBlock plant
                && plant.getType() == BonemealableBlock.Type.GROWER
                && !state.is(BlockTags.REPLACEABLE)
                && plant.isValidBonemealTarget(level, pos, state, BonemealSource.INTERACTION)
                && player.mayInteract(level, pos);
    }

    /** Llama a uno de los mitos del lugar; solo se gasta si alguno responde. */
    public static InteractionResult useSoulCandle(Level level, Player player, InteractionHand hand) {
        if (player instanceof ServerPlayer caller) {
            if (!Hauntings.call(caller)) {
                player.sendOverlayMessage(Component.translatable("haunting.mitosyfauna.no_answer"));
                return InteractionResult.FAIL;
            }
            player.getItemInHand(hand).consume(1, player);
            level.playSound(null, player.blockPosition(), SoundEvents.CANDLE_EXTINGUISH, SoundSource.PLAYERS, 1.0F, 0.7F);
        }
        return InteractionResult.SUCCESS;
    }

    private static void repelNearbyMonsters(
            ServerLevel level,
            Player player,
            double radius,
            double horizontalForce,
            double verticalForce,
            MobEffectInstance optionalEffect
    ) {
        for (Monster mob : level.getEntitiesOfClass(Monster.class, player.getBoundingBox().inflate(radius))) {
            if (optionalEffect != null) {
                mob.addEffect(new MobEffectInstance(optionalEffect));
            }
            Vec3 away = mob.position().subtract(player.position());
            double horiz = Math.max(0.01, Math.hypot(away.x, away.z));
            mob.push((away.x / horiz) * horizontalForce, verticalForce, (away.z / horiz) * horizontalForce);
            mob.needsSync = true;
        }
    }
}
