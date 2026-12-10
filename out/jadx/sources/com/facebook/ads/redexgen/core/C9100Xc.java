package com.facebook.ads.redexgen.core;

import android.net.Uri;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Xc */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C9100Xc implements InterfaceC7928EP {
    public static String[] A06 = {"bFax3DEp6SXaSZQ1KNoey2VyPHY1fsGJ", "9Xa0Nl6CwcQUd4xPACmeCveILTzZ1ng2", "BXy0HQbIXFiMfsZOov", "EmQeb8NUaTiRjpIkgteqemXIDxDMYWYY", "vaHIhJm79NTOrY8NtmaI3OoqgTmgJekh", "VZIoRhcLipoC8zrHCwAqiqnH6BxmBvNE", "mrDtGUSFOh9aWxxGrgDTb12S5Lup6kAK", "hQQURFl8H3LKXBfBcBQJipGqsZtS6o5c"};
    public final C8082H3 A00;
    public final InterfaceC8104HP A01;
    public final C9051Wp A02;
    public final C8149I8 A04;
    public final C8109HU A03 = new C8109HU();
    public final AtomicBoolean A05 = new AtomicBoolean();

    public C9100Xc(Uri uri, String str, C7929EQ c7929eq) {
        this.A00 = new C8082H3(uri, 0L, -1L, str, 0);
        this.A01 = c7929eq.A02();
        this.A02 = c7929eq.A03(false);
        this.A04 = c7929eq.A04();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7928EP
    public final void A5Z() throws InterruptedException, IOException {
        this.A04.A00(-1000);
        try {
            AbstractC8110HV.A03(this.A00, this.A01, this.A02, new byte[131072], this.A04, -1000, this.A03, this.A05, true);
        } finally {
            this.A04.A03(-1000);
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7928EP
    public final float A7C() {
        long j3 = this.A03.A01;
        if (j3 == -1) {
            return -1.0f;
        }
        long contentLength = this.A03.A00();
        float f3 = contentLength;
        if (A06[6].charAt(0) == 'U') {
            throw new RuntimeException();
        }
        A06[5] = "zYSRo9tpILFQdnbeqaKZiULfDyjeixZk";
        return (f3 * 100.0f) / j3;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7928EP
    public final long A7D() {
        return this.A03.A00();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7928EP
    public final void cancel() {
        this.A05.set(true);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7928EP
    public final void remove() {
        AbstractC8110HV.A05(this.A01, AbstractC8110HV.A02(this.A00));
    }
}
