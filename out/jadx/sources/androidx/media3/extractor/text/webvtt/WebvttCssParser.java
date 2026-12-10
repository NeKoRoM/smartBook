package androidx.media3.extractor.text.webvtt;

import android.text.TextUtils;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ColorParser;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import com.google.common.base.Ascii;
import com.kursx.smartbook.p211db.model.Word;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes4.dex */
final class WebvttCssParser {

    /* JADX INFO: renamed from: c */
    private static final Pattern f45161c = Pattern.compile("\\[voice=\"([^\"]*)\"\\]");

    /* JADX INFO: renamed from: d */
    private static final Pattern f45162d = Pattern.compile("^((?:[0-9]*\\.)?[0-9]+)(px|em|%)$");

    /* JADX INFO: renamed from: a */
    private final ParsableByteArray f45163a = new ParsableByteArray();

    /* JADX INFO: renamed from: b */
    private final StringBuilder f45164b = new StringBuilder();

    /* JADX INFO: renamed from: a */
    private void m38169a(WebvttCssStyle webvttCssStyle, String str) {
        if ("".equals(str)) {
            return;
        }
        int iIndexOf = str.indexOf(91);
        if (iIndexOf != -1) {
            Matcher matcher = f45161c.matcher(str.substring(iIndexOf));
            if (matcher.matches()) {
                webvttCssStyle.m38210z((String) Assertions.m32644e(matcher.group(1)));
            }
            str = str.substring(0, iIndexOf);
        }
        String[] strArrM32977a1 = Util.m32977a1(str, "\\.");
        String str2 = strArrM32977a1[0];
        int iIndexOf2 = str2.indexOf(35);
        if (iIndexOf2 != -1) {
            webvttCssStyle.m38209y(str2.substring(0, iIndexOf2));
            webvttCssStyle.m38208x(str2.substring(iIndexOf2 + 1));
        } else {
            webvttCssStyle.m38209y(str2);
        }
        if (strArrM32977a1.length > 1) {
            webvttCssStyle.m38207w((String[]) Util.m32948M0(strArrM32977a1, 1, strArrM32977a1.length));
        }
    }

