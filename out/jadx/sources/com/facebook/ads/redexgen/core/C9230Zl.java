package com.facebook.ads.redexgen.core;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Zl */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C9230Zl implements InterfaceC754880 {
    public static byte[] A04;
    public Context A00;
    public final InterfaceC75477z A02;
    public final AtomicBoolean A03 = new AtomicBoolean(false);
    public C75457x A01 = A00();

    static {
        A03();
    }

    public static String A01(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A04, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 81);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        A04 = new byte[]{113, 101, 122, 106, 102, 112, 97, 97, 124, 123, 114, 102, 106, 126, 112, 108};
    }

    public C9230Zl(Context context, InterfaceC75477z interfaceC75477z) {
        this.A00 = context;
        this.A02 = interfaceC75477z;
    }

    private C75457x A00() {
        return C75457x.A00(AbstractC8279KJ.A00(this.A00).getString(A01(0, 16, 100), null));
    }

    private void A02() {
        this.A02.AAq(new C9231Zm(this));
    }

    public final void A04(String[] strArr, Integer num, Integer num2) {
        C75457x c75457x = new C75457x(strArr, num, num2);
        C75457x newSettings = this.A01;
        if (c75457x.equals(newSettings)) {
            return;
        }
        this.A01 = c75457x;
        this.A03.set(true);
        SharedPreferences.Editor editorEdit = AbstractC8279KJ.A00(this.A00).edit();
        C75457x newSettings2 = this.A01;
        editorEdit.putString(A01(0, 16, 100), newSettings2.A07()).apply();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC754880
    public final C75457x A76() {
        A02();
        return this.A01;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC754880
    public final boolean A9e() {
        A02();
        if (this.A01 == null) {
            return false;
        }
        Set<String> setA0Y = C8187Im.A0Y(this.A00);
        String identifier = this.A01.A07();
        Iterator<String> it = setA0Y.iterator();
        while (it.hasNext()) {
            if (identifier.contains(it.next())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC754880
    public final boolean AGj() {
        A02();
        return this.A03.getAndSet(false);
    }
}
