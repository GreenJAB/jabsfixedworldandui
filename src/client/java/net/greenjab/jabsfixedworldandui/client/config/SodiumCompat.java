package net.greenjab.jabsfixedworldandui.client.config;
import net.caffeinemc.mods.sodium.api.config.ConfigEntryPoint;
import net.caffeinemc.mods.sodium.api.config.structure.ConfigBuilder;
import net.greenjab.jabsfixedworldandui.JabsFixedWorldAndUI;
import net.greenjab.jabsfixedworldandui.client.JabsFixedWorldAndUIClient;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.util.ARGB;

public final class SodiumCompat implements ConfigEntryPoint {
    @Override
    public void registerConfigLate(ConfigBuilder builder) {
        builder.registerOwnModOptions()
                .setName("Jab's Fixed Mod")
                .setColorTheme(builder.createColorTheme().setBaseThemeRGB(ARGB.color(0, 255, 0)))
                .addPage(builder.createOptionPage()
                        .setName(Component.literal("Options"))
                        .addOption(builder.createBooleanOption(Identifier.parse(JabsFixedWorldAndUI.NAMESPACE + ":sodium_armor_hud"))
                                .setName(Component.translatable("options.itemArmorHud"))
                                .setStorageHandler(()->{})
                                .setBinding(JabsFixedWorldAndUIClient.itemArmorHud::set, JabsFixedWorldAndUIClient.itemArmorHud::get)
                                .setTooltip(Component.literal("Show armor pieces instead of points"))
                                .setDefaultValue(true)
                        )
                        .addOption(builder.createBooleanOption(Identifier.parse(JabsFixedWorldAndUI.NAMESPACE + ":sodium_fixed_fog"))
                                .setName(Component.translatable("options.jabsFixedFog"))
                                .setStorageHandler(()->{})
                                .setBinding(JabsFixedWorldAndUIClient.jabsFixedFog::set, JabsFixedWorldAndUIClient.jabsFixedFog::get)
                                .setTooltip(Component.literal("Disable new 1.21.6 fog"))
                                .setDefaultValue(true)
                        )
                );
    }
}
