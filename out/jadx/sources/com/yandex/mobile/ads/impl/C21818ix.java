package com.yandex.mobile.ads.impl;

import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ix */
/* JADX INFO: loaded from: classes6.dex */
public final class C21818ix implements mn0 {

    /* JADX INFO: renamed from: a */
    private final C22148nw f153950a;

    /* JADX INFO: renamed from: b */
    private final long f153951b;

    /* JADX INFO: renamed from: c */
    private final long f153952c;

    /* JADX INFO: renamed from: d */
    private final long f153953d;

    /* JADX INFO: renamed from: e */
    private final long f153954e;

    /* JADX INFO: renamed from: f */
    private final int f153955f;

    /* JADX INFO: renamed from: g */
    private final boolean f153956g;

    /* JADX INFO: renamed from: h */
    private final long f153957h;

    /* JADX INFO: renamed from: i */
    private final boolean f153958i;

    /* JADX INFO: renamed from: j */
    private int f153959j;

    /* JADX INFO: renamed from: k */
    private boolean f153960k;

    public C21818ix() {
        this(new C22148nw());
    }

    protected C21818ix(C22148nw c22148nw) {
        m137606a(2500, 0, "bufferForPlaybackMs", "0");
        m137606a(5000, 0, "bufferForPlaybackAfterRebufferMs", "0");
        m137606a(50000, 2500, "minBufferMs", "bufferForPlaybackMs");
        m137606a(50000, 5000, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
        m137606a(50000, 50000, "maxBufferMs", "minBufferMs");
        m137606a(0, 0, "backBufferDurationMs", "0");
        this.f153950a = c22148nw;
        long j3 = 50000;
        this.f153951b = u12.m141286a(j3);
        this.f153952c = u12.m141286a(j3);
        this.f153953d = u12.m141286a(2500);
        this.f153954e = u12.m141286a(5000);
        this.f153955f = -1;
        this.f153959j = C16907C.DEFAULT_VIDEO_BUFFER_SIZE;
        this.f153956g = false;
        this.f153957h = u12.m141286a(0);
        this.f153958i = false;
    }

    /* JADX INFO: renamed from: a */
    private static void m137606a(int i3, int i4, String str, String str2) {
        C21988le.m138530a(str + " cannot be less than " + str2, i3 >= i4);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.yandex.mobile.ads.impl.mn0
    /* JADX INFO: renamed from: a */
    public final void mo137607a(ni1[] ni1VarArr, o30[] o30VarArr) {
        int iMax = this.f153955f;
        if (iMax == -1) {
            int i3 = 0;
            int i4 = 0;
            while (true) {
                int length = ni1VarArr.length;
                int i5 = C16907C.DEFAULT_VIDEO_BUFFER_SIZE;
                if (i3 < length) {
                    if (o30VarArr[i3] != null) {
                        switch (ni1VarArr[i3].mo139154m()) {
                            case -2:
                                i5 = 0;
                                i4 += i5;
                                break;
                            case -1:
                            default:
                                throw new IllegalArgumentException();
                            case 0:
                                i5 = 144310272;
                                i4 += i5;
                                break;
                            case 1:
                                i4 += i5;
                                break;
                            case 2:
                                i5 = 131072000;
                                i4 += i5;
                                break;
                            case 3:
                            case 4:
                            case 5:
                            case 6:
                                i5 = 131072;
                                i4 += i5;
                                break;
                        }
                    }
                    i3++;
                } else {
                    iMax = Math.max(C16907C.DEFAULT_VIDEO_BUFFER_SIZE, i4);
                }
            }
        }
        this.f153959j = iMax;
        this.f153950a.m139246a(iMax);
    }

    @Override // com.yandex.mobile.ads.impl.mn0
    /* JADX INFO: renamed from: a */
    public final boolean mo137608a() {
        return this.f153958i;
    }

    @Override // com.yandex.mobile.ads.impl.mn0
    /* JADX INFO: renamed from: a */
    public final boolean mo137609a(long j3, float f3) {
        boolean z2 = true;
        boolean z3 = this.f153950a.m139250c() >= this.f153959j;
        long jMin = this.f153951b;
        if (f3 > 1.0f) {
            int i3 = u12.f159069a;
            if (f3 != 1.0f) {
                jMin = Math.round(jMin * ((double) f3));
            }
            jMin = Math.min(jMin, this.f153952c);
        }
        if (j3 < Math.max(jMin, 500000L)) {
            if (!this.f153956g && z3) {
                z2 = false;
            }
            this.f153960k = z2;
            if (!z2 && j3 < 500000) {
                oo0.m139506d("DefaultLoadControl", "Target buffer size reached with less than 500ms of buffered media data.");
            }
        } else if (j3 >= this.f153952c || z3) {
            this.f153960k = false;
        }
        return this.f153960k;
    }

    @Override // com.yandex.mobile.ads.impl.mn0
    /* JADX INFO: renamed from: a */
    public final boolean mo137610a(long j3, float f3, boolean z2, long j4) {
        int i3 = u12.f159069a;
        if (f3 != 1.0f) {
            j3 = Math.round(j3 / ((double) f3));
        }
        long jMin = z2 ? this.f153954e : this.f153953d;
        if (j4 != C16907C.TIME_UNSET) {
            jMin = Math.min(j4 / 2, jMin);
        }
        return jMin <= 0 || j3 >= jMin || (!this.f153956g && this.f153950a.m139250c() >= this.f153959j);
    }

    @Override // com.yandex.mobile.ads.impl.mn0
    /* JADX INFO: renamed from: b */
    public final void mo137611b() {
        int i3 = this.f153955f;
        if (i3 == -1) {
            i3 = C16907C.DEFAULT_VIDEO_BUFFER_SIZE;
        }
        this.f153959j = i3;
        this.f153960k = false;
        this.f153950a.m139251d();
    }

    @Override // com.yandex.mobile.ads.impl.mn0
    /* JADX INFO: renamed from: c */
    public final C22148nw mo137612c() {
        return this.f153950a;
    }

    @Override // com.yandex.mobile.ads.impl.mn0
    /* JADX INFO: renamed from: d */
    public final void mo137613d() {
        int i3 = this.f153955f;
        if (i3 == -1) {
            i3 = C16907C.DEFAULT_VIDEO_BUFFER_SIZE;
        }
        this.f153959j = i3;
        this.f153960k = false;
        this.f153950a.m139251d();
    }

    @Override // com.yandex.mobile.ads.impl.mn0
    /* JADX INFO: renamed from: e */
    public final long mo137614e() {
        return this.f153957h;
    }

    @Override // com.yandex.mobile.ads.impl.mn0
    /* JADX INFO: renamed from: f */
    public final void mo137615f() {
        int i3 = this.f153955f;
        if (i3 == -1) {
            i3 = C16907C.DEFAULT_VIDEO_BUFFER_SIZE;
        }
        this.f153959j = i3;
        this.f153960k = false;
    }
}
