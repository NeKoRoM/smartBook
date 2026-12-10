package com.facebook.ads.redexgen.core;

import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import com.json.InterfaceC13347c3;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.TV */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C8846TV extends AbstractC73694t {
    public static byte[] A0H;
    public static String[] A0I = {"oHxG", "", "w7XeyG7wcXlBDThCLG4YobF5JePdGcu8", "IQ8LgqWvoXOpUTXgnww89j6rU6uuZ1nj", "", "WKMwHhIum9", "0nm7H4VWCUBWNiJwCQAonSVvBZFyt", "hLsDwSpuFLAE"};
    public InterfaceC8582PE A02;
    public C8738Rk A04;
    public List<C8650QK> A05;
    public boolean A09;
    public final int A0A;
    public final Context A0B;
    public final C9299at A0C;
    public final AbstractC737751 A0D;
    public final Set<Integer> A0G = new HashSet();
    public boolean A08 = true;
    public boolean A06 = true;
    public boolean A07 = true;
    public int A01 = -1;
    public float A00 = 0.0f;
    public final InterfaceC8586PI A0F = new C8849TY(this);
    public InterfaceC8584PG A03 = new C8848TX(this);
    public final InterfaceC8585PH A0E = new C8847TW(this);

    public static String A05(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0H, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 7);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A08() {
        String[] strArr = A0I;
        if (strArr[0].length() == strArr[5].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0I;
        strArr2[7] = "Cbp585p0FHy9";
        strArr2[6] = "QC7w158vCCR5KGktiGCBodiqPhNZq";
        A0H = new byte[]{-122, -102, -103, -108, -92, -107, -111, -122, -98, -92, -118, -109, -122, -121, -111, -118, -119, -92, -107, -122, -105, -122, -110, 81, 91, 103, 78, 81, 90, 91, 92, 103, 94, 81, 76, 77, 87, 103, 88, 73, 90, 73, 85, -51, -58, -61, -52, -60, -68, -42, -61, -68, -51, -68, -61, -42, -57, -72, -55, -72, -60};
    }

    static {
        A08();
    }

    public C8846TV(C73063r c73063r, int i3, List<C8650QK> list, C8738Rk c8738Rk, Bundle bundle) {
        this.A0C = c73063r.getLayoutManager();
        this.A0A = i3;
        this.A05 = list;
        this.A04 = c8738Rk;
        this.A0D = new C9298as(c73063r.getContext());
        this.A0B = c73063r.getContext();
        c73063r.A1f(this);
        A0D(bundle);
    }

    private AbstractC8901UO A03(int i3, int i4) {
        return A04(i3, i4, true);
    }

    private AbstractC8901UO A04(int i3, int i4, boolean z2) {
        AbstractC8901UO abstractC8901UO = null;
        while (i3 <= i4) {
            AbstractC8901UO abstractC8901UO2 = (AbstractC8901UO) this.A0C.A1m(i3);
            if (abstractC8901UO2 == null || abstractC8901UO2.A17()) {
                return null;
            }
            boolean zA0a = A0a(abstractC8901UO2);
            if (abstractC8901UO == null && abstractC8901UO2.A18() && zA0a && !this.A0G.contains(Integer.valueOf(i3)) && (!z2 || A0I(abstractC8901UO2, this.A0A))) {
                abstractC8901UO = abstractC8901UO2;
            }
            if (abstractC8901UO2.A18() && !zA0a) {
                A0C(i3, false);
            }
            i3++;
        }
        return abstractC8901UO;
    }

    private void A06() {
        if (!this.A07) {
            return;
        }
        int lastVisibleItem = this.A0C.A24();
        int firstVisibleItem = this.A0C.A25();
        AbstractC8901UO abstractC8901UOA03 = A03(lastVisibleItem, firstVisibleItem);
        if (abstractC8901UOA03 != null) {
            abstractC8901UOA03.A15();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A07() {
        int iA23 = this.A0C.A23();
        if (iA23 != -1) {
            int curPos = this.A05.size();
            if (iA23 < curPos - 1) {
                int curPos2 = iA23 + 1;
                A0U(curPos2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A09(int i3) {
        AbstractC8901UO abstractC8901UOA04 = A04(i3 + 1, this.A0C.A25(), false);
        if (abstractC8901UOA04 != null) {
            abstractC8901UOA04.A15();
            A0U(((Integer) abstractC8901UOA04.getTag(-1593835536)).intValue());
        }
    }

    private void A0A(int i3, int i4) {
        while (i3 <= i4) {
            A0T(i3);
            i3++;
        }
    }

    private final void A0B(int i3, int i4) {
        A0S(i3);
        A0S(i4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0C(int i3, boolean z2) {
        if (z2) {
            this.A0G.add(Integer.valueOf(i3));
        } else {
            this.A0G.remove(Integer.valueOf(i3));
        }
    }

    private void A0D(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        this.A00 = bundle.getFloat(A05(43, 18, InterfaceC13347c3.d.b.f99519j), 0.0f);
        this.A07 = bundle.getBoolean(A05(0, 23, 62), true);
        this.A08 = bundle.getBoolean(A05(23, 20, 1), true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean A0H() {
        return this.A0A == 1;
    }

    public static boolean A0I(AbstractC8550Oi abstractC8550Oi, int i3) {
        int allowedAreaMaxX;
        int furthestX;
        if (i3 == 2) {
            allowedAreaMaxX = AbstractC8345LP.A03.widthPixels - 1;
        } else {
            int width = abstractC8550Oi.getWidth();
            int allowedAreaMinX = AbstractC8345LP.A03.widthPixels;
            allowedAreaMaxX = (int) (((width + allowedAreaMinX) * 1.3f) / 2.0f);
        }
        if (i3 == 2) {
            furthestX = 1;
        } else {
            int i4 = AbstractC8345LP.A03.widthPixels;
            int allowedAreaMinX2 = abstractC8550Oi.getWidth();
            furthestX = (int) (((i4 - allowedAreaMinX2) * 0.7f) / 2.0f);
        }
        float x2 = abstractC8550Oi.getX();
        int allowedAreaMinX3 = abstractC8550Oi.getWidth();
        return ((int) (x2 + ((float) allowedAreaMinX3))) <= allowedAreaMaxX && abstractC8550Oi.getX() >= ((float) furthestX);
    }

    private boolean A0J(AbstractC8901UO abstractC8901UO) {
        if (!this.A08 || !abstractC8901UO.A18()) {
            return false;
        }
        this.A08 = false;
        return true;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC73694t
    public void A0L(C7980FL c7980fl, int i3) {
        super.A0L(c7980fl, i3);
        if (i3 == 0) {
            this.A09 = true;
            A06();
        }
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC73694t
    public void A0M(C7980FL c7980fl, int i3, int i4) {
        super.A0M(c7980fl, i3, i4);
        this.A09 = false;
        if (this.A06) {
            this.A09 = true;
            A06();
            this.A06 = false;
        }
        int lastVisibleItem = this.A0C.A24();
        int firstVisibleItem = this.A0C.A25();
        A0B(lastVisibleItem, firstVisibleItem);
        A0A(lastVisibleItem, firstVisibleItem);
        A0V(lastVisibleItem, firstVisibleItem, i3);
    }

    public final InterfaceC8584PG A0N() {
        return this.A03;
    }

    public final InterfaceC8585PH A0O() {
        return this.A0E;
    }

    public final InterfaceC8586PI A0P() {
        return this.A0F;
    }

    public final void A0Q() {
        this.A01 = -1;
        int iA25 = this.A0C.A25();
        for (int iA24 = this.A0C.A24(); iA24 <= iA25 && iA24 >= 0; iA24++) {
            AbstractC8901UO card = (AbstractC8901UO) this.A0C.A1m(iA24);
            String[] strArr = A0I;
            String str = strArr[1];
            String str2 = strArr[4];
            int lastPos = str.length();
            int firstPos = str2.length();
            if (lastPos != firstPos) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0I;
            strArr2[0] = "4n0r";
            strArr2[5] = "UAml839wpr";
            if (card != null && card.A17()) {
                this.A01 = iA24;
                card.A14();
                return;
            }
        }
    }

    public final void A0R() {
        AbstractC8901UO abstractC8901UO = (AbstractC8901UO) this.A0C.A1m(this.A01);
        if (abstractC8901UO != null && this.A01 >= 0) {
            abstractC8901UO.A15();
        }
    }

    public final void A0S(int i3) {
        AbstractC8901UO abstractC8901UO = (AbstractC8901UO) this.A0C.A1m(i3);
        if (abstractC8901UO != null && !A0a(abstractC8901UO)) {
            A0Z(abstractC8901UO, false);
        }
    }

    public final void A0T(int i3) {
        AbstractC8901UO abstractC8901UO = (AbstractC8901UO) this.A0C.A1m(i3);
        if (abstractC8901UO == null) {
            return;
        }
        if (A0a(abstractC8901UO)) {
            A0Z(abstractC8901UO, true);
        }
        if (A0J(abstractC8901UO) && this.A05 != null) {
            this.A0F.setVolume(this.A05.get(((Integer) abstractC8901UO.getTag(-1593835536)).intValue()).A03().A0E().A09() ? 0.0f : 1.0f);
        }
    }

    public final void A0U(int i3) {
        this.A0D.A0A(i3);
        this.A0C.A1L(this.A0D);
    }

    public final void A0V(int i3, int i4, int i5) {
        if (!A0H() || this.A02 == null) {
            return;
        }
        int recomputeFrom = this.A0C.A23();
        if (recomputeFrom == -1) {
            recomputeFrom = i5 < 0 ? i3 : i4;
        }
        this.A02.AHH(recomputeFrom);
    }

    public final void A0W(Bundle bundle) {
        bundle.putFloat(A05(43, 18, InterfaceC13347c3.d.b.f99519j), this.A00);
        bundle.putBoolean(A05(0, 23, 62), this.A07);
        bundle.putBoolean(A05(23, 20, 1), this.A08);
    }

    public void A0X(View view, boolean z2) {
        view.setAlpha(z2 ? 1.0f : 0.5f);
    }

    public final void A0Y(InterfaceC8582PE interfaceC8582PE) {
        this.A02 = interfaceC8582PE;
    }

    public void A0Z(AbstractC8901UO abstractC8901UO, boolean z2) {
        if (A0H()) {
            A0X(abstractC8901UO, z2);
        }
        if (!z2 && abstractC8901UO.A17()) {
            abstractC8901UO.A14();
        }
    }

    public boolean A0a(View view) {
        Rect rect = new Rect();
        view.getGlobalVisibleRect(rect);
        return ((float) rect.width()) / ((float) view.getWidth()) >= 0.15f;
    }
}
