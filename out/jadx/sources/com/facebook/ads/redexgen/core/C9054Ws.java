package com.facebook.ads.redexgen.core;

import android.net.Uri;
import java.io.IOException;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ws */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C9054Ws implements InterfaceC8078Gz {
    public long A00;
    public boolean A01;
    public final InterfaceC8076Gx A02;
    public final InterfaceC8078Gz A03;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 18 out of bounds for length 16
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:147)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    @Override // com.facebook.ads.redexgen.core.InterfaceC8078Gz
    public final long AEE(C8082H3 c8082h3) throws IOException {
        this.A00 = this.A03.AEE(c8082h3);
        if (this.A00 == 0) {
            return 0L;
        }
        if (c8082h3.A02 == -1 && this.A00 != -1) {
            c8082h3 = new C8082H3(c8082h3.A04, c8082h3.A01, c8082h3.A03, this.A00, c8082h3.A05, c8082h3.A00);
        }
        this.A01 = true;
        this.A02.AEG(c8082h3);
        return this.A00;
    }

    public C9054Ws(InterfaceC8078Gz interfaceC8078Gz, InterfaceC8076Gx interfaceC8076Gx) {
        this.A03 = (InterfaceC8078Gz) AbstractC8120Hf.A01(interfaceC8078Gz);
        this.A02 = (InterfaceC8076Gx) AbstractC8120Hf.A01(interfaceC8076Gx);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8078Gz
    public final Uri A8c() {
        return this.A03.A8c();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8078Gz
    public final void close() throws IOException {
        try {
            this.A03.close();
        } finally {
            if (this.A01) {
                this.A01 = false;
                this.A02.close();
            }
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8078Gz
    public final int read(byte[] bArr, int i3, int i4) throws IOException {
        if (this.A00 == 0) {
            return -1;
        }
        int i5 = this.A03.read(bArr, i3, i4);
        if (i5 > 0) {
            this.A02.write(bArr, i3, i5);
            if (this.A00 != -1) {
                this.A00 -= (long) i5;
            }
        }
        return i5;
    }
}
