package com.applovin.impl;

import android.text.TextUtils;
import com.applovin.exoplayer2.common.base.Ascii;
import com.kursx.smartbook.p211db.model.Word;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: com.applovin.impl.ur */
/* JADX INFO: loaded from: classes10.dex */
final class C5179ur {

    /* JADX INFO: renamed from: c */
    private static final Pattern f59763c = Pattern.compile("\\[voice=\"([^\"]*)\"\\]");

    /* JADX INFO: renamed from: d */
    private static final Pattern f59764d = Pattern.compile("^((?:[0-9]*\\.)?[0-9]+)(px|em|%)$");

    /* JADX INFO: renamed from: a */
    private final C4177ah f59765a = new C4177ah();

    /* JADX INFO: renamed from: b */
    private final StringBuilder f59766b = new StringBuilder();

    /* JADX INFO: renamed from: a */
    private static char m53056a(C4177ah c4177ah, int i3) {
        return (char) c4177ah.m46087c()[i3];
    }

    /* JADX INFO: renamed from: a */
    private static String m53057a(C4177ah c4177ah, StringBuilder sb) {
        boolean z2 = false;
        sb.setLength(0);
        int iM46088d = c4177ah.m46088d();
        int iM46090e = c4177ah.m46090e();
        while (iM46088d < iM46090e && !z2) {
            char c3 = (char) c4177ah.m46087c()[iM46088d];
            if ((c3 < 'A' || c3 > 'Z') && ((c3 < 'a' || c3 > 'z') && !((c3 >= '0' && c3 <= '9') || c3 == '#' || c3 == '-' || c3 == '.' || c3 == '_'))) {
                z2 = true;
            } else {
                iM46088d++;
                sb.append(c3);
            }
        }
        c4177ah.m46095g(iM46088d - c4177ah.m46088d());
        return sb.toString();
    }

