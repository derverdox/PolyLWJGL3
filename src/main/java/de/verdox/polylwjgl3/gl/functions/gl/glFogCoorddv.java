package de.verdox.polylwjgl3.gl.functions.gl;

import org.lwjgl.system.NativeType;

import java.nio.DoubleBuffer;

public interface glFogCoorddv {

    /**
     * Unsafe version of: {@link #glFogCoorddv FogCoorddv}
     */
    void nglFogCoorddv(long coord);

    /**
     * Pointer version of {@link #glFogCoordd FogCoordd}.
     *
     * @param coord the fog coordinate value
     * @see <a href="https://docs.gl/gl3/glFogCoord">Reference Page</a> - <em>This function is deprecated and unavailable in the Core profile</em>
     */
    void glFogCoorddv(@NativeType("GLdouble const *") DoubleBuffer coord);

    /**
     * Array version of: {@link #glFogCoorddv FogCoorddv}
     *
     * @see <a href="https://docs.gl/gl3/glFogCoord">Reference Page</a> - <em>This function is deprecated and unavailable in the Core profile</em>
     */
    default void glFogCoorddv(@NativeType("GLdouble const *") double[] coord) {
        glFogCoorddv(DoubleBuffer.wrap(coord));
    }

}
