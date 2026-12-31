package palamod.command;

import palamod.procedures.OpenCraftingTableProcedure;
import palamod.procedures.MsgtellrawautosendProcedure;
import palamod.init.PalamodModGameRules;

import net.neoforged.neoforge.event.RegisterCommandsEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;

import net.minecraft.commands.Commands;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.permissions.Permissions;
import net.minecraft.network.chat.Component;

@EventBusSubscriber
public class CraftCommand {

    @SubscribeEvent
    public static void registerCommand(RegisterCommandsEvent event) {

        event.getDispatcher().register(
            Commands.literal("craft")
                .executes(context -> {

                    CommandSourceStack source = context.getSource();
                    ServerPlayer player;

                    try {
                        player = source.getPlayerOrException();
                    } catch (Exception e) {
                        return 0;
                    }

                    boolean gameruleAccess = player.level()
                            .getGameRules()
                            .get(PalamodModGameRules.COMMAND_CRAFT_NO_PERM_ACCESS.get());

                    boolean isOp = source.permissions().hasPermission(Permissions.COMMANDS_GAMEMASTER);

                    if (gameruleAccess || isOp) {

                        OpenCraftingTableProcedure.execute(
                                player.level(),
                                player.getX(),
                                player.getY(),
                                player.getZ(),
                                player
                        );

                        return 1;
                    }

                    MsgtellrawautosendProcedure.execute(
                            player.level(),
                            player.getX(),
                            player.getY(),
                            player.getZ(),
                            player,
                            Component.translatable("palamod.procedure.noperm").getString()
                    );

                    return 0;
                })
        );
    }
}
