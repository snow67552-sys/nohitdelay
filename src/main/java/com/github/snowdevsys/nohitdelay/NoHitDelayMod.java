package com.github.snowdevsys.nohitdelay;

import net.minecraft.client.Minecraft;
import net.minecraft.client.settings.KeyBinding;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.client.registry.ClientRegistry;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.Mod.EventHandler;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import org.lwjgl.input.Keyboard;

import java.lang.reflect.Field;

/**
 * Client principal. Abre o painel de módulos com uma tecla e aplica o
 * No Hit Delay de verdade enquanto o módulo estiver ligado.
 */
@Mod(modid = "nohitdelay", name = "NoHitDelay", version = "1.0", clientSideOnly = true)
public class NoHitDelayMod {

    private static Field leftClickCounter;
    private static KeyBinding menuKey;

    @EventHandler
    public void init(FMLInitializationEvent event) {
        leftClickCounter = findLeftClickCounterField();

        menuKey = new KeyBinding("Abrir painel", Keyboard.KEY_RSHIFT, "Snow Client");
        ClientRegistry.registerKeyBinding(menuKey);

        MinecraftForge.EVENT_BUS.register(this);
    }

    @SubscribeEvent
    public void onClientTick(TickEvent.ClientTickEvent event) {
        if (event.phase != TickEvent.Phase.START) {
            return;
        }

        Minecraft mc = Minecraft.getMinecraft();

        // Abre o painel quando a tecla é apertada dentro de um mundo.
        while (menuKey.isPressed()) {
            if (mc.thePlayer != null && mc.currentScreen == null) {
                mc.displayGuiScreen(new ModMenuScreen());
            }
        }

        // O efeito só acontece se o módulo estiver mesmo ligado.
        if (!ModuleManager.NO_HIT_DELAY.isEnabled() || leftClickCounter == null) {
            return;
        }
        try {
            leftClickCounter.setInt(mc, 0);
        } catch (IllegalAccessException e) {
            leftClickCounter = null;
        }
    }

    private static Field findLeftClickCounterField() {
        String[] names = {"leftClickCounter", "field_71429_W"};
        for (String name : names) {
            try {
                Field field = Minecraft.class.getDeclaredField(name);
                field.setAccessible(true);
                return field;
            } catch (NoSuchFieldException ignored) {
                // tenta o próximo nome
            }
        }
        return null;
    }
}