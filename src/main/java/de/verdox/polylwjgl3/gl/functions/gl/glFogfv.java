package de.verdox.polylwjgl3.gl.functions.gl;

import org.lwjgl.system.NativeType;

import java.nio.FloatBuffer;

public interface glFogfv {

    /**
     * Unsafe version of: {@link #glFogfv Fogfv}
     */
    void nglFogfv(int pname, long params);

    /**
     * Pointer version of {@link #glFogf Fogf}.
     *
     * @param pname  the fog parameter. One of:<br><table><tr><td>{@link #GL_FOG_DENSITY FOG_DENSITY}</td><td>{@link #GL_FOG_START FOG_START}</td><td>{@link #GL_FOG_END FOG_END}</td></tr></table>
     * @param params the fog parameter buffer
     * @see <a href="https://docs.gl/gl3/glFog">Reference Page</a> - <em>This function is deprecated and unavailable in the Core profile</em>
     */
    void glFogfv(@NativeType("GLenum") int pname, @NativeType("GLfloat const *") FloatBuffer params);

    /**
     * Array version of: {@link #glFogfv Fogfv}
     *
     * @see <a href="https://docs.gl/gl3/glFog">Reference Page</a> - <em>This function is deprecated and unavailable in the Core profile</em>
     */
    default void glFogfv(@NativeType("GLenum") int pname, @NativeType("GLfloat const *") float[] params) {
        glFogfv(pname, FloatBuffer.wrap(params));
    }

}
