package androidx.media3.common.util;

import android.opengl.GLES20;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
@UnstableApi
public final class GlProgram {

    /* JADX INFO: renamed from: a */
    private final int f39861a;

    /* JADX INFO: renamed from: b */
    private final Attribute[] f39862b;

    /* JADX INFO: renamed from: c */
    private final Uniform[] f39863c;

    /* JADX INFO: renamed from: d */
    private final Map f39864d;

    /* JADX INFO: renamed from: e */
    private final Map f39865e;

    /* JADX INFO: loaded from: classes4.dex */
    private static final class Attribute {

        /* JADX INFO: renamed from: a */
        public final String f39866a;

        /* JADX INFO: renamed from: b */
        private final int f39867b;

        /* JADX INFO: renamed from: c */
        private final int f39868c;

        private Attribute(String str, int i3, int i4) {
            this.f39866a = str;
            this.f39867b = i3;
            this.f39868c = i4;
        }

        /* JADX INFO: renamed from: a */
        public static Attribute m32710a(int i3, int i4) {
            int[] iArr = new int[1];
            GLES20.glGetProgramiv(i3, 35722, iArr, 0);
            int i5 = iArr[0];
            byte[] bArr = new byte[i5];
            GLES20.glGetActiveAttrib(i3, i4, i5, new int[1], 0, new int[1], 0, new int[1], 0, bArr, 0);
            String str = new String(bArr, 0, GlProgram.m32706h(bArr));
            return new Attribute(str, i4, GlProgram.m32704f(i3, str));
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    private static final class Uniform {

        /* JADX INFO: renamed from: a */
        public final String f39869a;

        /* JADX INFO: renamed from: b */
        private final int f39870b;

        /* JADX INFO: renamed from: c */
        private final int f39871c;

        /* JADX INFO: renamed from: d */
        private final float[] f39872d = new float[16];

        /* JADX INFO: renamed from: e */
        private final int[] f39873e = new int[4];

        private Uniform(String str, int i3, int i4) {
            this.f39869a = str;
            this.f39870b = i3;
            this.f39871c = i4;
        }

        /* JADX INFO: renamed from: a */
        public static Uniform m32711a(int i3, int i4) {
            int[] iArr = new int[1];
            GLES20.glGetProgramiv(i3, 35719, iArr, 0);
            int[] iArr2 = new int[1];
            int i5 = iArr[0];
            byte[] bArr = new byte[i5];
            GLES20.glGetActiveUniform(i3, i4, i5, new int[1], 0, new int[1], 0, iArr2, 0, bArr, 0);
            String str = new String(bArr, 0, GlProgram.m32706h(bArr));
            return new Uniform(str, GlProgram.m32707i(i3, str), iArr2[0]);
        }
    }

    public GlProgram(String str, String str2) throws GlUtil.GlException {
        int iGlCreateProgram = GLES20.glCreateProgram();
        this.f39861a = iGlCreateProgram;
        GlUtil.m32713b();
        m32703d(iGlCreateProgram, 35633, str);
        m32703d(iGlCreateProgram, 35632, str2);
        GLES20.glLinkProgram(iGlCreateProgram);
        int[] iArr = {0};
        GLES20.glGetProgramiv(iGlCreateProgram, 35714, iArr, 0);
        GlUtil.m32714c(iArr[0] == 1, "Unable to link shader program: \n" + GLES20.glGetProgramInfoLog(iGlCreateProgram));
        GLES20.glUseProgram(iGlCreateProgram);
        this.f39864d = new HashMap();
        int[] iArr2 = new int[1];
        GLES20.glGetProgramiv(iGlCreateProgram, 35721, iArr2, 0);
        this.f39862b = new Attribute[iArr2[0]];
        for (int i3 = 0; i3 < iArr2[0]; i3++) {
            Attribute attributeM32710a = Attribute.m32710a(this.f39861a, i3);
            this.f39862b[i3] = attributeM32710a;
            this.f39864d.put(attributeM32710a.f39866a, attributeM32710a);
        }
        this.f39865e = new HashMap();
        int[] iArr3 = new int[1];
        GLES20.glGetProgramiv(this.f39861a, 35718, iArr3, 0);
        this.f39863c = new Uniform[iArr3[0]];
        for (int i4 = 0; i4 < iArr3[0]; i4++) {
            Uniform uniformM32711a = Uniform.m32711a(this.f39861a, i4);
            this.f39863c[i4] = uniformM32711a;
            this.f39865e.put(uniformM32711a.f39869a, uniformM32711a);
        }
        GlUtil.m32713b();
    }

    /* JADX INFO: renamed from: d */
    private static void m32703d(int i3, int i4, String str) throws GlUtil.GlException {
        int iGlCreateShader = GLES20.glCreateShader(i4);
        GLES20.glShaderSource(iGlCreateShader, str);
        GLES20.glCompileShader(iGlCreateShader);
        int[] iArr = {0};
        GLES20.glGetShaderiv(iGlCreateShader, 35713, iArr, 0);
        GlUtil.m32714c(iArr[0] == 1, GLES20.glGetShaderInfoLog(iGlCreateShader) + ", source: " + str);
        GLES20.glAttachShader(i3, iGlCreateShader);
        GLES20.glDeleteShader(iGlCreateShader);
        GlUtil.m32713b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static int m32704f(int i3, String str) {
        return GLES20.glGetAttribLocation(i3, str);
    }

    /* JADX INFO: renamed from: g */
    private int m32705g(String str) {
        return m32704f(this.f39861a, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public static int m32706h(byte[] bArr) {
        for (int i3 = 0; i3 < bArr.length; i3++) {
            if (bArr[i3] == 0) {
                return i3;
            }
        }
        return bArr.length;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static int m32707i(int i3, String str) {
        return GLES20.glGetUniformLocation(i3, str);
    }

    /* JADX INFO: renamed from: e */
    public int m32708e(String str) throws GlUtil.GlException {
        int iM32705g = m32705g(str);
        GLES20.glEnableVertexAttribArray(iM32705g);
        GlUtil.m32713b();
        return iM32705g;
    }

    /* JADX INFO: renamed from: j */
    public int m32709j(String str) {
        return m32707i(this.f39861a, str);
    }
}
