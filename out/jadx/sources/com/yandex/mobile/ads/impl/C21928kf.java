package com.yandex.mobile.ads.impl;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.Surface;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import java.nio.ByteBuffer;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.kf */
/* JADX INFO: loaded from: classes.dex */
@RequiresApi
final class C21928kf implements pq0 {

    /* JADX INFO: renamed from: a */
    private final MediaCodec f154624a;

    /* JADX INFO: renamed from: b */
    private final C22067mf f154625b;

    /* JADX INFO: renamed from: c */
    private final C21992lf f154626c;

    /* JADX INFO: renamed from: d */
    private final boolean f154627d;

    /* JADX INFO: renamed from: e */
    private boolean f154628e;

    /* JADX INFO: renamed from: f */
    private int f154629f;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.kf$a */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class a implements pq0.InterfaceC22263b {

        /* JADX INFO: renamed from: a */
        private final qw1<HandlerThread> f154630a;

        /* JADX INFO: renamed from: b */
        private final qw1<HandlerThread> f154631b;

        public a(final int i3) {
            this(new qw1() { // from class: com.yandex.mobile.ads.impl.pm2
                @Override // com.yandex.mobile.ads.impl.qw1
                public final Object get() {
                    return C21928kf.a.m138195a(i3);
                }
            }, new qw1() { // from class: com.yandex.mobile.ads.impl.qm2
                @Override // com.yandex.mobile.ads.impl.qw1
                public final Object get() {
                    return C21928kf.a.m138196b(i3);
                }
            });
        }

        @VisibleForTesting
        a(qw1 qw1Var, qw1 qw1Var2) {
            this.f154630a = qw1Var;
            this.f154631b = qw1Var2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public static HandlerThread m138195a(int i3) {
            StringBuilder sb = new StringBuilder("ExoPlayer:MediaCodecAsyncAdapter:");
            if (i3 == 1) {
                sb.append("Audio");
            } else if (i3 == 2) {
                sb.append("Video");
            } else {
                sb.append("Unknown(");
                sb.append(i3);
                sb.append(")");
            }
            return new HandlerThread(sb.toString());
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public static HandlerThread m138196b(int i3) {
            StringBuilder sb = new StringBuilder("ExoPlayer:MediaCodecQueueingThread:");
            if (i3 == 1) {
                sb.append("Audio");
            } else if (i3 == 2) {
                sb.append("Video");
            } else {
                sb.append("Unknown(");
                sb.append(i3);
                sb.append(")");
            }
            return new HandlerThread(sb.toString());
        }

        @Override // com.yandex.mobile.ads.impl.pq0.InterfaceC22263b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final C21928kf mo138199a(pq0.C22262a c22262a) throws Exception {
            MediaCodec mediaCodecCreateByCodecName;
            String str = c22262a.f156823a.f158901a;
            C21928kf c21928kf = null;
            try {
                ny1.m139267a("createCodec:" + str);
                mediaCodecCreateByCodecName = MediaCodec.createByCodecName(str);
                try {
                    C21928kf c21928kf2 = new C21928kf(mediaCodecCreateByCodecName, this.f154630a.get(), this.f154631b.get(), false);
                    try {
                        ny1.m139266a();
                        c21928kf2.m138177a(c22262a.f156824b, c22262a.f156826d, c22262a.f156827e);
                        return c21928kf2;
                    } catch (Exception e3) {
                        e = e3;
                        c21928kf = c21928kf2;
                        if (c21928kf != null) {
                            c21928kf.release();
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

    private C21928kf(MediaCodec mediaCodec, HandlerThread handlerThread, HandlerThread handlerThread2, boolean z2) {
        this.f154624a = mediaCodec;
        this.f154625b = new C22067mf(handlerThread);
        this.f154626c = new C21992lf(mediaCodec, handlerThread2);
        this.f154627d = z2;
        this.f154629f = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m138177a(@Nullable MediaFormat mediaFormat, @Nullable Surface surface, @Nullable MediaCrypto mediaCrypto) {
        this.f154625b.m138862a(this.f154624a);
        ny1.m139267a("configureCodec");
        this.f154624a.configure(mediaFormat, surface, mediaCrypto, 0);
        ny1.m139266a();
        this.f154626c.m138567d();
        ny1.m139267a("startCodec");
        this.f154624a.start();
        ny1.m139266a();
        this.f154629f = 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m138179a(pq0.InterfaceC22264c interfaceC22264c, MediaCodec mediaCodec, long j3, long j4) {
        interfaceC22264c.mo135949a(j3);
    }

    /* JADX INFO: renamed from: c */
    private void m138181c() {
        if (this.f154627d) {
            try {
                this.f154626c.m138568e();
            } catch (InterruptedException e3) {
                Thread.currentThread().interrupt();
                throw new IllegalStateException(e3);
            }
        }
    }

    @Override // com.yandex.mobile.ads.impl.pq0
    /* JADX INFO: renamed from: a */
    public final int mo138182a(MediaCodec.BufferInfo bufferInfo) {
        return this.f154625b.m138861a(bufferInfo);
    }

    @Override // com.yandex.mobile.ads.impl.pq0
    /* JADX INFO: renamed from: a */
    public final MediaFormat mo138183a() {
        return this.f154625b.m138864c();
    }

    @Override // com.yandex.mobile.ads.impl.pq0
    /* JADX INFO: renamed from: a */
    public final void mo138184a(int i3) {
        m138181c();
        this.f154624a.setVideoScalingMode(i3);
    }

    @Override // com.yandex.mobile.ads.impl.pq0
    /* JADX INFO: renamed from: a */
    public final void mo138185a(int i3, int i4, long j3, int i5) {
        this.f154626c.m138564a(i3, i4, j3, i5);
    }

    @Override // com.yandex.mobile.ads.impl.pq0
    /* JADX INFO: renamed from: a */
    public final void mo138186a(int i3, long j3) {
        this.f154624a.releaseOutputBuffer(i3, j3);
    }

    @Override // com.yandex.mobile.ads.impl.pq0
    /* JADX INFO: renamed from: a */
    public final void mo138187a(int i3, C22405rs c22405rs, long j3) {
        this.f154626c.m138565a(i3, c22405rs, j3);
    }

    @Override // com.yandex.mobile.ads.impl.pq0
    /* JADX INFO: renamed from: a */
    public final void mo138188a(Bundle bundle) {
        m138181c();
        this.f154624a.setParameters(bundle);
    }

    @Override // com.yandex.mobile.ads.impl.pq0
    /* JADX INFO: renamed from: a */
    public final void mo138189a(Surface surface) {
        m138181c();
        this.f154624a.setOutputSurface(surface);
    }

    @Override // com.yandex.mobile.ads.impl.pq0
    /* JADX INFO: renamed from: a */
    public final void mo138190a(final pq0.InterfaceC22264c interfaceC22264c, Handler handler) {
        m138181c();
        this.f154624a.setOnFrameRenderedListener(new MediaCodec.OnFrameRenderedListener() { // from class: com.yandex.mobile.ads.impl.om2
            @Override // android.media.MediaCodec.OnFrameRenderedListener
            public final void onFrameRendered(MediaCodec mediaCodec, long j3, long j4) {
                this.f156398a.m138179a(interfaceC22264c, mediaCodec, j3, j4);
            }
        }, handler);
    }

    @Override // com.yandex.mobile.ads.impl.pq0
    /* JADX INFO: renamed from: a */
    public final void mo138191a(boolean z2, int i3) {
        this.f154624a.releaseOutputBuffer(i3, z2);
    }

    @Override // com.yandex.mobile.ads.impl.pq0
    /* JADX INFO: renamed from: b */
    public final int mo138192b() {
        return this.f154625b.m138860a();
    }

    @Override // com.yandex.mobile.ads.impl.pq0
    @Nullable
    /* JADX INFO: renamed from: b */
    public final ByteBuffer mo138193b(int i3) {
        return this.f154624a.getInputBuffer(i3);
    }

    @Override // com.yandex.mobile.ads.impl.pq0
    @Nullable
    /* JADX INFO: renamed from: c */
    public final ByteBuffer mo138194c(int i3) {
        return this.f154624a.getOutputBuffer(i3);
    }

    @Override // com.yandex.mobile.ads.impl.pq0
    public final void flush() {
        this.f154626c.m138563a();
        this.f154624a.flush();
        this.f154625b.m138863b();
        this.f154624a.start();
    }

    @Override // com.yandex.mobile.ads.impl.pq0
    public final void release() {
        try {
            if (this.f154629f == 1) {
                this.f154626c.m138566c();
                this.f154625b.m138865e();
            }
            this.f154629f = 2;
        } finally {
            if (!this.f154628e) {
                this.f154624a.release();
                this.f154628e = true;
            }
        }
    }
}
