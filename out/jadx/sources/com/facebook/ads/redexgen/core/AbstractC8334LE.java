package com.facebook.ads.redexgen.core;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.XmlResourceParser;
import java.io.IOException;
import java.util.Arrays;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicReference;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.LE */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC8334LE {
    public static int A00;
    public static byte[] A01;
    public static String[] A02 = {"u9Ssvniz27TlV85K0pYswnvngpWD7UTv", "yLtbvA2Xz23YXdIWqrcyb7jywu5SSFGZ", "scrB43nD9W", "wsEo4KD", "NKrjwyp9F68gvgrQJDNYzVT8tQP7WanP", "VznZXKKoMO4DiuN4LwEwkvbHVlMTJ38P", "0a9nN5zxgtKrFfFA5lDM9YM14l5DBDtv", "nZC8h8R09gEqYECwHp8yIoQ586Dae6j4"};
    public static final AtomicReference<Boolean> A03;
    public static volatile EnumC8333LD A04;

    public static String A06(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 40);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A07() {
        A01 = new byte[]{126, -85, -95, -81, -84, -90, -95, -118, -98, -85, -90, -93, -94, -80, -79, 107, -75, -86, -87, -29, -27, -10, -21, -8, -21, -10, -5, -96, -81, -81, -85, -88, -94, -96, -77, -88, -82, -83, -28, -30, -21, -30, -17, -26, -32, -90, -94, -89, -116, -99, -92, -113, -98, -85, -84, -94, -88, -89, -94, -107, -93, -103, -86, -107, -111, -110, -100, -107, 113, -109, -92, -103, -90, -103, -92, -87, -2, -4, -18, -4, -74, -4, -19, -12};
    }

    static {
        A07();
        A00 = -1;
        A04 = EnumC8333LD.A04;
        A03 = new AtomicReference<>(null);
    }

    public static int A01(Context context) {
        if (A04 == EnumC8333LD.A04) {
            A08(context);
        }
        return A00;
    }

    public static int A02(Context context) {
        try {
            XmlResourceParser parser = context.getAssets().openXmlResourceParser(A06(0, 19, 21));
            return A05(parser);
        } catch (Throwable unused) {
            return 0;
        }
    }

    public static int A03(Context context) {
        try {
            return context.getPackageManager().getApplicationInfo(context.getPackageName(), 0).minSdkVersion;
        } catch (PackageManager.NameNotFoundException unused) {
            return 0;
        }
    }

    public static int A05(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        while (xmlPullParser.next() != 1) {
            if (xmlPullParser.getEventType() == 2 && xmlPullParser.getName().equals(A06(76, 8, 97))) {
                for (int i3 = 0; i3 < i; i3++) {
                    if (xmlPullParser.getAttributeName(i3).equals(A06(45, 13, 17))) {
                        String attributeValue = xmlPullParser.getAttributeValue(i3);
                        String[] strArr = A02;
                        String str = strArr[0];
                        String str2 = strArr[1];
                        int iCharAt = str.charAt(20);
                        int i4 = str2.charAt(20);
                        if (iCharAt == i4) {
                            throw new RuntimeException();
                        }
                        A02[2] = "E9WdjcV1cB";
                        int i5 = Integer.parseInt(attributeValue);
                        return i5;
                    }
                }
            }
        }
        return 0;
    }

    public static void A08(Context context) {
        if (A0B()) {
            return;
        }
        A09(context);
    }

    public static void A09(Context context) {
        if (A04 != EnumC8333LD.A04) {
            return;
        }
        A04 = EnumC8333LD.A03;
        Executors.newSingleThreadExecutor().execute(new C8989Vp(context));
    }

    public static void A0A(C75317j c75317j, Throwable th) {
        c75317j.A07().AA0(A06(38, 7, 85), AbstractC75628E.A1c, new C75638F(th));
    }

    public static boolean A0B() {
        return A04 == EnumC8333LD.A02;
    }

    public static boolean A0C(C75317j c75317j) {
        Boolean cachedValue = A03.get();
        if (cachedValue != null) {
            boolean zBooleanValue = cachedValue.booleanValue();
            String[] strArr = A02;
            if (strArr[0].charAt(20) != strArr[1].charAt(20)) {
                A02[2] = "MLFYzbWhDK";
                return zBooleanValue;
            }
        } else {
            XmlResourceParser xmlResourceParserOpenXmlResourceParser = null;
            boolean z2 = true;
            try {
                xmlResourceParserOpenXmlResourceParser = c75317j.getAssets().openXmlResourceParser(A06(0, 19, 21));
                loop0: while (xmlResourceParserOpenXmlResourceParser.next() != 1) {
                    if (xmlResourceParserOpenXmlResourceParser.getEventType() == 2 && (xmlResourceParserOpenXmlResourceParser.getName().equals(A06(27, 11, 23)) || xmlResourceParserOpenXmlResourceParser.getName().equals(A06(19, 8, 90)))) {
                        for (int i3 = 0; i3 < xmlResourceParserOpenXmlResourceParser.getAttributeCount(); i3++) {
                            if (xmlResourceParserOpenXmlResourceParser.getAttributeName(i3).equals(A06(58, 18, 8)) && !Boolean.parseBoolean(xmlResourceParserOpenXmlResourceParser.getAttributeValue(i3))) {
                                z2 = false;
                                break loop0;
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                String[] strArr2 = A02;
                if (strArr2[0].charAt(20) != strArr2[1].charAt(20)) {
                    A02[5] = "KCUHy5Pusu5FHvSmqkTRk1L0JwcSe1Zm";
                    A0A(c75317j, th);
                    if (xmlResourceParserOpenXmlResourceParser != null) {
                        try {
                            xmlResourceParserOpenXmlResourceParser.close();
                        } catch (Exception e3) {
                            A0A(c75317j, e3);
                        }
                    }
                }
                throw new RuntimeException();
            }
            A03.set(Boolean.valueOf(z2));
            return z2;
        }
        throw new RuntimeException();
    }
}
