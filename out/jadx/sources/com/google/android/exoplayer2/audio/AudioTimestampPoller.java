package com.google.android.exoplayer2.audio;

import android.media.AudioTimestamp;
import android.media.AudioTrack;
import androidx.annotation.RequiresApi;
import com.google.android.exoplayer2.util.Util;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: loaded from: classes8.dex */
@Deprecated
final class AudioTimestampPoller {

    /* JADX INFO: renamed from: a */
    private final AudioTimestampV19 f74662a;

    /* JADX INFO: renamed from: b */
    private int f74663b;

    /* JADX INFO: renamed from: c */
    private long f74664c;

    /* JADX INFO: renamed from: d */
    private long f74665d;

    /* JADX INFO: renamed from: e */
    private long f74666e;

    /* JADX INFO: renamed from: f */
    private long f74667f;

    @RequiresApi
    private static final class AudioTimestampV19 {

        /* JADX INFO: renamed from: a */
        private final AudioTrack f74668a;

        /* JADX INFO: renamed from: b */
        private final AudioTimestamp f74669b = new AudioTimestamp();

        /* JADX INFO: renamed from: c */
        private long f74670c;

        /* JADX INFO: renamed from: d */
        private long f74671d;

        /* JADX INFO: renamed from: e */
        private long f74672e;

        public AudioTimestampV19(AudioTrack audioTrack) {
            this.f74668a = audioTrack;
        }

        /* JADX INFO: renamed from: a */
        public long m68769a() {
            return this.f74672e;
        }

        /* JADX INFO: renamed from: b */
        public long m68770b() {
            return this.f74669b.nanoTime / 1000;
        }

        /* JADX INFO: renamed from: c */
        public boolean m68771c() {
            boolean timestamp = this.f74668a.getTimestamp(this.f74669b);
            if (timestamp) {
                long j3 = this.f74669b.framePosition;
                if (this.f74671d > j3) {
                    this.f74670c++;
                }
                this.f74671d = j3;
                this.f74672e = j3 + (this.f74670c << 32);
            }
            return timestamp;
        }
    }

    public AudioTimestampPoller(AudioTrack audioTrack) {
        if (Util.f80617a >= 19) {
            this.f74662a = new AudioTimestampV19(audioTrack);
            m68768g();
        } else {
            this.f74662a = null;
            m68761h(3);
        }
    }

    /* JADX INFO: renamed from: h */
    private void m68761h(int i3) {
        this.f74663b = i3;
        if (i3 == 0) {
            this.f74666e = 0L;
            this.f74667f = -1L;
            this.f74664c = System.nanoTime() / 1000;
            this.f74665d = 10000L;
            return;
        }
        if (i3 == 1) {
            this.f74665d = 10000L;
            return;
        }
        if (i3 == 2 || i3 == 3) {
            this.f74665d = 10000000L;
        } else {
            if (i3 != 4) {
                throw new IllegalStateException();
            }
            this.f74665d = 500000L;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m68762a() {
        if (this.f74663b == 4) {
            m68768g();
        }
    }

    /* JADX INFO: renamed from: b */
    public long m68763b() {
        AudioTimestampV19 audioTimestampV19 = this.f74662a;
        if (audioTimestampV19 != null) {
            return audioTimestampV19.m68769a();
        }
        return -1L;
    }

    /* JADX INFO: renamed from: c */
    public long m68764c() {
        AudioTimestampV19 audioTimestampV19 = this.f74662a;
        return audioTimestampV19 != null ? audioTimestampV19.m68770b() : C16907C.TIME_UNSET;
    }

    /* JADX INFO: renamed from: d */
    public boolean m68765d() {
        return this.f74663b == 2;
    }

    /* JADX INFO: renamed from: e */
    public boolean m68766e(long j3) {
        AudioTimestampV19 audioTimestampV19 = this.f74662a;
        if (audioTimestampV19 == null || j3 - this.f74666e < this.f74665d) {
            return false;
        }
        this.f74666e = j3;
        boolean zM68771c = audioTimestampV19.m68771c();
        int i3 = this.f74663b;
        if (i3 != 0) {
            if (i3 != 1) {
                if (i3 != 2) {
                    if (i3 != 3) {
                        if (i3 != 4) {
                            throw new IllegalStateException();
                        }
                    } else if (zM68771c) {
                        m68768g();
                    }
                } else if (!zM68771c) {
                    m68768g();
                }
            } else if (!zM68771c) {
                m68768g();
            } else if (this.f74662a.m68769a() > this.f74667f) {
                m68761h(2);
            }
        } else if (zM68771c) {
            if (this.f74662a.m68770b() < this.f74664c) {
                return false;
            }
            this.f74667f = this.f74662a.m68769a();
            m68761h(1);
        } else if (j3 - this.f74664c > 500000) {
            m68761h(3);
        }
        return zM68771c;
    }

    /* JADX INFO: renamed from: f */
    public void m68767f() {
        m68761h(4);
    }

    /* JADX INFO: renamed from: g */
    public void m68768g() {
        if (this.f74662a != null) {
            m68761h(0);
        }
    }
}
