package cursedbread.oretrees;

import cursedbread.oretrees.blocks.OreTreesBlocks;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import turniplabs.halplibe.util.GameStartEntrypoint;
import turniplabs.halplibe.util.TomlConfigHandler;
import turniplabs.halplibe.util.toml.Toml;


public class OreTreesMain implements ModInitializer, GameStartEntrypoint, ClientModInitializer {
    public static final String MOD_ID = "oretrees";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);
    @Override
    public void onInitialize() {
        LOGGER.info("oretrees.");
    }

	private static final Toml TOML = new Toml();
	public static final TomlConfigHandler CFG;

	static {
		TOML.addCategory("IDs")
			.addEntry("Starting_block_id", 11500);

		CFG = new TomlConfigHandler(MOD_ID, TOML);

		OreTreesBlocks.blockID = CFG.getInt("IDs.Starting_block_id");
	}

	@Override
	public void beforeGameStart() {
		new OreTreesBlocks().initilizeBlocks();
	}

	@Override
	public void afterGameStart() {

	}

	@Override
	public void onInitializeClient() {
		new OreTreesModels();
	}
}
