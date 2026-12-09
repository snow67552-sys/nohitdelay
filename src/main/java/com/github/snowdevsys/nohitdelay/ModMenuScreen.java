package com.github.snowdevsys.nohitdelay;

import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import org.lwjgl.input.Keyboard;

import java.io.IOException;
import java.util.List;

/** Tela do client: um botão por módulo, com o estado real em verde ou vermelho. */
public class ModMenuScreen extends GuiScreen {

    private static final int BUTTON_WIDTH = 200;
    private static final int BUTTON_HEIGHT = 20;
    private static final int SPACING = 24;

    @Override
    public void initGui() {
        buttonList.clear();
        List<Module> modules = ModuleManager.getModules();
        int startY = height / 2 - (modules.size() * SPACING) / 2;

        for (int i = 0; i < modules.size(); i++) {
            buttonList.add(new GuiButton(i, width / 2 - BUTTON_WIDTH / 2,
                    startY + i * SPACING, BUTTON_WIDTH, BUTTON_HEIGHT, label(modules.get(i))));
        }
    }

    @Override
    protected void actionPerformed(GuiButton button) throws IOException {
        List<Module> modules = ModuleManager.getModules();
        if (button.id >= 0 && button.id < modules.size()) {
            Module module = modules.get(button.id);
            module.toggle();
            button.displayString = label(module);
        }
    }

    @Override
    protected void keyTyped(char typedChar, int keyCode) throws IOException {
        // O mesmo Right Shift que abre a tela também fecha.
        if (keyCode == Keyboard.KEY_RSHIFT) {
            mc.displayGuiScreen(null);
            return;
        }
        super.keyTyped(typedChar, keyCode);
    }

    @Override
    public void drawScreen(int mouseX, int mouseY, float partialTicks) {
        drawDefaultBackground();
        int titleY = height / 2 - (ModuleManager.getModules().size() * SPACING) / 2 - 24;
        drawCenteredString(fontRendererObj, "Snow Client", width / 2, titleY, 0xFFFFFF);
        super.drawScreen(mouseX, mouseY, partialTicks);
    }

    @Override
    public boolean doesGuiPauseGame() {
        return false;
    }

    private static String label(Module module) {
        String state = module.isEnabled() ? "\u00a7aLIGADO" : "\u00a7cDESLIGADO";
        return module.getName() + ": " + state;
    }
}
