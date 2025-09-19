package de.verdox.polylwjgl3.gl.functions.gl;

import java.nio.*;

import org.lwjgl.system.*;

public interface glColor3bv {

/**
 * Unsafe version of: {@link #glColor3bv Color3bv}
 */
    public void nglColor3bv(long v);

/**
 * Byte pointer version of {@link #glColor3b Color3b}.
 *
 * @param v the color buffer
 *
 * @see <a href="https://docs.gl/gl3/glColor">Reference Page</a> - <em>This function is deprecated and unavailable in the Core profile</em>
 */
    public void glColor3bv(@NativeType("GLbyte const *") ByteBuffer v);

}
