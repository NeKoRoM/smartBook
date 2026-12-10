package com.bytedance.sdk.component.p114Sg.YFl;

import com.applovin.exoplayer2.common.base.Ascii;
import com.bytedance.sdk.component.p114Sg.YFl.p115Sg.NjR;
import com.json.C13832nb;
import com.unity3d.services.core.network.model.HttpRequest;
import java.net.MalformedURLException;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes12.dex */
public final class DSW {
    private static final char[] AlY = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    private final List<String> DSW;
    private final String NjR;

    /* JADX INFO: renamed from: Sg */
    final String f63956Sg;
    final String YFl;

    /* JADX INFO: renamed from: nc */
    private final String f63957nc;
    private final List<String> qsH;

    /* JADX INFO: renamed from: tN */
    final int f63958tN;

    /* JADX INFO: renamed from: vc */
    private final String f63959vc;

    /* JADX INFO: renamed from: wN */
    private final String f63960wN;

    /* JADX INFO: loaded from: classes11.dex */
    public static final class YFl {
        String AlY;
        List<String> DSW;
        String YFl;
        String qsH;

        /* JADX INFO: renamed from: vc */
        final List<String> f63963vc;

        /* JADX INFO: renamed from: Sg */
        String f63961Sg = "";

        /* JADX INFO: renamed from: tN */
        String f63962tN = "";

        /* JADX INFO: renamed from: wN */
        int f63964wN = -1;

        /* JADX INFO: renamed from: com.bytedance.sdk.component.Sg.YFl.DSW$YFl$YFl, reason: collision with other inner class name */
        /* JADX INFO: loaded from: classes5.dex */
        enum EnumC28274YFl {
            SUCCESS,
            MISSING_SCHEME,
            UNSUPPORTED_SCHEME,
            INVALID_PORT,
            INVALID_HOST
        }

        public YFl() {
            ArrayList arrayList = new ArrayList();
            this.f63963vc = arrayList;
            arrayList.add("");
        }

        private static int AlY(String str, int i3, int i4) {
            while (i3 < i4) {
                char cCharAt = str.charAt(i3);
                if (cCharAt == ':') {
                    return i3;
                }
                if (cCharAt == '[') {
                    do {
                        i3++;
                        if (i3 >= i4) {
                            break;
                        }
                    } while (str.charAt(i3) != ']');
                }
                i3++;
            }
            return i4;
        }

        /* JADX INFO: renamed from: Sg */
        private static int m56811Sg(String str, int i3, int i4) {
            if (i4 - i3 < 2) {
                return -1;
            }
            char cCharAt = str.charAt(i3);
            if ((cCharAt >= 'a' && cCharAt <= 'z') || (cCharAt >= 'A' && cCharAt <= 'Z')) {
                while (true) {
                    i3++;
                    if (i3 >= i4) {
                        break;
                    }
                    char cCharAt2 = str.charAt(i3);
                    if (cCharAt2 < 'a' || cCharAt2 > 'z') {
                        if (cCharAt2 < 'A' || cCharAt2 > 'Z') {
                            if (cCharAt2 < '0' || cCharAt2 > '9') {
                                if (cCharAt2 != '+' && cCharAt2 != '-' && cCharAt2 != '.') {
                                    if (cCharAt2 == ':') {
                                        return i3;
                                    }
                                }
                            }
                        }
                    }
                }
            }
            return -1;
        }

        private YFl YFl(String str, boolean z2) {
            int i3 = 0;
            do {
                int iYFl = NjR.YFl(str, i3, str.length(), "/\\");
                YFl(str, i3, iYFl, iYFl < str.length(), z2);
                i3 = iYFl + 1;
            } while (i3 <= str.length());
            return this;
        }

        private void YFl(String str, int i3, int i4) {
            if (i3 == i4) {
                return;
            }
            char cCharAt = str.charAt(i3);
            if (cCharAt == '/' || cCharAt == '\\') {
                this.f63963vc.clear();
                this.f63963vc.add("");
                i3++;
            } else {
                List<String> list = this.f63963vc;
                list.set(list.size() - 1, "");
            }
            while (true) {
                int i5 = i3;
                if (i5 >= i4) {
                    return;
                }
                i3 = NjR.YFl(str, i5, i4, "/\\");
                boolean z2 = i3 < i4;
                YFl(str, i5, i3, z2, true);
                if (z2) {
                    i3++;
                }
            }
        }

