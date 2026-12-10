package com.facebook.ads.redexgen.core;

import java.io.IOException;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.H9 */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C8088H9 extends IOException {
    public final int A00;
    public final C8082H3 A01;

    public C8088H9(IOException iOException, C8082H3 c8082h3, int i3) {
        super(iOException);
        this.A01 = c8082h3;
        this.A00 = i3;
    }

    public C8088H9(String str, C8082H3 c8082h3, int i3) {
        super(str);
        this.A01 = c8082h3;
        this.A00 = i3;
    }

    public C8088H9(String str, IOException iOException, C8082H3 c8082h3, int i3) {
        super(str, iOException);
        this.A01 = c8082h3;
        this.A00 = i3;
    }
}
