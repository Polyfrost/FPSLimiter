package org.polyfrost.fpslimiter.config;

import org.polyfrost.fpslimiter.FPSLimiter;
import org.polyfrost.oneconfig.api.config.v1.Config;
import org.polyfrost.oneconfig.api.config.v1.annotations.Number;
import org.polyfrost.oneconfig.api.config.v1.annotations.Slider;
import org.polyfrost.oneconfig.api.config.v1.annotations.Switch;

public class FPSLimiterConfig extends Config {
    public FPSLimiterConfig() {
        super(FPSLimiter.ID + ".json", FPSLimiter.NAME, Category.QOL);

        loadFrom("patcher.toml");
    }

    @Switch(
            title = "fpslimiter.config.use-fps-limit"
    )
    public boolean useFpsLimit = false;

    // Number Inputs straight up dont work
    @Number(
            title = "fpslimiter.config.custom-fps-limit",
            min = 5, max = Integer.MAX_VALUE
    )
    public int customFpsLimit = 120;

    @Switch(
            title = "fpslimiter.config.use-max-main-menu-fps-limit"
    )
    public boolean useMaxMainMenuFpsLimit = false;

    @Slider(
            title = "fpslimiter.config.max-main-menu-fps-limit",
            min = 5f, max = 255f, step = 5f
    )
    public int maxMainMenuFpsLimit = 30;

    @Switch(
            title = "fpslimiter.config.use-unfocused-fps-limit"
    )
    public boolean useUnfocusedFpsLimit = false;

    @Slider(
            title = "fpslimiter.config.unfocused-fps-limit",
            min = 5f, max = 255f, step = 5f
    )
    public int unfocusedFpsLimit = 60;

    @Slider(
            title = "fpslimiter.config.unfocused-sounds",
            min = 0f, max = 1f, step = 0.05f
    )
    public float unfocusedSounds = 1f;

}
