package com.applovin.impl;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.view.Surface;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: renamed from: com.applovin.impl.ul */
/* JADX INFO: loaded from: classes6.dex */
public class C5173ul implements InterfaceC4396gd {

    /* JADX INFO: renamed from: a */
    private final MediaCodec f59690a;

    /* JADX INFO: renamed from: b */
    private final Surface f59691b;

    /* JADX INFO: renamed from: c */
    private ByteBuffer[] f59692c;

    /* JADX INFO: renamed from: d */
    private ByteBuffer[] f59693d;

    /* JADX INFO: renamed from: com.applovin.impl.ul$b */
    /* JADX INFO: loaded from: classes12.dex */
    private static final class b {
        /* JADX INFO: renamed from: a */
        public static Surface m53014a(MediaCodec mediaCodec) {
            return mediaCodec.createInputSurface();
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.ul$c */
    /* JADX INFO: loaded from: classes12.dex */
    public static class c implements InterfaceC4396gd.b {
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v0, types: [com.applovin.impl.ul$a] */
        /* JADX WARN: Type inference failed for: r0v1, types: [android.view.Surface] */
        /* JADX WARN: Type inference failed for: r0v3 */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v5 */
        @Override // com.applovin.impl.InterfaceC4396gd.b
        /* JADX INFO: renamed from: a */
        public InterfaceC4396gd mo48185a(InterfaceC4396gd.a aVar) throws Throwable {
            MediaCodec mediaCodecM53015b;
            Surface surfaceM53014a;
            ?? r2 = 0;
            r2 = 0;
            r2 = 0;
            try {
                mediaCodecM53015b = m53015b(aVar);
                try {
                    AbstractC4554ko.m49326a("configureCodec");
                    mediaCodecM53015b.configure(aVar.f54715b, aVar.f54717d, aVar.f54718e, aVar.f54719f);
                    AbstractC4554ko.m49325a();
                    if (!aVar.f54720g) {
                        surfaceM53014a = null;
                    } else {
                        if (AbstractC5288xp.f60487a < 18) {
                            throw new IllegalStateException("Encoding from a surface is only supported on API 18 and up.");
                        }
                        surfaceM53014a = b.m53014a(mediaCodecM53015b);
                    }
                    try {
                        AbstractC4554ko.m49326a("startCodec");
                        mediaCodecM53015b.start();
                        AbstractC4554ko.m49325a();
                        return new C5173ul(mediaCodecM53015b, surfaceM53014a);
                    } catch (IOException | RuntimeException e3) {
                        r2 = surfaceM53014a;
                        e = e3;
                        if (r2 != 0) {
                            r2.release();
                        }
                        if (mediaCodecM53015b != null) {
                            mediaCodecM53015b.release();
                        }
                        throw e;
                    }
                } catch (IOException e4) {
                    e = e4;
                } catch (RuntimeException e5) {
                    e = e5;
                }
            } catch (IOException | RuntimeException e6) {
                e = e6;
                mediaCodecM53015b = null;
            }
        }

        /* JADX INFO: renamed from: b */
        protected MediaCodec m53015b(InterfaceC4396gd.a aVar) throws IOException {
            AbstractC4198b1.m46363a(aVar.f54714a);
            String str = aVar.f54714a.f55459a;
            AbstractC4554ko.m49326a("createCodec:" + str);
            MediaCodec mediaCodecCreateByCodecName = MediaCodec.createByCodecName(str);
            AbstractC4554ko.m49325a();
            return mediaCodecCreateByCodecName;
        }
    }

    private C5173ul(MediaCodec mediaCodec, Surface surface) {
        this.f59690a = mediaCodec;
        this.f59691b = surface;
        if (AbstractC5288xp.f60487a < 21) {
            this.f59692c = mediaCodec.getInputBuffers();
            this.f59693d = mediaCodec.getOutputBuffers();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m53012a(InterfaceC4396gd.c cVar, MediaCodec mediaCodec, long j3, long j4) {
        cVar.mo48262a(this, j3, j4);
    }

    @Override // com.applovin.impl.InterfaceC4396gd
    /* JADX INFO: renamed from: a */
    public int mo48165a(MediaCodec.BufferInfo bufferInfo) {
        int iDequeueOutputBuffer;
        do {
            iDequeueOutputBuffer = this.f59690a.dequeueOutputBuffer(bufferInfo, 0L);
            if (iDequeueOutputBuffer == -3 && AbstractC5288xp.f60487a < 21) {
                this.f59693d = this.f59690a.getOutputBuffers();
            }
        } while (iDequeueOutputBuffer == -3);
        return iDequeueOutputBuffer;
    }

    @Override // com.applovin.impl.InterfaceC4396gd
    /* JADX INFO: renamed from: a */
    public ByteBuffer mo48166a(int i3) {
        return AbstractC5288xp.f60487a >= 21 ? this.f59690a.getInputBuffer(i3) : ((ByteBuffer[]) AbstractC5288xp.m53932a((Object) this.f59692c))[i3];
    }

    @Override // com.applovin.impl.InterfaceC4396gd
    /* JADX INFO: renamed from: a */
    public void mo48167a() {
        this.f59692c = null;
        this.f59693d = null;
        Surface surface = this.f59691b;
        if (surface != null) {
            surface.release();
        }
        this.f59690a.release();
    }

    @Override // com.applovin.impl.InterfaceC4396gd
    /* JADX INFO: renamed from: a */
    public void mo48168a(int i3, int i4, int i5, long j3, int i6) {
        this.f59690a.queueInputBuffer(i3, i4, i5, j3, i6);
    }

    @Override // com.applovin.impl.InterfaceC4396gd
    /* JADX INFO: renamed from: a */
    public void mo48169a(int i3, int i4, C5341z4 c5341z4, long j3, int i5) {
        this.f59690a.queueSecureInputBuffer(i3, i4, c5341z4.m54370a(), j3, i5);
    }

    @Override // com.applovin.impl.InterfaceC4396gd
    /* JADX INFO: renamed from: a */
    public void mo48170a(int i3, long j3) {
        this.f59690a.releaseOutputBuffer(i3, j3);
    }

    @Override // com.applovin.impl.InterfaceC4396gd
    /* JADX INFO: renamed from: a */
    public void mo48171a(int i3, boolean z2) {
        this.f59690a.releaseOutputBuffer(i3, z2);
    }

    @Override // com.applovin.impl.InterfaceC4396gd
    /* JADX INFO: renamed from: a */
    public void mo48172a(Bundle bundle) {
        this.f59690a.setParameters(bundle);
    }

    @Override // com.applovin.impl.InterfaceC4396gd
    /* JADX INFO: renamed from: a */
    public void mo48173a(Surface surface) {
        this.f59690a.setOutputSurface(surface);
    }

    @Override // com.applovin.impl.InterfaceC4396gd
    /* JADX INFO: renamed from: a */
    public void mo48174a(final InterfaceC4396gd.c cVar, Handler handler) {
        this.f59690a.setOnFrameRenderedListener(new MediaCodec.OnFrameRenderedListener() { // from class: com.applovin.impl.l70
            @Override // android.media.MediaCodec.OnFrameRenderedListener
            public final void onFrameRendered(MediaCodec mediaCodec, long j3, long j4) {
                this.f56043a.m53012a(cVar, mediaCodec, j3, j4);
            }
        }, handler);
    }

    @Override // com.applovin.impl.InterfaceC4396gd
    /* JADX INFO: renamed from: b */
    public ByteBuffer mo48175b(int i3) {
        return AbstractC5288xp.f60487a >= 21 ? this.f59690a.getOutputBuffer(i3) : ((ByteBuffer[]) AbstractC5288xp.m53932a((Object) this.f59693d))[i3];
    }

    @Override // com.applovin.impl.InterfaceC4396gd
    /* JADX INFO: renamed from: b */
    public void mo48176b() {
        this.f59690a.flush();
    }

    @Override // com.applovin.impl.InterfaceC4396gd
    /* JADX INFO: renamed from: c */
    public void mo48177c(int i3) {
        this.f59690a.setVideoScalingMode(i3);
    }

    @Override // com.applovin.impl.InterfaceC4396gd
    /* JADX INFO: renamed from: c */
    public boolean mo48178c() {
        return false;
    }

    @Override // com.applovin.impl.InterfaceC4396gd
    /* JADX INFO: renamed from: d */
    public int mo48179d() {
        return this.f59690a.dequeueInputBuffer(0L);
    }

    @Override // com.applovin.impl.InterfaceC4396gd
    /* JADX INFO: renamed from: e */
    public MediaFormat mo48180e() {
        return this.f59690a.getOutputFormat();
    }
}
