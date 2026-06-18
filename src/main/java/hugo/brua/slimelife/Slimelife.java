package hugo.brua.slimelife;

import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Slimelife implements ModInitializer {
	public static final String MOD_ID = "slimelife";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		LOGGER.info("[slimelife] Hello Fabric world!");
	}
}
