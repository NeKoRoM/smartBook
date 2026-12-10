package com.yandex.mobile.ads.impl;

import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.Collections;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ag */
/* JADX INFO: loaded from: classes14.dex */
final class C21273ag extends bx1 {

    /* JADX INFO: renamed from: e */
    private static final int[] f149929e = {5512, 11025, 22050, 44100};

    /* JADX INFO: renamed from: b */
    private boolean f149930b;

    /* JADX INFO: renamed from: c */
    private boolean f149931c;

    /* JADX INFO: renamed from: d */
    private int f149932d;

    public C21273ag(ty1 ty1Var) {
        super(ty1Var);
    }

    /* JADX INFO: renamed from: a */
    protected final boolean m133940a(long j3, ca1 ca1Var) throws ga1 {
        if (this.f149932d == 2) {
            int iM134753a = ca1Var.m134753a();
            this.f150673a.mo136064a(iM134753a, ca1Var);
            this.f150673a.mo136065a(j3, 1, iM134753a, 0, null);
            return true;
        }
        int iM134782t = ca1Var.m134782t();
        if (iM134782t != 0 || this.f149931c) {
            if (this.f149932d == 10 && iM134782t != 1) {
                return false;
            }
            int iM134753a2 = ca1Var.m134753a();
            this.f150673a.mo136064a(iM134753a2, ca1Var);
            this.f150673a.mo136065a(j3, 1, iM134753a2, 0, null);
            return true;
        }
        int iM134753a3 = ca1Var.m134753a();
        byte[] bArr = new byte[iM134753a3];
        ca1Var.m134758a(bArr, 0, iM134753a3);
        C21512e.a aVarM135620a = C21512e.m135620a(new ba1(iM134753a3, bArr), false);
        this.f150673a.mo136066a(new k80.C21912a().m138037e(MimeTypes.AUDIO_AAC).m138023a(aVarM135620a.f151771c).m138032c(aVarM135620a.f151770b).m138044l(aVarM135620a.f151769a).m138024a(Collections.singletonList(bArr)).m138026a());
        this.f149931c = true;
        return false;
    }

    /* JADX INFO: renamed from: a */
    protected final boolean m133941a(ca1 ca1Var) throws bx1.C21375a {
        if (this.f149930b) {
            ca1Var.m134768f(1);
        } else {
            int iM134782t = ca1Var.m134782t();
            int i3 = (iM134782t >> 4) & 15;
            this.f149932d = i3;
            if (i3 == 2) {
                this.f150673a.mo136066a(new k80.C21912a().m138037e(MimeTypes.AUDIO_MPEG).m138032c(1).m138044l(f149929e[(iM134782t >> 2) & 3]).m138026a());
                this.f149931c = true;
            } else if (i3 == 7 || i3 == 8) {
                this.f150673a.mo136066a(new k80.C21912a().m138037e(i3 == 7 ? MimeTypes.AUDIO_ALAW : MimeTypes.AUDIO_MLAW).m138032c(1).m138044l(8000).m138026a());
                this.f149931c = true;
            } else if (i3 != 10) {
                throw new bx1.C21375a("Audio format not supported: " + this.f149932d);
            }
            this.f149930b = true;
        }
        return true;
    }
}
