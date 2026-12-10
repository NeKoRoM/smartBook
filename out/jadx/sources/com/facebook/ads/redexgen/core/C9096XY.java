package com.facebook.ads.redexgen.core;

import android.net.Uri;
import java.io.IOException;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.XY */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C9096XY implements InterfaceC8092HD {
    public static String[] A0C = {"UHBxdqqmUd0cBUfteuxO11fv3nMetCkr", "bpIfqspTf2B8hIKXxN8UsfP", "nQLLlj7yvR51GKiSLDNkBhCd9wKHTmtF", "g1T6MLNH1r6BMEQeXhAGdqkubnn7KLBM", "2gOIWdRNZvq1Kh3BpRyp9hP618T8MmgQ", "QpJVxxzC0ZK3g", "rEgoyo7biwWjWc5JH9k81Kz3GFe4jtfN", "VeB4zDZa"};
    public long A00;
    public long A02;
    public C8082H3 A03;
    public final Uri A05;
    public final C7948Ep A07;
    public final InterfaceC8078Gz A08;
    public final C8126Hl A09;
    public volatile boolean A0A;
    public final /* synthetic */ C7894Dg A0B;
    public final C7796C4 A06 = new C7796C4();
    public boolean A04 = true;
    public long A01 = -1;

    public C9096XY(C7894Dg c7894Dg, Uri uri, InterfaceC8078Gz interfaceC8078Gz, C7948Ep c7948Ep, C8126Hl c8126Hl) {
        this.A0B = c7894Dg;
        this.A05 = (Uri) AbstractC8120Hf.A01(uri);
        this.A08 = (InterfaceC8078Gz) AbstractC8120Hf.A01(interfaceC8078Gz);
        this.A07 = (C7948Ep) AbstractC8120Hf.A01(c7948Ep);
        this.A09 = c8126Hl;
    }

    public final void A04(long j3, long j4) {
        this.A06.A00 = j3;
        this.A02 = j4;
        this.A04 = true;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8092HD
    public final void A4W() {
        this.A0A = true;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8092HD
    public final void A9o() throws InterruptedException, IOException {
        int result = 0;
        while (result == 0) {
            boolean z2 = this.A0A;
            if (A0C[4].charAt(0) == 'C') {
                throw new RuntimeException();
            }
            String[] strArr = A0C;
            strArr[6] = "tFp1bRZRusaEJJa7j65nePC0dyA6HXa4";
            strArr[2] = "yrMehS8ZHN9WesRJaME1jcDTy2vBV8ag";
            if (!z2) {
                InterfaceC7790By interfaceC7790By = null;
                try {
                    long jA86 = this.A06.A00;
                    this.A03 = new C8082H3(this.A05, jA86, -1L, this.A0B.A0b);
                    this.A01 = this.A08.AEE(this.A03);
                    if (this.A01 != -1) {
                        this.A01 += jA86;
                    }
                    C9175Ys c9175Ys = new C9175Ys(this.A08, jA86, this.A01);
                    InterfaceC7789Bx extractor = this.A07.A02(c9175Ys, this.A08.A8c());
                    if (this.A04) {
                        extractor.AG7(jA86, this.A02);
                        this.A04 = false;
                    }
                    while (result == 0 && !this.A0A) {
                        this.A09.A00();
                        result = extractor.AEk(c9175Ys, this.A06);
                        if (c9175Ys.A86() > this.A0B.A0P + jA86) {
                            jA86 = c9175Ys.A86();
                            this.A09.A01();
                            this.A0B.A0R.post(this.A0B.A0a);
                        }
                    }
                    if (result == 1) {
                        result = 0;
                    } else {
                        this.A06.A00 = c9175Ys.A86();
                        C7796C4 c7796c4 = this.A06;
                        if (A0C[4].charAt(0) == 'C') {
                            throw new RuntimeException();
                        }
                        A0C[4] = "PQr9p7FkEdqUiF3RXdEEuViBVQM7OAy8";
                        this.A00 = c7796c4.A00 - this.A03.A01;
                    }
                    AbstractC8161IK.A0W(this.A08);
                } catch (Throwable th) {
                    if (result != 1 && 0 != 0) {
                        this.A06.A00 = interfaceC7790By.A86();
                        this.A00 = this.A06.A00 - this.A03.A01;
                    }
                    AbstractC8161IK.A0W(this.A08);
                    throw th;
                }
            } else {
                return;
            }
        }
    }
}
