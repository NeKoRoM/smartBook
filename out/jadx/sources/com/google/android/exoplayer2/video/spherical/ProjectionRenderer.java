package com.google.android.exoplayer2.video.spherical;

import android.opengl.GLES20;
import android.util.Log;
import com.google.android.exoplayer2.util.GlProgram;
import com.google.android.exoplayer2.util.GlUtil;
import java.nio.Buffer;
import java.nio.FloatBuffer;

/* JADX INFO: loaded from: classes14.dex */
@Deprecated
final class ProjectionRenderer {

    /* JADX INFO: renamed from: j */
    private static final float[] f80918j = {1.0f, 0.0f, 0.0f, 0.0f, -1.0f, 0.0f, 0.0f, 1.0f, 1.0f};

    /* JADX INFO: renamed from: k */
    private static final float[] f80919k = {1.0f, 0.0f, 0.0f, 0.0f, -0.5f, 0.0f, 0.0f, 0.5f, 1.0f};

    /* JADX INFO: renamed from: l */
    private static final float[] f80920l = {1.0f, 0.0f, 0.0f, 0.0f, -0.5f, 0.0f, 0.0f, 1.0f, 1.0f};

    /* JADX INFO: renamed from: m */
    private static final float[] f80921m = {0.5f, 0.0f, 0.0f, 0.0f, -1.0f, 0.0f, 0.0f, 1.0f, 1.0f};

    /* JADX INFO: renamed from: n */
    private static final float[] f80922n = {0.5f, 0.0f, 0.0f, 0.0f, -1.0f, 0.0f, 0.5f, 1.0f, 1.0f};

    /* JADX INFO: renamed from: a */
    private int f80923a;

    /* JADX INFO: renamed from: b */
    private MeshData f80924b;

    /* JADX INFO: renamed from: c */
    private MeshData f80925c;

    /* JADX INFO: renamed from: d */
    private GlProgram f80926d;

    /* JADX INFO: renamed from: e */
    private int f80927e;

    /* JADX INFO: renamed from: f */
    private int f80928f;

    /* JADX INFO: renamed from: g */
    private int f80929g;

    /* JADX INFO: renamed from: h */
    private int f80930h;

    /* JADX INFO: renamed from: i */
    private int f80931i;

    /* JADX INFO: loaded from: classes8.dex */
    private static class MeshData {

        /* JADX INFO: renamed from: a */
        private final int f80932a;

        /* JADX INFO: renamed from: b */
        private final FloatBuffer f80933b;

        /* JADX INFO: renamed from: c */
        private final FloatBuffer f80934c;

        /* JADX INFO: renamed from: d */
        private final int f80935d;

        public MeshData(Projection.SubMesh subMesh) {
            this.f80932a = subMesh.m74335a();
            this.f80933b = GlUtil.m73704g(subMesh.f80916c);
            this.f80934c = GlUtil.m73704g(subMesh.f80917d);
            int i3 = subMesh.f80915b;
            if (i3 == 1) {
                this.f80935d = 5;
            } else if (i3 != 2) {
                this.f80935d = 4;
            } else {
                this.f80935d = 6;
            }
        }
    }

    ProjectionRenderer() {
    }

    /* JADX INFO: renamed from: c */
    public static boolean m74343c(Projection projection) {
        Projection.Mesh mesh = projection.f80909a;
        Projection.Mesh mesh2 = projection.f80910b;
        return mesh.m74334b() == 1 && mesh.m74333a(0).f80914a == 0 && mesh2.m74334b() == 1 && mesh2.m74333a(0).f80914a == 0;
    }

    /* JADX INFO: renamed from: a */
    public void m74344a(int i3, float[] fArr, boolean z2) {
        float[] fArr2;
        MeshData meshData = z2 ? this.f80925c : this.f80924b;
        if (meshData == null) {
            return;
        }
        int i4 = this.f80923a;
        if (i4 == 1) {
            fArr2 = z2 ? f80920l : f80919k;
        } else if (i4 == 2) {
            fArr2 = z2 ? f80922n : f80921m;
        } else {
            fArr2 = f80918j;
        }
        GLES20.glUniformMatrix3fv(this.f80928f, 1, false, fArr2, 0);
        GLES20.glUniformMatrix4fv(this.f80927e, 1, false, fArr, 0);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(36197, i3);
        GLES20.glUniform1i(this.f80931i, 0);
        try {
            GlUtil.m73701d();
        } catch (GlUtil.GlException e3) {
            Log.e("ProjectionRenderer", "Failed to bind uniforms", e3);
        }
        GLES20.glVertexAttribPointer(this.f80929g, 3, 5126, false, 12, (Buffer) meshData.f80933b);
        try {
            GlUtil.m73701d();
        } catch (GlUtil.GlException e4) {
            Log.e("ProjectionRenderer", "Failed to load position data", e4);
        }
        GLES20.glVertexAttribPointer(this.f80930h, 2, 5126, false, 8, (Buffer) meshData.f80934c);
        try {
            GlUtil.m73701d();
        } catch (GlUtil.GlException e5) {
            Log.e("ProjectionRenderer", "Failed to load texture data", e5);
        }
        GLES20.glDrawArrays(meshData.f80935d, 0, meshData.f80932a);
        try {
            GlUtil.m73701d();
        } catch (GlUtil.GlException e6) {
            Log.e("ProjectionRenderer", "Failed to render", e6);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m74345b() {
        try {
            GlProgram glProgram = new GlProgram("uniform mat4 uMvpMatrix;\nuniform mat3 uTexMatrix;\nattribute vec4 aPosition;\nattribute vec2 aTexCoords;\nvarying vec2 vTexCoords;\n// Standard transformation.\nvoid main() {\n  gl_Position = uMvpMatrix * aPosition;\n  vTexCoords = (uTexMatrix * vec3(aTexCoords, 1)).xy;\n}\n", "// This is required since the texture data is GL_TEXTURE_EXTERNAL_OES.\n#extension GL_OES_EGL_image_external : require\nprecision mediump float;\n// Standard texture rendering shader.\nuniform samplerExternalOES uTexture;\nvarying vec2 vTexCoords;\nvoid main() {\n  gl_FragColor = texture2D(uTexture, vTexCoords);\n}\n");
            this.f80926d = glProgram;
            this.f80927e = glProgram.m73695j("uMvpMatrix");
            this.f80928f = this.f80926d.m73695j("uTexMatrix");
            this.f80929g = this.f80926d.m73694e("aPosition");
            this.f80930h = this.f80926d.m73694e("aTexCoords");
            this.f80931i = this.f80926d.m73695j("uTexture");
        } catch (GlUtil.GlException e3) {
            Log.e("ProjectionRenderer", "Failed to initialize the program", e3);
        }
    }

    /* JADX INFO: renamed from: d */
    public void m74346d(Projection projection) {
        if (m74343c(projection)) {
            this.f80923a = projection.f80911c;
            MeshData meshData = new MeshData(projection.f80909a.m74333a(0));
            this.f80924b = meshData;
            if (!projection.f80912d) {
                meshData = new MeshData(projection.f80910b.m74333a(0));
            }
            this.f80925c = meshData;
        }
    }
}
