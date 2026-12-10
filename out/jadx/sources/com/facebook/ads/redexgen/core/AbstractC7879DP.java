package com.facebook.ads.redexgen.core;

import com.applovin.exoplayer2.common.base.Ascii;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.DP */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC7879DP extends AbstractC9177Yu<C7878DO, AbstractC7876DM, C8013Fu> implements InterfaceC9088XQ {
    public static byte[] A01;
    public static String[] A02 = {"Y6iEYcT7zry5i7Oc3Z", "04pEmQzwcYeUfpdk9PqlLIcwm62m4", "Bed18TpTKJb5sLpTCdiGUSxVMjXfmE9e", "4Xs", "", "zUuia8YnRm0GUNbZhXhhg7iUMyzv7XkB", "vFzU3JWXjm0ZZYoWpiZ", "DhOBPQIIWrNpSVq3fDHAHYKNMWYv2IOx"};
    public final String A00;

    public static String A0I(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 73);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0J() {
        A01 = new byte[]{60, 7, Ascii.f52482FF, 17, Ascii.f52481EM, Ascii.f52482FF, 10, Ascii.f52484GS, Ascii.f52482FF, Ascii.f52480CR, 73, Ascii.f52480CR, Ascii.f52482FF, 10, 6, Ascii.f52480CR, Ascii.f52482FF, 73, Ascii.f52482FF, Ascii.ESC, Ascii.ESC, 6, Ascii.ESC};
        String[] strArr = A02;
        if (strArr[3].length() == strArr[1].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A02;
        strArr2[3] = "1AT";
        strArr2[1] = "mPu6QXTRp9h4XliHh3A308dhTdRxx";
    }

    public abstract InterfaceC8012Ft A0b(byte[] bArr, int i3, boolean z2) throws C8013Fu;

    static {
        A0J();
    }

    public AbstractC7879DP(String str) {
        super(new C7878DO[2], new AbstractC7876DM[2]);
        this.A00 = str;
        A0Y(1024);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r0v0, types: [com.facebook.ads.redexgen.X.6T] */
    @Override // com.facebook.ads.redexgen.core.AbstractC9177Yu
    /* JADX INFO: renamed from: A0E, reason: merged with bridge method [inline-methods] */
    public final C74666T A0V() {
        return new AbstractC7876DM(this) { // from class: com.facebook.ads.redexgen.X.6T
            public final AbstractC7879DP A00;

            {
                this.A00 = this;
            }

            @Override // com.facebook.ads.redexgen.core.AbstractC7876DM
            public final void A08() {
                this.A00.A0c(this);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.core.AbstractC9177Yu
    /* JADX INFO: renamed from: A0F, reason: merged with bridge method [inline-methods] */
    public final C8013Fu A0W(C7878DO c7878do, AbstractC7876DM abstractC7876DM, boolean z2) {
        try {
            ByteBuffer inputData = c7878do.A01;
            abstractC7876DM.A09(((C9179Yw) c7878do).A00, A0b(inputData.array(), inputData.limit(), z2), c7878do.A00);
            abstractC7876DM.A01(Integer.MIN_VALUE);
            return null;
        } catch (C8013Fu e3) {
            return e3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.core.AbstractC9177Yu
    /* JADX INFO: renamed from: A0G, reason: merged with bridge method [inline-methods] */
    public final C8013Fu A0X(Throwable th) {
        return new C8013Fu(A0I(0, 23, 32), th);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.core.AbstractC9177Yu
    /* JADX INFO: renamed from: A0H, reason: merged with bridge method [inline-methods] */
    public final C7878DO A0T() {
        return new C7878DO();
    }

    public final void A0c(AbstractC7876DM abstractC7876DM) {
        super.A0a(abstractC7876DM);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC9088XQ
    public final void AGb(long j3) {
    }
}
