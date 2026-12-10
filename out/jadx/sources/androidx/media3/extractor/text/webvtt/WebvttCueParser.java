package androidx.media3.extractor.text.webvtt;

import android.graphics.Color;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.SpannedString;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import androidx.media3.common.text.Cue;
import androidx.media3.common.text.HorizontalTextInVerticalContextSpan;
import androidx.media3.common.text.RubySpan;
import androidx.media3.common.text.SpanUtil;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import com.json.C14170v8;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class WebvttCueParser {

    /* JADX INFO: renamed from: a */
    public static final Pattern f45185a = Pattern.compile("^(\\S+)\\s+-->\\s+(\\S+)(.*)?$");

    /* JADX INFO: renamed from: b */
    private static final Pattern f45186b = Pattern.compile("(\\S+?):(\\S+)");

    /* JADX INFO: renamed from: c */
    private static final Map f45187c;

    /* JADX INFO: renamed from: d */
    private static final Map f45188d;

    /* JADX INFO: Access modifiers changed from: private */
    static class Element {

        /* JADX INFO: renamed from: c */
        private static final Comparator f45189c = new Comparator() { // from class: androidx.media3.extractor.text.webvtt.a
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return WebvttCueParser.Element.m38238e((WebvttCueParser.Element) obj, (WebvttCueParser.Element) obj2);
            }
        };

        /* JADX INFO: renamed from: a */
        private final StartTag f45190a;

        /* JADX INFO: renamed from: b */
        private final int f45191b;

        private Element(StartTag startTag, int i3) {
            this.f45190a = startTag;
            this.f45191b = i3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: e */
        public static /* synthetic */ int m38238e(Element element, Element element2) {
            return Integer.compare(element.f45190a.f45193b, element2.f45190a.f45193b);
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    private static final class StartTag {

        /* JADX INFO: renamed from: a */
        public final String f45192a;

        /* JADX INFO: renamed from: b */
        public final int f45193b;

        /* JADX INFO: renamed from: c */
        public final String f45194c;

        /* JADX INFO: renamed from: d */
        public final Set f45195d;

        private StartTag(String str, int i3, String str2, Set set) {
            this.f45193b = i3;
            this.f45192a = str;
            this.f45194c = str2;
            this.f45195d = set;
        }

        /* JADX INFO: renamed from: a */
        public static StartTag m38239a(String str, int i3) {
            String str2;
            String strTrim = str.trim();
            Assertions.m32640a(!strTrim.isEmpty());
            int iIndexOf = strTrim.indexOf(" ");
            if (iIndexOf == -1) {
                str2 = "";
            } else {
                String strTrim2 = strTrim.substring(iIndexOf).trim();
                strTrim = strTrim.substring(0, iIndexOf);
                str2 = strTrim2;
            }
            String[] strArrM32977a1 = Util.m32977a1(strTrim, "\\.");
            String str3 = strArrM32977a1[0];
            HashSet hashSet = new HashSet();
            for (int i4 = 1; i4 < strArrM32977a1.length; i4++) {
                hashSet.add(strArrM32977a1[i4]);
            }
            return new StartTag(str3, i3, str2, hashSet);
        }

        /* JADX INFO: renamed from: b */
        public static StartTag m38240b() {
            return new StartTag("", 0, "", Collections.emptySet());
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    private static final class StyleMatch implements Comparable<StyleMatch> {

        /* JADX INFO: renamed from: b */
        public final int f45196b;

        /* JADX INFO: renamed from: c */
        public final WebvttCssStyle f45197c;

        public StyleMatch(int i3, WebvttCssStyle webvttCssStyle) {
            this.f45196b = i3;
            this.f45197c = webvttCssStyle;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(StyleMatch styleMatch) {
            return Integer.compare(this.f45196b, styleMatch.f45196b);
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    private static final class WebvttCueInfoBuilder {

        /* JADX INFO: renamed from: c */
        public CharSequence f45200c;

        /* JADX INFO: renamed from: a */
        public long f45198a = 0;

        /* JADX INFO: renamed from: b */
        public long f45199b = 0;

        /* JADX INFO: renamed from: d */
        public int f45201d = 2;

        /* JADX INFO: renamed from: e */
        public float f45202e = -3.4028235E38f;

        /* JADX INFO: renamed from: f */
        public int f45203f = 1;

        /* JADX INFO: renamed from: g */
        public int f45204g = 0;

        /* JADX INFO: renamed from: h */
        public float f45205h = -3.4028235E38f;

        /* JADX INFO: renamed from: i */
        public int f45206i = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: j */
        public float f45207j = 1.0f;

        /* JADX INFO: renamed from: k */
        public int f45208k = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: b */
        private static float m38242b(float f3, int i3) {
            if (f3 != -3.4028235E38f && i3 == 0 && (f3 < 0.0f || f3 > 1.0f)) {
                return 1.0f;
            }
            if (f3 != -3.4028235E38f) {
                return f3;
            }
            return i3 == 0 ? 1.0f : -3.4028235E38f;
        }

        /* JADX INFO: renamed from: c */
        private static Layout.Alignment m38243c(int i3) {
            if (i3 != 1) {
                if (i3 == 2) {
                    return Layout.Alignment.ALIGN_CENTER;
                }
                if (i3 != 3) {
                    if (i3 != 4) {
                        if (i3 != 5) {
                            Log.m32767i("WebvttCueParser", "Unknown textAlignment: " + i3);
                            return null;
                        }
                    }
                }
                return Layout.Alignment.ALIGN_OPPOSITE;
            }
            return Layout.Alignment.ALIGN_NORMAL;
        }

        /* JADX INFO: renamed from: d */
        private static float m38244d(int i3, float f3) {
            if (i3 == 0) {
                return 1.0f - f3;
            }
            if (i3 == 1) {
                return f3 <= 0.5f ? f3 * 2.0f : (1.0f - f3) * 2.0f;
            }
            if (i3 == 2) {
                return f3;
            }
            throw new IllegalStateException(String.valueOf(i3));
        }

        /* JADX INFO: renamed from: e */
        private static float m38245e(int i3) {
            if (i3 != 4) {
                return i3 != 5 ? 0.5f : 1.0f;
            }
            return 0.0f;
        }

        /* JADX INFO: renamed from: f */
        private static int m38246f(int i3) {
            if (i3 == 1) {
                return 0;
            }
            if (i3 == 3) {
                return 2;
            }
            if (i3 != 4) {
                return i3 != 5 ? 1 : 2;
            }
            return 0;
        }

        /* JADX INFO: renamed from: a */
        public WebvttCueInfo m38247a() {
            return new WebvttCueInfo(m38248g().m32617a(), this.f45198a, this.f45199b);
        }

        /* JADX INFO: renamed from: g */
        public Cue.Builder m38248g() {
            float fM38245e = this.f45205h;
            if (fM38245e == -3.4028235E38f) {
                fM38245e = m38245e(this.f45201d);
            }
            int iM38246f = this.f45206i;
            if (iM38246f == Integer.MIN_VALUE) {
                iM38246f = m38246f(this.f45201d);
            }
            Cue.Builder builderM32634r = new Cue.Builder().m32632p(m38243c(this.f45201d)).m32624h(m38242b(this.f45202e, this.f45203f), this.f45203f).m32625i(this.f45204g).m32627k(fM38245e).m32628l(iM38246f).m32630n(Math.min(this.f45207j, m38244d(iM38246f, fM38245e))).m32634r(this.f45208k);
            CharSequence charSequence = this.f45200c;
            if (charSequence != null) {
                builderM32634r.m32631o(charSequence);
            }
            return builderM32634r;
        }
    }

    static {
        HashMap map = new HashMap();
        map.put("white", Integer.valueOf(Color.rgb(255, 255, 255)));
        map.put("lime", Integer.valueOf(Color.rgb(0, 255, 0)));
        map.put("cyan", Integer.valueOf(Color.rgb(0, 255, 255)));
        map.put("red", Integer.valueOf(Color.rgb(255, 0, 0)));
        map.put("yellow", Integer.valueOf(Color.rgb(255, 255, 0)));
        map.put("magenta", Integer.valueOf(Color.rgb(255, 0, 255)));
        map.put("blue", Integer.valueOf(Color.rgb(0, 0, 255)));
        map.put("black", Integer.valueOf(Color.rgb(0, 0, 0)));
        f45187c = Collections.unmodifiableMap(map);
        HashMap map2 = new HashMap();
        map2.put("bg_white", Integer.valueOf(Color.rgb(255, 255, 255)));
        map2.put("bg_lime", Integer.valueOf(Color.rgb(0, 255, 0)));
        map2.put("bg_cyan", Integer.valueOf(Color.rgb(0, 255, 255)));
        map2.put("bg_red", Integer.valueOf(Color.rgb(255, 0, 0)));
        map2.put("bg_yellow", Integer.valueOf(Color.rgb(255, 255, 0)));
        map2.put("bg_magenta", Integer.valueOf(Color.rgb(255, 0, 255)));
        map2.put("bg_blue", Integer.valueOf(Color.rgb(0, 0, 255)));
        map2.put("bg_black", Integer.valueOf(Color.rgb(0, 0, 0)));
        f45188d = Collections.unmodifiableMap(map2);
    }

    /* JADX INFO: renamed from: a */
    private static void m38211a(SpannableStringBuilder spannableStringBuilder, Set set, int i3, int i4) {
        Iterator it = set.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            Map map = f45187c;
            if (map.containsKey(str)) {
                spannableStringBuilder.setSpan(new ForegroundColorSpan(((Integer) map.get(str)).intValue()), i3, i4, 33);
            } else {
                Map map2 = f45188d;
                if (map2.containsKey(str)) {
                    spannableStringBuilder.setSpan(new BackgroundColorSpan(((Integer) map2.get(str)).intValue()), i3, i4, 33);
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private static void m38212b(String str, SpannableStringBuilder spannableStringBuilder) {
        str.hashCode();
        switch (str) {
            case "gt":
                spannableStringBuilder.append('>');
                break;
            case "lt":
                spannableStringBuilder.append('<');
                break;
            case "amp":
                spannableStringBuilder.append('&');
                break;
            case "nbsp":
                spannableStringBuilder.append(' ');
                break;
            default:
                Log.m32767i("WebvttCueParser", "ignoring unsupported entity: '&" + str + ";'");
                break;
        }
    }

    /* JADX INFO: renamed from: c */
    private static void m38213c(SpannableStringBuilder spannableStringBuilder, String str, StartTag startTag, List list, List list2) {
        int iM38219i = m38219i(list2, str, startTag);
        ArrayList arrayList = new ArrayList(list.size());
        arrayList.addAll(list);
        Collections.sort(arrayList, Element.f45189c);
        int i3 = startTag.f45193b;
        int length = 0;
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            if ("rt".equals(((Element) arrayList.get(i4)).f45190a.f45192a)) {
                Element element = (Element) arrayList.get(i4);
                int iM38217g = m38217g(m38219i(list2, str, element.f45190a), iM38219i, 1);
                int i5 = element.f45190a.f45193b - length;
                int i6 = element.f45191b - length;
                CharSequence charSequenceSubSequence = spannableStringBuilder.subSequence(i5, i6);
                spannableStringBuilder.delete(i5, i6);
                spannableStringBuilder.setSpan(new RubySpan(charSequenceSubSequence.toString(), iM38217g), i3, i5, 33);
                length += charSequenceSubSequence.length();
                i3 = i5;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    private static void m38214d(String str, StartTag startTag, List list, SpannableStringBuilder spannableStringBuilder, List list2) {
        int i3 = startTag.f45193b;
        int length = spannableStringBuilder.length();
        String str2 = startTag.f45192a;
        str2.hashCode();
        switch (str2) {
            case "":
            case "v":
            case "lang":
                break;
            case "b":
                spannableStringBuilder.setSpan(new StyleSpan(1), i3, length, 33);
                break;
            case "c":
                m38211a(spannableStringBuilder, startTag.f45195d, i3, length);
                break;
            case "i":
                spannableStringBuilder.setSpan(new StyleSpan(2), i3, length, 33);
                break;
            case "u":
                spannableStringBuilder.setSpan(new UnderlineSpan(), i3, length, 33);
                break;
            case "ruby":
                m38213c(spannableStringBuilder, str, startTag, list, list2);
                break;
            default:
                return;
        }
        List listM38218h = m38218h(list2, str, startTag);
        for (int i4 = 0; i4 < listM38218h.size(); i4++) {
            m38215e(spannableStringBuilder, ((StyleMatch) listM38218h.get(i4)).f45197c, i3, length);
        }
    }

    /* JADX INFO: renamed from: e */
    private static void m38215e(SpannableStringBuilder spannableStringBuilder, WebvttCssStyle webvttCssStyle, int i3, int i4) {
        if (webvttCssStyle == null) {
            return;
        }
        if (webvttCssStyle.m38193i() != -1) {
            SpanUtil.m32639a(spannableStringBuilder, new StyleSpan(webvttCssStyle.m38193i()), i3, i4, 33);
        }
        if (webvttCssStyle.m38196l()) {
            spannableStringBuilder.setSpan(new StrikethroughSpan(), i3, i4, 33);
        }
        if (webvttCssStyle.m38197m()) {
            spannableStringBuilder.setSpan(new UnderlineSpan(), i3, i4, 33);
        }
        if (webvttCssStyle.m38195k()) {
            SpanUtil.m32639a(spannableStringBuilder, new ForegroundColorSpan(webvttCssStyle.m38187c()), i3, i4, 33);
        }
        if (webvttCssStyle.m38194j()) {
            SpanUtil.m32639a(spannableStringBuilder, new BackgroundColorSpan(webvttCssStyle.m38185a()), i3, i4, 33);
        }
        if (webvttCssStyle.m38188d() != null) {
            SpanUtil.m32639a(spannableStringBuilder, new TypefaceSpan(webvttCssStyle.m38188d()), i3, i4, 33);
        }
        int iM38190f = webvttCssStyle.m38190f();
        if (iM38190f == 1) {
            SpanUtil.m32639a(spannableStringBuilder, new AbsoluteSizeSpan((int) webvttCssStyle.m38189e(), true), i3, i4, 33);
        } else if (iM38190f == 2) {
            SpanUtil.m32639a(spannableStringBuilder, new RelativeSizeSpan(webvttCssStyle.m38189e()), i3, i4, 33);
        } else if (iM38190f == 3) {
            SpanUtil.m32639a(spannableStringBuilder, new RelativeSizeSpan(webvttCssStyle.m38189e() / 100.0f), i3, i4, 33);
        }
        if (webvttCssStyle.m38186b()) {
            spannableStringBuilder.setSpan(new HorizontalTextInVerticalContextSpan(), i3, i4, 33);
        }
    }

    /* JADX INFO: renamed from: f */
    private static int m38216f(String str, int i3) {
        int iIndexOf = str.indexOf(62, i3);
        return iIndexOf == -1 ? str.length() : iIndexOf + 1;
    }

    /* JADX INFO: renamed from: g */
    private static int m38217g(int i3, int i4, int i5) {
        if (i3 != -1) {
            return i3;
        }
        if (i4 != -1) {
            return i4;
        }
        if (i5 != -1) {
            return i5;
        }
        throw new IllegalArgumentException();
    }

    /* JADX INFO: renamed from: h */
    private static List m38218h(List list, String str, StartTag startTag) {
        ArrayList arrayList = new ArrayList();
        for (int i3 = 0; i3 < list.size(); i3++) {
            WebvttCssStyle webvttCssStyle = (WebvttCssStyle) list.get(i3);
            int iM38192h = webvttCssStyle.m38192h(str, startTag.f45192a, startTag.f45195d, startTag.f45194c);
            if (iM38192h > 0) {
                arrayList.add(new StyleMatch(iM38192h, webvttCssStyle));
            }
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    /* JADX INFO: renamed from: i */
    private static int m38219i(List list, String str, StartTag startTag) {
        List listM38218h = m38218h(list, str, startTag);
        for (int i3 = 0; i3 < listM38218h.size(); i3++) {
            WebvttCssStyle webvttCssStyle = ((StyleMatch) listM38218h.get(i3)).f45197c;
            if (webvttCssStyle.m38191g() != -1) {
                return webvttCssStyle.m38191g();
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: j */
    private static String m38220j(String str) {
        String strTrim = str.trim();
        Assertions.m32640a(!strTrim.isEmpty());
        return Util.m32980b1(strTrim, "[ \\.]")[0];
    }

    /* JADX INFO: renamed from: k */
    private static boolean m38221k(String str) {
        str.hashCode();
        switch (str) {
            case "b":
            case "c":
            case "i":
            case "u":
            case "v":
            case "rt":
            case "lang":
            case "ruby":
                return true;
            default:
                return false;
        }
    }

    /* JADX INFO: renamed from: l */
    public static Cue m38222l(CharSequence charSequence) {
        WebvttCueInfoBuilder webvttCueInfoBuilder = new WebvttCueInfoBuilder();
        webvttCueInfoBuilder.f45200c = charSequence;
        return webvttCueInfoBuilder.m38248g().m32617a();
    }

    /* JADX INFO: renamed from: m */
    public static WebvttCueInfo m38223m(ParsableByteArray parsableByteArray, List list) {
        String strM32869s = parsableByteArray.m32869s();
        if (strM32869s == null) {
            return null;
        }
        Pattern pattern = f45185a;
        Matcher matcher = pattern.matcher(strM32869s);
        if (matcher.matches()) {
            return m38224n(null, matcher, parsableByteArray, list);
        }
        String strM32869s2 = parsableByteArray.m32869s();
        if (strM32869s2 == null) {
            return null;
        }
        Matcher matcher2 = pattern.matcher(strM32869s2);
        if (matcher2.matches()) {
            return m38224n(strM32869s.trim(), matcher2, parsableByteArray, list);
        }
        return null;
    }

    /* JADX INFO: renamed from: n */
    private static WebvttCueInfo m38224n(String str, Matcher matcher, ParsableByteArray parsableByteArray, List list) {
        WebvttCueInfoBuilder webvttCueInfoBuilder = new WebvttCueInfoBuilder();
        try {
            webvttCueInfoBuilder.f45198a = WebvttParserUtil.m38254d((String) Assertions.m32644e(matcher.group(1)));
            webvttCueInfoBuilder.f45199b = WebvttParserUtil.m38254d((String) Assertions.m32644e(matcher.group(2)));
            m38226p((String) Assertions.m32644e(matcher.group(3)), webvttCueInfoBuilder);
            StringBuilder sb = new StringBuilder();
            String strM32869s = parsableByteArray.m32869s();
            while (!TextUtils.isEmpty(strM32869s)) {
                if (sb.length() > 0) {
                    sb.append("\n");
                }
                sb.append(strM32869s.trim());
                strM32869s = parsableByteArray.m32869s();
            }
            webvttCueInfoBuilder.f45200c = m38227q(str, sb.toString(), list);
            return webvttCueInfoBuilder.m38247a();
        } catch (NumberFormatException unused) {
            Log.m32767i("WebvttCueParser", "Skipping cue with bad header: " + matcher.group());
            return null;
        }
    }

    /* JADX INFO: renamed from: o */
    static Cue.Builder m38225o(String str) {
        WebvttCueInfoBuilder webvttCueInfoBuilder = new WebvttCueInfoBuilder();
        m38226p(str, webvttCueInfoBuilder);
        return webvttCueInfoBuilder.m38248g();
    }

    /* JADX INFO: renamed from: p */
    private static void m38226p(String str, WebvttCueInfoBuilder webvttCueInfoBuilder) {
        Matcher matcher = f45186b.matcher(str);
        while (matcher.find()) {
            String str2 = (String) Assertions.m32644e(matcher.group(1));
            String str3 = (String) Assertions.m32644e(matcher.group(2));
            try {
                if ("line".equals(str2)) {
                    m38229s(str3, webvttCueInfoBuilder);
                } else if ("align".equals(str2)) {
                    webvttCueInfoBuilder.f45201d = m38232v(str3);
                } else if (C14170v8.h.f104147L.equals(str2)) {
                    m38231u(str3, webvttCueInfoBuilder);
                } else if ("size".equals(str2)) {
                    webvttCueInfoBuilder.f45207j = WebvttParserUtil.m38253c(str3);
                } else if ("vertical".equals(str2)) {
                    webvttCueInfoBuilder.f45208k = m38233w(str3);
                } else {
                    Log.m32767i("WebvttCueParser", "Unknown cue setting " + str2 + StringUtils.PROCESS_POSTFIX_DELIMITER + str3);
                }
            } catch (NumberFormatException unused) {
                Log.m32767i("WebvttCueParser", "Skipping bad cue setting: " + matcher.group());
            }
        }
    }

    /* JADX INFO: renamed from: q */
    static SpannedString m38227q(String str, String str2, List list) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        ArrayDeque arrayDeque = new ArrayDeque();
        ArrayList arrayList = new ArrayList();
        int i3 = 0;
        while (i3 < str2.length()) {
            char cCharAt = str2.charAt(i3);
            if (cCharAt == '&') {
                i3++;
                int iIndexOf = str2.indexOf(59, i3);
                int iIndexOf2 = str2.indexOf(32, i3);
                if (iIndexOf == -1) {
                    iIndexOf = iIndexOf2;
                } else if (iIndexOf2 != -1) {
                    iIndexOf = Math.min(iIndexOf, iIndexOf2);
                }
                if (iIndexOf != -1) {
                    m38212b(str2.substring(i3, iIndexOf), spannableStringBuilder);
                    if (iIndexOf == iIndexOf2) {
                        spannableStringBuilder.append((CharSequence) " ");
                    }
                    i3 = iIndexOf + 1;
                } else {
                    spannableStringBuilder.append(cCharAt);
                }
            } else if (cCharAt != '<') {
                spannableStringBuilder.append(cCharAt);
                i3++;
            } else {
                int iM38216f = i3 + 1;
                if (iM38216f < str2.length()) {
                    boolean z2 = str2.charAt(iM38216f) == '/';
                    iM38216f = m38216f(str2, iM38216f);
                    int i4 = iM38216f - 2;
                    boolean z3 = str2.charAt(i4) == '/';
                    int i5 = i3 + (z2 ? 2 : 1);
                    if (!z3) {
                        i4 = iM38216f - 1;
                    }
                    String strSubstring = str2.substring(i5, i4);
                    if (!strSubstring.trim().isEmpty()) {
                        String strM38220j = m38220j(strSubstring);
                        if (m38221k(strM38220j)) {
                            if (z2) {
                                while (!arrayDeque.isEmpty()) {
                                    StartTag startTag = (StartTag) arrayDeque.pop();
                                    m38214d(str, startTag, arrayList, spannableStringBuilder, list);
                                    if (arrayDeque.isEmpty()) {
                                        arrayList.clear();
                                    } else {
                                        arrayList.add(new Element(startTag, spannableStringBuilder.length()));
                                    }
                                    if (startTag.f45192a.equals(strM38220j)) {
                                        break;
                                    }
                                }
                            } else if (!z3) {
                                arrayDeque.push(StartTag.m38239a(strSubstring, spannableStringBuilder.length()));
                            }
                        }
                    }
                }
                i3 = iM38216f;
            }
        }
        while (!arrayDeque.isEmpty()) {
            m38214d(str, (StartTag) arrayDeque.pop(), arrayList, spannableStringBuilder, list);
        }
        m38214d(str, StartTag.m38240b(), Collections.emptyList(), spannableStringBuilder, list);
        return SpannedString.valueOf(spannableStringBuilder);
    }

    /* JADX INFO: renamed from: r */
    private static int m38228r(String str) {
        str.hashCode();
        switch (str) {
            case "center":
            case "middle":
                return 1;
            case "end":
                return 2;
            case "start":
                return 0;
            default:
                Log.m32767i("WebvttCueParser", "Invalid anchor value: " + str);
                return Integer.MIN_VALUE;
        }
    }

    /* JADX INFO: renamed from: s */
    private static void m38229s(String str, WebvttCueInfoBuilder webvttCueInfoBuilder) {
        int iIndexOf = str.indexOf(44);
        if (iIndexOf != -1) {
            webvttCueInfoBuilder.f45204g = m38228r(str.substring(iIndexOf + 1));
            str = str.substring(0, iIndexOf);
        }
        if (str.endsWith("%")) {
            webvttCueInfoBuilder.f45202e = WebvttParserUtil.m38253c(str);
            webvttCueInfoBuilder.f45203f = 0;
        } else {
            webvttCueInfoBuilder.f45202e = Integer.parseInt(str);
            webvttCueInfoBuilder.f45203f = 1;
        }
    }

    /* JADX INFO: renamed from: t */
    private static int m38230t(String str) {
        str.hashCode();
        switch (str) {
            case "line-left":
            case "start":
                return 0;
            case "center":
            case "middle":
                return 1;
            case "line-right":
            case "end":
                return 2;
            default:
                Log.m32767i("WebvttCueParser", "Invalid anchor value: " + str);
                return Integer.MIN_VALUE;
        }
    }

    /* JADX INFO: renamed from: u */
    private static void m38231u(String str, WebvttCueInfoBuilder webvttCueInfoBuilder) {
        int iIndexOf = str.indexOf(44);
        if (iIndexOf != -1) {
            webvttCueInfoBuilder.f45206i = m38230t(str.substring(iIndexOf + 1));
            str = str.substring(0, iIndexOf);
        }
        webvttCueInfoBuilder.f45205h = WebvttParserUtil.m38253c(str);
    }

    /* JADX INFO: renamed from: v */
    private static int m38232v(String str) {
        str.hashCode();
        switch (str) {
            case "center":
            case "middle":
                return 2;
            case "end":
                return 3;
            case "left":
                return 4;
            case "right":
                return 5;
            case "start":
                return 1;
            default:
                Log.m32767i("WebvttCueParser", "Invalid alignment value: " + str);
                return 2;
        }
    }

    /* JADX INFO: renamed from: w */
    private static int m38233w(String str) {
        str.hashCode();
        if (str.equals("lr")) {
            return 2;
        }
        if (str.equals("rl")) {
            return 1;
        }
        Log.m32767i("WebvttCueParser", "Invalid 'vertical' value: " + str);
        return Integer.MIN_VALUE;
    }
}
