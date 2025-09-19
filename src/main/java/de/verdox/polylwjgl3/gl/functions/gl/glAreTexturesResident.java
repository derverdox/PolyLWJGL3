package de.verdox.polylwjgl3.gl.functions.gl;

import org.lwjgl.system.NativeType;

import java.nio.ByteBuffer;
import java.nio.IntBuffer;

public interface glAreTexturesResident {

    /**
     * Unsafe version of: {@link #glAreTexturesResident AreTexturesResident}
     *
     * @param n the number of texture objects in {@code textures}
     */
    boolean nglAreTexturesResident(int n, long textures, long residences);

    /**
     * Returns {@link #GL_TRUE TRUE} if all of the texture objects named in textures are resident, or if the implementation does not distinguish a working set. If
     * at least one of the texture objects named in textures is not resident, then {@link #GL_FALSE FALSE} is returned, and the residence of each texture object is
     * returned in residences. Otherwise the contents of residences are not changed.
     *
     * @param textures   an array of texture objects
     * @param residences returns the residences of each texture object
     * @see <a href="https://docs.gl/gl3/glAreTexturesResident">Reference Page</a> - <em>This function is deprecated and unavailable in the Core profile</em>
     */
    @NativeType("GLboolean")
    boolean glAreTexturesResident(@NativeType("GLuint const *") IntBuffer textures, @NativeType("GLboolean *") ByteBuffer residences);

    /**
     * Returns {@link #GL_TRUE TRUE} if all of the texture objects named in textures are resident, or if the implementation does not distinguish a working set. If
     * at least one of the texture objects named in textures is not resident, then {@link #GL_FALSE FALSE} is returned, and the residence of each texture object is
     * returned in residences. Otherwise the contents of residences are not changed.
     *
     * @param residences returns the residences of each texture object
     * @see <a href="https://docs.gl/gl3/glAreTexturesResident">Reference Page</a> - <em>This function is deprecated and unavailable in the Core profile</em>
     */
    @NativeType("GLboolean")
    default boolean glAreTexturesResident(@NativeType("GLuint const *") int texture, @NativeType("GLboolean *") ByteBuffer residences) {
        return glAreTexturesResident(IntBuffer.wrap(new int[]{texture}), residences);
    }

    /**
     * Array version of: {@link #glAreTexturesResident AreTexturesResident}
     *
     * @see <a href="https://docs.gl/gl3/glAreTexturesResident">Reference Page</a> - <em>This function is deprecated and unavailable in the Core profile</em>
     */
    @NativeType("GLboolean")
    default boolean glAreTexturesResident(@NativeType("GLuint const *") int[] textures, @NativeType("GLboolean *") ByteBuffer residences) {
        return glAreTexturesResident(IntBuffer.wrap(textures), residences);
    }

}
