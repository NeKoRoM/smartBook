package com.google.android.exoplayer2.util;

import android.opengl.GLES20;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes10.dex */
@Deprecated
public final class GlProgram {

    /* JADX INFO: renamed from: a */
    private final int f80469a;

    /* JADX INFO: renamed from: b */
    private final Attribute[] f80470b;

    /* JADX INFO: renamed from: c */
    private final Uniform[] f80471c;

    /* JADX INFO: renamed from: d */
    private final Map f80472d;

    /* JADX INFO: renamed from: e */
    private final Map f80473e;

    private static final class Attribute {

        /* JADX INFO: renamed from: a */
        public final String f80474a;

        /* JADX INFO: renamed from: b */
        private final int f80475b;

        /* JADX INFO: renamed from: c */
        private final int f80476c;

        private Attribute(String str, int i3, int i4) {
            this.f80474a = str;
            this.f80475b = i3;
            this.f80476c = i4;
        }

        /* JADX INFO: renamed from: a */
        public static Attribute m73696a(int i3, int i4) {
            int[] iArr = new int[1];
            GLES20.glGetProgramiv(i3, 35722, iArr, 0);
            int i5 = iArr[0];
            byte[] bArr = new byte[i5];
            GLES20.glGetActiveAttrib(i3, i4, i5, new int[1], 0, new int[1], 0, new int[1], 0, bArr, 0);
            String str = new String(bArr, 0, GlProgram.m73692h(bArr));
            return new Attribute(str, i4, GlProgram.m73690f(i3, str));
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    private static final class Uniform {

        /* JADX INFO: renamed from: a */
        public final String f80477a;

        /* JADX INFO: renamed from: b */
        private final int f80478b;

        /* JADX INFO: renamed from: c */
        private final int f80479c;

        /* JADX INFO: renamed from: d */
        private final float[] f80480d = new float[16];

        private Uniform(String str, int i3, int i4) {
            this.f80477a = str;
            this.f80478b = i3;
            this.f80479c = i4;
        }

        /* JADX INFO: renamed from: a */
        public static Uniform m73697a(int i3, int i4) {
            int[] iArr = new int[1];
            GLES20.glGetProgramiv(i3, 35719, iArr, 0);
            int[] iArr2 = new int[1];
            int i5 = iArr[0];
            byte[] bArr = new byte[i5];
            GLES20.glGetActiveUniform(i3, i4, i5, new int[1], 0, new int[1], 0, iArr2, 0, bArr, 0);
            String str = new String(bArr, 0, GlProgram.m73692h(bArr));
            return new Uniform(str, GlProgram.m73693i(i3, str), iArr2[0]);
        }
    }

    public GlProgram(String str, String str2) throws GlUtil.GlException {
        int iGlCreateProgram = GLES20.glCreateProgram();
        this.f80469a = iGlCreateProgram;
        GlUtil.m73701d();
        m73689d(iGlCreateProgram, 35633, str);
        m73689d(iGlCreateProgram, 35632, str2);
        GLES20.glLinkProgram(iGlCreateProgram);
        int[] iArr = {0};
        GLES20.glGetProgramiv(iGlCreateProgram, 35714, iArr, 0);
        GlUtil.m73702e(iArr[0] == 1, "Unable to link shader program: \n" + GLES20.glGetProgramInfoLog(iGlCreateProgram));
        GLES20.glUseProgram(iGlCreateProgram);
        this.f80472d = new HashMap();
        int[] iArr2 = new int[1];
        GLES20.glGetProgramiv(iGlCreateProgram, 35721, iArr2, 0);
        this.f80470b = new Attribute[iArr2[0]];
        for (int i3 = 0; i3 < iArr2[0]; i3++) {
            Attribute attributeM73696a = Attribute.m73696a(this.f80469a, i3);
            this.f80470b[i3] = attributeM73696a;
            this.f80472d.put(attributeM73696a.f80474a, attributeM73696a);
        }
        this.f80473e = new HashMap();
        int[] iArr3 = new int[1];
        GLES20.glGetProgramiv(this.f80469a, 35718, iArr3, 0);
        this.f80471c = new Uniform[iArr3[0]];
        for (int i4 = 0; i4 < iArr3[0]; i4++) {
            Uniform uniformM73697a = Uniform.m73697a(this.f80469a, i4);
            this.f80471c[i4] = uniformM73697a;
            this.f80473e.put(uniformM73697a.f80477a, uniformM73697a);
        }
        GlUtil.m73701d();
    }

    /* JADX INFO: renamed from: d */
    private static void m73689d(int i3, int i4, String str) throws GlUtil.GlException {
        int iGlCreateShader = GLES20.glCreateShader(i4);
        GLES20.glShaderSource(iGlCreateShader, str);
        GLES20.glCompileShader(iGlCreateShader);
        int[] iArr = {0};
        GLES20.glGetShaderiv(iGlCreateShader, 35713, iArr, 0);
        GlUtil.m73702e(iArr[0] == 1, GLES20.glGetShaderInfoLog(iGlCreateShader) + ", source: " + str);
        GLES20.glAttachShader(i3, iGlCreateShader);
        GLES20.glDeleteShader(iGlCreateShader);
        GlUtil.m73701d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static int m73690f(int i3, String str) {
        return GLES20.glGetAttribLocation(i3, str);
    }

    /* JADX INFO: renamed from: g */
    private int m73691g(String str) {
        return m73690f(this.f80469a, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public static int m73692h(byte[] bArr) {
        for (int i3 = 0; i3 < bArr.length; i3++) {
            if (bArr[i3] == 0) {
                return i3;
            }
        }
        return bArr.length;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static int m73693i(int i3, String str) {
        return GLES20.glGetUniformLocation(i3, str);
    }

    /* JADX INFO: renamed from: e */
    public int m73694e(String str) throws GlUtil.GlException {
        int iM73691g = m73691g(str);
        GLES20.glEnableVertexAttribArray(iM73691g);
        GlUtil.m73701d();
        return iM73691g;
    }

    /* JADX INFO: renamed from: j */
    public int m73695j(String str) {
        return m73693i(this.f80469a, str);
    }
}
