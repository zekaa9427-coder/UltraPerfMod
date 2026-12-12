package com.zhenya.ultraperf;

import net.minecraftforge.fml.common.Mod;
import org.slf4j.Logger;
import com.mojang.logging.LogUtils;

@Mod(UltraPerfMod.MODID)
public class UltraPerfMod {
    public static final String MODID = "ultraperf";
    public static final Logger LOGGER = LogUtils.getLogger();

    public UltraPerfMod() {
        LOGGER.info("Ultra Performance Mod загружен! Заморозка дальних сущностей и оптимизация частиц активны.");
    }
}
