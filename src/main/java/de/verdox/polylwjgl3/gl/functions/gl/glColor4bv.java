package de.verdox.polylwjgl3.gl.functions.gl;

import java.nio.*;

import org.lwjgl.system.*;

public interface glColor4bv {

/**
 * Unsafe version of: {@link #glColor4bv Color4bv}
 */
    public void nglColor4bv(long v);

/**
 * Pointer version of {@link #glColor4b Color4b}.
 *
 * @param v the color buffer
 *
 * @see <a href="https://docs.gl/gl3/glColor">Reference Page</a> - <em>This function is deprecated and unavailable in the Core profile</em>
 */
    public void glColor4bv(@NativeType("GLbyte const *") ByteBuffer v);

}