        private void YFl(String str, int i3, int i4, boolean z2, boolean z3) {
            String strYFl = DSW.YFl(str, i3, i4, HttpUrl.PATH_SEGMENT_ENCODE_SET, z3, false, false, true, null);
            if (m56817wN(strYFl)) {
                return;
            }
            if (m56815vc(strYFl)) {
                m56813tN();
                return;
            }
            List<String> list = this.f63963vc;
            if (list.get(list.size() - 1).isEmpty()) {
                List<String> list2 = this.f63963vc;
                list2.set(list2.size() - 1, strYFl);
            } else {
                this.f63963vc.add(strYFl);
            }
            if (z2) {
                this.f63963vc.add("");
            }
        }

        /* JADX INFO: renamed from: tN */
        private static int m56812tN(String str, int i3, int i4) {
            int i5 = 0;
            while (i3 < i4) {
                char cCharAt = str.charAt(i3);
                if (cCharAt != '\\' && cCharAt != '/') {
                    break;
                }
                i5++;
                i3++;
            }
            return i5;
        }

        /* JADX INFO: renamed from: tN */
        private void m56813tN() {
            List<String> list = this.f63963vc;
            if (!list.remove(list.size() - 1).isEmpty() || this.f63963vc.isEmpty()) {
                this.f63963vc.add("");
            } else {
                List<String> list2 = this.f63963vc;
                list2.set(list2.size() - 1, "");
            }
        }

        /* JADX INFO: renamed from: vc */
        private static int m56814vc(String str, int i3, int i4) {
            try {
                int i5 = Integer.parseInt(DSW.YFl(str, i3, i4, "", false, false, false, true, null));
                if (i5 <= 0 || i5 > 65535) {
                    return -1;
                }
                return i5;
            } catch (NumberFormatException unused) {
            }
        }

        /* JADX INFO: renamed from: vc */
        private boolean m56815vc(String str) {
            return str.equals("..") || str.equalsIgnoreCase("%2e.") || str.equalsIgnoreCase(".%2e") || str.equalsIgnoreCase("%2e%2e");
        }

        /* JADX INFO: renamed from: wN */
        private static String m56816wN(String str, int i3, int i4) {
            return NjR.YFl(DSW.YFl(str, i3, i4, false));
        }

        /* JADX INFO: renamed from: wN */
        private boolean m56817wN(String str) {
            return str.equals(".") || str.equalsIgnoreCase("%2e");
        }

        public YFl AlY(String str) {
            this.DSW = str != null ? DSW.m56805Sg(DSW.YFl(str, HttpUrl.QUERY_ENCODE_SET, true, false, true, true)) : null;
            return this;
        }

        /* JADX INFO: renamed from: Sg */
        public YFl m56818Sg(String str) {
            if (str == null) {
                throw new NullPointerException("host == null");
            }
            String strM56816wN = m56816wN(str, 0, str.length());
            if (strM56816wN == null) {
                throw new IllegalArgumentException("unexpected host: ".concat(str));
            }
            this.AlY = strM56816wN;
            return this;
        }

        /* JADX INFO: renamed from: Sg */
        public DSW m56819Sg() {
            if (this.YFl == null) {
                throw new IllegalStateException("scheme == null");
            }
            if (this.AlY != null) {
                return new DSW(this);
            }
            throw new IllegalStateException("host == null");
        }

        int YFl() {
            int i3 = this.f63964wN;
            return i3 != -1 ? i3 : DSW.YFl(this.YFl);
        }

