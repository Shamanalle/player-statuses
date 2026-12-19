package com.kasper.playerstatuses.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;

/** Version-independent access to {@link Minecraft#screen} and F1 {@code hideGui} (1.16.5–1.19.2). */
public final class ClientAccess {

    private ClientAccess() {
    }

    public static Screen screen(Minecraft mc) {
        return mc.screen;
    }

    public static void setScreen(Minecraft mc, Screen screen) {
        if (mc != null) {
            mc.setScreen(screen);
        }
    }

    public static boolean hideGui(Minecraft mc) {
        return mc.options.hideGui;
    }

    public static net.minecraft.world.phys.Vec3 cameraPosition(Minecraft mc) {
        if (mc == null || mc.gameRenderer == null || mc.gameRenderer.getMainCamera() == null) {
            return net.minecraft.world.phys.Vec3.ZERO;
        }
        return mc.gameRenderer.getMainCamera().getPosition();
    }

    public static void showOverlayMessage(Minecraft mc, net.minecraft.network.chat.Component message) {
        if (mc != null && mc.gui != null && message != null) {
            mc.gui.setOverlayMessage(message, false);
        }
    }

    public static void clearChat(Minecraft mc) {
        if (mc.gui != null) {
            mc.gui.getChat().clearMessages(true);
        }
    }

    public static double mouseGuiX(Minecraft mc, int screenWidth) {
        if (mc == null || mc.mouseHandler == null || mc.getWindow() == null) {
            return 0.0;
        }
        return mc.mouseHandler.xpos() * (double) Math.max(1, screenWidth)
            / Math.max(1, mc.getWindow().getScreenWidth());
    }

    public static double mouseGuiY(Minecraft mc, int screenHeight) {
        if (mc == null || mc.mouseHandler == null || mc.getWindow() == null) {
            return 0.0;
        }
        return mc.mouseHandler.ypos() * (double) Math.max(1, screenHeight)
            / Math.max(1, mc.getWindow().getScreenHeight());
    }

    public static boolean isMouseButtonDown(Minecraft mc) {
        return mc != null && mc.mouseHandler != null
            && (mc.mouseHandler.isLeftPressed() || mc.mouseHandler.isRightPressed());
    }

    public static void playUiSound(Minecraft mc, net.minecraft.sounds.SoundEvent sound, float pitch, float volume) {
        if (mc != null && mc.getSoundManager() != null && sound != null) {
            mc.getSoundManager().play(
                net.minecraft.client.resources.sounds.SimpleSoundInstance.forUI(sound, pitch, volume)
            );
        }
    }
}
