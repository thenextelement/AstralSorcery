package hellfirepvp.astralsorcery.client.sky;

import java.lang.reflect.Method;

import org.lwjgl.opengl.GL11;

/**
 * With a shader pack (Angelica's Iris), the sun and moon travel a path tilted by the pack's sun path rotation; Iris
 * tilts vanilla's sky the same way. Astral Sorcery draws its own sun, moon, eclipses and constellations, so it tilts
 * them likewise: call between the sky's -90 degree turn about Y and its celestial-angle turn about X.
 */
public final class ShaderSunPath {

    private static boolean looked;
    private static Method pipelineManager, pipelineNullable, sunPathRotation;

    private ShaderSunPath() {}

    public static void tilt() {
        float angle = rotation();
        if (angle != 0F) GL11.glRotatef(angle, 0F, 0F, 1F);
    }

    /** The shader pack's sun path rotation in degrees, 0 without a pack (or without Iris). */
    public static float rotation() {
        try {
            if (!looked) {
                looked = true;
                Class<?> iris = Class.forName("net.coderbot.iris.Iris");
                pipelineManager = iris.getMethod("getPipelineManager");
                pipelineNullable = pipelineManager.getReturnType()
                    .getMethod("getPipelineNullable");
                sunPathRotation = pipelineNullable.getReturnType()
                    .getMethod("getSunPathRotation");
            }
            if (sunPathRotation == null) return 0F;
            Object pipeline = pipelineNullable.invoke(pipelineManager.invoke(null));
            return pipeline == null ? 0F : (Float) sunPathRotation.invoke(pipeline);
        } catch (Throwable t) {
            sunPathRotation = null;
            return 0F;
        }
    }
}
