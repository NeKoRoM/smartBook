package com.facebook.ads.redexgen.core;

import com.facebook.ads.internal.exoplayer2.thirdparty.metadata.Metadata;
import java.io.EOFException;
import java.io.IOException;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.C2 */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C7794C2 {
    public final C8145I4 A00 = new C8145I4(10);

    public final Metadata A00(InterfaceC7790By interfaceC7790By, InterfaceC7901Dn interfaceC7901Dn) throws InterruptedException, IOException {
        int tagLength = 0;
        Metadata metadataA0O = null;
        while (true) {
            try {
                interfaceC7790By.AEO(this.A00.A00, 0, 10);
                this.A00.A0Y(0);
                int iA0G = this.A00.A0G();
                int peekedId3Bytes = C9104Xi.A03;
                if (iA0G != peekedId3Bytes) {
                    break;
                }
                this.A00.A0Z(3);
                int iA0D = this.A00.A0D();
                int framesLength = iA0D + 10;
                if (metadataA0O == null) {
                    byte[] bArr = new byte[framesLength];
                    System.arraycopy(this.A00.A00, 0, bArr, 0, 10);
                    interfaceC7790By.AEO(bArr, 10, iA0D);
                    metadataA0O = new C9104Xi(interfaceC7901Dn).A0O(bArr, framesLength);
                } else {
                    interfaceC7790By.A3s(iA0D);
                }
                tagLength += framesLength;
            } catch (EOFException unused) {
            }
        }
        interfaceC7790By.AFq();
        interfaceC7790By.A3s(tagLength);
        return metadataA0O;
    }
}
