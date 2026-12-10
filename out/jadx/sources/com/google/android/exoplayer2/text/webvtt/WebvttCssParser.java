package com.google.android.exoplayer2.text.webvtt;

import android.text.TextUtils;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.ColorParser;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;
import com.google.common.base.Ascii;
import com.kursx.smartbook.p211db.model.Word;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes9.dex */
@Deprecated
final class WebvttCssParser {

    /* JADX INFO: renamed from: c */
    private static final Pattern f79153c = Pattern.compile("\\[voice=\"([^\"]*)\"\\]");

    /* JADX INFO: renamed from: d */
    private static final Pattern f79154d = Pattern.compile("^((?:[0-9]*\\.)?[0-9]+)(px|em|%)$");

    /* JADX INFO: renamed from: a */
    private final ParsableByteArray f79155a = new ParsableByteArray();

    /* JADX INFO: renamed from: b */
    private final StringBuilder f79156b = new StringBuilder();

    /* JADX INFO: renamed from: a */
    private void m72504a(WebvttCssStyle webvttCssStyle, String str) {
        if ("".equals(str)) {
            return;
        }
        int iIndexOf = str.indexOf(91);
        if (iIndexOf != -1) {
            Matcher matcher = f79153c.matcher(str.substring(iIndexOf));
            if (matcher.matches()) {
                webvttCssStyle.m72545z((String) Assertions.m73586e(matcher.group(1)));
            }
            str = str.substring(0, iIndexOf);
        }
        String[] strArrM73998U0 = Util.m73998U0(str, "\\.");
        String str2 = strArrM73998U0[0];
        int iIndexOf2 = str2.indexOf(35);
        if (iIndexOf2 != -1) {
            webvttCssStyle.m72544y(str2.substring(0, iIndexOf2));
            webvttCssStyle.m72543x(str2.substring(iIndexOf2 + 1));
        } else {
            webvttCssStyle.m72544y(str2);
        }
        if (strArrM73998U0.length > 1) {
            webvttCssStyle.m72542w((String[]) Util.m73972H0(strArrM73998U0, 1, strArrM73998U0.length));
        }
    }

