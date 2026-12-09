package com.github.snowdevsys.nohitdelay;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/** Guarda todos os módulos do client em um só lugar. */
public final class ModuleManager {

    public static final Module NO_HIT_DELAY = new Module("No Hit Delay", true);

    // Para criar um módulo novo, declare ele acima e coloque na lista abaixo.
    private static final List<Module> MODULES =
            Collections.unmodifiableList(Arrays.asList(NO_HIT_DELAY));

    private ModuleManager() { }

    public static List<Module> getModules() { return MODULES; }
}