package com.facebook.ads.redexgen.core;

import com.applovin.exoplayer2.common.base.Ascii;
import java.util.Arrays;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'A05' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByField(EnumVisitor.java:399)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByWrappedInsn(EnumVisitor.java:364)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:349)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInvoke(EnumVisitor.java:315)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:288)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.1c */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class EnumC71691c {
    public static byte[] A01;
    public static final /* synthetic */ EnumC71691c[] A02;
    public static final EnumC71691c A03;
    public static final EnumC71691c A04;
    public static final EnumC71691c A05;
    public final String A00;

    public static String A01(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 83);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A01 = new byte[]{-91, -88, -85, -92, -66, -81, -79, -92, -94, -96, -94, -89, -92, 5, 7, 4, Ascii.f52480CR, Ascii.f52490SO, Ascii.DC4, 5, 7, -6, -8, -10, -8, -3, -6, Ascii.f52489SI, -3, -6, Ascii.f52490SO, 1, -3, Ascii.f52489SI, Ascii.ETB, 8, 10, -3, -5, -7, -5, 0, -3};
    }

    static {
        A02();
        String strA01 = A01(27, 16, 101);
        A05 = new EnumC71691c(strA01, 0, strA01);
        String strA02 = A01(13, 14, 98);
        A04 = new EnumC71691c(strA02, 1, strA02);
        String strA03 = A01(0, 13, 12);
        A03 = new EnumC71691c(strA03, 2, strA03);
        A02 = A03();
    }

    public EnumC71691c(String str, int i3, String str2) {
        super(str, i3);
        this.A00 = str2;
    }

    public static EnumC71691c A00(String str) {
        for (EnumC71691c enumC71691c : values()) {
            if (enumC71691c.A00.equalsIgnoreCase(str)) {
                return enumC71691c;
            }
        }
        return A03;
    }

    public static /* synthetic */ EnumC71691c[] A03() {
        return new EnumC71691c[]{A05, A04, A03};
    }

    public static EnumC71691c valueOf(String str) {
        return (EnumC71691c) Enum.valueOf(EnumC71691c.class, str);
    }

    public static EnumC71691c[] values() {
        return (EnumC71691c[]) A02.clone();
    }
}