    /* JADX INFO: renamed from: b */
    private static boolean m72505b(ParsableByteArray parsableByteArray) {
        int iM73859f = parsableByteArray.m73859f();
        int iM73860g = parsableByteArray.m73860g();
        byte[] bArrM73858e = parsableByteArray.m73858e();
        if (iM73859f + 2 > iM73860g) {
            return false;
        }
        int i3 = iM73859f + 1;
        if (bArrM73858e[iM73859f] != 47) {
            return false;
        }
        int i4 = iM73859f + 2;
        if (bArrM73858e[i3] != 42) {
            return false;
        }
        while (true) {
            int i5 = i4 + 1;
            if (i5 >= iM73860g) {
                parsableByteArray.m73854V(iM73860g - parsableByteArray.m73859f());
                return true;
            }
            if (((char) bArrM73858e[i4]) == '*' && ((char) bArrM73858e[i5]) == '/') {
                i4 += 2;
                iM73860g = i4;
            } else {
                i4 = i5;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    private static boolean m72506c(ParsableByteArray parsableByteArray) {
        char cM72513k = m72513k(parsableByteArray, parsableByteArray.m73859f());
        if (cM72513k != '\t' && cM72513k != '\n' && cM72513k != '\f' && cM72513k != '\r' && cM72513k != ' ') {
            return false;
        }
        parsableByteArray.m73854V(1);
        return true;
    }

    /* JADX INFO: renamed from: e */
    private static void m72507e(String str, WebvttCssStyle webvttCssStyle) {
        Matcher matcher = f79154d.matcher(Ascii.m79169e(str));
        if (!matcher.matches()) {
            Log.m73742i("WebvttCssParser", "Invalid font-size: '" + str + "'.");
            return;
        }
        String str2 = (String) Assertions.m73586e(matcher.group(2));
        str2.hashCode();
        switch (str2) {
            case "%":
                webvttCssStyle.m72539t(3);
                break;
            case "em":
                webvttCssStyle.m72539t(2);
                break;
            case "px":
                webvttCssStyle.m72539t(1);
                break;
            default:
                throw new IllegalStateException();
        }
        webvttCssStyle.m72538s(Float.parseFloat((String) Assertions.m73586e(matcher.group(1))));
    }

    /* JADX INFO: renamed from: f */
    private static String m72508f(ParsableByteArray parsableByteArray, StringBuilder sb) {
        boolean z2 = false;
        sb.setLength(0);
        int iM73859f = parsableByteArray.m73859f();
        int iM73860g = parsableByteArray.m73860g();
        while (iM73859f < iM73860g && !z2) {
            char c3 = (char) parsableByteArray.m73858e()[iM73859f];
            if ((c3 < 'A' || c3 > 'Z') && ((c3 < 'a' || c3 > 'z') && !((c3 >= '0' && c3 <= '9') || c3 == '#' || c3 == '-' || c3 == '.' || c3 == '_'))) {
                z2 = true;
            } else {
                iM73859f++;
                sb.append(c3);
            }
        }
        parsableByteArray.m73854V(iM73859f - parsableByteArray.m73859f());
        return sb.toString();
    }

    /* JADX INFO: renamed from: g */
    static String m72509g(ParsableByteArray parsableByteArray, StringBuilder sb) {
        m72516n(parsableByteArray);
        if (parsableByteArray.m73855a() == 0) {
            return null;
        }
        String strM72508f = m72508f(parsableByteArray, sb);
        if (!"".equals(strM72508f)) {
            return strM72508f;
        }
        return "" + ((char) parsableByteArray.m73840H());
    }

    /* JADX INFO: renamed from: h */
    private static String m72510h(ParsableByteArray parsableByteArray, StringBuilder sb) {
        StringBuilder sb2 = new StringBuilder();
        boolean z2 = false;
        while (!z2) {
            int iM73859f = parsableByteArray.m73859f();
            String strM72509g = m72509g(parsableByteArray, sb);
            if (strM72509g == null) {
                return null;
            }
            if ("}".equals(strM72509g) || Word.TAGS_SPLITTER.equals(strM72509g)) {
                parsableByteArray.m73853U(iM73859f);
                z2 = true;
            } else {
                sb2.append(strM72509g);
            }
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: i */
    private static String m72511i(ParsableByteArray parsableByteArray, StringBuilder sb) {
        m72516n(parsableByteArray);
        if (parsableByteArray.m73855a() < 5 || !"::cue".equals(parsableByteArray.m73837E(5))) {
            return null;
        }
        int iM73859f = parsableByteArray.m73859f();
        String strM72509g = m72509g(parsableByteArray, sb);
        if (strM72509g == null) {
            return null;
        }
        if ("{".equals(strM72509g)) {
            parsableByteArray.m73853U(iM73859f);
            return "";
        }
        String strM72514l = "(".equals(strM72509g) ? m72514l(parsableByteArray) : null;
        if (")".equals(m72509g(parsableByteArray, sb))) {
            return strM72514l;
        }
        return null;
    }

    /* JADX INFO: renamed from: j */
    private static void m72512j(ParsableByteArray parsableByteArray, WebvttCssStyle webvttCssStyle, StringBuilder sb) {
        m72516n(parsableByteArray);
        String strM72508f = m72508f(parsableByteArray, sb);
        if (!"".equals(strM72508f) && StringUtils.PROCESS_POSTFIX_DELIMITER.equals(m72509g(parsableByteArray, sb))) {
            m72516n(parsableByteArray);
            String strM72510h = m72510h(parsableByteArray, sb);
            if (strM72510h == null || "".equals(strM72510h)) {
                return;
            }
            int iM73859f = parsableByteArray.m73859f();
            String strM72509g = m72509g(parsableByteArray, sb);
            if (!Word.TAGS_SPLITTER.equals(strM72509g)) {
                if (!"}".equals(strM72509g)) {
                    return;
                } else {
                    parsableByteArray.m73853U(iM73859f);
                }
            }
            if ("color".equals(strM72508f)) {
                webvttCssStyle.m72536q(ColorParser.m73624b(strM72510h));
                return;
            }
            if ("background-color".equals(strM72508f)) {
                webvttCssStyle.m72533n(ColorParser.m73624b(strM72510h));
                return;
            }
            boolean z2 = true;
            if ("ruby-position".equals(strM72508f)) {
                if ("over".equals(strM72510h)) {
                    webvttCssStyle.m72541v(1);
                    return;
                } else {
                    if ("under".equals(strM72510h)) {
                        webvttCssStyle.m72541v(2);
                        return;
                    }
                    return;
                }
            }
            if ("text-combine-upright".equals(strM72508f)) {
                if (!"all".equals(strM72510h) && !strM72510h.startsWith("digits")) {
                    z2 = false;
                }
                webvttCssStyle.m72535p(z2);
                return;
            }
            if ("text-decoration".equals(strM72508f)) {
                if (TtmlNode.UNDERLINE.equals(strM72510h)) {
                    webvttCssStyle.m72519A(true);
                    return;
                }
                return;
            }
            if ("font-family".equals(strM72508f)) {
                webvttCssStyle.m72537r(strM72510h);
                return;
            }
            if ("font-weight".equals(strM72508f)) {
                if (TtmlNode.BOLD.equals(strM72510h)) {
                    webvttCssStyle.m72534o(true);
                }
            } else if ("font-style".equals(strM72508f)) {
                if (TtmlNode.ITALIC.equals(strM72510h)) {
                    webvttCssStyle.m72540u(true);
                }
            } else if ("font-size".equals(strM72508f)) {
                m72507e(strM72510h, webvttCssStyle);
            }
        }
    }

    /* JADX INFO: renamed from: k */
    private static char m72513k(ParsableByteArray parsableByteArray, int i3) {
        return (char) parsableByteArray.m73858e()[i3];
    }

    /* JADX INFO: renamed from: l */
    private static String m72514l(ParsableByteArray parsableByteArray) {
        int iM73859f = parsableByteArray.m73859f();
        int iM73860g = parsableByteArray.m73860g();
        boolean z2 = false;
        while (iM73859f < iM73860g && !z2) {
            int i3 = iM73859f + 1;
            z2 = ((char) parsableByteArray.m73858e()[iM73859f]) == ')';
            iM73859f = i3;
        }
        return parsableByteArray.m73837E((iM73859f - 1) - parsableByteArray.m73859f()).trim();
    }

    /* JADX INFO: renamed from: m */
    static void m72515m(ParsableByteArray parsableByteArray) {
        while (!TextUtils.isEmpty(parsableByteArray.m73870s())) {
        }
    }

    /* JADX INFO: renamed from: n */
    static void m72516n(ParsableByteArray parsableByteArray) {
        while (true) {
            for (boolean z2 = true; parsableByteArray.m73855a() > 0 && z2; z2 = false) {
                if (!m72506c(parsableByteArray) && !m72505b(parsableByteArray)) {
                }
            }
            return;
        }
    }

    /* JADX INFO: renamed from: d */
    public List m72517d(ParsableByteArray parsableByteArray) {
        this.f79156b.setLength(0);
        int iM73859f = parsableByteArray.m73859f();
        m72515m(parsableByteArray);
        this.f79155a.m73851S(parsableByteArray.m73858e(), parsableByteArray.m73859f());
        this.f79155a.m73853U(iM73859f);
        ArrayList arrayList = new ArrayList();
        while (true) {
            String strM72511i = m72511i(this.f79155a, this.f79156b);
            if (strM72511i == null || !"{".equals(m72509g(this.f79155a, this.f79156b))) {
                return arrayList;
            }
            WebvttCssStyle webvttCssStyle = new WebvttCssStyle();
            m72504a(webvttCssStyle, strM72511i);
            String str = null;
            boolean z2 = false;
            while (!z2) {
                int iM73859f2 = this.f79155a.m73859f();
                String strM72509g = m72509g(this.f79155a, this.f79156b);
                boolean z3 = strM72509g == null || "}".equals(strM72509g);
                if (!z3) {
                    this.f79155a.m73853U(iM73859f2);
                    m72512j(this.f79155a, webvttCssStyle, this.f79156b);
                }
                str = strM72509g;
                z2 = z3;
            }
            if ("}".equals(str)) {
                arrayList.add(webvttCssStyle);
            }
        }
    }
}
