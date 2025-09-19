package de.verdox.polylwjgl3.gl.functions.gl;

import java.nio.*;

import org.lwjgl.system.*;

public interface glColor3dv {

/**
 * Unsafe version of: {@link #glColor3dv Color3dv}
 */
    public void nglColor3dv(long v);

/**
 * Pointer version of {@link #glColor3d Color3d}.
 *
 * @param v the color buffer
 *
 * @see <a href="https://docs.gl/gl3/glColor">Reference Page</a> - <em>This function is deprecated and unavailable in the Core profile</em>
 */
    public void glColor3dv(@NativeType("GLdouble const *") DoubleBuffer v);

/**
 * Array version of: {@link #glColor3dv Color3dv}
 *
 * @see <a href="https://docs.gl/gl3/glColor">Reference Page</a> - <em>This function is deprecated and unavailable in the Core profile</em>
 */
    default void glColor3dv(@NativeType("GLdouble const *") double[] v) {
        glColor3dv(DoubleBuffer.wrap(v));
    }

}
