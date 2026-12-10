package com.facebook.ads.redexgen.core;

import com.applovin.exoplayer2.common.base.Ascii;
import com.facebook.ads.internal.androidx.support.v7.widget.RecyclerView;
import com.json.C14332zm;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.metadata.C13781a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.4k */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC73604k {
    public static byte[] A06;
    public static String[] A07 = {C14332zm.f104889e, "BOchn05cOqPQPKgaZhD7MWqYHqoCKx7o", "EPTevQXo6AzOyuxFlfcAvx5eJdnVP8", "v", "6fNY9lNhy7nUhuOGP7YDUX6WqdzgNzMN", "SLjIMlZrt8LApw5SyAUFDc4ipDag7tTu", "zXvx6U5xIRhnU3fWG5rnYTWUnq20aSrc", "c4GOdlXhzm3270NA43EFNLoVECdVoF38"};
    public InterfaceC73584i A04 = null;
    public ArrayList<RecyclerView.ItemAnimator.ItemAnimatorFinishedListener> A05 = new ArrayList<>();
    public long A00 = 120;
    public long A03 = 120;
    public long A02 = 250;
    public long A01 = 250;

    public static String A02(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A06, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            byte b3 = (byte) ((bArrCopyOfRange[i6] - i5) - 109);
            String[] strArr = A07;
            if (strArr[6].charAt(25) == strArr[5].charAt(25)) {
                throw new RuntimeException();
            }
            A07[2] = "awpTB9u15TkHVvPjjOCd09Fy8dol99E";
            bArrCopyOfRange[i6] = b3;
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        A06 = new byte[]{76, 75, Ascii.f52488RS, 75, 70, 74, 62, 81, 70, 76, 75, 80, 35, 70, 75, 70, 80, 69, 66, 65};
    }

    public abstract boolean A0D(AbstractC738256 abstractC738256);

    public abstract boolean A0E(AbstractC738256 abstractC738256, C73594j c73594j, C73594j c73594j2);

    public abstract boolean A0F(AbstractC738256 abstractC738256, C73594j c73594j, C73594j c73594j2);

    public abstract boolean A0G(AbstractC738256 abstractC738256, C73594j c73594j, C73594j c73594j2);

    public abstract boolean A0H(AbstractC738256 abstractC738256, AbstractC738256 abstractC738257, C73594j c73594j, C73594j c73594j2);

    public abstract void A0I();

    public abstract void A0J();

    public abstract void A0K(AbstractC738256 abstractC738256);

    public abstract boolean A0L();

    static {
        A03();
    }

    public static int A00(AbstractC738256 abstractC738256) {
        int i3 = abstractC738256.A0C & 14;
        if (abstractC738256.A0Z()) {
            return 4;
        }
        int flags = i3 & 4;
        if (flags == 0) {
            int pos = abstractC738256.A0J();
            int oldPos = abstractC738256.A0G();
            if (pos != -1 && oldPos != -1 && pos != oldPos) {
                return i3 | C13781a.f101803n;
            }
            return i3;
        }
        return i3;
    }

    private final C73594j A01() {
        return new C73594j();
    }

    public final long A04() {
        return this.A00;
    }

    public final long A05() {
        return this.A01;
    }

    public final long A06() {
        return this.A02;
    }

    public final long A07() {
        return this.A03;
    }

    public final C73594j A08(C737953 c737953, AbstractC738256 abstractC738256) {
        return A01().A01(abstractC738256);
    }

    public final C73594j A09(C737953 c737953, AbstractC738256 abstractC738256, int i3, List<Object> payloads) {
        return A01().A01(abstractC738256);
    }

    public final void A0A() {
        int count = this.A05.size();
        if (0 < count) {
            this.A05.get(0);
            throw new NullPointerException(A02(0, 20, InterfaceC13347c3.d.b.f99519j));
        }
        this.A05.clear();
    }

    public final void A0B(InterfaceC73584i interfaceC73584i) {
        this.A04 = interfaceC73584i;
    }

    public final void A0C(AbstractC738256 abstractC738256) {
        if (this.A04 != null) {
            this.A04.AB9(abstractC738256);
        }
    }

    public boolean A0M(AbstractC738256 abstractC738256, List<Object> payloads) {
        return A0D(abstractC738256);
    }
}