        EnumC28274YFl YFl(DSW dsw, String str) {
            int iYFl;
            int i3;
            int iYFl2 = NjR.YFl(str, 0, str.length());
            int iM56838Sg = NjR.m56838Sg(str, iYFl2, str.length());
            if (m56811Sg(str, iYFl2, iM56838Sg) != -1) {
                if (str.regionMatches(true, iYFl2, "https:", 0, 6)) {
                    this.YFl = HttpRequest.DEFAULT_SCHEME;
                    iYFl2 += 6;
                } else {
                    if (!str.regionMatches(true, iYFl2, "http:", 0, 5)) {
                        return EnumC28274YFl.UNSUPPORTED_SCHEME;
                    }
                    this.YFl = "http";
                    iYFl2 += 5;
                }
            } else {
                if (dsw == null) {
                    return EnumC28274YFl.MISSING_SCHEME;
                }
                this.YFl = dsw.YFl;
            }
            int iM56812tN = m56812tN(str, iYFl2, iM56838Sg);
            char c3 = '?';
            char c4 = '#';
            if (iM56812tN >= 2 || dsw == null || !dsw.YFl.equals(this.YFl)) {
                int i4 = iYFl2 + iM56812tN;
                boolean z2 = false;
                boolean z3 = false;
                while (true) {
                    iYFl = NjR.YFl(str, i4, iM56838Sg, "@/\\?#");
                    byte bCharAt = iYFl != iM56838Sg ? str.charAt(iYFl) : (byte) -1;
                    if (bCharAt == -1 || bCharAt == c4 || bCharAt == 47 || bCharAt == 92 || bCharAt == c3) {
                        break;
                    }
                    if (bCharAt == 64) {
                        if (z2) {
                            i3 = iYFl;
                            this.f63962tN += "%40" + DSW.YFl(str, i4, i3, " \"':;<=>@[]^`{}|/\\?#", true, false, false, true, null);
                        } else {
                            int iYFl3 = NjR.YFl(str, i4, iYFl, ':');
                            i3 = iYFl;
                            String strYFl = DSW.YFl(str, i4, iYFl3, " \"':;<=>@[]^`{}|/\\?#", true, false, false, true, null);
                            if (z3) {
                                strYFl = this.f63961Sg + "%40" + strYFl;
                            }
                            this.f63961Sg = strYFl;
                            if (iYFl3 != i3) {
                                this.f63962tN = DSW.YFl(str, iYFl3 + 1, i3, " \"':;<=>@[]^`{}|/\\?#", true, false, false, true, null);
                                z2 = true;
                            }
                            z3 = true;
                        }
                        i4 = i3 + 1;
                        c3 = '?';
                        c4 = '#';
                    }
                }
                int iAlY = AlY(str, i4, iYFl);
                int i5 = iAlY + 1;
                if (i5 < iYFl) {
                    this.AlY = m56816wN(str, i4, iAlY);
                    int iM56814vc = m56814vc(str, i5, iYFl);
                    this.f63964wN = iM56814vc;
                    if (iM56814vc == -1) {
                        return EnumC28274YFl.INVALID_PORT;
                    }
                } else {
                    this.AlY = m56816wN(str, i4, iAlY);
                    this.f63964wN = DSW.YFl(this.YFl);
                }
                if (this.AlY == null) {
                    return EnumC28274YFl.INVALID_HOST;
                }
                iYFl2 = iYFl;
            } else {
                this.f63961Sg = dsw.m56808Sg();
                this.f63962tN = dsw.m56809tN();
                this.AlY = dsw.f63956Sg;
                this.f63964wN = dsw.f63958tN;
                this.f63963vc.clear();
                this.f63963vc.addAll(dsw.AlY());
                if (iYFl2 == iM56838Sg || str.charAt(iYFl2) == '#') {
                    AlY(dsw.m56810wN());
                }
            }
            int iYFl4 = NjR.YFl(str, iYFl2, iM56838Sg, "?#");
            YFl(str, iYFl2, iYFl4);
            if (iYFl4 < iM56838Sg && str.charAt(iYFl4) == '?') {
                int iYFl5 = NjR.YFl(str, iYFl4, iM56838Sg, '#');
                this.DSW = DSW.m56805Sg(DSW.YFl(str, iYFl4 + 1, iYFl5, HttpUrl.QUERY_ENCODE_SET, true, false, true, true, null));
                iYFl4 = iYFl5;
            }
            if (iYFl4 < iM56838Sg && str.charAt(iYFl4) == '#') {
                this.qsH = DSW.YFl(str, 1 + iYFl4, iM56838Sg, "", true, false, false, false, null);
            }
            return EnumC28274YFl.SUCCESS;
        }

