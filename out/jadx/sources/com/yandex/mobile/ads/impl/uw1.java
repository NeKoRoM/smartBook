package com.yandex.mobile.ads.impl;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.view.Surface;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes6.dex */
public final class uw1 implements pq0 {

    /* JADX INFO: renamed from: a */
    private final MediaCodec f159630a;

    /* JADX INFO: renamed from: b */
    @Nullable
    private ByteBuffer[] f159631b;

    /* JADX INFO: renamed from: c */
    @Nullable
    private ByteBuffer[] f159632c;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.uw1$a */
    /* JADX INFO: loaded from: classes.dex */
    public static class C22590a implements pq0.InterfaceC22263b {
        /* JADX INFO: renamed from: b */
        protected static MediaCodec m141796b(pq0.C22262a c22262a) throws IOException {
            c22262a.f156823a.getClass();
            String str = c22262a.f156823a.f158901a;
            ny1.m139267a("createCodec:" + str);
            MediaCodec mediaCodecCreateByCodecName = MediaCodec.createByCodecName(str);
            ny1.m139266a();
            return mediaCodecCreateByCodecName;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v0, types: [com.yandex.mobile.ads.impl.xu2] */
        /* JADX WARN: Type inference failed for: r0v2 */
        /* JADX WARN: Type inference failed for: r0v3 */
        @Override // com.yandex.mobile.ads.impl.pq0.InterfaceC22263b
        /* JADX INFO: renamed from: a */
        public final pq0 mo138199a(pq0.C22262a c22262a) throws Throwable {
            MediaCodec mediaCodec = 0;
            mediaCodec = 0;
            try {
                MediaCodec mediaCodecM141796b = m141796b(c22262a);
                try {
                    ny1.m139267a("configureCodec");
                    mediaCodecM141796b.configure(c22262a.f156824b, c22262a.f156826d, c22262a.f156827e, 0);
                    ny1.m139266a();
                    ny1.m139267a("startCodec");
                    mediaCodecM141796b.start();
                    ny1.m139266a();
                    return new uw1(mediaCodecM141796b);
                } catch (IOException | RuntimeException e3) {
                    e = e3;
                    mediaCodec = mediaCodecM141796b;
                    if (mediaCodec != 0) {
                        mediaCodec.release();
                    }
                    throw e;
                }
            } catch (IOException e4) {
                e = e4;
            } catch (RuntimeException e5) {
                e = e5;
            }
        }
    }

    private uw1(MediaCodec mediaCodec) {
        this.f159630a = mediaCodec;
        if (u12.f159069a < 21) {
            this.f159631b = mediaCodec.getInputBuffers();
            this.f159632c = mediaCodec.getOutputBuffers();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m141794a(pq0.InterfaceC22264c interfaceC22264c, MediaCodec mediaCodec, long j3, long j4) {
        interfaceC22264c.mo135949a(j3);
    }

    @Override // com.yandex.mobile.ads.impl.pq0
    /* JADX INFO: renamed from: a */
    public final int mo138182a(MediaCodec.BufferInfo bufferInfo) {
        int iDequeueOutputBuffer;
        do {
            iDequeueOutputBuffer = this.f159630a.dequeueOutputBuffer(bufferInfo, 0L);
            if (iDequeueOutputBuffer == -3 && u12.f159069a < 21) {
                this.f159632c = this.f159630a.getOutputBuffers();
            }
        } while (iDequeueOutputBuffer == -3);
        return iDequeueOutputBuffer;
    }

    @Override // com.yandex.mobile.ads.impl.pq0
    /* JADX INFO: renamed from: a */
    public final MediaFormat mo138183a() {
        return this.f159630a.getOutputFormat();
    }

    @Override // com.yandex.mobile.ads.impl.pq0
    /* JADX INFO: renamed from: a */
    public final void mo138184a(int i3) {
        this.f159630a.setVideoScalingMode(i3);
    }

    @Override // com.yandex.mobile.ads.impl.pq0
    /* JADX INFO: renamed from: a */
    public final void mo138185a(int i3, int i4, long j3, int i5) {
        this.f159630a.queueInputBuffer(i3, 0, i4, j3, i5);
    }

    @Override // com.yandex.mobile.ads.impl.pq0
    @RequiresApi
    /* JADX INFO: renamed from: a */
    public final void mo138186a(int i3, long j3) {
        this.f159630a.releaseOutputBuffer(i3, j3);
    }

    @Override // com.yandex.mobile.ads.impl.pq0
    /* JADX INFO: renamed from: a */
    public final void mo138187a(int i3, C22405rs c22405rs, long j3) {
        this.f159630a.queueSecureInputBuffer(i3, 0, c22405rs.m140488a(), j3, 0);
    }

    @Override // com.yandex.mobile.ads.impl.pq0
    @RequiresApi
    /* JADX INFO: renamed from: a */
    public final void mo138188a(Bundle bundle) {
        this.f159630a.setParameters(bundle);
    }

    @Override // com.yandex.mobile.ads.impl.pq0
    @RequiresApi
    /* JADX INFO: renamed from: a */
    public final void mo138189a(Surface surface) {
        this.f159630a.setOutputSurface(surface);
    }

    @Override // com.yandex.mobile.ads.impl.pq0
    @RequiresApi
    /* JADX INFO: renamed from: a */
    public final void mo138190a(final pq0.InterfaceC22264c interfaceC22264c, Handler handler) {
        this.f159630a.setOnFrameRenderedListener(new MediaCodec.OnFrameRenderedListener() { // from class: com.yandex.mobile.ads.impl.wu2
            @Override // android.media.MediaCodec.OnFrameRenderedListener
            public final void onFrameRendered(MediaCodec mediaCodec, long j3, long j4) {
                this.f160657a.m141794a(interfaceC22264c, mediaCodec, j3, j4);
            }
        }, handler);
    }

    @Override // com.yandex.mobile.ads.impl.pq0
    /* JADX INFO: renamed from: a */
    public final void mo138191a(boolean z2, int i3) {
        this.f159630a.releaseOutputBuffer(i3, z2);
    }

    @Override // com.yandex.mobile.ads.impl.pq0
    /* JADX INFO: renamed from: b */
    public final int mo138192b() {
        return this.f159630a.dequeueInputBuffer(0L);
    }

    @Override // com.yandex.mobile.ads.impl.pq0
    @Nullable
    /* JADX INFO: renamed from: b */
    public final ByteBuffer mo138193b(int i3) {
        return u12.f159069a >= 21 ? this.f159630a.getInputBuffer(i3) : this.f159631b[i3];
    }

    @Override // com.yandex.mobile.ads.impl.pq0
    @Nullable
    /* JADX INFO: renamed from: c */
    public final ByteBuffer mo138194c(int i3) {
        return u12.f159069a >= 21 ? this.f159630a.getOutputBuffer(i3) : this.f159632c[i3];
    }

    @Override // com.yandex.mobile.ads.impl.pq0
    public final void flush() {
        this.f159630a.flush();
    }

    @Override // com.yandex.mobile.ads.impl.pq0
    public final void release() {
        this.f159631b = null;
        this.f159632c = null;
        this.f159630a.release();
    }
}
