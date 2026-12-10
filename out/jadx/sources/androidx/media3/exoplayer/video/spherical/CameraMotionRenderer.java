package androidx.media3.exoplayer.video.spherical;

import androidx.media3.common.Format;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.AbstractC2909r1;
import androidx.media3.exoplayer.BaseRenderer;
import androidx.media3.exoplayer.source.MediaSource;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes11.dex */
@UnstableApi
public final class CameraMotionRenderer extends BaseRenderer {

    /* JADX INFO: renamed from: t */
    private final DecoderInputBuffer f43824t;

    /* JADX INFO: renamed from: u */
    private final ParsableByteArray f43825u;

    /* JADX INFO: renamed from: v */
    private long f43826v;

    /* JADX INFO: renamed from: w */
    private CameraMotionListener f43827w;

    /* JADX INFO: renamed from: x */
    private long f43828x;

    public CameraMotionRenderer() {
        super(6);
        this.f43824t = new DecoderInputBuffer(1);
        this.f43825u = new ParsableByteArray();
    }

    /* JADX INFO: renamed from: M */
    private float[] m37107M(ByteBuffer byteBuffer) {
        if (byteBuffer.remaining() != 16) {
            return null;
        }
        this.f43825u.m32850S(byteBuffer.array(), byteBuffer.limit());
        this.f43825u.m32852U(byteBuffer.arrayOffset() + 4);
        float[] fArr = new float[3];
        for (int i3 = 0; i3 < 3; i3++) {
            fArr[i3] = Float.intBitsToFloat(this.f43825u.m32871u());
        }
        return fArr;
    }

    /* JADX INFO: renamed from: N */
    private void m37108N() {
        CameraMotionListener cameraMotionListener = this.f43827w;
        if (cameraMotionListener != null) {
            cameraMotionListener.mo33689b();
        }
    }

    @Override // androidx.media3.exoplayer.BaseRenderer
    /* JADX INFO: renamed from: B */
    protected void mo33433B(long j3, boolean z2) {
        this.f43828x = Long.MIN_VALUE;
        m37108N();
    }

    @Override // androidx.media3.exoplayer.BaseRenderer
    /* JADX INFO: renamed from: H */
    protected void mo33439H(Format[] formatArr, long j3, long j4, MediaSource.MediaPeriodId mediaPeriodId) {
        this.f43826v = j4;
    }

    @Override // androidx.media3.exoplayer.RendererCapabilities
    /* JADX INFO: renamed from: a */
    public int mo33987a(Format format) {
        return MimeTypes.APPLICATION_CAMERA_MOTION.equals(format.f38947n) ? AbstractC2909r1.m35802c(4) : AbstractC2909r1.m35802c(0);
    }

    @Override // androidx.media3.exoplayer.Renderer, androidx.media3.exoplayer.RendererCapabilities
    public String getName() {
        return "CameraMotionRenderer";
    }

    @Override // androidx.media3.exoplayer.BaseRenderer, androidx.media3.exoplayer.PlayerMessage.Target
    public void handleMessage(int i3, Object obj) {
        if (i3 == 8) {
            this.f43827w = (CameraMotionListener) obj;
        } else {
            super.handleMessage(i3, obj);
        }
    }

    @Override // androidx.media3.exoplayer.Renderer
    public boolean isEnded() {
        return hasReadStreamToEnd();
    }

    @Override // androidx.media3.exoplayer.Renderer
    public boolean isReady() {
        return true;
    }

    @Override // androidx.media3.exoplayer.Renderer
    public void render(long j3, long j4) {
        while (!hasReadStreamToEnd() && this.f43828x < 100000 + j3) {
            this.f43824t.mo33350b();
            if (m33441J(m33456t(), this.f43824t, 0) != -4 || this.f43824t.m33355h()) {
                return;
            }
            long j5 = this.f43824t.f40327h;
            this.f43828x = j5;
            boolean z2 = j5 < m33458v();
            if (this.f43827w != null && !z2) {
                this.f43824t.m33369p();
                float[] fArrM37107M = m37107M((ByteBuffer) Util.m32999i(this.f43824t.f40325f));
                if (fArrM37107M != null) {
                    ((CameraMotionListener) Util.m32999i(this.f43827w)).mo33688a(this.f43828x - this.f43826v, fArrM37107M);
                }
            }
        }
    }

    @Override // androidx.media3.exoplayer.BaseRenderer
    /* JADX INFO: renamed from: z */
    protected void mo33462z() {
        m37108N();
    }
}
