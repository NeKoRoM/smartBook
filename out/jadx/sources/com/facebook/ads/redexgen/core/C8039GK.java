package com.facebook.ads.redexgen.core;

import android.text.TextUtils;
import com.facebook.ads.internal.protocol.AdErrorType;
import com.facebook.ads.internal.protocol.AdPlacementType;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.UUID;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.GK */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C8039GK implements InterfaceC9407cf {
    public static byte[] A09;
    public static String[] A0A = {"0TFgGHCmbDEnT", "P3BoNX3HbYs3p91Xznd9cH02Ego1LEzw", "OWrFl7C0gkEmqIZvATANnxtRvMpHSetZ", "XjLJU23F7IQ7TgYJbWjoa78", "8eUGin29aZrVydG4hLQZ04ng176drDiv", "tE42BGb8ExLW22Y3fw0IicKZ4ID1w2IZ", "N0c3cK9W7W98ikBdYu66t8J", "EarR2SOYmotvRVJvY11PbnGgxllwGrNq"};
    public InterfaceC71280x A01;
    public C71290y A02;
    public C9386cK A03;
    public C9384cI A04;
    public C7941Ei A05;
    public InterfaceC8429Ml A06;
    public C8430Mm A07;
    public final String A08 = UUID.randomUUID().toString();
    public long A00 = -1;

    public static String A03(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A09, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 16);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A04() {
        A09 = new byte[]{-81, -64, -11, -19, -20, -15, -3, -11, -25, -6, -19, -21, -4, -23, -10, -17, -12, -19};
    }

    static {
        A04();
    }

    private void A05(C7941Ei c7941Ei, C9384cI c9384cI, C74786f c74786f, InterfaceC71280x interfaceC71280x, C8430Mm c8430Mm) {
        String strA6r = c9384cI.A6r();
        if (!TextUtils.isEmpty(strA6r)) {
            c74786f.A0d(new C8216JF(strA6r, c7941Ei.A09()));
        }
        C8231JU c8231juA0F = c9384cI.A0F();
        String[] strArr = A0A;
        String clientToken = strArr[3];
        if (clientToken.length() != strArr[6].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0A;
        strArr2[3] = "l0iKT0z7S0YTo68xxrsf1qJ";
        strArr2[6] = "FTb7Q8n5ne47CtPUjUxYv1n";
        if (c8231juA0F != null) {
            C74766d c74766d = new C74766d(c9384cI.A0F().getUrl(), c9384cI.A0F().getHeight(), c9384cI.A0F().getWidth(), c9384cI.A0Y(), A03(2, 16, 120));
            c74766d.A00 = new C74846l(false, -1, -1);
            c74786f.A0V();
            c74786f.A0b(c74766d);
        }
        if (c9384cI.A0E() != null) {
            c74786f.A0b(new C74766d(c9384cI.A0E().getUrl(), c9384cI.A0E().getHeight(), c9384cI.A0E().getWidth(), c9384cI.A0Y(), A03(2, 16, 120)));
        }
        String strA0b = c9384cI.A0b();
        if (strA0b != null && !TextUtils.isEmpty(strA0b)) {
            c74786f.A0a(new C74746b(strA0b, c9384cI.A0Y(), A03(2, 16, 120), c9384cI.A0A()));
        }
        C9398cW c9398cW = new C9398cW(this, c8430Mm, interfaceC71280x, c7941Ei);
        String strA0Y = c9384cI.A0Y();
        String clientToken2 = A03(2, 16, 120);
        c74786f.A0W(c9398cW, new C74716Y(strA0Y, clientToken2));
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC71200p
    public final String A6r() {
        if (this.A04 == null) {
            return null;
        }
        return this.A04.A6r();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC71200p
    public final AdPlacementType A82() {
        return AdPlacementType.MEDIUM_RECTANGLE;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC9407cf
    public final void A9p(C7941Ei c7941Ei, InterfaceC8208J7 interfaceC8208J7, EnumC8244Jj enumC8244Jj, InterfaceC71280x interfaceC71280x, JSONObject jSONObject, C75818X c75818x) {
        c7941Ei.A0E().A43();
        this.A05 = c7941Ei;
        this.A01 = interfaceC71280x;
        C74786f c74786f = new C74786f(c7941Ei);
        this.A00 = System.currentTimeMillis();
        C9384cI c9384cIA00 = AbstractC713716.A00(c7941Ei, jSONObject, AbstractC8351LV.A02(jSONObject, A03(0, 2, 60)));
        this.A04 = c9384cIA00;
        if (!AbstractC71170l.A06(c7941Ei, c9384cIA00, interfaceC8208J7)) {
            InterfaceC8429Ml adViewListener = new C9400cY(this, c7941Ei);
            this.A06 = adViewListener;
            C8430Mm c8430Mm = new C8430Mm(c7941Ei, interfaceC8208J7, c74786f, new WeakReference(adViewListener), c75818x.A04(), c75818x.A07(), c75818x.A08(), c75818x.A09(), c9384cIA00, this.A08);
            this.A07 = c8430Mm;
            this.A03 = new C9386cK(c7941Ei, new C9399cX(this, c7941Ei, interfaceC71280x), c8430Mm.getViewabilityChecker(), interfaceC8208J7, c9384cIA00);
            A05(c7941Ei, c9384cIA00, c74786f, interfaceC71280x, c8430Mm);
            this.A02 = new C71290y(c7941Ei, this.A08, this, interfaceC71280x);
            this.A02.A02();
            return;
        }
        c7941Ei.A0E().A4g();
        interfaceC71280x.ACN(this, C8242Jg.A00(AdErrorType.NO_FILL));
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC71200p
    public final boolean AH5() {
        return false;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC71200p
    public final void onDestroy() {
        if (this.A05 != null) {
            InterfaceC9421ct interfaceC9421ctA0E = this.A05.A0E();
            String[] strArr = A0A;
            if (strArr[1].charAt(24) == strArr[4].charAt(24)) {
                throw new RuntimeException();
            }
            A0A[7] = "tMGyCfr9ucO4oWdztKDfdPlDfRrhkMp8";
            interfaceC9421ctA0E.A41(this.A07 != null);
        }
        if (this.A07 != null) {
            this.A07.A0I();
            this.A07 = null;
            this.A06 = null;
        }
        C71290y c71290y = this.A02;
        if (A0A[0].length() == 16) {
            throw new RuntimeException();
        }
        A0A[7] = "5ZoCIskAsYlLTmabnaeKVzywNB4LbbVC";
        if (c71290y != null) {
            this.A02.A03();
        }
    }
}
