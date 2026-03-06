package org.akazukin.plugin.samplea;

import lombok.extern.slf4j.Slf4j;
import org.akazukin.loader.api.context.IPlugin;

@Slf4j
public class SampleA implements IPlugin {
    public SampleA() {
        log.info("Launching SampleA Plugin");
    }

    @Override
    public void onLoad() {
        log.info("Loading SampleA Plugin");
    }

    @Override
    public void onUnload() {
        log.info("Unloading SampleA Plugin");
    }

    @Override
    public void onEnable() {
        log.info("Enabling SampleA Plugin");
    }

    @Override
    public void onDisable() {
        log.info("Disabling SampleA Plugin");
    }
}
