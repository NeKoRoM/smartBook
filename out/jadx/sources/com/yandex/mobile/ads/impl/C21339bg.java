package com.yandex.mobile.ads.impl;

import android.annotation.TargetApi;
import android.media.AudioTimestamp;
import android.media.AudioTrack;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.bg */
/* JADX INFO: loaded from: classes2.dex */
final class C21339bg {

    /* JADX INFO: renamed from: a */
    @Nullable
    private final a f150383a;

    /* JADX INFO: renamed from: b */
    private int f150384b;

    /* JADX INFO: renamed from: c */
    private long f150385c;

    /* JADX INFO: renamed from: d */
    private long f150386d;

    /* JADX INFO: renamed from: e */
    private long f150387e;

    /* JADX INFO: renamed from: f */
    private long f150388f;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.bg$a */
    @RequiresApi
    private static final class a {

        /* JADX INFO: renamed from: a */
        private final AudioTrack f150389a;

        /* JADX INFO: renamed from: b */
        private final AudioTimestamp f150390b = new AudioTimestamp();

        /* JADX INFO: renamed from: c */
        private long f150391c;

        /* JADX INFO: renamed from: d */
        private long f150392d;

        /* JADX INFO: renamed from: e */
        private long f150393e;

        public a(AudioTrack audioTrack) {
            this.f150389a = audioTrack;
        }

        /* JADX INFO: renamed from: a */
        public final long m134417a() {
            return this.f150390b.nanoTime / 1000;
        }

        /* JADX INFO: renamed from: b */
        public final boolean m134418b() {
            boolean timestamp = this.f150389a.getTimestamp(this.f150390b);
            if (timestamp) {
                long j3 = this.f150390b.framePosition;
                if (this.f150392d > j3) {
                    this.f150391c++;
                }
                this.f150392d = j3;
                this.f150393e = j3 + (this.f150391c << 32);
            }
            return timestamp;
        }
    }

    public C21339bg(AudioTrack audioTrack) {
        if (u12.f159069a >= 19) {
            this.f150383a = new a(audioTrack);
            m134415f();
        } else {
            this.f150383a = null;
            m134408a(3);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m134408a(int i3) {
        this.f150384b = i3;
        if (i3 == 0) {
            this.f150387e = 0L;
            this.f150388f = -1L;
            this.f150385c = System.nanoTime() / 1000;
            this.f150386d = 10000L;
            return;
        }
        if (i3 == 1) {
            this.f150386d = 10000L;
            return;
        }
        if (i3 == 2 || i3 == 3) {
            this.f150386d = 10000000L;
        } else {
            if (i3 != 4) {
                throw new IllegalStateException();
            }
            this.f150386d = 500000L;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m134409a() {
        if (this.f150384b == 4) {
            m134415f();
        }
    }

    @TargetApi(19)
    /* JADX INFO: renamed from: a */
    public final boolean m134410a(long j3) {
        a aVar = this.f150383a;
        if (aVar == null || j3 - this.f150387e < this.f150386d) {
            return false;
        }
        this.f150387e = j3;
        boolean zM134418b = aVar.m134418b();
        int i3 = this.f150384b;
        if (i3 != 0) {
            if (i3 != 1) {
                if (i3 != 2) {
                    if (i3 != 3) {
                        if (i3 != 4) {
                            throw new IllegalStateException();
                        }
                    } else if (zM134418b) {
                        m134415f();
                    }
                } else if (!zM134418b) {
                    m134415f();
                }
            } else if (!zM134418b) {
                m134415f();
            } else if (this.f150383a.f150393e > this.f150388f) {
                m134408a(2);
            }
        } else if (zM134418b) {
            if (this.f150383a.m134417a() < this.f150385c) {
                return false;
            }
            this.f150388f = this.f150383a.f150393e;
            m134408a(1);
        } else if (j3 - this.f150385c > 500000) {
            m134408a(3);
        }
        return zM134418b;
    }

    @TargetApi(19)
    /* JADX INFO: renamed from: b */
    public final long m134411b() {
        a aVar = this.f150383a;
        if (aVar != null) {
            return aVar.f150393e;
        }
        return -1L;
    }

    @TargetApi(19)
    /* JADX INFO: renamed from: c */
    public final long m134412c() {
        a aVar = this.f150383a;
        return aVar != null ? aVar.m134417a() : C16907C.TIME_UNSET;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m134413d() {
        return this.f150384b == 2;
    }

    /* JADX INFO: renamed from: e */
    public final void m134414e() {
        m134408a(4);
    }

    /* JADX INFO: renamed from: f */
    public final void m134415f() {
        if (this.f150383a != null) {
            m134408a(0);
        }
    }
}
