package com.yandex.mobile.ads.impl;

import android.graphics.SurfaceTexture;
import android.media.MediaFormat;
import android.opengl.GLES20;
import android.opengl.Matrix;
import androidx.annotation.Nullable;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;
import okhttp3.internal.http2.Http2;

/* JADX INFO: loaded from: classes7.dex */
final class ym1 implements u62, InterfaceC22380rl {

    /* JADX INFO: renamed from: j */
    private int f161481j;

    /* JADX INFO: renamed from: k */
    private SurfaceTexture f161482k;

    /* JADX INFO: renamed from: n */
    @Nullable
    private byte[] f161485n;

    /* JADX INFO: renamed from: b */
    private final AtomicBoolean f161473b = new AtomicBoolean();

    /* JADX INFO: renamed from: c */
    private final AtomicBoolean f161474c = new AtomicBoolean(true);

    /* JADX INFO: renamed from: d */
    private final cg1 f161475d = new cg1();

    /* JADX INFO: renamed from: e */
    private final r80 f161476e = new r80();

    /* JADX INFO: renamed from: f */
    private final by1<Long> f161477f = new by1<>();

    /* JADX INFO: renamed from: g */
    private final by1<ag1> f161478g = new by1<>();

    /* JADX INFO: renamed from: h */
    private final float[] f161479h = new float[16];

    /* JADX INFO: renamed from: i */
    private final float[] f161480i = new float[16];

    /* JADX INFO: renamed from: l */
    private volatile int f161483l = 0;

    /* JADX INFO: renamed from: m */
    private int f161484m = -1;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m143270a(SurfaceTexture surfaceTexture) {
        this.f161473b.set(true);
    }

    /* JADX INFO: renamed from: a */
    public final SurfaceTexture m143272a() {
        GLES20.glClearColor(0.5f, 0.5f, 0.5f, 1.0f);
        oa0.m139391a();
        this.f161475d.m134920a();
        oa0.m139391a();
        this.f161481j = oa0.m139394b();
        SurfaceTexture surfaceTexture = new SurfaceTexture(this.f161481j);
        this.f161482k = surfaceTexture;
        surfaceTexture.setOnFrameAvailableListener(new SurfaceTexture.OnFrameAvailableListener() { // from class: com.yandex.mobile.ads.impl.az2
            @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
            public final void onFrameAvailable(SurfaceTexture surfaceTexture2) {
                this.f150163b.m143270a(surfaceTexture2);
            }
        });
        return this.f161482k;
    }

