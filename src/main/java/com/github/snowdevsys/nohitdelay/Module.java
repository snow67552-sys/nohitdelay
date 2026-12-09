package com.github.snowdevsys.nohitdelay;

/** Um módulo do client: tem um nome e pode estar ligado ou desligado. */
public class Module {

    private final String name;
    private boolean enabled;

    public Module(String name, boolean enabled) {
        this.name = name;
        this.enabled = enabled;
    }

    public String getName() { return name; }

    public boolean isEnabled() { return enabled; }

    public void toggle() { enabled = !enabled; }
}