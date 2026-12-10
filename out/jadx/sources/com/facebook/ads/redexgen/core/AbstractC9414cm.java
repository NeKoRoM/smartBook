package com.facebook.ads.redexgen.core;

import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import com.applovin.exoplayer2.common.base.Ascii;
import com.google.android.gms.drive.DriveFile;
import com.json.InterfaceC13347c3;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import okio.Utf8;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.cm */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC9414cm extends AbstractC71130h {
    public static String A03;
    public static String A04;
    public static String A05;
    public static byte[] A06;
    public static String[] A07 = {"yKsrGZvRhlHO", "9EputwQvm", "xy4ysuU", "7AjoeEFyRFUmAcGguWz5skIE39kXLiT8", "yw7hkrjnug4F5v8JlqxYlpspwNYrqeOP", "YdvcKbM", "Mv5W7ZjuxpjDlIvwBIaHg3eS9AlP", "wZHnfIG7rJSoOb"};
    public final boolean A00;
    public final C71190o A01;
    public final boolean A02;

    public static String A0A(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A06, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 48);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0B() {
        byte[] bArr = {60, 19, Ascii.SYN, Ascii.f52483FS, Ascii.DC4, 95, 19, Ascii.DLE, Ascii.CAN, Ascii.CAN, Ascii.SUB, Ascii.ESC, Ascii.CAN, Ascii.ETB, Ascii.f52484GS, Ascii.f52493VT, Ascii.SYN, Ascii.DLE, Ascii.f52484GS, 87, Ascii.DLE, Ascii.ETB, Ascii.f52480CR, Ascii.f52483FS, Ascii.ETB, Ascii.f52480CR, 87, Ascii.CAN, Ascii.SUB, Ascii.f52480CR, Ascii.DLE, Ascii.SYN, Ascii.ETB, 87, 47, 48, 60, 46, 17, Ascii.DC2, Ascii.DLE, Ascii.CAN, 44, 7, Ascii.SUB, Ascii.f52488RS, Ascii.SYN, 35, 42, 46, 57, 42, Ascii.DLE, 59, 38, 34, 42, 34, 56, 57, 46, 34, 32, 40, 41, 47, 57, 57, Utf8.REPLACEMENT_BYTE, 41, 41, 65, 90, 93, 66, 81, 70, 71, 85, 88, 107, 88, 93, 90, 95, Ascii.DC4, Ascii.DC2, 4, 19, 62, Ascii.NAK, 19, 0, 2, 10, 4, 19, 62, 8, Ascii.DC2, 62, Ascii.f52489SI, Ascii.f52490SO, Ascii.NAK, 62, Ascii.f52489SI, Ascii.DC4, Ascii.f52480CR, Ascii.f52480CR, 5, 19, 6, 17, Ascii.SUB, 45, 19, Ascii.f52483FS, Ascii.SYN, 45, Ascii.DLE, 0, Ascii.f52484GS, 5, 1, Ascii.ETB};
        if (A07[1].length() != 9) {
            throw new RuntimeException();
        }
        A07[7] = "E0qxoPtldo8saq";
        A06 = bArr;
    }

    public abstract EnumC71120g A0D();

    static {
        A0B();
        A03 = A0A(64, 7, 106);
        A04 = A0A(85, 24, 81);
        A05 = A0A(InterfaceC13347c3.d.b.f99516g, 16, 66);
    }

    public AbstractC9414cm(C9237Zs c9237Zs, InterfaceC8208J7 interfaceC8208J7, String str, C71190o c71190o, boolean z2) {
        this(c9237Zs, interfaceC8208J7, str, c71190o, z2, false);
    }

    public AbstractC9414cm(C9237Zs c9237Zs, InterfaceC8208J7 interfaceC8208J7, String str, C71190o c71190o, boolean z2, boolean z3) {
        super(c9237Zs, interfaceC8208J7, str);
        this.A01 = c71190o;
        this.A02 = z2;
        this.A00 = z3;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC71130h
    public final EnumC71120g A0C() {
        if (this.A01 != null) {
            this.A01.A07(super.A02);
        }
        C9237Zs c9237Zs = super.A00;
        if (A07[7].length() != 14) {
            throw new RuntimeException();
        }
        A07[3] = "9d6GoSvBACG6VCN4qR5bPjffs9IY5LAp";
        if (C8523OH.A03(c9237Zs)) {
            return EnumC71120g.A06;
        }
        return A0D();
    }

    public final void A0E(Map<String, String> extraData, EnumC71120g enumC71120g) {
        if (!TextUtils.isEmpty(super.A02)) {
            if (this instanceof C8059Gf) {
                super.A01.AAY(super.A02, extraData);
            } else {
                super.A01.AA9(super.A02, extraData);
            }
            boolean zA02 = EnumC71120g.A02(enumC71120g);
            boolean z2 = this.A01 != null;
            boolean isError = C8187Im.A2J(super.A00);
            if (isError) {
                Map<String, String> navigationDataMap = new HashMap<>();
                boolean isError2 = !zA02;
                navigationDataMap.put(A03, Boolean.toString(isError2));
                navigationDataMap.put(A04, Boolean.toString(z2));
                String str = A05;
                boolean isError3 = this.A00;
                navigationDataMap.put(str, Boolean.toString(isError3));
                super.A01.AAI(super.A02, navigationDataMap);
            }
            if (this.A01 != null) {
                this.A01.A06(enumC71120g);
                if (zA02) {
                    this.A01.A05();
                }
            } else {
                HashMap map = new HashMap();
                map.put(A0A(47, 10, 127), Long.toString(-1L));
                map.put(A0A(38, 9, 67), Long.toString(-1L));
                map.put(A0A(57, 7, 125), EnumC71120g.A05.name());
                super.A01.AAZ(super.A02, map);
            }
        }
        AbstractC8332LC.A04(super.A00, A0A(0, 12, 79));
    }

    public final boolean A0F(Uri uri) {
        try {
            String queryParameter = uri.getQueryParameter(A0A(71, 14, 4));
            boolean redirectedToApp = TextUtils.isEmpty(queryParameter);
            if (redirectedToApp) {
                return false;
            }
            Intent intent = new Intent(A0A(12, 26, 73), AbstractC8325L5.A00(queryParameter));
            intent.addFlags(DriveFile.MODE_READ_ONLY);
            if (Build.VERSION.SDK_INT >= 30) {
                intent.addFlags(1024);
            }
            return C8312Kq.A0C(super.A00, intent);
        } catch (C8310Ko unused) {
            return false;
        }
    }
}
