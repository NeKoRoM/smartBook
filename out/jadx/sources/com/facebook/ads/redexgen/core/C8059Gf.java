package com.facebook.ads.redexgen.core;

import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import com.applovin.exoplayer2.common.base.Ascii;
import com.google.android.gms.drive.DriveFile;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.PsExtractor;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import okhttp3.internal.p420ws.WebSocketProtocol;
import okio.Utf8;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Gf */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C8059Gf extends AbstractC9414cm {
    public static byte[] A04;
    public static String[] A05 = {"b4EbQiKGBOPn48tIsiPL5n4N5SxNZ1EN", "C4qAvqPXqcx1", "av0PnThHX1ufh2ncI3f6iPLWfGZcgSDj", "l1hdtvJdt41N", "aFghpyqA523JYmrsO", "P4eeegJbz09MXnMZrJhy5IVHeFKKR7Ef", "fwPno9KqPJ0g1dx57vycq8IipA21WGGJ", "Ava7qu9S1KN"};
    public static final String A06;
    public C8341LL A00;
    public final Uri A01;
    public final C71601T A02;
    public final Map<String, String> A03;

    public static String A04(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A04, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 41);
        }
        return new String(bArrCopyOfRange);
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    private final List<Intent> A06() {
        List<C71180m> listA05 = A05();
        ArrayList arrayList = new ArrayList();
        if (listA05 != null) {
            Iterator<C71180m> it = listA05.iterator();
            while (it.hasNext()) {
                Intent intentA00 = A00(it.next());
                if (intentA00 != null) {
                    arrayList.add(intentA00);
                }
            }
        }
        return arrayList;
    }

    public static void A07() {
        A04 = new byte[]{88, 111, 111, 114, 111, 61, 109, 124, 111, 110, 116, 115, 122, 61, 124, 109, 109, 110, 116, 105, 120, 66, 121, 124, 105, 124, 51, Ascii.DC4, Ascii.f52483FS, Ascii.f52481EM, Ascii.DLE, 17, 85, 1, Ascii.SUB, 85, Ascii.SUB, 5, Ascii.DLE, Ascii.ESC, 85, Ascii.CAN, Ascii.DC4, 7, Ascii.f52488RS, Ascii.DLE, 1, 85, 0, 7, Ascii.f52481EM, 79, 85, 51, 53, 8, 7, Ascii.f52480CR, Ascii.ESC, 6, 0, Ascii.f52480CR, Utf8.REPLACEMENT_BYTE, 48, 58, 44, 49, 55, 58, 112, 55, 48, 42, 59, 48, 42, 112, Utf8.REPLACEMENT_BYTE, 61, 42, 55, 49, 48, 112, Ascii.SUB, Ascii.ETB, Ascii.f52492US, Ascii.DC2, 5, 10, 0, Ascii.SYN, Ascii.f52493VT, Ascii.f52480CR, 0, 74, Ascii.f52480CR, 10, Ascii.DLE, 1, 10, Ascii.DLE, 74, 5, 7, Ascii.DLE, Ascii.f52480CR, Ascii.f52493VT, 10, 74, 50, 45, 33, 51, 34, 51, 51, 48, 42, 55, 38, Ascii.f52483FS, 39, 34, 55, 34, 79, 64, 69, 79, 71, 115, 95, 67, 89, 94, 79, 73, Ascii.f52481EM, Ascii.NAK, 6, Ascii.f52492US, 17, 0, 78, 91, 91, Ascii.DLE, 17, 0, Ascii.NAK, Ascii.f52484GS, Ascii.CAN, 7, 75, Ascii.f52484GS, Ascii.DLE, 73, 81, 7, 125, 98, 119, 124, 119, 118, 77, 118, 119, 119, 98, 126, 123, 124, 121, 123, 100, 113, 122, 113, 112, 75, 103, 96, 123, 102, 113, 75, 114, 117, 120, 120, 118, 117, 119, Ascii.DEL, 75, 97, 102, 120, 123, 100, 113, 122, 113, 112, 75, 103, 96, 123, 102, 113, 75, 97, 102, 120, 82, 67, 80, 81, 75, 76, 69, 56, Utf8.REPLACEMENT_BYTE, 36, 57, 46, Ascii.DC4, 34, 47, 81, 86, 77, 80, 71, 125, 87, 80, 78, 60, 59, 32, 61, 42, Ascii.DLE, 58, 61, 35, Ascii.DLE, 56, 42, 45, Ascii.DLE, 41, 46, 35, 35, 45, 46, 44, 36, Ascii.ETB, 6, Ascii.f52489SI, 89, Ascii.CAN, 9, 0, Ascii.f52483FS, Ascii.f52488RS, 3, 1, Ascii.f52483FS, Ascii.CAN, 86, 1, 7, 17, 6, Ascii.ETB, Ascii.CAN, Ascii.f52484GS, Ascii.ETB, Ascii.f52492US};
    }

    static {
        A07();
        A06 = C8059Gf.class.getSimpleName();
    }

    public C8059Gf(C9237Zs c9237Zs, InterfaceC8208J7 interfaceC8208J7, String str, Uri uri, Map<String, String> extraData, C71190o c71190o, boolean z2, C71601T c71601t) {
        super(c9237Zs, interfaceC8208J7, str, c71190o, z2);
        this.A01 = uri;
        this.A03 = extraData;
        this.A02 = c71601t;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0064, code lost:
    
        if (r3.startsWith(r0) != false) goto L20;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private Intent A00(C71180m c71180m) {
        if (TextUtils.isEmpty(c71180m.A05())) {
            return null;
        }
        String strA03 = c71180m.A03();
        C9237Zs c9237Zs = ((AbstractC71130h) this).A00;
        String appLinkUri = c71180m.A05();
        if (!AbstractC8356La.A04(c9237Zs, appLinkUri)) {
            C9237Zs c9237Zs2 = ((AbstractC71130h) this).A00;
            if (A05[6].charAt(8) != 'P') {
                throw new RuntimeException();
            }
            A05[5] = "ldjYBpnAKJ5YKanQesg35Gt0OkPWSzAG";
            if (!A09(c9237Zs2, strA03)) {
                return null;
            }
        }
        if (!TextUtils.isEmpty(strA03)) {
            String appLinkUri2 = A04(262, 4, 74);
            if (!strA03.startsWith(appLinkUri2)) {
                String appLinkUri3 = A04(266, 10, 69);
            }
            return new Intent(A04(62, 26, 119), AbstractC8325L5.A00(strA03));
        }
        PackageManager packageManager = ((AbstractC71130h) this).A00.getPackageManager();
        if (packageManager == null) {
            return null;
        }
        String appLinkUri4 = c71180m.A04();
        if (TextUtils.isEmpty(appLinkUri4)) {
            boolean zIsEmpty = TextUtils.isEmpty(strA03);
            String[] strArr = A05;
            String str = strArr[7];
            String appLinkUri5 = strArr[1];
            if (str.length() == appLinkUri5.length()) {
                throw new RuntimeException();
            }
            A05[2] = "P0UyeT8Oj9P4H3GWuZ6UwWdLOtPXQiGU";
            if (zIsEmpty) {
                String appLinkUri6 = c71180m.A05();
                return packageManager.getLaunchIntentForPackage(appLinkUri6);
            }
        }
        Intent intentA01 = A01(c71180m);
        List<ResolveInfo> listQueryIntentActivities = packageManager.queryIntentActivities(intentA01, 65536);
        if (intentA01.getComponent() == null) {
            for (ResolveInfo resolveInfo : listQueryIntentActivities) {
                String str2 = resolveInfo.activityInfo.packageName;
                String strA05 = c71180m.A05();
                if (A05[0].charAt(20) != '5') {
                    throw new RuntimeException();
                }
                A05[5] = "zQ3PtZjh8GquAUsdZUz15LBCi8uwCZq5";
                if (str2.equals(strA05)) {
                    intentA01.setComponent(new ComponentName(resolveInfo.activityInfo.packageName, resolveInfo.activityInfo.name));
                    break;
                }
            }
        }
        if (listQueryIntentActivities.isEmpty() || intentA01.getComponent() == null) {
            if (!A09(((AbstractC71130h) this).A00, strA03)) {
                return null;
            }
            String appLinkUri7 = c71180m.A05();
            intentA01.setPackage(appLinkUri7);
        }
        return intentA01;
    }

    private Intent A01(C71180m c71180m) {
        Intent intent = new Intent(A04(88, 26, 77));
        intent.addFlags(DriveFile.MODE_READ_ONLY);
        if (!TextUtils.isEmpty(c71180m.A05()) && !TextUtils.isEmpty(c71180m.A04())) {
            intent.setComponent(new ComponentName(c71180m.A05(), c71180m.A04()));
        }
        if (!TextUtils.isEmpty(c71180m.A03())) {
            intent.setData(AbstractC8325L5.A00(c71180m.A03()));
        }
        return intent;
    }

    private final Uri A02() {
        String queryParameter = this.A01.getQueryParameter(A04(231, 9, 11));
        if (!TextUtils.isEmpty(queryParameter)) {
            return AbstractC8325L5.A00(queryParameter);
        }
        Uri uri = this.A01;
        String storeUrl = A04(223, 8, 98);
        String storeId = uri.getQueryParameter(storeUrl);
        Locale locale = Locale.US;
        Object[] objArr = {storeId};
        String storeUrl2 = A04(TsExtractor.TS_STREAM_TYPE_DTS, 22, 93);
        return AbstractC8325L5.A00(String.format(locale, storeUrl2, objArr));
    }

    private EnumC71120g A03() throws C8310Ko {
        C8322L2 c8322l2 = new C8322L2();
        try {
            return C8322L2.A05(c8322l2, ((AbstractC71130h) this).A00, A02(), ((AbstractC71130h) this).A02, this.A03);
        } catch (C8310Ko unused) {
            String str = A04(26, 27, 92) + this.A01.toString();
            String queryParameter = this.A01.getQueryParameter(A04(PsExtractor.VIDEO_STREAM_MASK, 22, 102));
            if (queryParameter != null && queryParameter.length() > 0) {
                C8322L2.A0D(c8322l2, ((AbstractC71130h) this).A00, AbstractC8325L5.A00(queryParameter), ((AbstractC71130h) this).A02);
            }
            return EnumC71120g.A09;
        }
    }

    private List<C71180m> A05() {
        String queryParameter = this.A01.getQueryParameter(A04(IronSourceConstants.FIRST_INSTANCE_RESULT, 12, 106));
        if (TextUtils.isEmpty(queryParameter)) {
            return null;
        }
        String appsiteDataString = A04(53, 2, 65);
        if (appsiteDataString.equals(queryParameter)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        try {
            JSONObject jSONObject = new JSONObject(queryParameter);
            String appsiteDataString2 = A04(55, 7, 64);
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(appsiteDataString2);
            if (jSONArrayOptJSONArray != null) {
                for (int i3 = 0; i3 < jSONArrayOptJSONArray.length(); i3++) {
                    C71180m c71180mA00 = C71180m.A00(jSONArrayOptJSONArray.optJSONObject(i3));
                    if (c71180mA00 != null) {
                        arrayList.add(c71180mA00);
                    }
                }
            }
        } catch (JSONException e3) {
            InterfaceC75618D interfaceC75618DA07 = ((AbstractC71130h) this).A00.A07();
            int i4 = AbstractC75628E.A24;
            C75638F c75638f = new C75638F(e3);
            String appsiteDataString3 = A04(216, 7, 11);
            interfaceC75618DA07.AA0(appsiteDataString3, i4, c75638f);
            String str = A06;
            String appsiteDataString4 = A04(0, 26, 52);
            Log.w(str, appsiteDataString4, e3);
        }
        return arrayList;
    }

    private boolean A08() {
        List<Intent> appLaunchIntents = A06();
        if (appLaunchIntents == null) {
            return false;
        }
        Iterator<Intent> it = appLaunchIntents.iterator();
        while (it.hasNext()) {
            try {
                if (C8312Kq.A0C(((AbstractC71130h) this).A00, it.next())) {
                    return true;
                }
            } catch (Exception unused) {
            }
        }
        return false;
    }

    public static boolean A09(C9237Zs c9237Zs, String str) {
        return Build.VERSION.SDK_INT >= 30 && str != null && C8187Im.A1z(c9237Zs);
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC9414cm
    public final EnumC71120g A0D() {
        EnumC71120g enumC71120gA0G = EnumC71120g.A09;
        if (((AbstractC9414cm) this).A02) {
            enumC71120gA0G = A0G();
        } else {
            this.A03.put(A04(200, 16, 61), String.valueOf(true));
        }
        C9237Zs c9237Zs = ((AbstractC71130h) this).A00;
        if (A05[2].charAt(5) != 'T') {
            throw new RuntimeException();
        }
        A05[4] = "kOq5WVrOOgnK8qBpA";
        if (!AbstractC8385M3.A0g(c9237Zs, enumC71120gA0G, this.A03)) {
            A0E(this.A03, enumC71120gA0G);
            C71601T.A06(this.A02, ((AbstractC71130h) this).A00);
        } else {
            EnumC71120g actionOutcome = EnumC71120g.A08;
            if (enumC71120gA0G != actionOutcome && this.A00 != null) {
                String str = this.A03.get(A04(WebSocketProtocol.PAYLOAD_SHORT, 12, 5));
                if (A04(276, 9, 93) == str) {
                    this.A00.A0C(str, this.A02, ((AbstractC71130h) this).A02);
                } else {
                    this.A00.A0D(str, this.A02, ((AbstractC71130h) this).A02);
                }
            }
        }
        return enumC71120gA0G;
    }

    public final EnumC71120g A0G() {
        EnumC71120g enumC71120gA03 = EnumC71120g.A09;
        String strA04 = A04(160, 15, 59);
        boolean zA0F = A0F(this.A01);
        if (!zA0F) {
            zA0F = A08();
        }
        if (!zA0F) {
            try {
                enumC71120gA03 = A03();
                if (enumC71120gA03 != EnumC71120g.A09) {
                    strA04 = A04(200, 16, 61);
                } else {
                    strA04 = A04(175, 25, 61);
                }
            } catch (Exception unused) {
                enumC71120gA03 = EnumC71120g.A04;
            }
        }
        Map<String, String> map = this.A03;
        String redirectionAction = String.valueOf(true);
        map.put(strA04, redirectionAction);
        return enumC71120gA03;
    }

    public final void A0H(C8341LL c8341ll) {
        this.A00 = c8341ll;
    }
}
