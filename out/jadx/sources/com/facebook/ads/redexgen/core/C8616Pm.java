package com.facebook.ads.redexgen.core;

import android.content.SharedPreferences;
import android.text.TextUtils;
import android.webkit.JavascriptInterface;
import com.applovin.exoplayer2.common.base.Ascii;
import com.facebook.ads.internal.api.BuildConfigApi;
import io.appmetrica.analytics.BuildConfig;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Pm */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C8616Pm {
    public static byte[] A08;
    public static String[] A09 = {"wHWy6mJnObE4TdegwzR1XIqaiMp2qzo2", "2kKTv183xGQoCJ4bH8MOQBKEcrYPubr8", "yAnU2m0QEWVpmJNiipOenY", "2CWVvRtjqdC7", "Y1Dj6sRIbzGHXk3FXnyOisKccxY5ExT7", "AAUb4pYdx4XqEM8CotKihUFr9wNvuug2", "KLTFv3N2v474XPM9CBPbC4npqkPjZQN", "uonDorlDhYGoL6YzDZYQroxkAXvFfbHU"};
    public WeakReference<C8605Pb> A00;
    public WeakReference<InterfaceC8886U9> A01 = new WeakReference<>(null);
    public boolean A02 = false;
    public final C9237Zs A03;
    public final C8592PO A04;
    public final String A05;
    public final String A06;
    public final WeakReference<InterfaceC8208J7> A07;

    public static String A01(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A08, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 12);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A09() {
        byte[] bArr = {-121, -109, -111, -111, -123, -110, -120, -110, -109, -108, -113, -93, -102, -94, 112, Ascii.DEL, 120, 107, -93, -78, -85, -85, -94, -87, -100, -96, -84, -95, -94, -86, -71, -78, -78, -87, -80, -93, -79, -87, -73, -73, -91, -85, -87, -15, 0, -7, -7, -16, -9, -22, -1, 4, -5, -16, -18, -24, -4, -56, -55, -72, -62, -67, -127, 114, -122, -124, 118, 117, 83, -118, 102, -124, 118, -125, -31, -30, -49, -32, -30, -45, -46, -80, -25, -61, -31, -45, -32, -14, -13, -32, -13, -28, -39, -42, -48, -81, -55, -35, -84, -105, -94, -85, -101};
        if (A09[5].charAt(6) == '8') {
            throw new RuntimeException();
        }
        A09[3] = "q8I1zS5uUBp9u7UYsB3eM38aYjAC";
        A08 = bArr;
    }

    static {
        A09();
    }

    public C8616Pm(C9237Zs c9237Zs, C8605Pb c8605Pb, InterfaceC8208J7 interfaceC8208J7, C8592PO c8592po, String str, String str2) {
        this.A03 = c9237Zs;
        this.A00 = new WeakReference<>(c8605Pb);
        this.A07 = new WeakReference<>(interfaceC8208J7);
        this.A04 = c8592po;
        this.A05 = str;
        this.A06 = str2;
    }

    public static Map<String, String> A03(JSONObject jSONObject) {
        Iterator<String> itKeys = jSONObject.keys();
        HashMap map = new HashMap();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            map.put(next, jSONObject.optString(next));
        }
        return map;
    }

    private void A04() {
        InterfaceC8886U9 uxListener = this.A01.get();
        if (uxListener == null) {
            return;
        }
        uxListener.close();
        if (A09[3].length() == 20) {
            throw new RuntimeException();
        }
        String[] strArr = A09;
        strArr[2] = "rLuDNCDiUJCt8jrcDw8nHa";
        strArr[6] = "w5dFeIXZRXYPRcNf7kYaeIakMq27def";
    }

    private void A05() {
        InterfaceC8886U9 uxListener = this.A01.get();
        if (uxListener == null) {
            return;
        }
        uxListener.A8v();
    }

    private void A06() {
        InterfaceC8886U9 uxListener = this.A01.get();
        if (uxListener == null) {
            return;
        }
        uxListener.A9j();
    }

    private void A07() {
        this.A03.A0E().A5b();
        this.A02 = true;
        InterfaceC8886U9 uxListener = this.A01.get();
        if (uxListener == null) {
            return;
        }
        uxListener.AGz();
        if (C8187Im.A1p(this.A03)) {
            this.A03.A0A().ABh();
        }
    }

    private void A08() {
        InterfaceC8886U9 uxActionsJavascriptListener = this.A01.get();
        if (uxActionsJavascriptListener == null) {
            return;
        }
        uxActionsJavascriptListener.AC2();
    }

    private void A0A(C8605Pb c8605Pb, String str) throws JSONException {
        JSONObject jSONObject = new JSONObject(str);
        SharedPreferences sharedPreferencesA00 = AbstractC8279KJ.A00(this.A03);
        String strA01 = A01(57, 5, 77);
        String strA02 = A01(0, 0, 53);
        String storageValue = jSONObject.optString(strA01, strA02);
        String key = jSONObject.optString(A01(54, 3, 119), A01(7, 7, 34));
        String string = sharedPreferencesA00.getString(A01(14, 4, 0) + key, strA02);
        if (string != null) {
            strA02 = string;
        }
        c8605Pb.A0g(storageValue, strA02);
    }

    private void A0B(C8605Pb c8605Pb, String str) throws JSONException {
        JSONObject jSONObject = new JSONObject(str);
        String strA01 = A01(98, 5, 42);
        String strA02 = A01(0, 0, 53);
        String strOptString = jSONObject.optString(strA01, strA02);
        String strOptString2 = jSONObject.optString(A01(57, 5, 77), strA02);
        AbstractC8279KJ.A00(this.A03).edit().putString(A01(14, 4, 0) + jSONObject.optString(A01(54, 3, 119), A01(7, 7, 34)), strOptString).apply();
        c8605Pb.A0f(strOptString2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:24:0x0089  */
    /* JADX WARN: Code duplicated, block: B:26:0x0094 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:27:0x0095  */
    /* JADX WARN: Code duplicated, block: B:28:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:29:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:30:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:31:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:6:0x0015 A[RETURN] */
    public void A0C(EnumC8614Pk enumC8614Pk, String str) throws JSONException {
        C8605Pb c8605Pb;
        switch (C8613Pj.A00[enumC8614Pk.ordinal()]) {
            case 1:
                A0I(new JSONObject(str));
                c8605Pb = this.A00.get();
                if (c8605Pb == null) {
                    return;
                }
                switch (C8613Pj.A00[enumC8614Pk.ordinal()]) {
                    case 19:
                        c8605Pb.A0S();
                        return;
                    case 20:
                        c8605Pb.A0R();
                        return;
                    case 21:
                        A0B(c8605Pb, str);
                        return;
                    case 22:
                        A0A(c8605Pb, str);
                        return;
                    case 23:
                        c8605Pb.A0i(A03(new JSONObject(str)));
                        return;
                    default:
                        return;
                }
            case 2:
                A06();
                c8605Pb = this.A00.get();
                if (c8605Pb == null) {
                    return;
                }
                switch (C8613Pj.A00[enumC8614Pk.ordinal()]) {
                    case 19:
                        c8605Pb.A0S();
                        return;
                    case 20:
                        c8605Pb.A0R();
                        return;
                    case 21:
                        A0B(c8605Pb, str);
                        return;
                    case 22:
                        A0A(c8605Pb, str);
                        return;
                    case 23:
                        c8605Pb.A0i(A03(new JSONObject(str)));
                        return;
                    default:
                        return;
                }
            case 3:
                A04();
                c8605Pb = this.A00.get();
                if (c8605Pb == null) {
                    return;
                }
                switch (C8613Pj.A00[enumC8614Pk.ordinal()]) {
                    case 19:
                        c8605Pb.A0S();
                        return;
                    case 20:
                        c8605Pb.A0R();
                        return;
                    case 21:
                        A0B(c8605Pb, str);
                        return;
                    case 22:
                        A0A(c8605Pb, str);
                        return;
                    case 23:
                        c8605Pb.A0i(A03(new JSONObject(str)));
                        return;
                    default:
                        return;
                }
            case 4:
                A07();
                c8605Pb = this.A00.get();
                if (c8605Pb == null) {
                    return;
                }
                switch (C8613Pj.A00[enumC8614Pk.ordinal()]) {
                    case 19:
                        c8605Pb.A0S();
                        return;
                    case 20:
                        c8605Pb.A0R();
                        return;
                    case 21:
                        A0B(c8605Pb, str);
                        return;
                    case 22:
                        A0A(c8605Pb, str);
                        return;
                    case 23:
                        c8605Pb.A0i(A03(new JSONObject(str)));
                        return;
                    default:
                        return;
                }
            case 5:
                A0K(new JSONObject(str));
                c8605Pb = this.A00.get();
                if (c8605Pb == null) {
                    return;
                }
                switch (C8613Pj.A00[enumC8614Pk.ordinal()]) {
                    case 19:
                        c8605Pb.A0S();
                        return;
                    case 20:
                        c8605Pb.A0R();
                        return;
                    case 21:
                        A0B(c8605Pb, str);
                        return;
                    case 22:
                        A0A(c8605Pb, str);
                        return;
                    case 23:
                        c8605Pb.A0i(A03(new JSONObject(str)));
                        return;
                    default:
                        return;
                }
            case 6:
                A0L(new JSONObject(str));
                c8605Pb = this.A00.get();
                if (c8605Pb == null) {
                    return;
                }
                switch (C8613Pj.A00[enumC8614Pk.ordinal()]) {
                    case 19:
                        c8605Pb.A0S();
                        return;
                    case 20:
                        c8605Pb.A0R();
                        return;
                    case 21:
                        A0B(c8605Pb, str);
                        return;
                    case 22:
                        A0A(c8605Pb, str);
                        return;
                    case 23:
                        c8605Pb.A0i(A03(new JSONObject(str)));
                        return;
                    default:
                        return;
                }
            case 7:
                boolean zIsDebug = BuildConfigApi.isDebug();
                String[] strArr = A09;
                if (strArr[2].length() != strArr[6].length()) {
                    String[] strArr2 = A09;
                    strArr2[7] = "ti0FJd6QzsmsCUgFEJNk2tGDtWFDX3UL";
                    strArr2[0] = "2bsL1IjRD3bcdVR1Mvy0yjSySADV0GcP";
                    if (zIsDebug) {
                    }
                    c8605Pb = this.A00.get();
                    if (c8605Pb == null) {
                        return;
                    }
                    switch (C8613Pj.A00[enumC8614Pk.ordinal()]) {
                        case 19:
                            c8605Pb.A0S();
                            return;
                        case 20:
                            c8605Pb.A0R();
                            return;
                        case 21:
                            A0B(c8605Pb, str);
                            return;
                        case 22:
                            A0A(c8605Pb, str);
                            return;
                        case 23:
                            c8605Pb.A0i(A03(new JSONObject(str)));
                            return;
                        default:
                            return;
                    }
                }
                throw new RuntimeException();
            case 8:
                A05();
                this.A03.A0E().A5n(str);
                c8605Pb = this.A00.get();
                if (c8605Pb == null) {
                    return;
                }
                switch (C8613Pj.A00[enumC8614Pk.ordinal()]) {
                    case 19:
                        c8605Pb.A0S();
                        return;
                    case 20:
                        c8605Pb.A0R();
                        return;
                    case 21:
                        A0B(c8605Pb, str);
                        return;
                    case 22:
                        A0A(c8605Pb, str);
                        return;
                    case 23:
                        c8605Pb.A0i(A03(new JSONObject(str)));
                        return;
                    default:
                        return;
                }
            case 9:
                this.A03.A0E().A5n(str);
                c8605Pb = this.A00.get();
                if (c8605Pb == null) {
                    return;
                }
                switch (C8613Pj.A00[enumC8614Pk.ordinal()]) {
                    case 19:
                        c8605Pb.A0S();
                        return;
                    case 20:
                        c8605Pb.A0R();
                        return;
                    case 21:
                        A0B(c8605Pb, str);
                        return;
                    case 22:
                        A0A(c8605Pb, str);
                        return;
                    case 23:
                        c8605Pb.A0i(A03(new JSONObject(str)));
                        return;
                    default:
                        return;
                }
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
                A0D(enumC8614Pk, str);
                c8605Pb = this.A00.get();
                if (c8605Pb == null) {
                    return;
                }
                switch (C8613Pj.A00[enumC8614Pk.ordinal()]) {
                    case 19:
                        c8605Pb.A0S();
                        return;
                    case 20:
                        c8605Pb.A0R();
                        return;
                    case 21:
                        A0B(c8605Pb, str);
                        return;
                    case 22:
                        A0A(c8605Pb, str);
                        return;
                    case 23:
                        c8605Pb.A0i(A03(new JSONObject(str)));
                        return;
                    default:
                        return;
                }
            case 15:
                A0J(new JSONObject(str));
                c8605Pb = this.A00.get();
                if (c8605Pb == null) {
                    return;
                }
                switch (C8613Pj.A00[enumC8614Pk.ordinal()]) {
                    case 19:
                        c8605Pb.A0S();
                        return;
                    case 20:
                        c8605Pb.A0R();
                        return;
                    case 21:
                        A0B(c8605Pb, str);
                        return;
                    case 22:
                        A0A(c8605Pb, str);
                        return;
                    case 23:
                        c8605Pb.A0i(A03(new JSONObject(str)));
                        return;
                    default:
                        return;
                }
            case 16:
                A08();
                c8605Pb = this.A00.get();
                if (c8605Pb == null) {
                    return;
                }
                switch (C8613Pj.A00[enumC8614Pk.ordinal()]) {
                    case 19:
                        c8605Pb.A0S();
                        return;
                    case 20:
                        c8605Pb.A0R();
                        return;
                    case 21:
                        A0B(c8605Pb, str);
                        return;
                    case 22:
                        A0A(c8605Pb, str);
                        return;
                    case 23:
                        c8605Pb.A0i(A03(new JSONObject(str)));
                        return;
                    default:
                        return;
                }
            case 17:
                A0M(new JSONObject(str));
                c8605Pb = this.A00.get();
                if (c8605Pb == null) {
                    return;
                }
                switch (C8613Pj.A00[enumC8614Pk.ordinal()]) {
                    case 19:
                        c8605Pb.A0S();
                        return;
                    case 20:
                        c8605Pb.A0R();
                        return;
                    case 21:
                        A0B(c8605Pb, str);
                        return;
                    case 22:
                        A0A(c8605Pb, str);
                        return;
                    case 23:
                        c8605Pb.A0i(A03(new JSONObject(str)));
                        return;
                    default:
                        return;
                }
            default:
                c8605Pb = this.A00.get();
                if (c8605Pb == null) {
                    return;
                }
                switch (C8613Pj.A00[enumC8614Pk.ordinal()]) {
                    case 19:
                        c8605Pb.A0S();
                        return;
                    case 20:
                        c8605Pb.A0R();
                        return;
                    case 21:
                        A0B(c8605Pb, str);
                        return;
                    case 22:
                        A0A(c8605Pb, str);
                        return;
                    case 23:
                        c8605Pb.A0i(A03(new JSONObject(str)));
                        return;
                    default:
                        return;
                }
        }
    }

    private void A0D(EnumC8614Pk enumC8614Pk, String str) throws JSONException {
        InterfaceC8886U9 interfaceC8886U9 = this.A01.get();
        if (interfaceC8886U9 == null) {
        }
        switch (C8613Pj.A00[enumC8614Pk.ordinal()]) {
            case 10:
                interfaceC8886U9.AC6();
                break;
            case 11:
                interfaceC8886U9.ADb();
                break;
            case 12:
                A0G(interfaceC8886U9, str);
                break;
            case 13:
                A0F(interfaceC8886U9, str);
                break;
            case 14:
                A0E(interfaceC8886U9, str);
                break;
        }
    }

    private void A0E(InterfaceC8886U9 interfaceC8886U9, String str) throws JSONException {
        JSONObject jSONObject = new JSONObject(str);
        String STATE_KEY = A01(87, 5, BuildConfig.API_LEVEL);
        interfaceC8886U9.ACm(jSONObject.optBoolean(STATE_KEY, false));
    }

    private void A0F(InterfaceC8886U9 interfaceC8886U9, String str) throws JSONException {
        JSONObject jSONObject = new JSONObject(str);
        String PAUSED_BY_USER_KEY = A01(62, 12, 5);
        interfaceC8886U9.AE5(jSONObject.optBoolean(PAUSED_BY_USER_KEY, false));
    }

    private void A0G(InterfaceC8886U9 interfaceC8886U9, String str) throws JSONException {
        JSONObject jSONObject = new JSONObject(str);
        String STARTED_BY_USER_KEY = A01(74, 13, 98);
        interfaceC8886U9.AE7(jSONObject.optBoolean(STARTED_BY_USER_KEY, false));
    }

    private void A0I(JSONObject jSONObject) {
        InterfaceC8886U9 interfaceC8886U9 = this.A01.get();
        if (interfaceC8886U9 == null) {
            return;
        }
        String productUrl = jSONObject.optString(A01(0, 7, 24));
        if (TextUtils.isEmpty(productUrl)) {
            interfaceC8886U9.A8q();
        } else {
            interfaceC8886U9.A8r(productUrl);
        }
    }

    private void A0J(JSONObject jSONObject) {
        InterfaceC8886U9 uxListener = this.A01.get();
        if (uxListener == null) {
            return;
        }
        jSONObject.optString(A01(0, 7, 24));
    }

    private void A0K(JSONObject jSONObject) {
        InterfaceC8208J7 interfaceC8208J7 = this.A07.get();
        if (interfaceC8208J7 == null) {
            return;
        }
        if (A09[3].length() == 20) {
            throw new RuntimeException();
        }
        A09[3] = "hDImTkFK3KoL7AYoPxXIP";
        String key = jSONObject.optString(A01(43, 11, 127));
        if (TextUtils.isEmpty(key)) {
            return;
        }
        C8216JF handler = new C8216JF(this.A06, interfaceC8208J7);
        handler.A05(key, A03(jSONObject));
    }

    private void A0L(JSONObject jSONObject) {
        int iOptInt = jSONObject.optInt(A01(18, 11, 49), -1);
        if (iOptInt == -1) {
            return;
        }
        String message = jSONObject.optString(A01(29, 14, 56));
        if (TextUtils.isEmpty(message)) {
            return;
        }
        this.A03.A0E().A9y(iOptInt, message);
        String[] strArr = A09;
        String message2 = strArr[2];
        String str = strArr[6];
        int length = message2.length();
        int code = str.length();
        if (length == code) {
            throw new RuntimeException();
        }
        String[] strArr2 = A09;
        strArr2[7] = "NCNoRnun1G3dlwmqoYaN2uZPLfccAkgr";
        strArr2[0] = "12RLbgldZ9TmNXvaOMkOvzOeimlYTJg9";
    }

    private void A0M(JSONObject jSONObject) {
        InterfaceC8886U9 interfaceC8886U9 = this.A01.get();
        if (interfaceC8886U9 == null) {
            return;
        }
        String strA01 = A01(92, 6, 88);
        String[] strArr = A09;
        if (strArr[2].length() == strArr[6].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A09;
        strArr2[7] = "rydiERFHLfFXOcJD9tadKbqyFej0NUPk";
        strArr2[0] = "tiiagSBkZ4Sc0Tn3kexlzzs5G1JfuHdZ";
        String strOptString = jSONObject.optString(strA01);
        if (strOptString == null) {
            return;
        }
        interfaceC8886U9.AEK(strOptString);
    }

    public final void A0N(InterfaceC8886U9 interfaceC8886U9) {
        this.A01 = new WeakReference<>(interfaceC8886U9);
    }

    public final boolean A0O() {
        return this.A02;
    }

    @JavascriptInterface
    public void postMessage(String str) {
        ExecutorC8379Lx.A00(new RunnableC8612Pi(this, str));
    }
}
