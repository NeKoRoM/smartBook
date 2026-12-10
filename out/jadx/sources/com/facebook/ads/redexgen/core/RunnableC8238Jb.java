package com.facebook.ads.redexgen.core;

import com.applovin.exoplayer2.common.base.Ascii;
import java.util.ArrayList;
import java.util.Arrays;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Jb */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class RunnableC8238Jb implements Runnable {
    public static byte[] A03;
    public final /* synthetic */ C75317j A00;
    public final /* synthetic */ C8241Je A01;
    public final /* synthetic */ String A02;

    static {
        A01();
    }

    public static String A00(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A03, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 28);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A03 = new byte[]{-66, -58, -72, -6, -5, 5, 6, 1, 4, Ascii.f52493VT, 3, -10, 1, 0, 3, 5, -6, -1, -8, -38, -51, -39, -35, -51, -37, -36, -57, -47, -52};
    }

    public RunnableC8238Jb(C8241Je c8241Je, String str, C75317j c75317j) {
        this.A01 = c8241Je;
        this.A02 = str;
        this.A00 = c75317j;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        ArrayList<C8240Jd> arrayList;
        if (AbstractC8286KQ.A02(this)) {
            return;
        }
        try {
            C75638F nvl = new C75638F(A00(0, 3, 84));
            JSONObject jSONObject = new JSONObject();
            JSONArray jSONArray = new JSONArray();
            jSONObject.put(A00(3, 7, 118), jSONArray);
            jSONObject.put(A00(19, 10, 76), this.A02);
            synchronized (this.A01.A0D) {
                arrayList = new ArrayList(this.A01.A0D);
                this.A01.A0D.clear();
            }
            for (C8240Jd c8240Jd : arrayList) {
                jSONArray.put(A00(0, 0, 23) + c8240Jd.A00 + ';' + c8240Jd.A02 + ';' + c8240Jd.A01);
            }
            nvl.A07(jSONObject);
            nvl.A05(1);
            this.A00.A07().AA1(A00(10, 9, 117), AbstractC75628E.A2R, nvl);
        } catch (JSONException unused) {
        } catch (Throwable th) {
            AbstractC8286KQ.A00(th, this);
        }
    }
}
