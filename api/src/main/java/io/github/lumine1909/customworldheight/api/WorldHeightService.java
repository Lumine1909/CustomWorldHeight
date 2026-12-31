package io.github.lumine1909.customworldheight.api;

import org.bukkit.Bukkit;

import java.util.Objects;

public interface WorldHeightService {

    static WorldHeightService get() {
        return Objects.requireNonNull(Bukkit.getServicesManager().getRegistration(WorldHeightService.class)).getProvider();
    }

    Height getHeight(Identifier id);

    void removeHeight(Identifier id);

    default void registerWorld(Identifier id, String name, Height height, BaseDimensionType dimensionType) throws BadHeightException {
        registerWorld(id, name, height, dimensionType, false);
    }

    void registerWorld(Identifier id, String name, Height height, BaseDimensionType dimensionType, boolean override) throws BadHeightException;

    default void registerRegex(Identifier id, String regex, Height height, BaseDimensionType dimensionType) throws BadHeightException {
        registerRegex(id, regex, height, dimensionType, false);
    }

    void registerRegex(Identifier id, String regex, Height height, BaseDimensionType dimensionType, boolean override) throws BadHeightException;
}