        public YFl YFl(String str) {
            if (str == null) {
                throw new NullPointerException("scheme == null");
            }
            if (str.equalsIgnoreCase("http")) {
                this.YFl = "http";
            } else {
                if (!str.equalsIgnoreCase(HttpRequest.DEFAULT_SCHEME)) {
                    throw new IllegalArgumentException("unexpected scheme: ".concat(str));
                }
                this.YFl = HttpRequest.DEFAULT_SCHEME;
            }
            return this;
        }

        public YFl YFl(String str, String str2) {
            if (str == null) {
                throw new NullPointerException("encodedName == null");
            }
            if (this.DSW == null) {
                this.DSW = new ArrayList();
            }
            this.DSW.add(DSW.YFl(str, HttpUrl.QUERY_COMPONENT_REENCODE_SET, true, false, true, true));
            this.DSW.add(str2 != null ? DSW.YFl(str2, HttpUrl.QUERY_COMPONENT_REENCODE_SET, true, false, true, true) : null);
            return this;
        }

        /* JADX INFO: renamed from: tN */
        public YFl m56820tN(String str) {
            if (str != null) {
                return YFl(str, true);
            }
            throw new NullPointerException("encodedPathSegments == null");
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append(this.YFl);
            sb.append("://");
            if (!this.f63961Sg.isEmpty() || !this.f63962tN.isEmpty()) {
                sb.append(this.f63961Sg);
                if (!this.f63962tN.isEmpty()) {
                    sb.append(':');
                    sb.append(this.f63962tN);
                }
                sb.append('@');
            }
            if (this.AlY.indexOf(58) != -1) {
                sb.append('[');
                sb.append(this.AlY);
                sb.append(']');
            } else {
                sb.append(this.AlY);
            }
            int iYFl = YFl();
            if (iYFl != DSW.YFl(this.YFl)) {
                sb.append(':');
                sb.append(iYFl);
            }
            DSW.YFl(sb, this.f63963vc);
            if (this.DSW != null) {
                sb.append('?');
                DSW.m56806Sg(sb, this.DSW);
            }
            if (this.qsH != null) {
                sb.append('#');
                sb.append(this.qsH);
            }
            return sb.toString();
        }
    }

    DSW(YFl yFl) {
        this.YFl = yFl.YFl;
        this.f63960wN = YFl(yFl.f63961Sg, false);
        this.f63959vc = YFl(yFl.f63962tN, false);
        this.f63956Sg = yFl.AlY;
        this.f63958tN = yFl.YFl();
        this.DSW = YFl(yFl.f63963vc, false);
        List<String> list = yFl.DSW;
        this.qsH = list != null ? YFl(list, true) : null;
        String str = yFl.qsH;
        this.NjR = str != null ? YFl(str, false) : null;
        this.f63957nc = yFl.toString();
    }

