package androidx.media3.exoplayer.video.spherical;

import android.graphics.SurfaceTexture;
import android.media.MediaFormat;
import android.opengl.GLES20;
import android.opengl.Matrix;
import androidx.media3.common.Format;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.GlUtil;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.TimedValueQueue;
import androidx.media3.exoplayer.video.VideoFrameMetadataListener;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;
import okhttp3.internal.http2.Http2;

/* JADX INFO: loaded from: classes14.dex */
final class SceneRenderer implements VideoFrameMetadataListener, CameraMotionListener {

    /* JADX INFO: renamed from: b */
    private final AtomicBoolean f43867b;

    /* JADX INFO: renamed from: c */
    private final AtomicBoolean f43868c;

    /* JADX INFO: renamed from: d */
    private final ProjectionRenderer f43869d;

    /* JADX INFO: renamed from: f */
    private final FrameRotationQueue f43870f;

    /* JADX INFO: renamed from: g */
    private final TimedValueQueue f43871g;

    /* JADX INFO: renamed from: h */
    private final TimedValueQueue f43872h;

    /* JADX INFO: renamed from: i */
    private final float[] f43873i;

    /* JADX INFO: renamed from: j */
    private final float[] f43874j;

    /* JADX INFO: renamed from: k */
    private int f43875k;

    /* JADX INFO: renamed from: l */
    private SurfaceTexture f43876l;

    /* JADX INFO: renamed from: m */
    private volatile int f43877m;

    /* JADX INFO: renamed from: n */
    private int f43878n;

    /* JADX INFO: renamed from: o */
    private byte[] f43879o;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public /* synthetic */ void m37141g(SurfaceTexture surfaceTexture) {
        this.f43867b.set(true);
    }

    /* JADX INFO: renamed from: i */
    private void m37142i(byte[] bArr, int i3, long j3) {
        byte[] bArr2 = this.f43879o;
        int i4 = this.f43878n;
        this.f43879o = bArr;
        if (i3 == -1) {
            i3 = this.f43877m;
        }
        this.f43878n = i3;
        if (i4 == i3 && Arrays.equals(bArr2, this.f43879o)) {
            return;
        }
        byte[] bArr3 = this.f43879o;
        Projection projectionM37125a = bArr3 != null ? ProjectionDecoder.m37125a(bArr3, this.f43878n) : null;
        if (projectionM37125a == null || !ProjectionRenderer.m37132c(projectionM37125a)) {
            projectionM37125a = Projection.m37121b(this.f43878n);
        }
        this.f43872h.m32896a(j3, projectionM37125a);
    }

    @Override // androidx.media3.exoplayer.video.spherical.CameraMotionListener
    /* JADX INFO: renamed from: a */
    public void mo33688a(long j3, float[] fArr) {
        this.f43870f.m37113e(j3, fArr);
    }

    @Override // androidx.media3.exoplayer.video.spherical.CameraMotionListener
    /* JADX INFO: renamed from: b */
    public void mo33689b() {
        this.f43871g.m32897c();
        this.f43870f.m37112d();
        this.f43868c.set(true);
    }

    @Override // androidx.media3.exoplayer.video.VideoFrameMetadataListener
    /* JADX INFO: renamed from: d */
    public void mo33690d(long j3, long j4, Format format, MediaFormat mediaFormat) {
        this.f43871g.m32896a(j4, Long.valueOf(j3));
        m37142i(format.f38957x, format.f38958y, j4);
    }

    /* JADX INFO: renamed from: e */
    public void m37143e(float[] fArr, boolean z2) {
        GLES20.glClear(Http2.INITIAL_MAX_FRAME_SIZE);
        try {
            GlUtil.m32713b();
        } catch (GlUtil.GlException e3) {
            Log.m32762d("SceneRenderer", "Failed to draw a frame", e3);
        }
        if (this.f43867b.compareAndSet(true, false)) {
            ((SurfaceTexture) Assertions.m32644e(this.f43876l)).updateTexImage();
            try {
                GlUtil.m32713b();
            } catch (GlUtil.GlException e4) {
                Log.m32762d("SceneRenderer", "Failed to draw a frame", e4);
            }
            if (this.f43868c.compareAndSet(true, false)) {
                GlUtil.m32722k(this.f43873i);
            }
            long timestamp = this.f43876l.getTimestamp();
            Long l2 = (Long) this.f43871g.m32898g(timestamp);
            if (l2 != null) {
                this.f43870f.m37111c(this.f43873i, l2.longValue());
            }
            Projection projection = (Projection) this.f43872h.m32900j(timestamp);
            if (projection != null) {
                this.f43869d.m37135d(projection);
            }
        }
        Matrix.multiplyMM(this.f43874j, 0, fArr, 0, this.f43873i, 0);
        this.f43869d.m37133a(this.f43875k, this.f43874j, z2);
    }

    /* JADX INFO: renamed from: f */
    public SurfaceTexture m37144f() {
        try {
            GLES20.glClearColor(0.5f, 0.5f, 0.5f, 1.0f);
            GlUtil.m32713b();
            this.f43869d.m37134b();
            GlUtil.m32713b();
            this.f43875k = GlUtil.m32717f();
        } catch (GlUtil.GlException e3) {
            Log.m32762d("SceneRenderer", "Failed to initialize the renderer", e3);
        }
        SurfaceTexture surfaceTexture = new SurfaceTexture(this.f43875k);
        this.f43876l = surfaceTexture;
        surfaceTexture.setOnFrameAvailableListener(new SurfaceTexture.OnFrameAvailableListener() { // from class: androidx.media3.exoplayer.video.spherical.a
            @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
            public final void onFrameAvailable(SurfaceTexture surfaceTexture2) {
                this.f43908b.m37141g(surfaceTexture2);
            }
        });
        return this.f43876l;
    }

    /* JADX INFO: renamed from: h */
    public void m37145h(int i3) {
        this.f43877m = i3;
    }
}
