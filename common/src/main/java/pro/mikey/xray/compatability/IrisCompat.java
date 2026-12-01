package pro.mikey.xray.compatability;

import net.irisshaders.iris.api.v0.IrisApi;
import net.irisshaders.iris.api.v0.IrisProgram;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import pro.mikey.xray.core.OutlineRender;

public final class IrisCompat {
    private static final Logger LOGGER = LogManager.getLogger();
    private static boolean registered;

    private IrisCompat() {
    }

    public static synchronized void init() {
        if (registered) {
            return;
        }

        try {
            IrisApi irisApi = IrisApi.getInstance();
            if (irisApi.getMinorApiRevision() < 3) {
                LOGGER.warn("Iris {} does not support render pipeline assignment; XRay shader compatibility is unavailable.", irisApi.getMinorApiRevision());
                return;
            }

            irisApi.assignPipeline(OutlineRender.LINES_NO_DEPTH, IrisProgram.LINES);
            registered = true;
            LOGGER.info("Registered XRay line pipeline with Iris.");
        } catch (Exception | LinkageError error) {
            LOGGER.warn("Unable to register XRay line pipeline with Iris; continuing without Iris shader compatibility.", error);
        }
    }
}