    /* JADX INFO: renamed from: a */
    public final void m143273a(int i3) {
        this.f161483l = i3;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x005d  */
    /* JADX WARN: Code duplicated, block: B:26:0x0088  */
    /* JADX WARN: Code duplicated, block: B:29:0x009d  */
    /* JADX WARN: Code duplicated, block: B:31:0x00ab A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:32:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:33:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:37:0x0119  */
    /* JADX WARN: Code duplicated, block: B:42:0x012a  */
    @Override // com.yandex.mobile.ads.impl.u62
    /* JADX INFO: renamed from: a */
    public final void mo141366a(long j3, long j4, k80 k80Var, @Nullable MediaFormat mediaFormat) {
        int i3;
        float radians;
        float radians2;
        int i4;
        float f3;
        float f4;
        float[] fArr;
        float[] fArr2;
        int i5;
        int i6;
        int i7;
        float f5;
        int i8;
        float f6;
        int i9;
        float f7;
        float f8;
        int i10;
        int i11;
        int i12;
        int i13;
        float f9;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        ym1 ym1Var = this;
        ym1Var.f161477f.m134649a(Long.valueOf(j3), j4);
        byte[] bArr = k80Var.f154465w;
        int i20 = k80Var.f154466x;
        byte[] bArr2 = ym1Var.f161485n;
        int i21 = ym1Var.f161484m;
        ym1Var.f161485n = bArr;
        if (i20 == -1) {
            i20 = ym1Var.f161483l;
        }
        ym1Var.f161484m = i20;
        if (i21 == i20 && Arrays.equals(bArr2, ym1Var.f161485n)) {
            return;
        }
        byte[] bArr3 = ym1Var.f161485n;
        ag1 ag1VarM134419a = bArr3 != null ? bg1.m134419a(ym1Var.f161484m, bArr3) : null;
        if (ag1VarM134419a != null) {
            ag1.C21275a c21275a = ag1VarM134419a.f149935a;
            ag1.C21275a c21275a2 = ag1VarM134419a.f149936b;
            if (c21275a.m133951b() != 1 || c21275a.m133950a().f149940a != 0 || c21275a2.m133951b() != 1 || c21275a2.m133950a().f149940a != 0) {
                i3 = ym1Var.f161484m;
                radians = (float) Math.toRadians(180.0f);
                radians2 = (float) Math.toRadians(360.0f);
                f3 = radians / 36;
                f4 = radians2 / 72;
                fArr = new float[15984];
                fArr2 = new float[10656];
                i5 = 0;
                i6 = 0;
                i7 = 0;
                for (i4 = 36; i5 < i4; i4 = 36) {
                    float f10 = radians / 2.0f;
                    f5 = (i5 * f3) - f10;
                    i8 = i5 + 1;
                    f6 = (i8 * f3) - f10;
                    i9 = 0;
                    while (i9 < 73) {
                        f7 = f6;
                        f8 = f5;
                        int i22 = i8;
                        i10 = i6;
                        i11 = i7;
                        i12 = 0;
                        for (i13 = 2; i12 < i13; i13 = 2) {
                            if (i12 == 0) {
                                f9 = f8;
                            } else {
                                f9 = f7;
                            }
                            float f11 = i9 * f4;
                            float f12 = f4;
                            i14 = i9;
                            float f13 = radians;
                            double d3 = 50.0f;
                            int i23 = i3;
                            double d4 = (3.1415927f + f11) - (radians2 / 2.0f);
                            double d5 = f9;
                            i15 = i12;
                            float f14 = f3;
                            fArr[i10] = -((float) (Math.cos(d5) * Math.sin(d4) * d3));
                            fArr[i10 + 1] = (float) (Math.sin(d5) * d3);
                            i16 = i10 + 3;
                            fArr[i10 + 2] = (float) (Math.cos(d5) * Math.cos(d4) * d3);
                            fArr2[i11] = f11 / radians2;
                            i17 = i11 + 2;
                            fArr2[i11 + 1] = ((i5 + i15) * f14) / f13;
                            if (i14 == 0 || i15 != 0) {
                                i18 = i14;
                                i19 = i15;
                                if (i18 == 72 || i19 != 1) {
                                    i10 = i16;
                                    i11 = i17;
                                }
                                i12 = i19 + 1;
                                i9 = i18;
                                f4 = f12;
                                radians = f13;
                                i3 = i23;
                                f3 = f14;
                            } else {
                                i19 = i15;
                                i18 = i14;
                            }
                            System.arraycopy(fArr, i10, fArr, i16, 3);
                            i10 += 6;
                            System.arraycopy(fArr2, i11, fArr2, i17, 2);
                            i11 += 4;
                            i12 = i19 + 1;
                            i9 = i18;
                            f4 = f12;
                            radians = f13;
                            i3 = i23;
                            f3 = f14;
                        }
                        i9++;
                        i7 = i11;
                        i6 = i10;
                        f5 = f8;
                        i8 = i22;
                        radians = radians;
                        i3 = i3;
                        f6 = f7;
                    }
                    i5 = i8;
                }
                ag1.C21275a c21275a3 = new ag1.C21275a(new ag1.C21276b(0, fArr, fArr2, 1));
                ag1VarM134419a = new ag1(c21275a3, c21275a3, i3);
                ym1Var = this;
            }
        } else {
            i3 = ym1Var.f161484m;
            radians = (float) Math.toRadians(180.0f);
            radians2 = (float) Math.toRadians(360.0f);
            f3 = radians / 36;
            f4 = radians2 / 72;
            fArr = new float[15984];
            fArr2 = new float[10656];
            i5 = 0;
            i6 = 0;
            i7 = 0;
            while (i5 < i4) {
                float f15 = radians / 2.0f;
                f5 = (i5 * f3) - f15;
                i8 = i5 + 1;
                f6 = (i8 * f3) - f15;
                i9 = 0;
                while (i9 < 73) {
                    f7 = f6;
                    f8 = f5;
                    int i24 = i8;
                    i10 = i6;
                    i11 = i7;
                    i12 = 0;
                    while (i12 < i13) {
                        if (i12 == 0) {
                            f9 = f8;
                        } else {
                            f9 = f7;
                        }
                        float f16 = i9 * f4;
                        float f17 = f4;
                        i14 = i9;
                        float f18 = radians;
                        double d6 = 50.0f;
                        int i25 = i3;
                        double d7 = (3.1415927f + f16) - (radians2 / 2.0f);
                        double d8 = f9;
                        i15 = i12;
                        float f19 = f3;
                        fArr[i10] = -((float) (Math.cos(d8) * Math.sin(d7) * d6));
                        fArr[i10 + 1] = (float) (Math.sin(d8) * d6);
                        i16 = i10 + 3;
                        fArr[i10 + 2] = (float) (Math.cos(d8) * Math.cos(d7) * d6);
                        fArr2[i11] = f16 / radians2;
                        i17 = i11 + 2;
                        fArr2[i11 + 1] = ((i5 + i15) * f19) / f18;
                        if (i14 == 0) {
                            i18 = i14;
                            i19 = i15;
                            if (i18 == 72) {
                            }
                            i10 = i16;
                            i11 = i17;
                        } else {
                            i18 = i14;
                            i19 = i15;
                            if (i18 == 72) {
                            }
                            i10 = i16;
                            i11 = i17;
                        }
                        i12 = i19 + 1;
                        i9 = i18;
                        f4 = f17;
                        radians = f18;
                        i3 = i25;
                        f3 = f19;
                    }
                    i9++;
                    i7 = i11;
                    i6 = i10;
                    f5 = f8;
                    i8 = i24;
                    radians = radians;
                    i3 = i3;
                    f6 = f7;
                }
                i5 = i8;
            }
            ag1.C21275a c21275a4 = new ag1.C21275a(new ag1.C21276b(0, fArr, fArr2, 1));
            ag1VarM134419a = new ag1(c21275a4, c21275a4, i3);
            ym1Var = this;
        }
        ym1Var.f161478g.m134649a(ag1VarM134419a, j4);
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22380rl
    /* JADX INFO: renamed from: a */
    public final void mo140386a(long j3, float[] fArr) {
        this.f161476e.m140271b(j3, fArr);
    }

    /* JADX INFO: renamed from: a */
    public final void m143274a(float[] fArr) {
        GLES20.glClear(Http2.INITIAL_MAX_FRAME_SIZE);
        oa0.m139391a();
        if (this.f161473b.compareAndSet(true, false)) {
            SurfaceTexture surfaceTexture = this.f161482k;
            surfaceTexture.getClass();
            surfaceTexture.updateTexImage();
            oa0.m139391a();
            if (this.f161474c.compareAndSet(true, false)) {
                Matrix.setIdentityM(this.f161479h, 0);
            }
            long timestamp = this.f161482k.getTimestamp();
            Long lM134647a = this.f161477f.m134647a(timestamp);
            if (lM134647a != null) {
                this.f161476e.m140270a(lM134647a.longValue(), this.f161479h);
            }
            ag1 ag1VarM134650b = this.f161478g.m134650b(timestamp);
            if (ag1VarM134650b != null) {
                this.f161475d.m134922a(ag1VarM134650b);
            }
        }
        Matrix.multiplyMM(this.f161480i, 0, fArr, 0, this.f161479h, 0);
        this.f161475d.m134921a(this.f161481j, this.f161480i);
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22380rl
    /* JADX INFO: renamed from: f */
    public final void mo140387f() {
        this.f161477f.m134648a();
        this.f161476e.m140269a();
        this.f161474c.set(true);
    }
}
