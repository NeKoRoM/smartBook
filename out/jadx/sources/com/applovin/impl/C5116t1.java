package com.applovin.impl;

import android.media.AudioTimestamp;
import android.media.AudioTrack;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: renamed from: com.applovin.impl.t1 */
/* JADX INFO: loaded from: classes5.dex */
final class C5116t1 {

    /* JADX INFO: renamed from: a */
    private final a f59148a;

    /* JADX INFO: renamed from: b */
    private int f59149b;

    /* JADX INFO: renamed from: c */
    private long f59150c;

    /* JADX INFO: renamed from: d */
    private long f59151d;

    /* JADX INFO: renamed from: e */
    private long f59152e;

    /* JADX INFO: renamed from: f */
    private long f59153f;

    /* JADX INFO: renamed from: com.applovin.impl.t1$a */
    /* JADX INFO: loaded from: classes4.dex */
    private static final class a {

        /* JADX INFO: renamed from: a */
        private final AudioTrack f59154a;

        /* JADX INFO: renamed from: b */
        private final AudioTimestamp f59155b = new AudioTimestamp();

        /* JADX INFO: renamed from: c */
        private long f59156c;

        /* JADX INFO: renamed from: d */
        private long f59157d;

        /* JADX INFO: renamed from: e */
        private long f59158e;

        public a(AudioTrack audioTrack) {
            this.f59154a = audioTrack;
        }

        /* JADX INFO: renamed from: a */
        public long m52554a() {
            return this.f59158e;
        }

        /* JADX INFO: renamed from: b */
        public long m52555b() {
            return this.f59155b.nanoTime / 1000;
        }

        /* JADX INFO: renamed from: c */
        public boolean m52556c() {
            boolean timestamp = this.f59154a.getTimestamp(this.f59155b);
            if (timestamp) {
                long j3 = this.f59155b.framePosition;
                if (this.f59157d > j3) {
                    this.f59156c++;
                }
                this.f59157d = j3;
                this.f59158e = j3 + (this.f59156c << 32);
            }
            return timestamp;
        }
    }

    public C5116t1(AudioTrack audioTrack) {
        if (AbstractC5288xp.f60487a >= 19) {
            this.f59148a = new a(audioTrack);
            m52553f();
        } else {
            this.f59148a = null;
            m52546a(3);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m52546a(int i3) {
        this.f59149b = i3;
        if (i3 == 0) {
            this.f59152e = 0L;
            this.f59153f = -1L;
            this.f59150c = System.nanoTime() / 1000;
            this.f59151d = 10000L;
            return;
        }
        if (i3 == 1) {
            this.f59151d = 10000L;
            return;
        }
        if (i3 == 2 || i3 == 3) {
            this.f59151d = 10000000L;
        } else {
            if (i3 != 4) {
                throw new IllegalStateException();
            }
            this.f59151d = 500000L;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m52547a() {
        if (this.f59149b == 4) {
            m52553f();
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m52548a(long j3) {
        a aVar = this.f59148a;
        if (aVar == null || j3 - this.f59152e < this.f59151d) {
            return false;
        }
        this.f59152e = j3;
        boolean zM52556c = aVar.m52556c();
        int i3 = this.f59149b;
        if (i3 != 0) {
            if (i3 != 1) {
                if (i3 != 2) {
                    if (i3 != 3) {
                        if (i3 != 4) {
                            throw new IllegalStateException();
                        }
                    } else if (zM52556c) {
                        m52553f();
                    }
                } else if (!zM52556c) {
                    m52553f();
                }
            } else if (!zM52556c) {
                m52553f();
            } else if (this.f59148a.m52554a() > this.f59153f) {
                m52546a(2);
            }
        } else if (zM52556c) {
            if (this.f59148a.m52555b() < this.f59150c) {
                return false;
            }
            this.f59153f = this.f59148a.m52554a();
            m52546a(1);
        } else if (j3 - this.f59150c > 500000) {
            m52546a(3);
        }
        return zM52556c;
    }

    /* JADX INFO: renamed from: b */
    public long m52549b() {
        a aVar = this.f59148a;
        if (aVar != null) {
            return aVar.m52554a();
        }
        return -1L;
    }

    /* JADX INFO: renamed from: c */
    public long m52550c() {
        a aVar = this.f59148a;
        return aVar != null ? aVar.m52555b() : C16907C.TIME_UNSET;
    }

    /* JADX INFO: renamed from: d */
    public boolean m52551d() {
        return this.f59149b == 2;
    }

    /* JADX INFO: renamed from: e */
    public void m52552e() {
        m52546a(4);
    }

    /* JADX INFO: renamed from: f */
    public void m52553f() {
        if (this.f59148a != null) {
            m52546a(0);
        }
    }
}
