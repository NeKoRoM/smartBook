package androidx.media3.exoplayer.audio;

import android.media.AudioTimestamp;
import android.media.AudioTrack;
import androidx.annotation.RequiresApi;
import androidx.media3.common.util.Util;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: loaded from: classes9.dex */
final class AudioTimestampPoller {

    /* JADX INFO: renamed from: a */
    private final AudioTimestampV19 f41229a;

    /* JADX INFO: renamed from: b */
    private int f41230b;

    /* JADX INFO: renamed from: c */
    private long f41231c;

    /* JADX INFO: renamed from: d */
    private long f41232d;

    /* JADX INFO: renamed from: e */
    private long f41233e;

    /* JADX INFO: renamed from: f */
    private long f41234f;

    /* JADX INFO: loaded from: classes4.dex */
    @RequiresApi
    private static final class AudioTimestampV19 {

        /* JADX INFO: renamed from: a */
        private final AudioTrack f41235a;

        /* JADX INFO: renamed from: b */
        private final AudioTimestamp f41236b = new AudioTimestamp();

        /* JADX INFO: renamed from: c */
        private long f41237c;

        /* JADX INFO: renamed from: d */
        private long f41238d;

        /* JADX INFO: renamed from: e */
        private long f41239e;

        public AudioTimestampV19(AudioTrack audioTrack) {
            this.f41235a = audioTrack;
        }

        /* JADX INFO: renamed from: a */
        public long m34622a() {
            return this.f41239e;
        }

        /* JADX INFO: renamed from: b */
        public long m34623b() {
            return this.f41236b.nanoTime / 1000;
        }

        /* JADX INFO: renamed from: c */
        public boolean m34624c() {
            boolean timestamp = this.f41235a.getTimestamp(this.f41236b);
            if (timestamp) {
                long j3 = this.f41236b.framePosition;
                if (this.f41238d > j3) {
                    this.f41237c++;
                }
                this.f41238d = j3;
                this.f41239e = j3 + (this.f41237c << 32);
            }
            return timestamp;
        }
    }

    public AudioTimestampPoller(AudioTrack audioTrack) {
        if (Util.f39943a >= 19) {
            this.f41229a = new AudioTimestampV19(audioTrack);
            m34621g();
        } else {
            this.f41229a = null;
            m34614h(3);
        }
    }

    /* JADX INFO: renamed from: h */
    private void m34614h(int i3) {
        this.f41230b = i3;
        if (i3 == 0) {
            this.f41233e = 0L;
            this.f41234f = -1L;
            this.f41231c = System.nanoTime() / 1000;
            this.f41232d = 10000L;
            return;
        }
        if (i3 == 1) {
            this.f41232d = 10000L;
            return;
        }
        if (i3 == 2 || i3 == 3) {
            this.f41232d = 10000000L;
        } else {
            if (i3 != 4) {
                throw new IllegalStateException();
            }
            this.f41232d = 500000L;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m34615a() {
        if (this.f41230b == 4) {
            m34621g();
        }
    }

    /* JADX INFO: renamed from: b */
    public long m34616b() {
        AudioTimestampV19 audioTimestampV19 = this.f41229a;
        if (audioTimestampV19 != null) {
            return audioTimestampV19.m34622a();
        }
        return -1L;
    }

    /* JADX INFO: renamed from: c */
    public long m34617c() {
        AudioTimestampV19 audioTimestampV19 = this.f41229a;
        return audioTimestampV19 != null ? audioTimestampV19.m34623b() : C16907C.TIME_UNSET;
    }

    /* JADX INFO: renamed from: d */
    public boolean m34618d() {
        return this.f41230b == 2;
    }

    /* JADX INFO: renamed from: e */
    public boolean m34619e(long j3) {
        AudioTimestampV19 audioTimestampV19 = this.f41229a;
        if (audioTimestampV19 == null || j3 - this.f41233e < this.f41232d) {
            return false;
        }
        this.f41233e = j3;
        boolean zM34624c = audioTimestampV19.m34624c();
        int i3 = this.f41230b;
        if (i3 != 0) {
            if (i3 != 1) {
                if (i3 != 2) {
                    if (i3 != 3) {
                        if (i3 != 4) {
                            throw new IllegalStateException();
                        }
                    } else if (zM34624c) {
                        m34621g();
                    }
                } else if (!zM34624c) {
                    m34621g();
                }
            } else if (!zM34624c) {
                m34621g();
            } else if (this.f41229a.m34622a() > this.f41234f) {
                m34614h(2);
            }
        } else if (zM34624c) {
            if (this.f41229a.m34623b() < this.f41231c) {
                return false;
            }
            this.f41234f = this.f41229a.m34622a();
            m34614h(1);
        } else if (j3 - this.f41231c > 500000) {
            m34614h(3);
        }
        return zM34624c;
    }

    /* JADX INFO: renamed from: f */
    public void m34620f() {
        m34614h(4);
    }

    /* JADX INFO: renamed from: g */
    public void m34621g() {
        if (this.f41229a != null) {
            m34614h(0);
        }
    }
}
