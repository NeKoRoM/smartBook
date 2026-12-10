package com.applovin.impl;

import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: renamed from: com.applovin.impl.e6 */
/* JADX INFO: loaded from: classes5.dex */
public class C4315e6 implements InterfaceC4542kc {

    /* JADX INFO: renamed from: a */
    private final C4864q5 f54106a;

    /* JADX INFO: renamed from: b */
    private final long f54107b;

    /* JADX INFO: renamed from: c */
    private final long f54108c;

    /* JADX INFO: renamed from: d */
    private final long f54109d;

    /* JADX INFO: renamed from: e */
    private final long f54110e;

    /* JADX INFO: renamed from: f */
    private final int f54111f;

    /* JADX INFO: renamed from: g */
    private final boolean f54112g;

    /* JADX INFO: renamed from: h */
    private final long f54113h;

    /* JADX INFO: renamed from: i */
    private final boolean f54114i;

    /* JADX INFO: renamed from: j */
    private int f54115j;

    /* JADX INFO: renamed from: k */
    private boolean f54116k;

    public C4315e6() {
        this(new C4864q5(true, 65536), 50000, 50000, 2500, 5000, -1, false, 0, false);
    }

    protected C4315e6(C4864q5 c4864q5, int i3, int i4, int i5, int i6, int i7, boolean z2, int i8, boolean z3) {
        m47480a(i5, 0, "bufferForPlaybackMs", "0");
        m47480a(i6, 0, "bufferForPlaybackAfterRebufferMs", "0");
        m47480a(i3, i5, "minBufferMs", "bufferForPlaybackMs");
        m47480a(i3, i6, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
        m47480a(i4, i3, "maxBufferMs", "minBufferMs");
        m47480a(i8, 0, "backBufferDurationMs", "0");
        this.f54106a = c4864q5;
        this.f54107b = AbstractC5117t2.m52559a(i3);
        this.f54108c = AbstractC5117t2.m52559a(i4);
        this.f54109d = AbstractC5117t2.m52559a(i5);
        this.f54110e = AbstractC5117t2.m52559a(i6);
        this.f54111f = i7;
        this.f54115j = i7 == -1 ? C16907C.DEFAULT_VIDEO_BUFFER_SIZE : i7;
        this.f54112g = z2;
        this.f54113h = AbstractC5117t2.m52559a(i8);
        this.f54114i = z3;
    }

    /* JADX INFO: renamed from: a */
    private static int m47479a(int i3) {
        switch (i3) {
            case -2:
                return 0;
            case -1:
            default:
                throw new IllegalArgumentException();
            case 0:
                return 144310272;
            case 1:
                return C16907C.DEFAULT_VIDEO_BUFFER_SIZE;
            case 2:
                return 131072000;
            case 3:
            case 4:
            case 5:
            case 6:
                return 131072;
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m47480a(int i3, int i4, String str, String str2) {
        AbstractC4198b1.m46367a(i3 >= i4, str + " cannot be less than " + str2);
    }

    /* JADX INFO: renamed from: a */
    private void m47481a(boolean z2) {
        int i3 = this.f54111f;
        if (i3 == -1) {
            i3 = C16907C.DEFAULT_VIDEO_BUFFER_SIZE;
        }
        this.f54115j = i3;
        this.f54116k = false;
        if (z2) {
            this.f54106a.m50811e();
        }
    }

    /* JADX INFO: renamed from: a */
    protected int m47482a(InterfaceC4877qi[] interfaceC4877qiArr, InterfaceC4391g8[] interfaceC4391g8Arr) {
        int iM47479a = 0;
        for (int i3 = 0; i3 < interfaceC4877qiArr.length; i3++) {
            if (interfaceC4391g8Arr[i3] != null) {
                iM47479a += m47479a(interfaceC4877qiArr[i3].mo47435e());
            }
        }
        return Math.max(C16907C.DEFAULT_VIDEO_BUFFER_SIZE, iM47479a);
    }

    @Override // com.applovin.impl.InterfaceC4542kc
    /* JADX INFO: renamed from: a */
    public void mo47483a(InterfaceC4877qi[] interfaceC4877qiArr, C4840po c4840po, InterfaceC4391g8[] interfaceC4391g8Arr) {
        int iM47482a = this.f54111f;
        if (iM47482a == -1) {
            iM47482a = m47482a(interfaceC4877qiArr, interfaceC4391g8Arr);
        }
        this.f54115j = iM47482a;
        this.f54106a.m50809a(iM47482a);
    }

    @Override // com.applovin.impl.InterfaceC4542kc
    /* JADX INFO: renamed from: a */
    public boolean mo47484a() {
        return this.f54114i;
    }

    @Override // com.applovin.impl.InterfaceC4542kc
    /* JADX INFO: renamed from: a */
    public boolean mo47485a(long j3, float f3, boolean z2, long j4) {
        long jM53963b = AbstractC5288xp.m53963b(j3, f3);
        long jMin = z2 ? this.f54110e : this.f54109d;
        if (j4 != C16907C.TIME_UNSET) {
            jMin = Math.min(j4 / 2, jMin);
        }
        return jMin <= 0 || jM53963b >= jMin || (!this.f54112g && this.f54106a.m50810d() >= this.f54115j);
    }

    @Override // com.applovin.impl.InterfaceC4542kc
    /* JADX INFO: renamed from: a */
    public boolean mo47486a(long j3, long j4, float f3) {
        boolean z2 = true;
        boolean z3 = this.f54106a.m50810d() >= this.f54115j;
        long jMin = this.f54107b;
        if (f3 > 1.0f) {
            jMin = Math.min(AbstractC5288xp.m53925a(jMin, f3), this.f54108c);
        }
        if (j4 < Math.max(jMin, 500000L)) {
            if (!this.f54112g && z3) {
                z2 = false;
            }
            this.f54116k = z2;
            if (!z2 && j4 < 500000) {
                AbstractC4791oc.m50452d("DefaultLoadControl", "Target buffer size reached with less than 500ms of buffered media data.");
            }
        } else if (j4 >= this.f54108c || z3) {
            this.f54116k = false;
        }
        return this.f54116k;
    }

    @Override // com.applovin.impl.InterfaceC4542kc
    /* JADX INFO: renamed from: b */
    public InterfaceC4742n0 mo47487b() {
        return this.f54106a;
    }

    @Override // com.applovin.impl.InterfaceC4542kc
    /* JADX INFO: renamed from: c */
    public void mo47488c() {
        m47481a(true);
    }

    @Override // com.applovin.impl.InterfaceC4542kc
    /* JADX INFO: renamed from: d */
    public long mo47489d() {
        return this.f54113h;
    }

    @Override // com.applovin.impl.InterfaceC4542kc
    /* JADX INFO: renamed from: e */
    public void mo47490e() {
        m47481a(true);
    }

    @Override // com.applovin.impl.InterfaceC4542kc
    /* JADX INFO: renamed from: f */
    public void mo47491f() {
        m47481a(false);
    }
}
