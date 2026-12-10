package com.facebook.ads.redexgen.core;

import android.net.Uri;
import java.io.IOException;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Wu */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C9056Wu implements InterfaceC8078Gz {
    public final int A00;
    public final InterfaceC8078Gz A01;
    public final C8149I8 A02;

    public C9056Wu(InterfaceC8078Gz interfaceC8078Gz, C8149I8 c8149i8, int i3) {
        this.A01 = (InterfaceC8078Gz) AbstractC8120Hf.A01(interfaceC8078Gz);
        this.A02 = (C8149I8) AbstractC8120Hf.A01(c8149i8);
        this.A00 = i3;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8078Gz
    public final Uri A8c() {
        return this.A01.A8c();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8078Gz
    public final long AEE(C8082H3 c8082h3) throws IOException {
        this.A02.A02(this.A00);
        return this.A01.AEE(c8082h3);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8078Gz
    public final void close() throws IOException {
        this.A01.close();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8078Gz
    public final int read(byte[] bArr, int i3, int i4) throws IOException {
        this.A02.A02(this.A00);
        return this.A01.read(bArr, i3, i4);
    }
}
