package com.applovin.impl;

import com.mbridge.msdk.playercommon.exoplayer2.extractor.ogg.OggPageHeader;
import java.util.Arrays;

/* JADX INFO: renamed from: com.applovin.impl.hg */
/* JADX INFO: loaded from: classes.dex */
final class C4436hg {

    /* JADX INFO: renamed from: a */
    private final C4473ig f54951a = new C4473ig();

    /* JADX INFO: renamed from: b */
    private final C4177ah f54952b = new C4177ah(new byte[OggPageHeader.MAX_PAGE_PAYLOAD], 0);

    /* JADX INFO: renamed from: c */
    private int f54953c = -1;

    /* JADX INFO: renamed from: d */
    private int f54954d;

    /* JADX INFO: renamed from: e */
    private boolean f54955e;

    C4436hg() {
    }

    /* JADX INFO: renamed from: a */
    private int m48546a(int i3) {
        int i4;
        int i5 = 0;
        this.f54954d = 0;
        do {
            int i6 = this.f54954d;
            int i7 = i3 + i6;
            C4473ig c4473ig = this.f54951a;
            if (i7 >= c4473ig.f55222g) {
                break;
            }
            int[] iArr = c4473ig.f55225j;
            this.f54954d = i6 + 1;
            i4 = iArr[i7];
            i5 += i4;
        } while (i4 == 255);
        return i5;
    }

    /* JADX INFO: renamed from: a */
    public C4473ig m48547a() {
        return this.f54951a;
    }

    /* JADX INFO: renamed from: a */
    public boolean m48548a(InterfaceC4538k8 interfaceC4538k8) {
        int i3;
        AbstractC4198b1.m46369b(interfaceC4538k8 != null);
        if (this.f54955e) {
            this.f54955e = false;
            this.f54952b.m46089d(0);
        }
        while (!this.f54955e) {
            if (this.f54953c < 0) {
                if (!this.f54951a.m48816a(interfaceC4538k8) || !this.f54951a.m48818a(interfaceC4538k8, true)) {
                    return false;
                }
                C4473ig c4473ig = this.f54951a;
                int iM48546a = c4473ig.f55223h;
                if ((c4473ig.f55217b & 1) == 1 && this.f54952b.m46090e() == 0) {
                    iM48546a += m48546a(0);
                    i3 = this.f54954d;
                } else {
                    i3 = 0;
                }
                if (!AbstractC4612m8.m49678a(interfaceC4538k8, iM48546a)) {
                    return false;
                }
                this.f54953c = i3;
            }
            int iM48546a2 = m48546a(this.f54953c);
            int i4 = this.f54953c + this.f54954d;
            if (iM48546a2 > 0) {
                C4177ah c4177ah = this.f54952b;
                c4177ah.m46079a(c4177ah.m46090e() + iM48546a2);
                if (!AbstractC4612m8.m49680b(interfaceC4538k8, this.f54952b.m46087c(), this.f54952b.m46090e(), iM48546a2)) {
                    return false;
                }
                C4177ah c4177ah2 = this.f54952b;
                c4177ah2.m46091e(c4177ah2.m46090e() + iM48546a2);
                this.f54955e = this.f54951a.f55225j[i4 + (-1)] != 255;
            }
            if (i4 == this.f54951a.f55222g) {
                i4 = -1;
            }
            this.f54953c = i4;
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    public C4177ah m48549b() {
        return this.f54952b;
    }

    /* JADX INFO: renamed from: c */
    public void m48550c() {
        this.f54951a.m48815a();
        this.f54952b.m46089d(0);
        this.f54953c = -1;
        this.f54955e = false;
    }

    /* JADX INFO: renamed from: d */
    public void m48551d() {
        if (this.f54952b.m46087c().length == 65025) {
            return;
        }
        C4177ah c4177ah = this.f54952b;
        c4177ah.m46082a(Arrays.copyOf(c4177ah.m46087c(), Math.max(OggPageHeader.MAX_PAGE_PAYLOAD, this.f54952b.m46090e())), this.f54952b.m46090e());
    }
}