    /* JADX INFO: renamed from: a */
    private static void m53058a(C4177ah c4177ah, C5216vr c5216vr, StringBuilder sb) {
        m53068f(c4177ah);
        String strM53057a = m53057a(c4177ah, sb);
        if (!"".equals(strM53057a) && StringUtils.PROCESS_POSTFIX_DELIMITER.equals(m53062b(c4177ah, sb))) {
            m53068f(c4177ah);
            String strM53064c = m53064c(c4177ah, sb);
            if (strM53064c == null || "".equals(strM53064c)) {
                return;
            }
            int iM46088d = c4177ah.m46088d();
            String strM53062b = m53062b(c4177ah, sb);
            if (!Word.TAGS_SPLITTER.equals(strM53062b)) {
                if (!"}".equals(strM53062b)) {
                    return;
                } else {
                    c4177ah.m46093f(iM46088d);
                }
            }
            if ("color".equals(strM53057a)) {
                c5216vr.m53267b(AbstractC4936s3.m51400a(strM53064c));
                return;
            }
            if ("background-color".equals(strM53057a)) {
                c5216vr.m53263a(AbstractC4936s3.m51400a(strM53064c));
                return;
            }
            boolean z2 = true;
            if ("ruby-position".equals(strM53057a)) {
                if ("over".equals(strM53064c)) {
                    c5216vr.m53275d(1);
                    return;
                } else {
                    if ("under".equals(strM53064c)) {
                        c5216vr.m53275d(2);
                        return;
                    }
                    return;
                }
            }
            if ("text-combine-upright".equals(strM53057a)) {
                if (!"all".equals(strM53064c) && !strM53064c.startsWith("digits")) {
                    z2 = false;
                }
                c5216vr.m53268b(z2);
                return;
            }
            if ("text-decoration".equals(strM53057a)) {
                if (TtmlNode.UNDERLINE.equals(strM53064c)) {
                    c5216vr.m53276d(true);
                    return;
                }
                return;
            }
            if ("font-family".equals(strM53057a)) {
                c5216vr.m53264a(strM53064c);
                return;
            }
            if ("font-weight".equals(strM53057a)) {
                if (TtmlNode.BOLD.equals(strM53064c)) {
                    c5216vr.m53265a(true);
                }
            } else if ("font-style".equals(strM53057a)) {
                if (TtmlNode.ITALIC.equals(strM53064c)) {
                    c5216vr.m53273c(true);
                }
            } else if ("font-size".equals(strM53057a)) {
                m53060a(strM53064c, c5216vr);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m53059a(C5216vr c5216vr, String str) {
        if ("".equals(str)) {
            return;
        }
        int iIndexOf = str.indexOf(91);
        if (iIndexOf != -1) {
            Matcher matcher = f59763c.matcher(str.substring(iIndexOf));
            if (matcher.matches()) {
                c5216vr.m53278d((String) AbstractC4198b1.m46363a((Object) matcher.group(1)));
            }
            str = str.substring(0, iIndexOf);
        }
        String[] strArrM53956a = AbstractC5288xp.m53956a(str, "\\.");
        String str2 = strArrM53956a[0];
        int iIndexOf2 = str2.indexOf(35);
        if (iIndexOf2 != -1) {
            c5216vr.m53274c(str2.substring(0, iIndexOf2));
            c5216vr.m53269b(str2.substring(iIndexOf2 + 1));
        } else {
            c5216vr.m53274c(str2);
        }
        if (strArrM53956a.length > 1) {
            c5216vr.m53266a((String[]) AbstractC5288xp.m53953a(strArrM53956a, 1, strArrM53956a.length));
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m53060a(String str, C5216vr c5216vr) {
        Matcher matcher = f59764d.matcher(Ascii.toLowerCase(str));
        if (!matcher.matches()) {
            AbstractC4791oc.m50452d("WebvttCssParser", "Invalid font-size: '" + str + "'.");
            return;
        }
        String str2 = (String) AbstractC4198b1.m46363a((Object) matcher.group(2));
        str2.hashCode();
        switch (str2) {
            case "%":
                c5216vr.m53272c(3);
                break;
            case "em":
                c5216vr.m53272c(2);
                break;
            case "px":
                c5216vr.m53272c(1);
                break;
            default:
                throw new IllegalStateException();
        }
        c5216vr.m53262a(Float.parseFloat((String) AbstractC4198b1.m46363a((Object) matcher.group(1))));
    }

    /* JADX INFO: renamed from: a */
    private static boolean m53061a(C4177ah c4177ah) {
        int iM46088d = c4177ah.m46088d();
        int iM46090e = c4177ah.m46090e();
        byte[] bArrM46087c = c4177ah.m46087c();
        int i3 = iM46088d + 2;
        if (i3 > iM46090e) {
            return false;
        }
        int i4 = iM46088d + 1;
        if (bArrM46087c[iM46088d] != 47 || bArrM46087c[i4] != 42) {
            return false;
        }
        while (true) {
            int i5 = i3 + 1;
            if (i5 >= iM46090e) {
                c4177ah.m46095g(iM46090e - c4177ah.m46088d());
                return true;
            }
            if (((char) bArrM46087c[i3]) == '*' && ((char) bArrM46087c[i5]) == '/') {
                i3 += 2;
                iM46090e = i3;
            } else {
                i3 = i5;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    static String m53062b(C4177ah c4177ah, StringBuilder sb) {
        m53068f(c4177ah);
        if (c4177ah.m46076a() == 0) {
            return null;
        }
        String strM53057a = m53057a(c4177ah, sb);
        if (!"".equals(strM53057a)) {
            return strM53057a;
        }
        return "" + ((char) c4177ah.m46111w());
    }

    /* JADX INFO: renamed from: b */
    private static boolean m53063b(C4177ah c4177ah) {
        char cM53056a = m53056a(c4177ah, c4177ah.m46088d());
        if (cM53056a != '\t' && cM53056a != '\n' && cM53056a != '\f' && cM53056a != '\r' && cM53056a != ' ') {
            return false;
        }
        c4177ah.m46095g(1);
        return true;
    }

    /* JADX INFO: renamed from: c */
    private static String m53064c(C4177ah c4177ah, StringBuilder sb) {
        StringBuilder sb2 = new StringBuilder();
        boolean z2 = false;
        while (!z2) {
            int iM46088d = c4177ah.m46088d();
            String strM53062b = m53062b(c4177ah, sb);
            if (strM53062b == null) {
                return null;
            }
            if ("}".equals(strM53062b) || Word.TAGS_SPLITTER.equals(strM53062b)) {
                c4177ah.m46093f(iM46088d);
                z2 = true;
            } else {
                sb2.append(strM53062b);
            }
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: d */
    private static String m53065d(C4177ah c4177ah) {
        int i3;
        int iM46088d = c4177ah.m46088d();
        int iM46090e = c4177ah.m46090e();
        loop0: while (true) {
            boolean z2 = false;
            while (true) {
                if (iM46088d >= iM46090e || z2) {
                    break loop0;
                }
                i3 = iM46088d + 1;
                if (((char) c4177ah.m46087c()[iM46088d]) == ')') {
                    z2 = true;
                    iM46088d = i3;
                }
            }
            iM46088d = i3;
        }
        return c4177ah.m46086c((iM46088d - 1) - c4177ah.m46088d()).trim();
    }

    /* JADX INFO: renamed from: d */
    private static String m53066d(C4177ah c4177ah, StringBuilder sb) {
        m53068f(c4177ah);
        if (c4177ah.m46076a() < 5 || !"::cue".equals(c4177ah.m46086c(5))) {
            return null;
        }
        int iM46088d = c4177ah.m46088d();
        String strM53062b = m53062b(c4177ah, sb);
        if (strM53062b == null) {
            return null;
        }
        if ("{".equals(strM53062b)) {
            c4177ah.m46093f(iM46088d);
            return "";
        }
        String strM53065d = "(".equals(strM53062b) ? m53065d(c4177ah) : null;
        if (")".equals(m53062b(c4177ah, sb))) {
            return strM53065d;
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    static void m53067e(C4177ah c4177ah) {
        while (!TextUtils.isEmpty(c4177ah.m46100l())) {
        }
    }

    /* JADX INFO: renamed from: f */
    static void m53068f(C4177ah c4177ah) {
        while (true) {
            for (boolean z2 = true; c4177ah.m46076a() > 0 && z2; z2 = false) {
                if (!m53063b(c4177ah) && !m53061a(c4177ah)) {
                }
            }
            return;
        }
    }

    /* JADX INFO: renamed from: c */
    public List m53069c(C4177ah c4177ah) {
        this.f59766b.setLength(0);
        int iM46088d = c4177ah.m46088d();
        m53067e(c4177ah);
        this.f59765a.m46082a(c4177ah.m46087c(), c4177ah.m46088d());
        this.f59765a.m46093f(iM46088d);
        ArrayList arrayList = new ArrayList();
        while (true) {
            String strM53066d = m53066d(this.f59765a, this.f59766b);
            if (strM53066d == null || !"{".equals(m53062b(this.f59765a, this.f59766b))) {
                return arrayList;
            }
            C5216vr c5216vr = new C5216vr();
            m53059a(c5216vr, strM53066d);
            String str = null;
            boolean z2 = false;
            while (!z2) {
                int iM46088d2 = this.f59765a.m46088d();
                String strM53062b = m53062b(this.f59765a, this.f59766b);
                boolean z3 = strM53062b == null || "}".equals(strM53062b);
                if (!z3) {
                    this.f59765a.m46093f(iM46088d2);
                    m53058a(this.f59765a, c5216vr, this.f59766b);
                }
                str = strM53062b;
                z2 = z3;
            }
            if ("}".equals(str)) {
                arrayList.add(c5216vr);
            }
        }
    }
}
