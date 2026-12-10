package androidx.media3.exoplayer.video.spherical;

import android.opengl.GLES20;
import android.util.Log;
import androidx.media3.common.util.GlProgram;
import androidx.media3.common.util.GlUtil;
import java.nio.Buffer;
import java.nio.FloatBuffer;

/* JADX INFO: loaded from: classes10.dex */
final class ProjectionRenderer {

    /* JADX INFO: renamed from: j */
    private static final float[] f43849j = {1.0f, 0.0f, 0.0f, 0.0f, -1.0f, 0.0f, 0.0f, 1.0f, 1.0f};

    /* JADX INFO: renamed from: k */
    private static final float[] f43850k = {1.0f, 0.0f, 0.0f, 0.0f, -0.5f, 0.0f, 0.0f, 0.5f, 1.0f};

    /* JADX INFO: renamed from: l */
    private static final float[] f43851l = {1.0f, 0.0f, 0.0f, 0.0f, -0.5f, 0.0f, 0.0f, 1.0f, 1.0f};

    /* JADX INFO: renamed from: m */
    private static final float[] f43852m = {0.5f, 0.0f, 0.0f, 0.0f, -1.0f, 0.0f, 0.0f, 1.0f, 1.0f};

    /* JADX INFO: renamed from: n */
    private static final float[] f43853n = {0.5f, 0.0f, 0.0f, 0.0f, -1.0f, 0.0f, 0.5f, 1.0f, 1.0f};

    /* JADX INFO: renamed from: a */
    private int f43854a;

    /* JADX INFO: renamed from: b */
    private MeshData f43855b;

    /* JADX INFO: renamed from: c */
    private MeshData f43856c;

    /* JADX INFO: renamed from: d */
    private GlProgram f43857d;

    /* JADX INFO: renamed from: e */
    private int f43858e;

    /* JADX INFO: renamed from: f */
    private int f43859f;

    /* JADX INFO: renamed from: g */
    private int f43860g;

    /* JADX INFO: renamed from: h */
    private int f43861h;

    /* JADX INFO: renamed from: i */
    private int f43862i;

    /* JADX INFO: loaded from: classes13.dex */
    private static class MeshData {

        /* JADX INFO: renamed from: a */
        private final int f43863a;

        /* JADX INFO: renamed from: b */
        private final FloatBuffer f43864b;

        /* JADX INFO: renamed from: c */
        private final FloatBuffer f43865c;

        /* JADX INFO: renamed from: d */
        private final int f43866d;

        public MeshData(Projection.SubMesh subMesh) {
            this.f43863a = subMesh.m37124a();
            this.f43864b = GlUtil.m32716e(subMesh.f43847c);
            this.f43865c = GlUtil.m32716e(subMesh.f43848d);
            int i3 = subMesh.f43846b;
            if (i3 == 1) {
                this.f43866d = 5;
            } else if (i3 != 2) {
                this.f43866d = 4;
            } else {
                this.f43866d = 6;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static boolean m37132c(Projection projection) {
        Projection.Mesh mesh = projection.f43840a;
        Projection.Mesh mesh2 = projection.f43841b;
        return mesh.m37123b() == 1 && mesh.m37122a(0).f43845a == 0 && mesh2.m37123b() == 1 && mesh2.m37122a(0).f43845a == 0;
    }

    /* JADX INFO: renamed from: a */
    public void m37133a(int i3, float[] fArr, boolean z2) {
        float[] fArr2;
        MeshData meshData = z2 ? this.f43856c : this.f43855b;
        if (meshData == null) {
            return;
        }
        int i4 = this.f43854a;
        if (i4 == 1) {
            fArr2 = z2 ? f43851l : f43850k;
        } else if (i4 == 2) {
            fArr2 = z2 ? f43853n : f43852m;
        } else {
            fArr2 = f43849j;
        }
        GLES20.glUniformMatrix3fv(this.f43859f, 1, false, fArr2, 0);
        GLES20.glUniformMatrix4fv(this.f43858e, 1, false, fArr, 0);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(36197, i3);
        GLES20.glUniform1i(this.f43862i, 0);
        try {
            GlUtil.m32713b();
        } catch (GlUtil.GlException e3) {
            Log.e("ProjectionRenderer", "Failed to bind uniforms", e3);
        }
        GLES20.glVertexAttribPointer(this.f43860g, 3, 5126, false, 12, (Buffer) meshData.f43864b);
        try {
            GlUtil.m32713b();
        } catch (GlUtil.GlException e4) {
            Log.e("ProjectionRenderer", "Failed to load position data", e4);
        }
        GLES20.glVertexAttribPointer(this.f43861h, 2, 5126, false, 8, (Buffer) meshData.f43865c);
        try {
            GlUtil.m32713b();
        } catch (GlUtil.GlException e5) {
            Log.e("ProjectionRenderer", "Failed to load texture data", e5);
        }
        GLES20.glDrawArrays(meshData.f43866d, 0, meshData.f43863a);
        try {
            GlUtil.m32713b();
        } catch (GlUtil.GlException e6) {
            Log.e("ProjectionRenderer", "Failed to render", e6);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m37134b() {
        try {
            GlProgram glProgram = new GlProgram("uniform mat4 uMvpMatrix;\nuniform mat3 uTexMatrix;\nattribute vec4 aPosition;\nattribute vec2 aTexCoords;\nvarying vec2 vTexCoords;\n// Standard transformation.\nvoid main() {\n  gl_Position = uMvpMatrix * aPosition;\n  vTexCoords = (uTexMatrix * vec3(aTexCoords, 1)).xy;\n}\n", "// This is required since the texture data is GL_TEXTURE_EXTERNAL_OES.\n#extension GL_OES_EGL_image_external : require\nprecision mediump float;\n// Standard texture rendering shader.\nuniform samplerExternalOES uTexture;\nvarying vec2 vTexCoords;\nvoid main() {\n  gl_FragColor = texture2D(uTexture, vTexCoords);\n}\n");
            this.f43857d = glProgram;
            this.f43858e = glProgram.m32709j("uMvpMatrix");
            this.f43859f = this.f43857d.m32709j("uTexMatrix");
            this.f43860g = this.f43857d.m32708e("aPosition");
            this.f43861h = this.f43857d.m32708e("aTexCoords");
            this.f43862i = this.f43857d.m32709j("uTexture");
        } catch (GlUtil.GlException e3) {
            Log.e("ProjectionRenderer", "Failed to initialize the program", e3);
        }
    }

    /* JADX INFO: renamed from: d */
    public void m37135d(Projection projection) {
        if (m37132c(projection)) {
            this.f43854a = projection.f43842c;
            MeshData meshData = new MeshData(projection.f43840a.m37122a(0));
            this.f43855b = meshData;
            if (!projection.f43843d) {
                meshData = new MeshData(projection.f43841b.m37122a(0));
            }
            this.f43856c = meshData;
        }
    }
}
