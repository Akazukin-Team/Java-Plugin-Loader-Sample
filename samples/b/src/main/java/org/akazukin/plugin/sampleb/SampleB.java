package org.akazukin.plugin.sampleb;

import lombok.extern.slf4j.Slf4j;
import org.akazukin.loader.api.context.IPlugin;
import org.akazukin.plugin.samplea.SampleA;

@Slf4j
public class SampleB implements IPlugin {
    public SampleB() {
        log.info("Launching SampleB Plugin");
    }

    @Override
    public void onLoad() {
        log.info("Loading SampleB Plugin");
    }

    @Override
    public void onUnload() {
        log.info("Unloading SampleB Plugin");
    }

    @Override
    public void onEnable() {
        new SampleA();
        log.info("Enabling SampleB Plugin");
    }

    @Override
    public void onDisable() {
        log.info("Disabling SampleB Plugin");
    }
}
