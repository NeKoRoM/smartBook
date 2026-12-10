package com.facebook.ads.redexgen.core;

import java.io.ByteArrayInputStream;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.cy */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C9426cy implements InterfaceC70900K {
    public ByteArrayInputStream A00;
    public final byte[] A01;

    public C9426cy(byte[] bArr) {
        this.A01 = bArr;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC70900K
    public final void AEF(int i3) throws C9425cx {
        this.A00 = new ByteArrayInputStream(this.A01);
        this.A00.skip(i3);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC70900K
    public final void close() throws C9425cx {
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC70900K
    public final int length() throws C9425cx {
        return this.A01.length;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC70900K
    public final int read(byte[] bArr) throws C9425cx {
        return this.A00.read(bArr, 0, bArr.length);
    }
}
