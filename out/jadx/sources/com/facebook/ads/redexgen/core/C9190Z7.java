package com.facebook.ads.redexgen.core;

import android.view.Surface;
import com.applovin.exoplayer2.common.base.Ascii;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import com.facebook.ads.internal.exoplayer2.thirdparty.analytics.AnalyticsCollector;
import com.facebook.ads.internal.exoplayer2.thirdparty.metadata.Metadata;
import com.facebook.ads.internal.exoplayer2.thirdparty.source.TrackGroupArray;
import com.json.InterfaceC13347c3;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Z7 */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C9190Z7 implements InterfaceC7675A5, InterfaceC7892De, InterfaceC7720Ao, InterfaceC8183Ii, InterfaceC7968F9, InterfaceC8072Gt {
    public static byte[] A05;
    public static String[] A06 = {"JhZxgqSPqJZtY", "FLENzqLihQAA2w3tgpVm0", "7ZBv6Xf8m8TMmXRPS", "I4crTxI1giVI7xqmGDODF89LWdqI", "ohE9u8k0zNF07TfyNCZmbDm4sMg961ad", "nKZNDf3J9No1PG0TylmkWCGmRp7BU7FY", "TNTBuTAPIFUG7kmeXsoB", "NmWqFCZR2g5OT4VxewX508"};
    public InterfaceC7680AA A00;
    public final InterfaceC8123Hi A03;
    public final CopyOnWriteArraySet<InterfaceC7697AR> A04 = new CopyOnWriteArraySet<>();
    public final C7694AO A02 = new C7694AO();
    public final C7691AL A01 = new C7691AL();

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    private final C7696AQ A04(int i3, C7952Et c7952Et) {
        long jA00;
        AbstractC8120Hf.A01(this.A00);
        long jA5p = this.A03.A5p();
        AbstractC7692AM abstractC7692AMA73 = this.A00.A73();
        if (i3 != this.A00.A74()) {
            jA00 = (i3 >= abstractC7692AMA73.A01() || (c7952Et != null && c7952Et.A01())) ? 0L : abstractC7692AMA73.A0B(i3, this.A01).A00();
        } else if (c7952Et == null || !c7952Et.A01()) {
            jA00 = this.A00.A6w();
        } else {
            jA00 = (this.A00.A6y() == c7952Et.A00 && this.A00.A6z() == c7952Et.A01) ? this.A00.A71() : 0L;
        }
        return new C7696AQ(jA5p, abstractC7692AMA73, i3, c7952Et, jA00, this.A00.A71(), this.A00.A6a() - this.A00.A6w());
    }

    public static String A06(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A05, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 2);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A07() {
        A05 = new byte[]{-56, -57, -102, -50, -67, -62, -56, -84, -66, -52, -52, -62, -56, -57, -94, -67, -106, -107, 104, -100, -117, -112, -106, 124, -107, -117, -116, -103, -103, -100, -107, -105, -106, 108, -115, -117, -105, -116, -115, -102, 108, -111, -101, -119, -118, -108, -115, -116, -90, -91, 123, -100, -102, -90, -101, -100, -87, 124, -91, -104, -103, -93, -100, -101, -105, -106, 108, -115, -117, -105, -116, -115, -102, 113, -106, -111, -100, -111, -119, -108, -111, -94, -115, -116, -91, -92, 122, -101, -103, -91, -102, -101, -88, Ascii.DEL, -92, -90, -85, -86, 124, -91, -88, -93, -105, -86, 121, -98, -105, -92, -99, -101, -102, -117, -118, 96, -117, -109, -118, -113, -112, -114, -127, 125, -119, 98, -117, -114, -119, 125, -112, 95, -124, 125, -118, -125, -127, -128, -66, -67, -109, -63, -66, -65, -65, -76, -77, -91, -72, -77, -76, -66, -107, -63, -80, -68, -76, -62, -111, -112, 110, -111, -125, -122, 103, -108, -108, -111, -108, -101, -102, 120, -101, -115, -112, -107, -102, -109, 111, -108, -115, -102, -109, -111, -112, -95, -96, Ascii.DEL, -105, -106, -101, -109, -126, -105, -92, -101, -95, -106, 117, -92, -105, -109, -90, -105, -106, -115, -116, 107, -125, -126, -121, Ascii.DEL, 110, -125, -112, -121, -115, -126, 112, -125, -118, -125, Ascii.DEL, -111, -125, -126, -60, -61, -94, -70, -55, -74, -71, -74, -55, -74, -77, -78, -108, -80, -91, -67, -90, -91, -89, -81, -108, -91, -74, -91, -79, -87, -72, -87, -74, -73, -121, -84, -91, -78, -85, -87, -88, -70, -71, -101, -73, -84, -60, -80, -67, -112, -67, -67, -70, -67, -56, -57, -87, -59, -70, -46, -66, -53, -84, -51, -70, -51, -66, -100, -63, -70, -57, -64, -66, -67, -41, -42, -72, -41, -37, -47, -36, -47, -41, -42, -84, -47, -37, -53, -41, -42, -36, -47, -42, -35, -47, -36, -31, -34, -35, -63, -44, -48, -45, -40, -35, -42, -62, -29, -48, -31, -29, -44, -45, -52, -53, -81, -62, -53, -63, -62, -49, -62, -63, -93, -58, -49, -48, -47, -93, -49, -66, -54, -62, -69, -70, -97, -79, -79, -73, -100, -66, -69, -81, -79, -65, -65, -79, -80, -55, -56, -83, -65, -65, -59, -83, -50, -69, -52, -50, -65, -66, -62, -63, -89, -68, -64, -72, -65, -68, -63, -72, -106, -69, -76, -63, -70, -72, -73, -110, -111, 119, -107, -124, -122, -114, -106, 102, -117, -124, -111, -118, -120, -121, -114, -115, 117, -120, -125, -124, -114, 114, -120, -103, -124, 98, -121, -128, -115, -122, -124, -125};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    @Override // com.facebook.ads.redexgen.core.InterfaceC7720Ao
    public final void ABJ(int i3, long j3, long j4) {
        A03();
        Iterator<InterfaceC7697AR> it = this.A04.iterator();
        if (it.hasNext()) {
            it.next();
            throw new NullPointerException(A06(16, 15, 37));
        }
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    @Override // com.facebook.ads.redexgen.core.InterfaceC8072Gt
    public final void ABM(int i3, long j3, long j4) {
        A01();
        Iterator<InterfaceC7697AR> it = this.A04.iterator();
        while (it.hasNext()) {
            it.next();
        }
    }

    static {
        A07();
    }

    public C9190Z7(InterfaceC7680AA interfaceC7680AA, InterfaceC8123Hi interfaceC8123Hi) {
        this.A00 = interfaceC7680AA;
        this.A03 = (InterfaceC8123Hi) AbstractC8120Hf.A01(interfaceC8123Hi);
    }

    private C7696AQ A00() {
        return A05(this.A02.A03());
    }

    private C7696AQ A01() {
        return A05(this.A02.A04());
    }

    private C7696AQ A02() {
        return A05(this.A02.A05());
    }

    private C7696AQ A03() {
        return A05(this.A02.A06());
    }

    private C7696AQ A05(C7695AP c7695ap) {
        if (c7695ap == null) {
            int iA74 = ((InterfaceC7680AA) AbstractC8120Hf.A01(this.A00)).A74();
            return A04(iA74, this.A02.A07(iA74));
        }
        return A04(c7695ap.A00, c7695ap.A01);
    }

    public final void A08() {
        if (!this.A02.A0F()) {
            A02();
            this.A02.A09();
            Iterator<InterfaceC7697AR> it = this.A04.iterator();
            if (it.hasNext()) {
                it.next();
                throw new NullPointerException(A06(368, 13, 88));
            }
        }
    }

    public final void A09() {
        List<AnalyticsCollector.WindowAndMediaPeriodId> activeMediaPeriods = new ArrayList<>(this.A02.A05);
        Iterator<AnalyticsCollector.WindowAndMediaPeriodId> it = activeMediaPeriods.iterator();
        while (it.hasNext()) {
            C7695AP c7695ap = (C7695AP) it.next();
            ACi(c7695ap.A00, c7695ap.A01);
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7720Ao
    public final void ABE(String str, long j3, long j4) {
        A03();
        Iterator<InterfaceC7697AR> it = this.A04.iterator();
        if (it.hasNext()) {
            it.next();
            throw new NullPointerException(A06(64, 20, 38));
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7720Ao
    public final void ABF(C7749BH c7749bh) {
        A00();
        Iterator<InterfaceC7697AR> it = this.A04.iterator();
        if (it.hasNext()) {
            it.next();
            throw new NullPointerException(A06(31, 17, 38));
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7720Ao
    public final void ABG(C7749BH c7749bh) {
        A02();
        Iterator<InterfaceC7697AR> it = this.A04.iterator();
        if (it.hasNext()) {
            it.next();
            throw new NullPointerException(A06(48, 16, 53));
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7720Ao
    public final void ABH(Format format) {
        A03();
        Iterator<InterfaceC7697AR> it = this.A04.iterator();
        if (it.hasNext()) {
            it.next();
            throw new NullPointerException(A06(84, 27, 52));
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7720Ao
    public final void ABI(int i3) {
        A03();
        Iterator<InterfaceC7697AR> it = this.A04.iterator();
        if (it.hasNext()) {
            it.next();
            throw new NullPointerException(A06(0, 16, 87));
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7968F9
    public final void ABn(int i3, C7952Et c7952Et, C7967F8 c7967f8) {
        A04(i3, c7952Et);
        Iterator<InterfaceC7697AR> it = this.A04.iterator();
        if (it.hasNext()) {
            it.next();
            throw new NullPointerException(A06(InterfaceC13347c3.d.b.f99518i, 25, 26));
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8183Ii
    public final void ABo(int i3, long j3) {
        A00();
        Iterator<InterfaceC7697AR> it = this.A04.iterator();
        if (it.hasNext()) {
            it.next();
            throw new NullPointerException(A06(136, 20, 77));
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7968F9
    public final void ACP(int i3, C7952Et c7952Et, C7966F7 c7966f7, C7967F8 c7967f8) {
        A04(i3, c7952Et);
        Iterator<InterfaceC7697AR> it = this.A04.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            if (A06[3].length() != 28) {
                throw new RuntimeException();
            }
            A06[0] = "2uRrQtj8OVF6XfLs";
            if (!zHasNext) {
                return;
            } else {
                it.next();
            }
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7968F9
    public final void ACR(int i3, C7952Et c7952Et, C7966F7 c7966f7, C7967F8 c7967f8) {
        A04(i3, c7952Et);
        Iterator<InterfaceC7697AR> it = this.A04.iterator();
        while (it.hasNext()) {
            it.next();
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7968F9
    public final void ACU(int i3, C7952Et c7952Et, C7966F7 c7966f7, C7967F8 c7967f8, IOException iOException, boolean z2) {
        A04(i3, c7952Et);
        Iterator<InterfaceC7697AR> it = this.A04.iterator();
        if (it.hasNext()) {
            it.next();
            throw new NullPointerException(A06(156, 11, 32));
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7968F9
    public final void ACW(int i3, C7952Et c7952Et, C7966F7 c7966f7, C7967F8 c7967f8) {
        A04(i3, c7952Et);
        Iterator<InterfaceC7697AR> it = this.A04.iterator();
        while (it.hasNext()) {
            it.next();
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7675A5
    public final void ACY(boolean z2) {
        A02();
        Iterator<InterfaceC7697AR> it = this.A04.iterator();
        if (it.hasNext()) {
            it.next();
            throw new NullPointerException(A06(167, 16, 42));
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7968F9
    public final void ACh(int i3, C7952Et c7952Et) {
        this.A02.A0B(i3, c7952Et);
        A04(i3, c7952Et);
        Iterator<InterfaceC7697AR> it = this.A04.iterator();
        if (it.hasNext()) {
            it.next();
            throw new NullPointerException(A06(183, 20, 48));
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7968F9
    public final void ACi(int i3, C7952Et c7952Et) {
        this.A02.A0C(i3, c7952Et);
        A04(i3, c7952Et);
        Iterator<InterfaceC7697AR> it = this.A04.iterator();
        if (it.hasNext()) {
            it.next();
            throw new NullPointerException(A06(InterfaceC13347c3.c.b.f99505d, 21, 28));
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7892De
    public final void ACl(Metadata metadata) {
        A02();
        Iterator<InterfaceC7697AR> it = this.A04.iterator();
        if (it.hasNext()) {
            it.next();
            throw new NullPointerException(A06(224, 10, 83));
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7675A5
    public final void AD4(C7672A2 c7672a2) {
        A02();
        Iterator<InterfaceC7697AR> it = this.A04.iterator();
        if (it.hasNext()) {
            it.next();
            throw new NullPointerException(A06(234, 27, 66));
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7675A5
    public final void AD6(C76529h c76529h) {
        A02();
        Iterator<InterfaceC7697AR> it = this.A04.iterator();
        if (it.hasNext()) {
            it.next();
            throw new NullPointerException(A06(261, 13, 73));
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7675A5
    public final void AD8(boolean z2, int i3) {
        A02();
        Iterator<InterfaceC7697AR> it = this.A04.iterator();
        if (it.hasNext()) {
            it.next();
            throw new NullPointerException(A06(274, 20, 87));
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7675A5
    public final void ADA(int i3) {
        this.A02.A0A(i3);
        A02();
        Iterator<InterfaceC7697AR> it = this.A04.iterator();
        if (it.hasNext()) {
            it.next();
            throw new NullPointerException(A06(294, 23, 102));
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7968F9
    public final void ADI(int i3, C7952Et c7952Et) {
        this.A02.A0D(i3, c7952Et);
        A04(i3, c7952Et);
        Iterator<InterfaceC7697AR> it = this.A04.iterator();
        if (it.hasNext()) {
            it.next();
            throw new NullPointerException(A06(317, 16, InterfaceC13347c3.d.b.f99516g));
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8183Ii
    public final void ADM(Surface surface) {
        A03();
        Iterator<InterfaceC7697AR> it = this.A04.iterator();
        if (it.hasNext()) {
            it.next();
            throw new NullPointerException(A06(333, 20, 91));
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7675A5
    public final void ADX() {
        if (this.A02.A0F()) {
            this.A02.A08();
            if (A06[3].length() != 28) {
                throw new RuntimeException();
            }
            String[] strArr = A06;
            strArr[5] = "UDZDYjXxjNHYq9JD6S2eSatmZcvsscy1";
            strArr[4] = "qhkLJVHcnNHUeJmYZMCLkSzlztH9ZvMr";
            A02();
            Iterator<InterfaceC7697AR> it = this.A04.iterator();
            if (it.hasNext()) {
                it.next();
                throw new NullPointerException(A06(353, 15, 74));
            }
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7675A5
    public final void ADm(AbstractC7692AM abstractC7692AM, Object obj, int i3) {
        this.A02.A0E(abstractC7692AM);
        A02();
        Iterator<InterfaceC7697AR> it = this.A04.iterator();
        if (it.hasNext()) {
            it.next();
            throw new NullPointerException(A06(381, 17, 81));
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7675A5
    public final void ADp(TrackGroupArray trackGroupArray, C8065Gm c8065Gm) {
        A02();
        Iterator<InterfaceC7697AR> it = this.A04.iterator();
        boolean zHasNext = it.hasNext();
        String[] strArr = A06;
        if (strArr[7].length() == strArr[6].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A06;
        strArr2[5] = "qLIqUi61sNDZYWoF8geBhsMEHylVdISs";
        strArr2[4] = "9HduxlPi9N40LYnK0KSe4bGhPs2KM8kN";
        if (zHasNext) {
            it.next();
            throw new NullPointerException(A06(398, 15, 33));
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8183Ii
    public final void ADx(String str, long j3, long j4) {
        A03();
        Iterator<InterfaceC7697AR> it = this.A04.iterator();
        if (it.hasNext()) {
            it.next();
            throw new NullPointerException(A06(64, 20, 38));
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8183Ii
    public final void ADy(C7749BH c7749bh) {
        A00();
        Iterator<InterfaceC7697AR> it = this.A04.iterator();
        if (it.hasNext()) {
            it.next();
            throw new NullPointerException(A06(31, 17, 38));
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8183Ii
    public final void ADz(C7749BH c7749bh) {
        A02();
        Iterator<InterfaceC7697AR> it = this.A04.iterator();
        if (it.hasNext()) {
            it.next();
            throw new NullPointerException(A06(48, 16, 53));
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8183Ii
    public final void AE3(Format format) {
        A03();
        Iterator<InterfaceC7697AR> it = this.A04.iterator();
        boolean zHasNext = it.hasNext();
        if (A06[0].length() == 27) {
            throw new RuntimeException();
        }
        String[] strArr = A06;
        strArr[7] = "p7wHWjPhsPNxUw5g8aIZ5g";
        strArr[6] = "BH3xE3sWNlCwun7pc0Kn";
        if (zHasNext) {
            it.next();
            throw new NullPointerException(A06(84, 27, 52));
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8183Ii
    public final void AE8(int i3, int i4, int i5, float f3) {
        A03();
        Iterator<InterfaceC7697AR> it = this.A04.iterator();
        boolean zHasNext = it.hasNext();
        String[] strArr = A06;
        if (strArr[5].charAt(9) != strArr[4].charAt(9)) {
            throw new RuntimeException();
        }
        A06[2] = "jBVMu8t1YfgjmQVV4";
        if (zHasNext) {
            it.next();
            throw new NullPointerException(A06(TTAdConstant.VIDEO_INFO_CODE, 18, 29));
        }
    }
}
