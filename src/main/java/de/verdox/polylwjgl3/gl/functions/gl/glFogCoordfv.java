package de.verdox.polylwjgl3.gl.functions.gl;

import org.lwjgl.system.NativeType;

import java.nio.FloatBuffer;

public interface glFogCoordfv {

    /**
     * Unsafe version of: {@link #glFogCoordfv FogCoordfv}
     */
    void nglFogCoordfv(long coord);

    /**
     * Pointer version of {@link #glFogCoordf FogCoordf}.
     *
     * @param coord the fog coordinate value
     * @see <a href="https://docs.gl/gl3/glFogCoord">Reference Page</a> - <em>This function is deprecated and unavailable in the Core profile</em>
     */
    void glFogCoordfv(@NativeType("GLfloat const *") FloatBuffer coord);

    /**
     * Array version of: {@link #glFogCoordfv FogCoordfv}
     *
     * @see <a href="https://docs.gl/gl3/glFogCoord">Reference Page</a> - <em>This function is deprecated and unavailable in the Core profile</em>
     */
    default void glFogCoordfv(@NativeType("GLfloat const *") float[] coord) {
        glFogCoordfv(FloatBuffer.wrap(coord));
    }

}