    /* JADX INFO: renamed from: Sg */
    static List<String> m56805Sg(String str) {
        ArrayList arrayList = new ArrayList();
        int i3 = 0;
        while (i3 <= str.length()) {
            int iIndexOf = str.indexOf(38, i3);
            if (iIndexOf == -1) {
                iIndexOf = str.length();
            }
            int iIndexOf2 = str.indexOf(61, i3);
            if (iIndexOf2 == -1 || iIndexOf2 > iIndexOf) {
                arrayList.add(str.substring(i3, iIndexOf));
                arrayList.add(null);
            } else {
                arrayList.add(str.substring(i3, iIndexOf2));
                arrayList.add(str.substring(iIndexOf2 + 1, iIndexOf));
            }
            i3 = iIndexOf + 1;
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: Sg */
    static void m56806Sg(StringBuilder sb, List<String> list) {
        int size = list.size();
        for (int i3 = 0; i3 < size; i3 += 2) {
            String str = list.get(i3);
            String str2 = list.get(i3 + 1);
            if (i3 > 0) {
                sb.append('&');
            }
            sb.append(str);
            if (str2 != null) {
                sb.append(C13832nb.f102278T);
                sb.append(str2);
            }
        }
    }

    public static int YFl(String str) {
        if (str.equals("http")) {
            return 80;
        }
        return str.equals(HttpRequest.DEFAULT_SCHEME) ? 443 : -1;
    }

    static String YFl(String str, int i3, int i4, String str2, boolean z2, boolean z3, boolean z4, boolean z5, Charset charset) {
        int iCharCount = i3;
        while (iCharCount < i4) {
            int iCodePointAt = str.codePointAt(iCharCount);
            if (iCodePointAt >= 32 && iCodePointAt != 127 && (iCodePointAt < 128 || !z5)) {
                if (str2.indexOf(iCodePointAt) == -1 && ((iCodePointAt != 37 || (z2 && (!z3 || YFl(str, iCharCount, i4)))) && (iCodePointAt != 43 || !z4))) {
                    iCharCount += Character.charCount(iCodePointAt);
                }
            }
            com.bytedance.sdk.component.p114Sg.YFl.p115Sg.YFl yFl = new com.bytedance.sdk.component.p114Sg.YFl.p115Sg.YFl();
            yFl.YFl(str, i3, iCharCount);
            YFl(yFl, str, iCharCount, i4, str2, z2, z3, z4, z5, charset);
            return yFl.m56846tN();
        }
        return str.substring(i3, i4);
    }

    static String YFl(String str, int i3, int i4, boolean z2) {
        for (int i5 = i3; i5 < i4; i5++) {
            char cCharAt = str.charAt(i5);
            if (cCharAt == '%' || (cCharAt == '+' && z2)) {
                com.bytedance.sdk.component.p114Sg.YFl.p115Sg.YFl yFl = new com.bytedance.sdk.component.p114Sg.YFl.p115Sg.YFl();
                yFl.YFl(str, i3, i5);
                YFl(yFl, str, i5, i4, z2);
                return yFl.m56846tN();
            }
        }
        return str.substring(i3, i4);
    }

    static String YFl(String str, String str2, boolean z2, boolean z3, boolean z4, boolean z5) {
        return YFl(str, 0, str.length(), str2, z2, z3, z4, z5, null);
    }

    static String YFl(String str, boolean z2) {
        return YFl(str, 0, str.length(), z2);
    }

    private List<String> YFl(List<String> list, boolean z2) {
        int size = list.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i3 = 0; i3 < size; i3++) {
            String str = list.get(i3);
            arrayList.add(str != null ? YFl(str, z2) : null);
        }
        return Collections.unmodifiableList(arrayList);
    }

    static void YFl(com.bytedance.sdk.component.p114Sg.YFl.p115Sg.YFl yFl, String str, int i3, int i4, String str2, boolean z2, boolean z3, boolean z4, boolean z5, Charset charset) {
        com.bytedance.sdk.component.p114Sg.YFl.p115Sg.YFl yFl2 = null;
        while (i3 < i4) {
            int iCodePointAt = str.codePointAt(i3);
            if (!z2 || (iCodePointAt != 9 && iCodePointAt != 10 && iCodePointAt != 12 && iCodePointAt != 13)) {
                if (iCodePointAt == 43 && z4) {
                    yFl.YFl(z2 ? "+" : "%2B");
                } else if (iCodePointAt < 32 || iCodePointAt == 127 || ((iCodePointAt >= 128 && z5) || str2.indexOf(iCodePointAt) != -1 || (iCodePointAt == 37 && (!z2 || (z3 && !YFl(str, i3, i4)))))) {
                    if (yFl2 == null) {
                        yFl2 = new com.bytedance.sdk.component.p114Sg.YFl.p115Sg.YFl();
                    }
                    if (charset == null || charset.equals(NjR.YFl)) {
                        yFl2.YFl(iCodePointAt);
                    } else {
                        yFl2.YFl(str, i3, Character.charCount(iCodePointAt) + i3, charset);
                    }
                    while (!yFl2.YFl()) {
                        byte bM56841Sg = yFl2.m56841Sg();
                        yFl.m56842Sg(37);
                        char[] cArr = AlY;
                        yFl.m56842Sg((int) cArr[((bM56841Sg & 255) >> 4) & 15]);
                        yFl.m56842Sg((int) cArr[bM56841Sg & Ascii.f52489SI]);
                    }
                } else {
                    yFl.YFl(iCodePointAt);
                }
            }
            i3 += Character.charCount(iCodePointAt);
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0039  */
    static void YFl(com.bytedance.sdk.component.p114Sg.YFl.p115Sg.YFl yFl, String str, int i3, int i4, boolean z2) {
        int i5;
        while (i3 < i4) {
            int iCodePointAt = str.codePointAt(i3);
            if (iCodePointAt == 37 && (i5 = i3 + 2) < i4) {
                int iYFl = NjR.YFl(str.charAt(i3 + 1));
                int iYFl2 = NjR.YFl(str.charAt(i5));
                if (iYFl == -1 || iYFl2 == -1) {
                    yFl.YFl(iCodePointAt);
                } else {
                    yFl.m56842Sg((iYFl << 4) + iYFl2);
                    i3 = i5;
                }
            } else if (iCodePointAt == 43 && z2) {
                yFl.m56842Sg(32);
            } else {
                yFl.YFl(iCodePointAt);
            }
            i3 += Character.charCount(iCodePointAt);
        }
    }

    static void YFl(StringBuilder sb, List<String> list) {
        int size = list.size();
        for (int i3 = 0; i3 < size; i3++) {
            sb.append('/');
            sb.append(list.get(i3));
        }
    }

    static boolean YFl(String str, int i3, int i4) {
        int i5 = i3 + 2;
        return i5 < i4 && str.charAt(i3) == '%' && NjR.YFl(str.charAt(i3 + 1)) != -1 && NjR.YFl(str.charAt(i5)) != -1;
    }

    /* JADX INFO: renamed from: tN */
    public static DSW m56807tN(String str) {
        YFl yFl = new YFl();
        if (yFl.YFl((DSW) null, str) == YFl.EnumC28274YFl.SUCCESS) {
            return yFl.m56819Sg();
        }
        return null;
    }

    public List<String> AlY() {
        int iIndexOf = this.f63957nc.indexOf(47, this.YFl.length() + 3);
        String str = this.f63957nc;
        int iYFl = NjR.YFl(str, iIndexOf, str.length(), "?#");
        ArrayList arrayList = new ArrayList();
        while (iIndexOf < iYFl) {
            int i3 = iIndexOf + 1;
            int iYFl2 = NjR.YFl(this.f63957nc, i3, iYFl, '/');
            arrayList.add(this.f63957nc.substring(i3, iYFl2));
            iIndexOf = iYFl2;
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: Sg */
    public String m56808Sg() {
        if (this.f63960wN.isEmpty()) {
            return "";
        }
        int length = this.YFl.length() + 3;
        String str = this.f63957nc;
        return this.f63957nc.substring(length, NjR.YFl(str, length, str.length(), ":@"));
    }

    public URL YFl() {
        try {
            return new URL(this.f63957nc);
        } catch (MalformedURLException e3) {
            throw new RuntimeException(e3);
        }
    }

    public boolean equals(Object obj) {
        return (obj instanceof DSW) && ((DSW) obj).f63957nc.equals(this.f63957nc);
    }

    public int hashCode() {
        return this.f63957nc.hashCode();
    }

    /* JADX INFO: renamed from: tN */
    public String m56809tN() {
        if (this.f63959vc.isEmpty()) {
            return "";
        }
        return this.f63957nc.substring(this.f63957nc.indexOf(58, this.YFl.length() + 3) + 1, this.f63957nc.indexOf(64));
    }

    public String toString() {
        return this.f63957nc;
    }

    /* JADX INFO: renamed from: wN */
    public String m56810wN() {
        if (this.qsH == null) {
            return null;
        }
        int iIndexOf = this.f63957nc.indexOf(63) + 1;
        String str = this.f63957nc;
        return this.f63957nc.substring(iIndexOf, NjR.YFl(str, iIndexOf, str.length(), '#'));
    }
}
