package com.applovin.impl;

import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.Collections;

/* JADX INFO: renamed from: com.applovin.impl.s1 */
/* JADX INFO: loaded from: classes11.dex */
final class C4934s1 extends AbstractC5284xl {

    /* JADX INFO: renamed from: e */
    private static final int[] f57917e = {5512, 11025, 22050, 44100};

    /* JADX INFO: renamed from: b */
    private boolean f57918b;

    /* JADX INFO: renamed from: c */
    private boolean f57919c;

    /* JADX INFO: renamed from: d */
    private int f57920d;

    public C4934s1(InterfaceC4883qo interfaceC4883qo) {
        super(interfaceC4883qo);
    }

    @Override // com.applovin.impl.AbstractC5284xl
    /* JADX INFO: renamed from: a */
    protected boolean mo47652a(C4177ah c4177ah) throws AbstractC5284xl.a {
        if (this.f57918b) {
            c4177ah.m46095g(1);
        } else {
            int iM46111w = c4177ah.m46111w();
            int i3 = (iM46111w >> 4) & 15;
            this.f57920d = i3;
            if (i3 == 2) {
                this.f60462a.mo46621a(new C4318e9.b().m47560f(MimeTypes.AUDIO_MPEG).m47553c(1).m47568n(f57917e[(iM46111w >> 2) & 3]).m47549a());
                this.f57919c = true;
            } else if (i3 == 7 || i3 == 8) {
                this.f60462a.mo46621a(new C4318e9.b().m47560f(i3 == 7 ? MimeTypes.AUDIO_ALAW : MimeTypes.AUDIO_MLAW).m47553c(1).m47568n(8000).m47549a());
                this.f57919c = true;
            } else if (i3 != 10) {
                throw new AbstractC5284xl.a("Audio format not supported: " + this.f57920d);
            }
            this.f57918b = true;
        }
        return true;
    }

    @Override // com.applovin.impl.AbstractC5284xl
    /* JADX INFO: renamed from: b */
    protected boolean mo47653b(C4177ah c4177ah, long j3) {
        if (this.f57920d == 2) {
            int iM46076a = c4177ah.m46076a();
            this.f60462a.mo46618a(c4177ah, iM46076a);
            this.f60462a.mo46617a(j3, 1, iM46076a, 0, null);
            return true;
        }
        int iM46111w = c4177ah.m46111w();
        if (iM46111w != 0 || this.f57919c) {
            if (this.f57920d == 10 && iM46111w != 1) {
                return false;
            }
            int iM46076a2 = c4177ah.m46076a();
            this.f60462a.mo46618a(c4177ah, iM46076a2);
            this.f60462a.mo46617a(j3, 1, iM46076a2, 0, null);
            return true;
        }
        int iM46076a3 = c4177ah.m46076a();
        byte[] bArr = new byte[iM46076a3];
        c4177ah.m46083a(bArr, 0, iM46076a3);
        AbstractC4118a.b bVarM45718a = AbstractC4118a.m45718a(bArr);
        this.f60462a.mo46621a(new C4318e9.b().m47560f(MimeTypes.AUDIO_AAC).m47546a(bVarM45718a.f52795c).m47553c(bVarM45718a.f52794b).m47568n(bVarM45718a.f52793a).m47547a(Collections.singletonList(bArr)).m47549a());
        this.f57919c = true;
        return false;
    }
}
