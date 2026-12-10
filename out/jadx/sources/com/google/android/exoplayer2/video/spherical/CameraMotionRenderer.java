package com.google.android.exoplayer2.video.spherical;

import com.google.android.exoplayer2.AbstractC10020r1;
import com.google.android.exoplayer2.BaseRenderer;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes12.dex */
@Deprecated
public final class CameraMotionRenderer extends BaseRenderer {

    /* JADX INFO: renamed from: r */
    private final DecoderInputBuffer f80893r;

    /* JADX INFO: renamed from: s */
    private final ParsableByteArray f80894s;

    /* JADX INFO: renamed from: t */
    private long f80895t;

    /* JADX INFO: renamed from: u */
    private CameraMotionListener f80896u;

    /* JADX INFO: renamed from: v */
    private long f80897v;

    /* JADX INFO: renamed from: B */
    private float[] m74318B(ByteBuffer byteBuffer) {
        if (byteBuffer.remaining() != 16) {
            return null;
        }
        this.f80894s.m73851S(byteBuffer.array(), byteBuffer.limit());
        this.f80894s.m73853U(byteBuffer.arrayOffset() + 4);
        float[] fArr = new float[3];
        for (int i3 = 0; i3 < 3; i3++) {
            fArr[i3] = Float.intBitsToFloat(this.f80894s.m73872u());
        }
        return fArr;
    }

    /* JADX INFO: renamed from: C */
    private void m74319C() {
        CameraMotionListener cameraMotionListener = this.f80896u;
        if (cameraMotionListener != null) {
            cameraMotionListener.mo67430b();
        }
    }

    @Override // com.google.android.exoplayer2.RendererCapabilities
    /* JADX INFO: renamed from: a */
    public int mo67966a(Format format) {
        return MimeTypes.APPLICATION_CAMERA_MOTION.equals(format.f73597n) ? AbstractC10020r1.m70603b(4) : AbstractC10020r1.m70603b(0);
    }

    @Override // com.google.android.exoplayer2.Renderer, com.google.android.exoplayer2.RendererCapabilities
    public String getName() {
        return "CameraMotionRenderer";
    }

    @Override // com.google.android.exoplayer2.BaseRenderer, com.google.android.exoplayer2.PlayerMessage.Target
    public void handleMessage(int i3, Object obj) {
        if (i3 == 8) {
            this.f80896u = (CameraMotionListener) obj;
        } else {
            super.handleMessage(i3, obj);
        }
    }

    @Override // com.google.android.exoplayer2.Renderer
    public boolean isEnded() {
        return hasReadStreamToEnd();
    }

    @Override // com.google.android.exoplayer2.Renderer
    public boolean isReady() {
        return true;
    }

    @Override // com.google.android.exoplayer2.BaseRenderer
    /* JADX INFO: renamed from: p */
    protected void mo67219p() {
        m74319C();
    }

    @Override // com.google.android.exoplayer2.BaseRenderer
    /* JADX INFO: renamed from: r */
    protected void mo67221r(long j3, boolean z2) {
        this.f80897v = Long.MIN_VALUE;
        m74319C();
    }

    @Override // com.google.android.exoplayer2.Renderer
    public void render(long j3, long j4) {
        while (!hasReadStreamToEnd() && this.f80897v < 100000 + j3) {
            this.f80893r.mo69043b();
            if (m67228y(m67214k(), this.f80893r, 0) != -4 || this.f80893r.m69048h()) {
                return;
            }
            DecoderInputBuffer decoderInputBuffer = this.f80893r;
            this.f80897v = decoderInputBuffer.f75034h;
            if (this.f80896u != null && !decoderInputBuffer.m69047g()) {
                this.f80893r.m69063p();
                float[] fArrM74318B = m74318B((ByteBuffer) Util.m74036j(this.f80893r.f75032f));
                if (fArrM74318B != null) {
                    ((CameraMotionListener) Util.m74036j(this.f80896u)).mo67429a(this.f80897v - this.f80895t, fArrM74318B);
                }
            }
        }
    }

    @Override // com.google.android.exoplayer2.BaseRenderer
    /* JADX INFO: renamed from: x */
    protected void mo67227x(Format[] formatArr, long j3, long j4) {
        this.f80895t = j4;
    }
}
