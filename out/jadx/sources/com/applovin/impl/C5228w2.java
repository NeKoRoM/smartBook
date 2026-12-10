package com.applovin.impl;

import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.nio.ByteBuffer;

/* JADX INFO: renamed from: com.applovin.impl.w2 */
/* JADX INFO: loaded from: classes12.dex */
public final class C5228w2 extends AbstractC4311e2 {

    /* JADX INFO: renamed from: n */
    private final C4784o5 f59942n;

    /* JADX INFO: renamed from: o */
    private final C4177ah f59943o;

    /* JADX INFO: renamed from: p */
    private long f59944p;

    /* JADX INFO: renamed from: q */
    private InterfaceC5191v2 f59945q;

    /* JADX INFO: renamed from: r */
    private long f59946r;

    public C5228w2() {
        super(6);
        this.f59942n = new C4784o5(1);
        this.f59943o = new C4177ah();
    }

    /* JADX INFO: renamed from: a */
    private float[] m53298a(ByteBuffer byteBuffer) {
        if (byteBuffer.remaining() != 16) {
            return null;
        }
        this.f59943o.m46082a(byteBuffer.array(), byteBuffer.limit());
        this.f59943o.m46093f(byteBuffer.arrayOffset() + 4);
        float[] fArr = new float[3];
        for (int i3 = 0; i3 < 3; i3++) {
            fArr[i3] = Float.intBitsToFloat(this.f59943o.m46101m());
        }
        return fArr;
    }

    /* JADX INFO: renamed from: z */
    private void m53299z() {
        InterfaceC5191v2 interfaceC5191v2 = this.f59945q;
        if (interfaceC5191v2 != null) {
            interfaceC5191v2.mo46963a();
        }
    }

    @Override // com.applovin.impl.InterfaceC4914ri
    /* JADX INFO: renamed from: a */
    public int mo46703a(C4318e9 c4318e9) {
        return MimeTypes.APPLICATION_CAMERA_MOTION.equals(c4318e9.f54146m) ? d50.m47099a(4) : d50.m47099a(0);
    }

    @Override // com.applovin.impl.AbstractC4311e2, com.applovin.impl.C4913rh.b
    /* JADX INFO: renamed from: a */
    public void mo46964a(int i3, Object obj) {
        if (i3 == 8) {
            this.f59945q = (InterfaceC5191v2) obj;
        } else {
            super.mo46964a(i3, obj);
        }
    }

    @Override // com.applovin.impl.InterfaceC4877qi
    /* JADX INFO: renamed from: a */
    public void mo46704a(long j3, long j4) {
        while (!mo47440j() && this.f59946r < 100000 + j3) {
            this.f59942n.mo48190b();
            if (m47424a(m47447r(), this.f59942n, 0) != -4 || this.f59942n.m49371e()) {
                return;
            }
            C4784o5 c4784o5 = this.f59942n;
            this.f59946r = c4784o5.f57080f;
            if (this.f59945q != null && !c4784o5.m49368d()) {
                this.f59942n.m50369g();
                float[] fArrM53298a = m53298a((ByteBuffer) AbstractC5288xp.m53932a(this.f59942n.f57078c));
                if (fArrM53298a != null) {
                    ((InterfaceC5191v2) AbstractC5288xp.m53932a(this.f59945q)).mo46966a(this.f59946r - this.f59944p, fArrM53298a);
                }
            }
        }
    }

    @Override // com.applovin.impl.AbstractC4311e2
    /* JADX INFO: renamed from: a */
    protected void mo46705a(long j3, boolean z2) {
        this.f59946r = Long.MIN_VALUE;
        m53299z();
    }

    @Override // com.applovin.impl.AbstractC4311e2
    /* JADX INFO: renamed from: a */
    protected void mo46706a(C4318e9[] c4318e9Arr, long j3, long j4) {
        this.f59944p = j4;
    }

    @Override // com.applovin.impl.InterfaceC4877qi
    /* JADX INFO: renamed from: c */
    public boolean mo46708c() {
        return mo47440j();
    }

    @Override // com.applovin.impl.InterfaceC4877qi
    /* JADX INFO: renamed from: d */
    public boolean mo46709d() {
        return true;
    }

    @Override // com.applovin.impl.InterfaceC4877qi, com.applovin.impl.InterfaceC4914ri
    public String getName() {
        return "CameraMotionRenderer";
    }

    @Override // com.applovin.impl.AbstractC4311e2
    /* JADX INFO: renamed from: v */
    protected void mo46710v() {
        m53299z();
    }
}
