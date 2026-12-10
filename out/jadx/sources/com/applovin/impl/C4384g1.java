package com.applovin.impl;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.Surface;
import com.applovin.exoplayer2.common.base.Supplier;
import java.nio.ByteBuffer;
import java.util.Objects;

/* JADX INFO: renamed from: com.applovin.impl.g1 */
/* JADX INFO: loaded from: classes6.dex */
final class C4384g1 implements InterfaceC4396gd {

    /* JADX INFO: renamed from: a */
    private final MediaCodec f54588a;

    /* JADX INFO: renamed from: b */
    private final C4458i1 f54589b;

    /* JADX INFO: renamed from: c */
    private final C4421h1 f54590c;

    /* JADX INFO: renamed from: d */
    private final boolean f54591d;

    /* JADX INFO: renamed from: e */
    private boolean f54592e;

    /* JADX INFO: renamed from: f */
    private int f54593f;

    /* JADX INFO: renamed from: g */
    private Surface f54594g;

    /* JADX INFO: renamed from: com.applovin.impl.g1$b */
    /* JADX INFO: loaded from: classes14.dex */
    public static final class b implements InterfaceC4396gd.b {

        /* JADX INFO: renamed from: b */
        private final Supplier f54595b;

        /* JADX INFO: renamed from: c */
        private final Supplier f54596c;

        /* JADX INFO: renamed from: d */
        private final boolean f54597d;

        /* JADX INFO: renamed from: e */
        private final boolean f54598e;

        public b(final int i3, boolean z2, boolean z3) {
            this(new Supplier() { // from class: com.applovin.impl.mx
                @Override // com.applovin.exoplayer2.common.base.Supplier
                public final Object get() {
                    return C4384g1.b.m48181a(i3);
                }
            }, new Supplier() { // from class: com.applovin.impl.nx
                @Override // com.applovin.exoplayer2.common.base.Supplier
                public final Object get() {
                    return C4384g1.b.m48182b(i3);
                }
            }, z2, z3);
        }

        b(Supplier supplier, Supplier supplier2, boolean z2, boolean z3) {
            this.f54595b = supplier;
            this.f54596c = supplier2;
            this.f54597d = z2;
            this.f54598e = z3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public static /* synthetic */ HandlerThread m48181a(int i3) {
            return new HandlerThread(C4384g1.m48162f(i3));
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public static /* synthetic */ HandlerThread m48182b(int i3) {
            return new HandlerThread(C4384g1.m48164g(i3));
        }

        @Override // com.applovin.impl.InterfaceC4396gd.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C4384g1 mo48185a(InterfaceC4396gd.a aVar) throws Exception {
            MediaCodec mediaCodecCreateByCodecName;
            String str = aVar.f54714a.f55459a;
            C4384g1 c4384g1 = null;
            try {
                AbstractC4554ko.m49326a("createCodec:" + str);
                mediaCodecCreateByCodecName = MediaCodec.createByCodecName(str);
                try {
                    C4384g1 c4384g2 = new C4384g1(mediaCodecCreateByCodecName, (HandlerThread) this.f54595b.get(), (HandlerThread) this.f54596c.get(), this.f54597d, this.f54598e);
                    try {
                        AbstractC4554ko.m49325a();
                        c4384g2.m48156a(aVar.f54715b, aVar.f54717d, aVar.f54718e, aVar.f54719f, aVar.f54720g);
                        return c4384g2;
                    } catch (Exception e3) {
                        e = e3;
                        c4384g1 = c4384g2;
                        if (c4384g1 != null) {
                            c4384g1.mo48167a();
                        } else if (mediaCodecCreateByCodecName != null) {
                            mediaCodecCreateByCodecName.release();
                        }
                        throw e;
                    }
                } catch (Exception e4) {
                    e = e4;
                }
            } catch (Exception e5) {
                e = e5;
                mediaCodecCreateByCodecName = null;
            }
        }
    }

    private C4384g1(MediaCodec mediaCodec, HandlerThread handlerThread, HandlerThread handlerThread2, boolean z2, boolean z3) {
        this.f54588a = mediaCodec;
        this.f54589b = new C4458i1(handlerThread);
        this.f54590c = new C4421h1(mediaCodec, handlerThread2, z2);
        this.f54591d = z3;
        this.f54593f = 0;
    }

