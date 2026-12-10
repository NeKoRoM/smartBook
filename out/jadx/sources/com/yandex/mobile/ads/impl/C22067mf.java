package com.yandex.mobile.ads.impl;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.HandlerThread;
import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import java.util.ArrayDeque;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.mf */
/* JADX INFO: loaded from: classes4.dex */
@RequiresApi
final class C22067mf extends MediaCodec.Callback {

    /* JADX INFO: renamed from: b */
    private final HandlerThread f155490b;

    /* JADX INFO: renamed from: c */
    private Handler f155491c;

    /* JADX INFO: renamed from: h */
    @Nullable
    @GuardedBy
    private MediaFormat f155496h;

    /* JADX INFO: renamed from: i */
    @Nullable
    @GuardedBy
    private MediaFormat f155497i;

    /* JADX INFO: renamed from: j */
    @Nullable
    @GuardedBy
    private MediaCodec.CodecException f155498j;

    /* JADX INFO: renamed from: k */
    @GuardedBy
    private long f155499k;

    /* JADX INFO: renamed from: l */
    @GuardedBy
    private boolean f155500l;

    /* JADX INFO: renamed from: m */
    @Nullable
    @GuardedBy
    private IllegalStateException f155501m;

    /* JADX INFO: renamed from: a */
    private final Object f155489a = new Object();

    /* JADX INFO: renamed from: d */
    @GuardedBy
    private final mk0 f155492d = new mk0();

    /* JADX INFO: renamed from: e */
    @GuardedBy
    private final mk0 f155493e = new mk0();

    /* JADX INFO: renamed from: f */
    @GuardedBy
    private final ArrayDeque<MediaCodec.BufferInfo> f155494f = new ArrayDeque<>();

    /* JADX INFO: renamed from: g */
    @GuardedBy
    private final ArrayDeque<MediaFormat> f155495g = new ArrayDeque<>();

    C22067mf(HandlerThread handlerThread) {
        this.f155490b = handlerThread;
    }

    /* JADX INFO: renamed from: a */
    private void m138858a(IllegalStateException illegalStateException) {
        synchronized (this.f155489a) {
            this.f155501m = illegalStateException;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public void m138859d() {
        synchronized (this.f155489a) {
            try {
                if (this.f155500l) {
                    return;
                }
                long j3 = this.f155499k - 1;
                this.f155499k = j3;
                if (j3 > 0) {
                    return;
                }
                if (j3 < 0) {
                    m138858a(new IllegalStateException());
                    return;
                }
                if (!this.f155495g.isEmpty()) {
                    this.f155497i = this.f155495g.getLast();
                }
                this.f155492d.m138901a();
                this.f155493e.m138901a();
                this.f155494f.clear();
                this.f155495g.clear();
                this.f155498j = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final int m138860a() {
        synchronized (this.f155489a) {
            try {
                int iM138904c = -1;
                if (this.f155499k <= 0 && !this.f155500l) {
                    IllegalStateException illegalStateException = this.f155501m;
                    if (illegalStateException != null) {
                        this.f155501m = null;
                        throw illegalStateException;
                    }
                    MediaCodec.CodecException codecException = this.f155498j;
                    if (codecException != null) {
                        this.f155498j = null;
                        throw codecException;
                    }
                    if (!this.f155492d.m138903b()) {
                        iM138904c = this.f155492d.m138904c();
                    }
                    return iM138904c;
                }
                return -1;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final int m138861a(MediaCodec.BufferInfo bufferInfo) {
        synchronized (this.f155489a) {
            try {
                if (this.f155499k <= 0 && !this.f155500l) {
                    IllegalStateException illegalStateException = this.f155501m;
                    if (illegalStateException != null) {
                        this.f155501m = null;
                        throw illegalStateException;
                    }
                    MediaCodec.CodecException codecException = this.f155498j;
                    if (codecException != null) {
                        this.f155498j = null;
                        throw codecException;
                    }
                    if (this.f155493e.m138903b()) {
                        return -1;
                    }
                    int iM138904c = this.f155493e.m138904c();
                    if (iM138904c >= 0) {
                        if (this.f155496h == null) {
                            throw new IllegalStateException();
                        }
                        MediaCodec.BufferInfo bufferInfoRemove = this.f155494f.remove();
                        bufferInfo.set(bufferInfoRemove.offset, bufferInfoRemove.size, bufferInfoRemove.presentationTimeUs, bufferInfoRemove.flags);
                    } else if (iM138904c == -2) {
                        this.f155496h = this.f155495g.remove();
                    }
                    return iM138904c;
                }
                return -1;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m138862a(MediaCodec mediaCodec) {
        if (this.f155491c != null) {
            throw new IllegalStateException();
        }
        this.f155490b.start();
        Handler handler = new Handler(this.f155490b.getLooper());
        mediaCodec.setCallback(this, handler);
        this.f155491c = handler;
    }

    /* JADX INFO: renamed from: b */
    public final void m138863b() {
        synchronized (this.f155489a) {
            this.f155499k++;
            Handler handler = this.f155491c;
            int i3 = u12.f159069a;
            handler.post(new Runnable() { // from class: com.yandex.mobile.ads.impl.un2
                @Override // java.lang.Runnable
                public final void run() {
                    this.f159456b.m138859d();
                }
            });
        }
    }

    /* JADX INFO: renamed from: c */
    public final MediaFormat m138864c() {
        MediaFormat mediaFormat;
        synchronized (this.f155489a) {
            try {
                mediaFormat = this.f155496h;
                if (mediaFormat == null) {
                    throw new IllegalStateException();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return mediaFormat;
    }

    /* JADX INFO: renamed from: e */
    public final void m138865e() {
        synchronized (this.f155489a) {
            try {
                this.f155500l = true;
                this.f155490b.quit();
                if (!this.f155495g.isEmpty()) {
                    this.f155497i = this.f155495g.getLast();
                }
                this.f155492d.m138901a();
                this.f155493e.m138901a();
                this.f155494f.clear();
                this.f155495g.clear();
                this.f155498j = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.media.MediaCodec.Callback
    public final void onError(MediaCodec mediaCodec, MediaCodec.CodecException codecException) {
        synchronized (this.f155489a) {
            this.f155498j = codecException;
        }
    }

    @Override // android.media.MediaCodec.Callback
    public final void onInputBufferAvailable(MediaCodec mediaCodec, int i3) {
        synchronized (this.f155489a) {
            this.f155492d.m138902a(i3);
        }
    }

    @Override // android.media.MediaCodec.Callback
    public final void onOutputBufferAvailable(MediaCodec mediaCodec, int i3, MediaCodec.BufferInfo bufferInfo) {
        synchronized (this.f155489a) {
            try {
                MediaFormat mediaFormat = this.f155497i;
                if (mediaFormat != null) {
                    this.f155493e.m138902a(-2);
                    this.f155495g.add(mediaFormat);
                    this.f155497i = null;
                }
                this.f155493e.m138902a(i3);
                this.f155494f.add(bufferInfo);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.media.MediaCodec.Callback
    public final void onOutputFormatChanged(MediaCodec mediaCodec, MediaFormat mediaFormat) {
        synchronized (this.f155489a) {
            this.f155493e.m138902a(-2);
            this.f155495g.add(mediaFormat);
            this.f155497i = null;
        }
    }
}
