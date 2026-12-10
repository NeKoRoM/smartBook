package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.opengl.EGL14;
import android.opengl.GLES20;
import android.opengl.GLU;
import android.util.Base64;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.nio.charset.Charset;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* JADX INFO: loaded from: classes10.dex */
public final class oa0 {

    /* JADX INFO: renamed from: a */
    private static final pa0 f156220a = gg1.m136691c();

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ int f156221b = 0;

    /* JADX INFO: renamed from: a */
    public static FloatBuffer m139390a(float[] fArr) {
        return (FloatBuffer) ByteBuffer.allocateDirect(fArr.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer().put(fArr).flip();
    }

    /* JADX INFO: renamed from: a */
    public static void m139391a() {
        int i3 = 0;
        while (true) {
            int iGlGetError = GLES20.glGetError();
            if (iGlGetError == 0) {
                break;
            }
            oo0.m139503b("GlUtil", "glError: " + GLU.gluErrorString(iGlGetError));
            i3 = iGlGetError;
        }
        if (i3 != 0) {
            oo0.m139503b("GlUtil", "glError: " + GLU.gluErrorString(i3));
        }
    }

    /* JADX INFO: renamed from: a */
    static void m139392a(String str) {
        oo0.m139503b("GlUtil", str);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x003f, code lost:
    
        if (new java.lang.String(r3, r6).equals(com.yandex.mobile.ads.impl.u12.f159072d) != false) goto L11;
     */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean m139393a(Context context) {
        String strEglQueryString;
        int i3 = u12.f159069a;
        if (i3 < 24) {
            return false;
        }
        if (i3 < 26) {
            f156220a.getClass();
            byte[] bArrDecode = Base64.decode("c2Ftc3VuZw==", 0);
            Intrinsics.m151743i(bArrDecode, "decode(...)");
            Charset charset = Charsets.UTF_8;
            if (!new String(bArrDecode, charset).equals(u12.f159071c)) {
                byte[] bArrDecode2 = Base64.decode("WFQxNjUw", 0);
                Intrinsics.m151743i(bArrDecode2, "decode(...)");
            }
            return false;
        }
        return (i3 >= 26 || context.getPackageManager().hasSystemFeature("android.hardware.vr.high_performance")) && (strEglQueryString = EGL14.eglQueryString(EGL14.eglGetDisplay(0), 12373)) != null && strEglQueryString.contains("EGL_EXT_protected_content");
    }

    /* JADX INFO: renamed from: b */
    public static int m139394b() {
        if (u12.m141302a(EGL14.eglGetCurrentContext(), EGL14.EGL_NO_CONTEXT)) {
            oo0.m139503b("GlUtil", "No current context");
        }
        int[] iArr = new int[1];
        GLES20.glGenTextures(1, iArr, 0);
        m139391a();
        int i3 = iArr[0];
        GLES20.glBindTexture(36197, i3);
        m139391a();
        GLES20.glTexParameteri(36197, 10240, 9729);
        m139391a();
        GLES20.glTexParameteri(36197, 10241, 9729);
        m139391a();
        GLES20.glTexParameteri(36197, 10242, 33071);
        m139391a();
        GLES20.glTexParameteri(36197, 10243, 33071);
        m139391a();
        return i3;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m139395c() {
        String strEglQueryString;
        return u12.f159069a >= 17 && (strEglQueryString = EGL14.eglQueryString(EGL14.eglGetDisplay(0), 12373)) != null && strEglQueryString.contains("EGL_KHR_surfaceless_context");
    }
}
