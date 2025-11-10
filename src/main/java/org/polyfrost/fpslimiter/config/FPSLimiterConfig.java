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
            title = "Use Custom FPS Limit"
    )
    public boolean useFpsLimit = false;

    // Number Inputs straight up dont work
    @Number(
            title = "Custom FPS Limit",
            min = 5, max = Integer.MAX_VALUE
    )
    public int customFpsLimit = 120;

    @Switch(
            title = "Use Max Main Menu FPS Limit"
    )
    public boolean useMaxMainMenuFpsLimit = false;

    @Slider(
            title = "Max Main Menu FPS Limit",
            min = 5f, max = 255f, step = 5f
    )
    public int maxMainMenuFpsLimit = 30;

    @Switch(
            title = "Use Unfocused FPS Limit"
    )
    public boolean useUnfocusedFpsLimit = false;

    @Slider(
            title = "Unfocused FPS Limit",
            min = 5f, max = 255f, step = 5f
    )
    public int unfocusedFpsLimit = 60;

    @Slider(
            title = "Unfocused Sounds",
            min = 0f, max = 1f, step = 0.05f
    )
    public float unfocusedSounds = 1f;

}
