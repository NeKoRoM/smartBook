package com.applovin.impl;

import android.text.TextUtils;
import com.applovin.exoplayer2.common.base.Ascii;
import java.util.Set;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: com.applovin.impl.xn */
/* JADX INFO: loaded from: classes10.dex */
final class C5286xn {

    /* JADX INFO: renamed from: d */
    private static final Pattern f60479d = Pattern.compile("\\s+");

    /* JADX INFO: renamed from: e */
    private static final AbstractC4431hb f60480e = AbstractC4431hb.m48468a("auto", "none");

    /* JADX INFO: renamed from: f */
    private static final AbstractC4431hb f60481f = AbstractC4431hb.m48469a("dot", "sesame", "circle");

    /* JADX INFO: renamed from: g */
    private static final AbstractC4431hb f60482g = AbstractC4431hb.m48468a("filled", "open");

    /* JADX INFO: renamed from: h */
    private static final AbstractC4431hb f60483h = AbstractC4431hb.m48469a("after", "before", "outside");

    /* JADX INFO: renamed from: a */
    public final int f60484a;

    /* JADX INFO: renamed from: b */
    public final int f60485b;

    /* JADX INFO: renamed from: c */
    public final int f60486c;

    private C5286xn(int i3, int i4, int i5) {
        this.f60484a = i3;
        this.f60485b = i4;
        this.f60486c = i5;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0042  */
    /* JADX WARN: Code duplicated, block: B:55:0x00da  */
    /* JADX WARN: Code duplicated, block: B:57:0x00df  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:65:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:66:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:68:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:69:0x0100  */
    /* JADX WARN: Code duplicated, block: B:71:0x0103 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:72:0x0105  */
    /* JADX WARN: Code duplicated, block: B:73:0x0107  */
    /* JADX INFO: renamed from: a */
    private static C5286xn m53908a(AbstractC4431hb abstractC4431hb) {
        byte b3;
        int i3;
        String str;
        int iHashCode;
        String str2 = (String) AbstractC5200vb.m53143a(AbstractC4915rj.m51278a((Set) f60483h, (Set) abstractC4431hb), "outside");
        int iHashCode2 = str2.hashCode();
        int i4 = 2;
        byte b4 = 0;
        int i5 = -1;
        if (iHashCode2 != -1392885889) {
            if (iHashCode2 != -1106037339) {
                if (iHashCode2 == 92734940 && str2.equals("after")) {
                    b3 = 0;
                } else {
                    b3 = -1;
                }
            } else if (str2.equals("outside")) {
                b3 = 1;
            } else {
                b3 = -1;
            }
        } else if (str2.equals("before")) {
            b3 = 2;
        } else {
            b3 = -1;
        }
        if (b3 != 0) {
            i3 = b3 != 1 ? 1 : -2;
        } else {
            i3 = 2;
        }
        AbstractC4915rj.c cVarM51278a = AbstractC4915rj.m51278a((Set) f60480e, (Set) abstractC4431hb);
        if (!cVarM51278a.isEmpty()) {
            String str3 = (String) cVarM51278a.iterator().next();
            int iHashCode3 = str3.hashCode();
            if (iHashCode3 == 3005871) {
                str3.equals("auto");
            } else if (iHashCode3 == 3387192 && str3.equals("none")) {
                i5 = 0;
            }
            return new C5286xn(i5, 0, i3);
        }
        AbstractC4915rj.c cVarM51278a2 = AbstractC4915rj.m51278a((Set) f60482g, (Set) abstractC4431hb);
        AbstractC4915rj.c cVarM51278a3 = AbstractC4915rj.m51278a((Set) f60481f, (Set) abstractC4431hb);
        if (cVarM51278a2.isEmpty() && cVarM51278a3.isEmpty()) {
            return new C5286xn(-1, 0, i3);
        }
        String str4 = (String) AbstractC5200vb.m53143a(cVarM51278a2, "filled");
        int iHashCode4 = str4.hashCode();
        if (iHashCode4 != -1274499742) {
            int i6 = (iHashCode4 == 3417674 && str4.equals("open")) ? 2 : 1;
            str = (String) AbstractC5200vb.m53143a(cVarM51278a3, "circle");
            iHashCode = str.hashCode();
            if (iHashCode != -1360216880) {
                if (iHashCode != -905816648) {
                    if (iHashCode == 99657 || !str.equals("dot")) {
                        b4 = -1;
                    }
                } else if (str.equals("sesame")) {
                    b4 = 1;
                } else {
                    b4 = -1;
                }
            } else if (str.equals("circle")) {
                b4 = 2;
            } else {
                b4 = -1;
            }
            if (b4 != 0) {
                if (b4 != 1) {
                    i4 = 1;
                } else {
                    i4 = 3;
                }
            }
            return new C5286xn(i4, i6, i3);
        }
        str4.equals("filled");
        str = (String) AbstractC5200vb.m53143a(cVarM51278a3, "circle");
        iHashCode = str.hashCode();
        if (iHashCode != -1360216880) {
            if (iHashCode != -905816648) {
                if (iHashCode == 99657) {
                    b4 = -1;
                } else {
                    b4 = -1;
                }
            } else if (str.equals("sesame")) {
                b4 = 1;
            } else {
                b4 = -1;
            }
        } else if (str.equals("circle")) {
            b4 = 2;
        } else {
            b4 = -1;
        }
        if (b4 != 0) {
            if (b4 != 1) {
                i4 = 1;
            } else {
                i4 = 3;
            }
        }
        return new C5286xn(i4, i6, i3);
    }

    /* JADX INFO: renamed from: a */
    public static C5286xn m53909a(String str) {
        if (str == null) {
            return null;
        }
        String lowerCase = Ascii.toLowerCase(str.trim());
        if (lowerCase.isEmpty()) {
            return null;
        }
        return m53908a(AbstractC4431hb.m48471a((Object[]) TextUtils.split(lowerCase, f60479d)));
    }
}
