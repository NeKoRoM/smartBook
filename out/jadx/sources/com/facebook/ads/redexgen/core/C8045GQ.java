package com.facebook.ads.redexgen.core;

import android.net.Uri;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.GQ */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C8045GQ extends AbstractC9414cm {
    public static byte[] A02;
    public static String[] A03 = {"FXNBCWXiStej7hPExkUYAqHU7xYJWQz0", "1k", "9V456DvY4LqOh9I9hdT7Vdo5", "hY2FptqSd7XbZZsJCz2yOGxQcUuE9Eo6", "F2N3RsuOcTrAQaEUExDI4U65CqttWDRl", "hYiRMwjZqKFmNKhRfgQ6FfhFwFErfvFO", "BBwXtDWFWjLC6NycZYUWGAP3M0YJ", ""};
    public static final String A04;
    public final Uri A00;
    public final Map<String, String> A01;

    public static String A00(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 84);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A02 = new byte[]{-100, -73, -65, -62, -69, -70, 118, -54, -59, 118, -59, -58, -69, -60, 118, -62, -65, -60, -63, 118, -53, -56, -62, -112, 118, -45, -48, -43, -46};
        if (A03[3].charAt(0) == 'g') {
            throw new RuntimeException();
        }
        String[] strArr = A03;
        strArr[4] = "n2WgzR0RMCkX50JDMRkryQ8YygezODnU";
        strArr[5] = "Oz9myBlwI7NBoyftyrFAavzWMm25M0Ie";
    }

    static {
        A01();
        A04 = C8045GQ.class.getSimpleName();
    }

    public C8045GQ(C9237Zs c9237Zs, InterfaceC8208J7 interfaceC8208J7, String str, Uri uri, Map<String, String> mExtraData, C71190o c71190o, boolean z2) {
        super(c9237Zs, interfaceC8208J7, str, c71190o, z2);
        this.A00 = uri;
        this.A01 = mExtraData;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC9414cm
    public final EnumC71120g A0D() {
        EnumC71120g enumC71120gA0G = EnumC71120g.A09;
        if (((AbstractC9414cm) this).A02) {
            enumC71120gA0G = A0G();
        }
        if (!AbstractC8385M3.A0g(((AbstractC71130h) this).A00, enumC71120gA0G, this.A01)) {
            A0E(this.A01, enumC71120gA0G);
        }
        return enumC71120gA0G;
    }

    public final EnumC71120g A0G() {
        if (A0F(this.A00)) {
            EnumC71120g actionOutcome = EnumC71120g.A0A;
            return actionOutcome;
        }
        try {
            EnumC71120g actionOutcome2 = C8322L2.A05(new C8322L2(), ((AbstractC71130h) this).A00, AbstractC8325L5.A00(this.A00.getQueryParameter(A00(25, 4, 19))), ((AbstractC71130h) this).A02, this.A01);
            return actionOutcome2;
        } catch (Exception unused) {
            String str = A00(0, 25, 2) + this.A00.toString();
            EnumC71120g actionOutcome3 = EnumC71120g.A04;
            return actionOutcome3;
        }
    }
}
