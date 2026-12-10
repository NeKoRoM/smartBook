package com.google.android.exoplayer2.video.spherical;

import android.graphics.SurfaceTexture;
import android.media.MediaFormat;
import android.opengl.GLES20;
import android.opengl.Matrix;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.GlUtil;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.TimedValueQueue;
import com.google.android.exoplayer2.video.VideoFrameMetadataListener;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;
import okhttp3.internal.http2.Http2;

/* JADX INFO: loaded from: classes5.dex */
@Deprecated
final class SceneRenderer implements VideoFrameMetadataListener, CameraMotionListener {

    /* JADX INFO: renamed from: k */
    private int f80944k;

    /* JADX INFO: renamed from: l */
    private SurfaceTexture f80945l;

    /* JADX INFO: renamed from: o */
    private byte[] f80948o;

    /* JADX INFO: renamed from: b */
    private final AtomicBoolean f80936b = new AtomicBoolean();

    /* JADX INFO: renamed from: c */
    private final AtomicBoolean f80937c = new AtomicBoolean(true);

    /* JADX INFO: renamed from: d */
    private final ProjectionRenderer f80938d = new ProjectionRenderer();

    /* JADX INFO: renamed from: f */
    private final FrameRotationQueue f80939f = new FrameRotationQueue();

    /* JADX INFO: renamed from: g */
    private final TimedValueQueue f80940g = new TimedValueQueue();

    /* JADX INFO: renamed from: h */
    private final TimedValueQueue f80941h = new TimedValueQueue();

    /* JADX INFO: renamed from: i */
    private final float[] f80942i = new float[16];

    /* JADX INFO: renamed from: j */
    private final float[] f80943j = new float[16];

    /* JADX INFO: renamed from: m */
    private volatile int f80946m = 0;

    /* JADX INFO: renamed from: n */
    private int f80947n = -1;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public /* synthetic */ void m74352g(SurfaceTexture surfaceTexture) {
        this.f80936b.set(true);
    }

    /* JADX INFO: renamed from: i */
    private void m74353i(byte[] bArr, int i3, long j3) {
        byte[] bArr2 = this.f80948o;
        int i4 = this.f80947n;
        this.f80948o = bArr;
        if (i3 == -1) {
            i3 = this.f80946m;
        }
        this.f80947n = i3;
        if (i4 == i3 && Arrays.equals(bArr2, this.f80948o)) {
            return;
        }
        byte[] bArr3 = this.f80948o;
        Projection projectionM74336a = bArr3 != null ? ProjectionDecoder.m74336a(bArr3, this.f80947n) : null;
        if (projectionM74336a == null || !ProjectionRenderer.m74343c(projectionM74336a)) {
            projectionM74336a = Projection.m74332b(this.f80947n);
        }
        this.f80941h.m73931a(j3, projectionM74336a);
    }

    @Override // com.google.android.exoplayer2.video.spherical.CameraMotionListener
    /* JADX INFO: renamed from: a */
    public void mo67429a(long j3, float[] fArr) {
        this.f80939f.m74324e(j3, fArr);
    }

    @Override // com.google.android.exoplayer2.video.spherical.CameraMotionListener
    /* JADX INFO: renamed from: b */
    public void mo67430b() {
        this.f80940g.m73932c();
        this.f80939f.m74323d();
        this.f80937c.set(true);
    }

    @Override // com.google.android.exoplayer2.video.VideoFrameMetadataListener
    /* JADX INFO: renamed from: d */
    public void mo67431d(long j3, long j4, Format format, MediaFormat mediaFormat) {
        this.f80940g.m73931a(j4, Long.valueOf(j3));
        m74353i(format.f73607x, format.f73608y, j4);
    }

    /* JADX INFO: renamed from: e */
    public void m74354e(float[] fArr, boolean z2) {
        GLES20.glClear(Http2.INITIAL_MAX_FRAME_SIZE);
        try {
            GlUtil.m73701d();
        } catch (GlUtil.GlException e3) {
            Log.m73737d("SceneRenderer", "Failed to draw a frame", e3);
        }
        if (this.f80936b.compareAndSet(true, false)) {
            ((SurfaceTexture) Assertions.m73586e(this.f80945l)).updateTexImage();
            try {
                GlUtil.m73701d();
            } catch (GlUtil.GlException e4) {
                Log.m73737d("SceneRenderer", "Failed to draw a frame", e4);
            }
            if (this.f80937c.compareAndSet(true, false)) {
                GlUtil.m73709l(this.f80942i);
            }
            long timestamp = this.f80945l.getTimestamp();
            Long l2 = (Long) this.f80940g.m73933g(timestamp);
            if (l2 != null) {
                this.f80939f.m74322c(this.f80942i, l2.longValue());
            }
            Projection projection = (Projection) this.f80941h.m73935j(timestamp);
            if (projection != null) {
                this.f80938d.m74346d(projection);
            }
        }
        Matrix.multiplyMM(this.f80943j, 0, fArr, 0, this.f80942i, 0);
        this.f80938d.m74344a(this.f80944k, this.f80943j, z2);
    }

    /* JADX INFO: renamed from: f */
    public SurfaceTexture m74355f() {
        try {
            GLES20.glClearColor(0.5f, 0.5f, 0.5f, 1.0f);
            GlUtil.m73701d();
            this.f80938d.m74345b();
            GlUtil.m73701d();
            this.f80944k = GlUtil.m73705h();
        } catch (GlUtil.GlException e3) {
            Log.m73737d("SceneRenderer", "Failed to initialize the renderer", e3);
        }
        SurfaceTexture surfaceTexture = new SurfaceTexture(this.f80944k);
        this.f80945l = surfaceTexture;
        surfaceTexture.setOnFrameAvailableListener(new SurfaceTexture.OnFrameAvailableListener() { // from class: com.google.android.exoplayer2.video.spherical.a
            @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
            public final void onFrameAvailable(SurfaceTexture surfaceTexture2) {
                this.f80978b.m74352g(surfaceTexture2);
            }
        });
        return this.f80945l;
    }

    /* JADX INFO: renamed from: h */
    public void m74356h(int i3) {
        this.f80946m = i3;
    }
}
