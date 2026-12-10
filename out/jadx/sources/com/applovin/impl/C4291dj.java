package com.applovin.impl;

import android.graphics.SurfaceTexture;
import android.media.MediaFormat;
import android.opengl.GLES20;
import android.opengl.Matrix;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;
import okhttp3.internal.http2.Http2;

/* JADX INFO: renamed from: com.applovin.impl.dj */
/* JADX INFO: loaded from: classes8.dex */
final class C4291dj implements InterfaceC5178uq, InterfaceC5191v2 {

    /* JADX INFO: renamed from: j */
    private int f53999j;

    /* JADX INFO: renamed from: k */
    private SurfaceTexture f54000k;

    /* JADX INFO: renamed from: n */
    private byte[] f54003n;

    /* JADX INFO: renamed from: a */
    private final AtomicBoolean f53991a = new AtomicBoolean();

    /* JADX INFO: renamed from: b */
    private final AtomicBoolean f53992b = new AtomicBoolean(true);

    /* JADX INFO: renamed from: c */
    private final C4327ei f53993c = new C4327ei();

    /* JADX INFO: renamed from: d */
    private final C4502j9 f53994d = new C4502j9();

    /* JADX INFO: renamed from: f */
    private final C4333eo f53995f = new C4333eo();

    /* JADX INFO: renamed from: g */
    private final C4333eo f53996g = new C4333eo();

    /* JADX INFO: renamed from: h */
    private final float[] f53997h = new float[16];

    /* JADX INFO: renamed from: i */
    private final float[] f53998i = new float[16];

    /* JADX INFO: renamed from: l */
    private volatile int f54001l = 0;

    /* JADX INFO: renamed from: m */
    private int f54002m = -1;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m47350a(SurfaceTexture surfaceTexture) {
        this.f53991a.set(true);
    }

    /* JADX INFO: renamed from: a */
    private void m47352a(byte[] bArr, int i3, long j3) {
        byte[] bArr2 = this.f54003n;
        int i4 = this.f54002m;
        this.f54003n = bArr;
        if (i3 == -1) {
            i3 = this.f54001l;
        }
        this.f54002m = i3;
        if (i4 == i3 && Arrays.equals(bArr2, this.f54003n)) {
            return;
        }
        byte[] bArr3 = this.f54003n;
        C4251ci c4251ciM47344a = bArr3 != null ? AbstractC4290di.m47344a(bArr3, this.f54002m) : null;
        if (c4251ciM47344a == null || !C4327ei.m47634a(c4251ciM47344a)) {
            c4251ciM47344a = C4251ci.m46852a(this.f54002m);
        }
        this.f53996g.m47678a(j3, c4251ciM47344a);
    }

    @Override // com.applovin.impl.InterfaceC5191v2
    /* JADX INFO: renamed from: a */
    public void mo46963a() {
        this.f53995f.m47677a();
        this.f53994d.m48959a();
        this.f53992b.set(true);
    }

    /* JADX INFO: renamed from: a */
    public void m47353a(int i3) {
        this.f54001l = i3;
    }

    @Override // com.applovin.impl.InterfaceC5178uq
    /* JADX INFO: renamed from: a */
    public void mo46965a(long j3, long j4, C4318e9 c4318e9, MediaFormat mediaFormat) {
        this.f53995f.m47678a(j4, Long.valueOf(j3));
        m47352a(c4318e9.f54156w, c4318e9.f54157x, j4);
    }

    @Override // com.applovin.impl.InterfaceC5191v2
    /* JADX INFO: renamed from: a */
    public void mo46966a(long j3, float[] fArr) {
        this.f53994d.m48960a(j3, fArr);
    }

    /* JADX INFO: renamed from: a */
    public void m47354a(float[] fArr, boolean z2) {
        GLES20.glClear(Http2.INITIAL_MAX_FRAME_SIZE);
        AbstractC4129aa.m45836a();
        if (this.f53991a.compareAndSet(true, false)) {
            ((SurfaceTexture) AbstractC4198b1.m46363a(this.f54000k)).updateTexImage();
            AbstractC4129aa.m45836a();
            if (this.f53992b.compareAndSet(true, false)) {
                Matrix.setIdentityM(this.f53997h, 0);
            }
            long timestamp = this.f54000k.getTimestamp();
            Long l2 = (Long) this.f53995f.m47679b(timestamp);
            if (l2 != null) {
                this.f53994d.m48961a(this.f53997h, l2.longValue());
            }
            C4251ci c4251ci = (C4251ci) this.f53996g.m47681c(timestamp);
            if (c4251ci != null) {
                this.f53993c.m47637b(c4251ci);
            }
        }
        Matrix.multiplyMM(this.f53998i, 0, fArr, 0, this.f53997h, 0);
        this.f53993c.m47636a(this.f53999j, this.f53998i, z2);
    }

    /* JADX INFO: renamed from: b */
    public SurfaceTexture m47355b() {
        GLES20.glClearColor(0.5f, 0.5f, 0.5f, 1.0f);
        AbstractC4129aa.m45836a();
        this.f53993c.m47635a();
        AbstractC4129aa.m45836a();
        this.f53999j = AbstractC4129aa.m45840b();
        SurfaceTexture surfaceTexture = new SurfaceTexture(this.f53999j);
        this.f54000k = surfaceTexture;
        surfaceTexture.setOnFrameAvailableListener(new SurfaceTexture.OnFrameAvailableListener() { // from class: com.applovin.impl.av
            @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
            public final void onFrameAvailable(SurfaceTexture surfaceTexture2) {
                this.f53202b.m47350a(surfaceTexture2);
            }
        });
        return this.f54000k;
    }
}
