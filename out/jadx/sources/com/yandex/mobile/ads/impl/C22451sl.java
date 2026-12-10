package com.yandex.mobile.ads.impl;

import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.nio.ByteBuffer;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.sl */
/* JADX INFO: loaded from: classes5.dex */
public final class C22451sl extends AbstractC22319qi {

    /* JADX INFO: renamed from: n */
    private final C21434cw f158386n;

    /* JADX INFO: renamed from: o */
    private final ca1 f158387o;

    /* JADX INFO: renamed from: p */
    private long f158388p;

    /* JADX INFO: renamed from: q */
    @Nullable
    private InterfaceC22380rl f158389q;

    /* JADX INFO: renamed from: r */
    private long f158390r;

    public C22451sl() {
        super(6);
        this.f158386n = new C21434cw(1);
        this.f158387o = new ca1();
    }

    @Override // com.yandex.mobile.ads.impl.oi1
    /* JADX INFO: renamed from: a */
    public final int mo116251a(k80 k80Var) {
        return MimeTypes.APPLICATION_CAMERA_MOTION.equals(k80Var.f154455m) ? yo2.m143305b(4, 0, 0) : yo2.m143305b(0, 0, 0);
    }

    @Override // com.yandex.mobile.ads.impl.AbstractC22319qi, com.yandex.mobile.ads.impl.mc1.InterfaceC22054b
    /* JADX INFO: renamed from: a */
    public final void mo135930a(int i3, @Nullable Object obj) throws t20 {
        if (i3 == 8) {
            this.f158389q = (InterfaceC22380rl) obj;
        }
    }

    @Override // com.yandex.mobile.ads.impl.ni1
    /* JADX INFO: renamed from: a */
    public final void mo116252a(long j3, long j4) {
        float[] fArr;
        while (!mo139147e() && this.f158390r < 100000 + j3) {
            this.f158386n.mo134512b();
            if (m140071a(m140076q(), this.f158386n, 0) != -4 || this.f158386n.m134519f()) {
                return;
            }
            C21434cw c21434cw = this.f158386n;
            this.f158390r = c21434cw.f151163f;
            if (this.f158389q != null && !c21434cw.m134518e()) {
                this.f158386n.m135088h();
                ByteBuffer byteBuffer = this.f158386n.f151161d;
                int i3 = u12.f159069a;
                if (byteBuffer.remaining() != 16) {
                    fArr = null;
                } else {
                    this.f158387o.m134756a(byteBuffer.limit(), byteBuffer.array());
                    this.f158387o.m134766e(byteBuffer.arrayOffset() + 4);
                    float[] fArr2 = new float[3];
                    for (int i4 = 0; i4 < 3; i4++) {
                        fArr2[i4] = Float.intBitsToFloat(this.f158387o.m134773k());
                    }
                    fArr = fArr2;
                }
                if (fArr != null) {
                    this.f158389q.mo140386a(this.f158390r - this.f158388p, fArr);
                }
            }
        }
    }

    @Override // com.yandex.mobile.ads.impl.AbstractC22319qi
    /* JADX INFO: renamed from: a */
    protected final void mo116253a(long j3, boolean z2) {
        this.f158390r = Long.MIN_VALUE;
        InterfaceC22380rl interfaceC22380rl = this.f158389q;
        if (interfaceC22380rl != null) {
            interfaceC22380rl.mo140387f();
        }
    }

    @Override // com.yandex.mobile.ads.impl.AbstractC22319qi
    /* JADX INFO: renamed from: a */
    protected final void mo116254a(k80[] k80VarArr, long j3, long j4) {
        this.f158388p = j4;
    }

    @Override // com.yandex.mobile.ads.impl.ni1
    /* JADX INFO: renamed from: d */
    public final boolean mo116256d() {
        return true;
    }

    @Override // com.yandex.mobile.ads.impl.ni1, com.yandex.mobile.ads.impl.oi1
    public final String getName() {
        return "CameraMotionRenderer";
    }

    @Override // com.yandex.mobile.ads.impl.AbstractC22319qi
    /* JADX INFO: renamed from: u */
    protected final void mo116257u() {
        InterfaceC22380rl interfaceC22380rl = this.f158389q;
        if (interfaceC22380rl != null) {
            interfaceC22380rl.mo140387f();
        }
    }
}