    /* JADX INFO: renamed from: b */
    private static boolean m38170b(ParsableByteArray parsableByteArray) {
        int iM32858f = parsableByteArray.m32858f();
        int iM32859g = parsableByteArray.m32859g();
        byte[] bArrM32857e = parsableByteArray.m32857e();
        if (iM32858f + 2 > iM32859g) {
            return false;
        }
        int i3 = iM32858f + 1;
        if (bArrM32857e[iM32858f] != 47) {
            return false;
        }
        int i4 = iM32858f + 2;
        if (bArrM32857e[i3] != 42) {
            return false;
        }
        while (true) {
            int i5 = i4 + 1;
            if (i5 >= iM32859g) {
                parsableByteArray.m32853V(iM32859g - parsableByteArray.m32858f());
                return true;
            }
            if (((char) bArrM32857e[i4]) == '*' && ((char) bArrM32857e[i5]) == '/') {
                i4 += 2;
                iM32859g = i4;
            } else {
                i4 = i5;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    private static boolean m38171c(ParsableByteArray parsableByteArray) {
        char cM38178k = m38178k(parsableByteArray, parsableByteArray.m32858f());
        if (cM38178k != '\t' && cM38178k != '\n' && cM38178k != '\f' && cM38178k != '\r' && cM38178k != ' ') {
            return false;
        }
        parsableByteArray.m32853V(1);
        return true;
    }

    /* JADX INFO: renamed from: e */
    private static void m38172e(String str, WebvttCssStyle webvttCssStyle) {
        Matcher matcher = f45162d.matcher(Ascii.m79169e(str));
        if (!matcher.matches()) {
            Log.m32767i("WebvttCssParser", "Invalid font-size: '" + str + "'.");
            return;
        }
        String str2 = (String) Assertions.m32644e(matcher.group(2));
        str2.hashCode();
        switch (str2) {
            case "%":
                webvttCssStyle.m38204t(3);
                break;
            case "em":
                webvttCssStyle.m38204t(2);
                break;
            case "px":
                webvttCssStyle.m38204t(1);
                break;
            default:
                throw new IllegalStateException();
        }
        webvttCssStyle.m38203s(Float.parseFloat((String) Assertions.m32644e(matcher.group(1))));
    }

    /* JADX INFO: renamed from: f */
    private static String m38173f(ParsableByteArray parsableByteArray, StringBuilder sb) {
        boolean z2 = false;
        sb.setLength(0);
        int iM32858f = parsableByteArray.m32858f();
        int iM32859g = parsableByteArray.m32859g();
        while (iM32858f < iM32859g && !z2) {
            char c3 = (char) parsableByteArray.m32857e()[iM32858f];
            if ((c3 < 'A' || c3 > 'Z') && ((c3 < 'a' || c3 > 'z') && !((c3 >= '0' && c3 <= '9') || c3 == '#' || c3 == '-' || c3 == '.' || c3 == '_'))) {
                z2 = true;
            } else {
                iM32858f++;
                sb.append(c3);
            }
        }
        parsableByteArray.m32853V(iM32858f - parsableByteArray.m32858f());
        return sb.toString();
    }

    /* JADX INFO: renamed from: g */
    static String m38174g(ParsableByteArray parsableByteArray, StringBuilder sb) {
        m38181n(parsableByteArray);
        if (parsableByteArray.m32854a() == 0) {
            return null;
        }
        String strM38173f = m38173f(parsableByteArray, sb);
        if (!"".equals(strM38173f)) {
            return strM38173f;
        }
        return "" + ((char) parsableByteArray.m32839H());
    }

    /* JADX INFO: renamed from: h */
    private static String m38175h(ParsableByteArray parsableByteArray, StringBuilder sb) {
        StringBuilder sb2 = new StringBuilder();
        boolean z2 = false;
        while (!z2) {
            int iM32858f = parsableByteArray.m32858f();
            String strM38174g = m38174g(parsableByteArray, sb);
            if (strM38174g == null) {
                return null;
            }
            if ("}".equals(strM38174g) || Word.TAGS_SPLITTER.equals(strM38174g)) {
                parsableByteArray.m32852U(iM32858f);
                z2 = true;
            } else {
                sb2.append(strM38174g);
            }
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: i */
    private static String m38176i(ParsableByteArray parsableByteArray, StringBuilder sb) {
        m38181n(parsableByteArray);
        if (parsableByteArray.m32854a() < 5 || !"::cue".equals(parsableByteArray.m32836E(5))) {
            return null;
        }
        int iM32858f = parsableByteArray.m32858f();
        String strM38174g = m38174g(parsableByteArray, sb);
        if (strM38174g == null) {
            return null;
        }
        if ("{".equals(strM38174g)) {
            parsableByteArray.m32852U(iM32858f);
            return "";
        }
        String strM38179l = "(".equals(strM38174g) ? m38179l(parsableByteArray) : null;
        if (")".equals(m38174g(parsableByteArray, sb))) {
            return strM38179l;
        }
        return null;
    }

    /* JADX INFO: renamed from: j */
    private static void m38177j(ParsableByteArray parsableByteArray, WebvttCssStyle webvttCssStyle, StringBuilder sb) {
        m38181n(parsableByteArray);
        String strM38173f = m38173f(parsableByteArray, sb);
        if (!"".equals(strM38173f) && StringUtils.PROCESS_POSTFIX_DELIMITER.equals(m38174g(parsableByteArray, sb))) {
            m38181n(parsableByteArray);
            String strM38175h = m38175h(parsableByteArray, sb);
            if (strM38175h == null || "".equals(strM38175h)) {
                return;
            }
            int iM32858f = parsableByteArray.m32858f();
            String strM38174g = m38174g(parsableByteArray, sb);
            if (!Word.TAGS_SPLITTER.equals(strM38174g)) {
                if (!"}".equals(strM38174g)) {
                    return;
                } else {
                    parsableByteArray.m32852U(iM32858f);
                }
            }
            if ("color".equals(strM38173f)) {
                webvttCssStyle.m38201q(ColorParser.m32678b(strM38175h));
                return;
            }
            if ("background-color".equals(strM38173f)) {
                webvttCssStyle.m38198n(ColorParser.m32678b(strM38175h));
                return;
            }
            boolean z2 = true;
            if ("ruby-position".equals(strM38173f)) {
                if ("over".equals(strM38175h)) {
                    webvttCssStyle.m38206v(1);
                    return;
                } else {
                    if ("under".equals(strM38175h)) {
                        webvttCssStyle.m38206v(2);
                        return;
                    }
                    return;
                }
            }
            if ("text-combine-upright".equals(strM38173f)) {
                if (!"all".equals(strM38175h) && !strM38175h.startsWith("digits")) {
                    z2 = false;
                }
                webvttCssStyle.m38200p(z2);
                return;
            }
            if ("text-decoration".equals(strM38173f)) {
                if (TtmlNode.UNDERLINE.equals(strM38175h)) {
                    webvttCssStyle.m38184A(true);
                    return;
                }
                return;
            }
            if ("font-family".equals(strM38173f)) {
                webvttCssStyle.m38202r(strM38175h);
                return;
            }
            if ("font-weight".equals(strM38173f)) {
                if (TtmlNode.BOLD.equals(strM38175h)) {
                    webvttCssStyle.m38199o(true);
                }
            } else if ("font-style".equals(strM38173f)) {
                if (TtmlNode.ITALIC.equals(strM38175h)) {
                    webvttCssStyle.m38205u(true);
                }
            } else if ("font-size".equals(strM38173f)) {
                m38172e(strM38175h, webvttCssStyle);
            }
        }
    }

    /* JADX INFO: renamed from: k */
    private static char m38178k(ParsableByteArray parsableByteArray, int i3) {
        return (char) parsableByteArray.m32857e()[i3];
    }

    /* JADX INFO: renamed from: l */
    private static String m38179l(ParsableByteArray parsableByteArray) {
        int iM32858f = parsableByteArray.m32858f();
        int iM32859g = parsableByteArray.m32859g();
        boolean z2 = false;
        while (iM32858f < iM32859g && !z2) {
            int i3 = iM32858f + 1;
            z2 = ((char) parsableByteArray.m32857e()[iM32858f]) == ')';
            iM32858f = i3;
        }
        return parsableByteArray.m32836E((iM32858f - 1) - parsableByteArray.m32858f()).trim();
    }

    /* JADX INFO: renamed from: m */
    static void m38180m(ParsableByteArray parsableByteArray) {
        while (!TextUtils.isEmpty(parsableByteArray.m32869s())) {
        }
    }

    /* JADX INFO: renamed from: n */
    static void m38181n(ParsableByteArray parsableByteArray) {
        while (true) {
            for (boolean z2 = true; parsableByteArray.m32854a() > 0 && z2; z2 = false) {
                if (!m38171c(parsableByteArray) && !m38170b(parsableByteArray)) {
                }
            }
            return;
        }
    }

    /* JADX INFO: renamed from: d */
    public List m38182d(ParsableByteArray parsableByteArray) {
        this.f45164b.setLength(0);
        int iM32858f = parsableByteArray.m32858f();
        m38180m(parsableByteArray);
        this.f45163a.m32850S(parsableByteArray.m32857e(), parsableByteArray.m32858f());
        this.f45163a.m32852U(iM32858f);
        ArrayList arrayList = new ArrayList();
        while (true) {
            String strM38176i = m38176i(this.f45163a, this.f45164b);
            if (strM38176i == null || !"{".equals(m38174g(this.f45163a, this.f45164b))) {
                return arrayList;
            }
            WebvttCssStyle webvttCssStyle = new WebvttCssStyle();
            m38169a(webvttCssStyle, strM38176i);
            String str = null;
            boolean z2 = false;
            while (!z2) {
                int iM32858f2 = this.f45163a.m32858f();
                String strM38174g = m38174g(this.f45163a, this.f45164b);
                boolean z3 = strM38174g == null || "}".equals(strM38174g);
                if (!z3) {
                    this.f45163a.m32852U(iM32858f2);
                    m38177j(this.f45163a, webvttCssStyle, this.f45164b);
                }
                str = strM38174g;
                z2 = z3;
            }
            if ("}".equals(str)) {
                arrayList.add(webvttCssStyle);
            }
        }
    }
}
