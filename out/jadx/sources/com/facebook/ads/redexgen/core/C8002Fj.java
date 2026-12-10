package com.facebook.ads.redexgen.core;

import android.view.View;
import com.applovin.exoplayer2.common.base.Ascii;
import com.facebook.ads.internal.protocol.AdErrorType;
import com.json.mediationsdk.utils.IronSourceConstants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Fj */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C8002Fj extends AbstractC9360bu {
    public static byte[] A03;
    public long A00;
    public View A01;
    public C7941Ei A02;

    static {
        A05();
    }

    public static String A03(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A03, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 81);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A05() {
        A03 = new byte[]{Ascii.DC4, Ascii.ETB, 38, -15, -16, -3, -3, -12, 1, -18, 1, -12, -11, 1, -12, 2, -9, -18, 3, -8, -4, -12, -5, 0, -7, 1, 6, -9, 8, -7, 10, -7, 5, Ascii.f52493VT, 38, 55, Ascii.ESC, 40, 40, 37, 40, -42, 45, Ascii.f52488RS, Ascii.f52492US, 34, Ascii.ESC, -42, 38, Ascii.ETB, 40, 41, Ascii.f52492US, 36, Ascii.f52484GS, -42, Ascii.f52481EM, Ascii.f52488RS, Ascii.ETB, Ascii.f52492US, 36, Ascii.ESC, Ascii.SUB, -42, Ascii.ETB, Ascii.SUB, 41, -42, -8, Ascii.ETB, 36, 36, Ascii.ESC, 40};
    }

    public C8002Fj(C7941Ei c7941Ei, C71861t c71861t) {
        super(c7941Ei, c71861t);
        this.A00 = 10000L;
        this.A02 = c7941Ei;
    }

    private C9363bx A01(Runnable runnable) {
        return new C9363bx(this, runnable);
    }

    private List<JSONObject> A04(C71871u c71871u) {
        ArrayList arrayList = new ArrayList();
        JSONObject jSONObjectA03 = c71871u.A03();
        String strA03 = A03(22, 12, 71);
        if (jSONObjectA03.has(strA03)) {
            try {
                this.A00 = jSONObjectA03.getJSONObject(strA03).optInt(A03(3, 19, 62), 10000);
                JSONArray adsArray = jSONObjectA03.getJSONArray(A03(0, 3, 98));
                if (adsArray.length() > 0) {
                    for (int i3 = 0; i3 < adsArray.length(); i3++) {
                        arrayList.add((JSONObject) adsArray.get(i3));
                    }
                }
            } catch (JSONException unused) {
                String strA04 = A03(36, 38, 101);
                this.A02.A0E().A5F(C8242Jg.A01(AdErrorType.UNKNOWN_ERROR, strA04).A03().getErrorCode(), strA04);
                return arrayList;
            }
        } else {
            arrayList.add(jSONObjectA03);
        }
        return arrayList;
    }

    private void A06(InterfaceC9407cf interfaceC9407cf, JSONObject jSONObject, C75818X c75818x) {
        this.A0C = false;
        C9362bw c9362bw = new C9362bw(this, interfaceC9407cf, AbstractC8351LV.A02(jSONObject, A03(34, 2, IronSourceConstants.FIRST_INSTANCE_RESULT)));
        A0G().postDelayed(c9362bw, c75818x.A05());
        interfaceC9407cf.A9p(this.A02, this.A09, this.A08.A08, A01(c9362bw), jSONObject, c75818x);
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC9360bu
    public final void A0O() {
        if (this.A01 != null) {
            this.A02.A0E().A4K();
            this.A07.A0E(this.A01);
        } else {
            this.A02.A0E().A4L();
        }
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC9360bu
    public final void A0Q(InterfaceC71200p interfaceC71200p, C75808W c75808w, C75788U c75788u, final C71871u c71871u) {
        this.A02.A0E().A4E();
        final InterfaceC9407cf interfaceC9407cf = (InterfaceC9407cf) interfaceC71200p;
        if (interfaceC9407cf.AH5()) {
            final List<JSONObject> listA04 = A04(c71871u);
            A06(interfaceC9407cf, listA04.get(0), c71871u.A01());
            if (listA04.size() > 1) {
                A0G().postDelayed(new Runnable() { // from class: com.facebook.ads.redexgen.X.1v
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.A02.A0Z(interfaceC9407cf, listA04, c71871u);
                    }
                }, this.A00);
                return;
            }
            return;
        }
        A06(interfaceC9407cf, c71871u.A03(), c71871u.A01());
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC9360bu
    public final void A0T(String str) {
        this.A02.A0E().A4J(str != null);
        super.A0T(str);
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC9360bu
    public final void A0X(boolean z2) {
        super.A0X(z2);
        this.A01 = null;
    }

    public final /* synthetic */ void A0Z(InterfaceC9407cf interfaceC9407cf, List list, C71871u c71871u) {
        A06(interfaceC9407cf, (JSONObject) list.get(1), c71871u.A01());
    }
}
