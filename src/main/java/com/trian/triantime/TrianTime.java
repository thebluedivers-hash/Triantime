package com.trian.triantime;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.logging.LogUtils;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.minecraft.server.MinecraftServer;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.event.RegisterCommandsEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.fml.loading.FMLEnvironment;
import com.trian.triantime.client.TrianClient;
import org.slf4j.Logger;

@Mod(TrianTime.MODID)
public final class TrianTime {
    public static final String MODID = "triantime";
    private static final Logger LOGGER = LogUtils.getLogger();

    private TrianPhase lastPhase = null;

    public TrianTime(FMLJavaModLoadingContext context) {
        context.registerConfig(ModConfig.Type.COMMON, TrianConfig.SPEC);

        TickEvent.ServerTickEvent.Post.BUS.addListener(this::onServerTick);
        RegisterCommandsEvent.BUS.addListener(TrianTime::onRegisterCommands);

        if (FMLEnvironment.dist == Dist.CLIENT) {
            TrianClient.init(); // green sky tint, client only
        }

        LOGGER.info("Trian Time loaded. Day 8:00-19:59, Night 20:00-31:59, Trian 32:00-7:59.");
    }

    private void onServerTick(TickEvent.ServerTickEvent.Post event) {
        MinecraftServer server = event.server();
        // Check once per second; phases last far longer than that.
        if (server.getTickCount() % 20 != 0) return;

        TrianPhase phase = TrianPhase.fromHour(TrianClock.currentHour(server));
        if (lastPhase == null) {          // first check after server start: just remember it
            lastPhase = phase;
            return;
        }
        if (phase != lastPhase) {
            lastPhase = phase;
            if (TrianConfig.ANNOUNCE_PHASES.get()) {
                server.getPlayerList().broadcastSystemMessage(
                        Component.literal("[" + phase.displayName + "] " + phase.announcement), false);
            }
        }
    }

    private static void onRegisterCommands(RegisterCommandsEvent event) {
        CommandDispatcher<CommandSourceStack> dispatcher = event.getDispatcher();
        dispatcher.register(Commands.literal("trian").executes(ctx -> {
            MinecraftServer server = ctx.getSource().getServer();
            double hour = TrianClock.currentHour(server);
            TrianPhase phase = TrianPhase.fromHour(hour);
            ctx.getSource().sendSuccess(() -> Component.literal(
                    "It is " + TrianClock.format(hour) + " (" + phase.displayName + "). " + phase.announcement), false);
            return 1;
        }));
    }
}
