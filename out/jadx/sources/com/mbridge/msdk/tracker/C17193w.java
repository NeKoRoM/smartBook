package com.mbridge.msdk.tracker;

import android.util.Log;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultLoadControl;

/* JADX INFO: renamed from: com.mbridge.msdk.tracker.w */
/* JADX INFO: loaded from: classes12.dex */
public final class C17193w {

    /* JADX INFO: renamed from: a */
    public final int f125742a;

    /* JADX INFO: renamed from: b */
    public final int f125743b;

    /* JADX INFO: renamed from: c */
    public final int f125744c;

    /* JADX INFO: renamed from: d */
    public final int f125745d;

    /* JADX INFO: renamed from: e */
    public final int f125746e;

    /* JADX INFO: renamed from: f */
    public final int f125747f;

    /* JADX INFO: renamed from: g */
    public final C17185o f125748g;

    /* JADX INFO: renamed from: h */
    public final InterfaceC17129d f125749h;

    /* JADX INFO: renamed from: i */
    public final AbstractC17192v f125750i;

    /* JADX INFO: renamed from: j */
    public final InterfaceC17131f f125751j;

    /* JADX INFO: renamed from: com.mbridge.msdk.tracker.w$a */
    /* JADX INFO: loaded from: classes2.dex */
    public static final class a {

        /* JADX INFO: renamed from: d */
        private C17185o f125755d;

        /* JADX INFO: renamed from: h */
        private InterfaceC17129d f125759h;

        /* JADX INFO: renamed from: i */
        private AbstractC17192v f125760i;

        /* JADX INFO: renamed from: j */
        private InterfaceC17131f f125761j;

        /* JADX INFO: renamed from: a */
        private int f125752a = 50;

        /* JADX INFO: renamed from: b */
        private int f125753b = DefaultLoadControl.DEFAULT_MIN_BUFFER_MS;

        /* JADX INFO: renamed from: c */
        private int f125754c = 1;

        /* JADX INFO: renamed from: e */
        private int f125756e = 2;

        /* JADX INFO: renamed from: f */
        private int f125757f = 50;

        /* JADX INFO: renamed from: g */
        private int f125758g = 604800000;

        /* JADX INFO: renamed from: a */
        public final a m114857a(int i3) {
            if (i3 <= 0) {
                this.f125752a = 50;
            } else {
                this.f125752a = i3;
            }
            return this;
        }

        /* JADX INFO: renamed from: a */
        public final a m114858a(int i3, C17185o c17185o) {
            this.f125754c = i3;
            this.f125755d = c17185o;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public final a m114859a(InterfaceC17129d interfaceC17129d) {
            this.f125759h = interfaceC17129d;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public final a m114860a(InterfaceC17131f interfaceC17131f) {
            this.f125761j = interfaceC17131f;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public final a m114861a(AbstractC17192v abstractC17192v) {
            this.f125760i = abstractC17192v;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public final C17193w m114862a() {
            if (C17195y.m114871a(this.f125759h) && C17126a.f125474a) {
                Log.e("TrackManager", "decorate can not be null");
            }
            if (C17195y.m114871a(this.f125760i) && C17126a.f125474a) {
                Log.e("TrackManager", "responseHandler can not be null");
            }
            if ((C17195y.m114871a(this.f125755d) || C17195y.m114871a(this.f125755d.m114810c())) && C17126a.f125474a) {
                Log.e("TrackManager", "networkStackConfig or stack can not be null");
            }
            return new C17193w(this);
        }

        /* JADX INFO: renamed from: b */
        public final a m114863b(int i3) {
            if (i3 < 0) {
                this.f125753b = DefaultLoadControl.DEFAULT_MIN_BUFFER_MS;
            } else {
                this.f125753b = i3;
            }
            return this;
        }

        /* JADX INFO: renamed from: c */
        public final a m114864c(int i3) {
            if (i3 <= 0) {
                this.f125756e = 2;
            } else {
                this.f125756e = i3;
            }
            return this;
        }

        /* JADX INFO: renamed from: d */
        public final a m114865d(int i3) {
            if (i3 < 0) {
                this.f125757f = 50;
            } else {
                this.f125757f = i3;
            }
            return this;
        }

        /* JADX INFO: renamed from: e */
        public final a m114866e(int i3) {
            if (i3 < 0) {
                this.f125758g = 604800000;
            } else {
                this.f125758g = i3;
            }
            return this;
        }
    }

    private C17193w(a aVar) {
        this.f125742a = aVar.f125752a;
        this.f125743b = aVar.f125753b;
        this.f125744c = aVar.f125754c;
        this.f125745d = aVar.f125756e;
        this.f125746e = aVar.f125757f;
        this.f125747f = aVar.f125758g;
        this.f125748g = aVar.f125755d;
        this.f125749h = aVar.f125759h;
        this.f125750i = aVar.f125760i;
        this.f125751j = aVar.f125761j;
    }
}
