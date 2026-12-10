package com.yandex.mobile.ads.impl;

import android.opengl.GLES20;
import androidx.annotation.Nullable;
import java.nio.Buffer;
import java.nio.FloatBuffer;

/* JADX INFO: loaded from: classes10.dex */
final class cg1 {

    /* JADX INFO: renamed from: i */
    private static final float[] f150998i = {1.0f, 0.0f, 0.0f, 0.0f, -1.0f, 0.0f, 0.0f, 1.0f, 1.0f};

    /* JADX INFO: renamed from: j */
    private static final float[] f150999j = {1.0f, 0.0f, 0.0f, 0.0f, -0.5f, 0.0f, 0.0f, 0.5f, 1.0f};

    /* JADX INFO: renamed from: k */
    private static final float[] f151000k = {0.5f, 0.0f, 0.0f, 0.0f, -1.0f, 0.0f, 0.0f, 1.0f, 1.0f};

    /* JADX INFO: renamed from: a */
    private int f151001a;

    /* JADX INFO: renamed from: b */
    @Nullable
    private C21408a f151002b;

    /* JADX INFO: renamed from: c */
    private na0 f151003c;

    /* JADX INFO: renamed from: d */
    private int f151004d;

    /* JADX INFO: renamed from: e */
    private int f151005e;

    /* JADX INFO: renamed from: f */
    private int f151006f;

    /* JADX INFO: renamed from: g */
    private int f151007g;

    /* JADX INFO: renamed from: h */
    private int f151008h;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.cg1$a */
    private static class C21408a {

        /* JADX INFO: renamed from: a */
        private final int f151009a;

        /* JADX INFO: renamed from: b */
        private final FloatBuffer f151010b;

        /* JADX INFO: renamed from: c */
        private final FloatBuffer f151011c;

        /* JADX INFO: renamed from: d */
        private final int f151012d;

        public C21408a(ag1.C21276b c21276b) {
            this.f151009a = c21276b.m133952a();
            this.f151010b = oa0.m139390a(c21276b.f149942c);
            this.f151011c = oa0.m139390a(c21276b.f149943d);
            int i3 = c21276b.f149941b;
            if (i3 == 1) {
                this.f151012d = 5;
            } else if (i3 != 2) {
                this.f151012d = 4;
            } else {
                this.f151012d = 6;
            }
        }
    }

    cg1() {
    }

    /* JADX INFO: renamed from: a */
    public final void m134920a() {
        na0 na0Var = new na0();
        this.f151003c = na0Var;
        this.f151004d = na0Var.m139091b("uMvpMatrix");
        this.f151005e = this.f151003c.m139091b("uTexMatrix");
        this.f151006f = this.f151003c.m139090a("aPosition");
        this.f151007g = this.f151003c.m139090a("aTexCoords");
        this.f151008h = this.f151003c.m139091b("uTexture");
    }

    /* JADX INFO: renamed from: a */
    public final void m134921a(int i3, float[] fArr) {
        float[] fArr2;
        C21408a c21408a = this.f151002b;
        if (c21408a == null) {
            return;
        }
        int i4 = this.f151001a;
        if (i4 == 1) {
            fArr2 = f150999j;
        } else {
            fArr2 = i4 == 2 ? f151000k : f150998i;
        }
        GLES20.glUniformMatrix3fv(this.f151005e, 1, false, fArr2, 0);
        GLES20.glUniformMatrix4fv(this.f151004d, 1, false, fArr, 0);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(36197, i3);
        GLES20.glUniform1i(this.f151008h, 0);
        oa0.m139391a();
        GLES20.glVertexAttribPointer(this.f151006f, 3, 5126, false, 12, (Buffer) c21408a.f151010b);
        oa0.m139391a();
        GLES20.glVertexAttribPointer(this.f151007g, 2, 5126, false, 8, (Buffer) c21408a.f151011c);
        oa0.m139391a();
        GLES20.glDrawArrays(c21408a.f151012d, 0, c21408a.f151009a);
        oa0.m139391a();
    }

    /* JADX INFO: renamed from: a */
    public final void m134922a(ag1 ag1Var) {
        ag1.C21275a c21275a = ag1Var.f149935a;
        ag1.C21275a c21275a2 = ag1Var.f149936b;
        if (c21275a.m133951b() == 1 && c21275a.m133950a().f149940a == 0 && c21275a2.m133951b() == 1 && c21275a2.m133950a().f149940a == 0) {
            this.f151001a = ag1Var.f149937c;
            this.f151002b = new C21408a(ag1Var.f149935a.m133950a());
            if (ag1Var.f149938d) {
                return;
            }
            new C21408a(ag1Var.f149936b.m133950a());
        }
    }
}