    /* JADX INFO: renamed from: a */
    private static String m48155a(int i3, String str) {
        StringBuilder sb = new StringBuilder(str);
        if (i3 == 1) {
            sb.append("Audio");
        } else if (i3 == 2) {
            sb.append("Video");
        } else {
            sb.append("Unknown(");
            sb.append(i3);
            sb.append(")");
        }
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m48156a(MediaFormat mediaFormat, Surface surface, MediaCrypto mediaCrypto, int i3, boolean z2) {
        this.f54589b.m48638a(this.f54588a);
        AbstractC4554ko.m49326a("configureCodec");
        this.f54588a.configure(mediaFormat, surface, mediaCrypto, i3);
        AbstractC4554ko.m49325a();
        if (z2) {
            this.f54594g = this.f54588a.createInputSurface();
        }
        this.f54590c.m48400h();
        AbstractC4554ko.m49326a("startCodec");
        this.f54588a.start();
        AbstractC4554ko.m49325a();
        this.f54593f = 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m48159a(InterfaceC4396gd.c cVar, MediaCodec mediaCodec, long j3, long j4) {
        cVar.mo48262a(this, j3, j4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static String m48162f(int i3) {
        return m48155a(i3, "ExoPlayer:MediaCodecAsyncAdapter:");
    }

    /* JADX INFO: renamed from: f */
    private void m48163f() {
        if (this.f54591d) {
            try {
                this.f54590c.m48401i();
            } catch (InterruptedException e3) {
                Thread.currentThread().interrupt();
                throw new IllegalStateException(e3);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static String m48164g(int i3) {
        return m48155a(i3, "ExoPlayer:MediaCodecQueueingThread:");
    }

    @Override // com.applovin.impl.InterfaceC4396gd
    /* JADX INFO: renamed from: a */
    public int mo48165a(MediaCodec.BufferInfo bufferInfo) {
        return this.f54589b.m48637a(bufferInfo);
    }

    @Override // com.applovin.impl.InterfaceC4396gd
    /* JADX INFO: renamed from: a */
    public ByteBuffer mo48166a(int i3) {
        return this.f54588a.getInputBuffer(i3);
    }

    @Override // com.applovin.impl.InterfaceC4396gd
    /* JADX INFO: renamed from: a */
    public void mo48167a() {
        try {
            if (this.f54593f == 1) {
                this.f54590c.m48399g();
                this.f54589b.m48641h();
            }
            this.f54593f = 2;
        } finally {
            Surface surface = this.f54594g;
            if (surface != null) {
                surface.release();
            }
            if (!this.f54592e) {
                this.f54588a.release();
                this.f54592e = true;
            }
        }
    }

    @Override // com.applovin.impl.InterfaceC4396gd
    /* JADX INFO: renamed from: a */
    public void mo48168a(int i3, int i4, int i5, long j3, int i6) {
        this.f54590c.m48398b(i3, i4, i5, j3, i6);
    }

    @Override // com.applovin.impl.InterfaceC4396gd
    /* JADX INFO: renamed from: a */
    public void mo48169a(int i3, int i4, C5341z4 c5341z4, long j3, int i5) {
        this.f54590c.m48395a(i3, i4, c5341z4, j3, i5);
    }

    @Override // com.applovin.impl.InterfaceC4396gd
    /* JADX INFO: renamed from: a */
    public void mo48170a(int i3, long j3) {
        this.f54588a.releaseOutputBuffer(i3, j3);
    }

    @Override // com.applovin.impl.InterfaceC4396gd
    /* JADX INFO: renamed from: a */
    public void mo48171a(int i3, boolean z2) {
        this.f54588a.releaseOutputBuffer(i3, z2);
    }

    @Override // com.applovin.impl.InterfaceC4396gd
    /* JADX INFO: renamed from: a */
    public void mo48172a(Bundle bundle) {
        m48163f();
        this.f54588a.setParameters(bundle);
    }

    @Override // com.applovin.impl.InterfaceC4396gd
    /* JADX INFO: renamed from: a */
    public void mo48173a(Surface surface) {
        m48163f();
        this.f54588a.setOutputSurface(surface);
    }

    @Override // com.applovin.impl.InterfaceC4396gd
    /* JADX INFO: renamed from: a */
    public void mo48174a(final InterfaceC4396gd.c cVar, Handler handler) {
        m48163f();
        this.f54588a.setOnFrameRenderedListener(new MediaCodec.OnFrameRenderedListener() { // from class: com.applovin.impl.lx
            @Override // android.media.MediaCodec.OnFrameRenderedListener
            public final void onFrameRendered(MediaCodec mediaCodec, long j3, long j4) {
                this.f56186a.m48159a(cVar, mediaCodec, j3, j4);
            }
        }, handler);
    }

    @Override // com.applovin.impl.InterfaceC4396gd
    /* JADX INFO: renamed from: b */
    public ByteBuffer mo48175b(int i3) {
        return this.f54588a.getOutputBuffer(i3);
    }

    @Override // com.applovin.impl.InterfaceC4396gd
    /* JADX INFO: renamed from: b */
    public void mo48176b() {
        this.f54590c.m48397b();
        this.f54588a.flush();
        C4458i1 c4458i1 = this.f54589b;
        final MediaCodec mediaCodec = this.f54588a;
        Objects.requireNonNull(mediaCodec);
        c4458i1.m48639a(new Runnable() { // from class: com.applovin.impl.kx
            @Override // java.lang.Runnable
            public final void run() {
                mediaCodec.start();
            }
        });
    }

    @Override // com.applovin.impl.InterfaceC4396gd
    /* JADX INFO: renamed from: c */
    public void mo48177c(int i3) {
        m48163f();
        this.f54588a.setVideoScalingMode(i3);
    }

    @Override // com.applovin.impl.InterfaceC4396gd
    /* JADX INFO: renamed from: c */
    public boolean mo48178c() {
        return false;
    }

    @Override // com.applovin.impl.InterfaceC4396gd
    /* JADX INFO: renamed from: d */
    public int mo48179d() {
        return this.f54589b.m48636a();
    }

    @Override // com.applovin.impl.InterfaceC4396gd
    /* JADX INFO: renamed from: e */
    public MediaFormat mo48180e() {
        return this.f54589b.m48640c();
    }
}
