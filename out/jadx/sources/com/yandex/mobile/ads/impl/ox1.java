package com.yandex.mobile.ads.impl;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes8.dex */
final class ox1 {

    /* JADX INFO: renamed from: b */
    private static final Pattern f156518b = Pattern.compile("\\s+");

    /* JADX INFO: renamed from: c */
    private static final ag0<String> f156519c = ag0.m133943a("auto", "none");

    /* JADX INFO: renamed from: d */
    private static final ag0<String> f156520d = ag0.m133944a("dot", "sesame", "circle");

    /* JADX INFO: renamed from: e */
    private static final ag0<String> f156521e = ag0.m133943a("filled", "open");

    /* JADX INFO: renamed from: f */
    private static final ag0<String> f156522f = ag0.m133944a("after", "before", "outside");

    /* JADX INFO: renamed from: a */
    public final int f156523a;

    private ox1(int i3, int i4, int i5) {
        this.f156523a = i3;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x006d  */
    /* JADX WARN: Code duplicated, block: B:67:0x0114  */
    /* JADX WARN: Code duplicated, block: B:68:0x0119  */
    /* JADX WARN: Code duplicated, block: B:71:0x0125  */
    /* JADX WARN: Code duplicated, block: B:73:0x012a  */
    /* JADX WARN: Code duplicated, block: B:79:0x013a  */
    /* JADX WARN: Code duplicated, block: B:81:0x0142  */
    /* JADX WARN: Code duplicated, block: B:82:0x0144  */
    /* JADX WARN: Code duplicated, block: B:84:0x014a  */
    /* JADX WARN: Code duplicated, block: B:86:0x014d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:87:0x014f  */
    /* JADX WARN: Code duplicated, block: B:88:0x0151  */
    @Nullable
    /* JADX INFO: renamed from: a */
    public static ox1 m139717a(@Nullable String str) {
        byte b3;
        int i3;
        AbstractC21893k abstractC21893k;
        Object next;
        String str2;
        int iHashCode;
        if (str == null) {
            return null;
        }
        String strM137755b = C21863je.m137755b(str.trim());
        if (strM137755b.isEmpty()) {
            return null;
        }
        ag0 ag0VarM133946a = ag0.m133946a(TextUtils.split(strM137755b, f156518b));
        AbstractC21893k abstractC21893k2 = (AbstractC21893k) cr1.m135053a((ag0) f156522f, ag0VarM133946a).iterator();
        String str3 = (String) (abstractC21893k2.hasNext() ? abstractC21893k2.next() : "outside");
        int iHashCode2 = str3.hashCode();
        int i4 = -1;
        int i5 = 2;
        if (iHashCode2 != -1392885889) {
            if (iHashCode2 != -1106037339) {
                if (iHashCode2 == 92734940 && str3.equals("after")) {
                    b3 = 0;
                } else {
                    b3 = -1;
                }
            } else if (str3.equals("outside")) {
                b3 = 1;
            } else {
                b3 = -1;
            }
        } else if (str3.equals("before")) {
            b3 = 2;
        } else {
            b3 = -1;
        }
        if (b3 != 0) {
            i3 = b3 != 1 ? 1 : -2;
        } else {
            i3 = 2;
        }
        cr1.AbstractC21426d abstractC21426dM135053a = cr1.m135053a((ag0) f156519c, ag0VarM133946a);
        if (!abstractC21426dM135053a.isEmpty()) {
            String str4 = (String) ((AbstractC21893k) abstractC21426dM135053a.iterator()).next();
            int iHashCode3 = str4.hashCode();
            if (iHashCode3 == 3005871) {
                str4.equals("auto");
            } else if (iHashCode3 == 3387192 && str4.equals("none")) {
                i4 = 0;
            }
            return new ox1(i4, 0, i3);
        }
        cr1.AbstractC21426d abstractC21426dM135053a2 = cr1.m135053a((ag0) f156521e, ag0VarM133946a);
        cr1.AbstractC21426d abstractC21426dM135053a3 = cr1.m135053a((ag0) f156520d, ag0VarM133946a);
        if (abstractC21426dM135053a2.isEmpty() && abstractC21426dM135053a3.isEmpty()) {
            return new ox1(-1, 0, i3);
        }
        AbstractC21893k abstractC21893k3 = (AbstractC21893k) abstractC21426dM135053a2.iterator();
        String str5 = (String) (abstractC21893k3.hasNext() ? abstractC21893k3.next() : "filled");
        int iHashCode4 = str5.hashCode();
        if (iHashCode4 != -1274499742) {
            int i6 = (iHashCode4 == 3417674 && str5.equals("open")) ? 2 : 1;
            abstractC21893k = (AbstractC21893k) abstractC21426dM135053a3.iterator();
            if (abstractC21893k.hasNext()) {
                next = abstractC21893k.next();
            } else {
                next = "circle";
            }
            str2 = (String) next;
            iHashCode = str2.hashCode();
            if (iHashCode != -1360216880) {
                if (iHashCode != -905816648) {
                    if (iHashCode == 99657 && str2.equals("dot")) {
                        i4 = 0;
                    }
                } else if (str2.equals("sesame")) {
                    i4 = 1;
                }
            } else if (str2.equals("circle")) {
                i4 = 2;
            }
            if (i4 != 0) {
                if (i4 != 1) {
                    i5 = 1;
                } else {
                    i5 = 3;
                }
            }
            return new ox1(i5, i6, i3);
        }
        str5.equals("filled");
        abstractC21893k = (AbstractC21893k) abstractC21426dM135053a3.iterator();
        if (abstractC21893k.hasNext()) {
            next = abstractC21893k.next();
        } else {
            next = "circle";
        }
        str2 = (String) next;
        iHashCode = str2.hashCode();
        if (iHashCode != -1360216880) {
            if (iHashCode != -905816648) {
                if (iHashCode == 99657) {
                    i4 = 0;
                }
            } else if (str2.equals("sesame")) {
                i4 = 1;
            }
        } else if (str2.equals("circle")) {
            i4 = 2;
        }
        if (i4 != 0) {
            if (i4 != 1) {
                i5 = 1;
            } else {
                i5 = 3;
            }
        }
        return new ox1(i5, i6, i3);
    }
}
