package com.google.android.exoplayer2.text.webvtt;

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
import com.google.android.exoplayer2.text.Cue;
import com.google.android.exoplayer2.text.span.HorizontalTextInVerticalContextSpan;
import com.google.android.exoplayer2.text.span.RubySpan;
import com.google.android.exoplayer2.text.span.SpanUtil;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;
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

/* JADX INFO: loaded from: classes13.dex */
@Deprecated
public final class WebvttCueParser {

    /* JADX INFO: renamed from: a */
    public static final Pattern f79177a = Pattern.compile("^(\\S+)\\s+-->\\s+(\\S+)(.*)?$");

    /* JADX INFO: renamed from: b */
    private static final Pattern f79178b = Pattern.compile("(\\S+?):(\\S+)");

    /* JADX INFO: renamed from: c */
    private static final Map f79179c;

    /* JADX INFO: renamed from: d */
    private static final Map f79180d;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes3.dex */
    static class Element {

        /* JADX INFO: renamed from: c */
        private static final Comparator f79181c = new Comparator() { // from class: com.google.android.exoplayer2.text.webvtt.a
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return WebvttCueParser.Element.m72573e((WebvttCueParser.Element) obj, (WebvttCueParser.Element) obj2);
            }
        };

        /* JADX INFO: renamed from: a */
        private final StartTag f79182a;

        /* JADX INFO: renamed from: b */
        private final int f79183b;

        private Element(StartTag startTag, int i3) {
            this.f79182a = startTag;
            this.f79183b = i3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: e */
        public static /* synthetic */ int m72573e(Element element, Element element2) {
            return Integer.compare(element.f79182a.f79185b, element2.f79182a.f79185b);
        }
    }

    private static final class StartTag {

        /* JADX INFO: renamed from: a */
        public final String f79184a;

        /* JADX INFO: renamed from: b */
        public final int f79185b;

        /* JADX INFO: renamed from: c */
        public final String f79186c;

        /* JADX INFO: renamed from: d */
        public final Set f79187d;

        private StartTag(String str, int i3, String str2, Set set) {
            this.f79185b = i3;
            this.f79184a = str;
            this.f79186c = str2;
            this.f79187d = set;
        }

        /* JADX INFO: renamed from: a */
        public static StartTag m72574a(String str, int i3) {
            String str2;
            String strTrim = str.trim();
            Assertions.m73582a(!strTrim.isEmpty());
            int iIndexOf = strTrim.indexOf(" ");
            if (iIndexOf == -1) {
                str2 = "";
            } else {
                String strTrim2 = strTrim.substring(iIndexOf).trim();
                strTrim = strTrim.substring(0, iIndexOf);
                str2 = strTrim2;
            }
            String[] strArrM73998U0 = Util.m73998U0(strTrim, "\\.");
            String str3 = strArrM73998U0[0];
            HashSet hashSet = new HashSet();
            for (int i4 = 1; i4 < strArrM73998U0.length; i4++) {
                hashSet.add(strArrM73998U0[i4]);
            }
            return new StartTag(str3, i3, str2, hashSet);
        }

        /* JADX INFO: renamed from: b */
        public static StartTag m72575b() {
            return new StartTag("", 0, "", Collections.emptySet());
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    private static final class StyleMatch implements Comparable<StyleMatch> {

        /* JADX INFO: renamed from: b */
        public final int f79188b;

        /* JADX INFO: renamed from: c */
        public final WebvttCssStyle f79189c;

        public StyleMatch(int i3, WebvttCssStyle webvttCssStyle) {
            this.f79188b = i3;
            this.f79189c = webvttCssStyle;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(StyleMatch styleMatch) {
            return Integer.compare(this.f79188b, styleMatch.f79188b);
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    private static final class WebvttCueInfoBuilder {

        /* JADX INFO: renamed from: c */
        public CharSequence f79192c;

        /* JADX INFO: renamed from: a */
        public long f79190a = 0;

        /* JADX INFO: renamed from: b */
        public long f79191b = 0;

        /* JADX INFO: renamed from: d */
        public int f79193d = 2;

        /* JADX INFO: renamed from: e */
        public float f79194e = -3.4028235E38f;

        /* JADX INFO: renamed from: f */
        public int f79195f = 1;

        /* JADX INFO: renamed from: g */
        public int f79196g = 0;

        /* JADX INFO: renamed from: h */
        public float f79197h = -3.4028235E38f;

        /* JADX INFO: renamed from: i */
        public int f79198i = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: j */
        public float f79199j = 1.0f;

        /* JADX INFO: renamed from: k */
        public int f79200k = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: b */
        private static float m72577b(float f3, int i3) {
            if (f3 != -3.4028235E38f && i3 == 0 && (f3 < 0.0f || f3 > 1.0f)) {
                return 1.0f;
            }
            if (f3 != -3.4028235E38f) {
                return f3;
            }
            return i3 == 0 ? 1.0f : -3.4028235E38f;
        }

        /* JADX INFO: renamed from: c */
        private static Layout.Alignment m72578c(int i3) {
            if (i3 != 1) {
                if (i3 == 2) {
                    return Layout.Alignment.ALIGN_CENTER;
                }
                if (i3 != 3) {
                    if (i3 != 4) {
                        if (i3 != 5) {
                            Log.m73742i("WebvttCueParser", "Unknown textAlignment: " + i3);
                            return null;
                        }
                    }
                }
                return Layout.Alignment.ALIGN_OPPOSITE;
            }
            return Layout.Alignment.ALIGN_NORMAL;
        }

        /* JADX INFO: renamed from: d */
        private static float m72579d(int i3, float f3) {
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
        private static float m72580e(int i3) {
            if (i3 != 4) {
                return i3 != 5 ? 0.5f : 1.0f;
            }
            return 0.0f;
        }

        /* JADX INFO: renamed from: f */
        private static int m72581f(int i3) {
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
        public WebvttCueInfo m72582a() {
            return new WebvttCueInfo(m72583g().m72209a(), this.f79190a, this.f79191b);
        }

        /* JADX INFO: renamed from: g */
        public Cue.Builder m72583g() {
            float fM72580e = this.f79197h;
            if (fM72580e == -3.4028235E38f) {
                fM72580e = m72580e(this.f79193d);
            }
            int iM72581f = this.f79198i;
            if (iM72581f == Integer.MIN_VALUE) {
                iM72581f = m72581f(this.f79193d);
            }
            Cue.Builder builderM72226r = new Cue.Builder().m72224p(m72578c(this.f79193d)).m72216h(m72577b(this.f79194e, this.f79195f), this.f79195f).m72217i(this.f79196g).m72219k(fM72580e).m72220l(iM72581f).m72222n(Math.min(this.f79199j, m72579d(iM72581f, fM72580e))).m72226r(this.f79200k);
            CharSequence charSequence = this.f79192c;
            if (charSequence != null) {
                builderM72226r.m72223o(charSequence);
            }
            return builderM72226r;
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
        f79179c = Collections.unmodifiableMap(map);
        HashMap map2 = new HashMap();
        map2.put("bg_white", Integer.valueOf(Color.rgb(255, 255, 255)));
        map2.put("bg_lime", Integer.valueOf(Color.rgb(0, 255, 0)));
        map2.put("bg_cyan", Integer.valueOf(Color.rgb(0, 255, 255)));
        map2.put("bg_red", Integer.valueOf(Color.rgb(255, 0, 0)));
        map2.put("bg_yellow", Integer.valueOf(Color.rgb(255, 255, 0)));
        map2.put("bg_magenta", Integer.valueOf(Color.rgb(255, 0, 255)));
        map2.put("bg_blue", Integer.valueOf(Color.rgb(0, 0, 255)));
        map2.put("bg_black", Integer.valueOf(Color.rgb(0, 0, 0)));
        f79180d = Collections.unmodifiableMap(map2);
    }

    /* JADX INFO: renamed from: a */
    private static void m72546a(SpannableStringBuilder spannableStringBuilder, Set set, int i3, int i4) {
        Iterator it = set.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            Map map = f79179c;
            if (map.containsKey(str)) {
                spannableStringBuilder.setSpan(new ForegroundColorSpan(((Integer) map.get(str)).intValue()), i3, i4, 33);
            } else {
                Map map2 = f79180d;
                if (map2.containsKey(str)) {
                    spannableStringBuilder.setSpan(new BackgroundColorSpan(((Integer) map2.get(str)).intValue()), i3, i4, 33);
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private static void m72547b(String str, SpannableStringBuilder spannableStringBuilder) {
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
                Log.m73742i("WebvttCueParser", "ignoring unsupported entity: '&" + str + ";'");
                break;
        }
    }

    /* JADX INFO: renamed from: c */
    private static void m72548c(SpannableStringBuilder spannableStringBuilder, String str, StartTag startTag, List list, List list2) {
        int iM72554i = m72554i(list2, str, startTag);
        ArrayList arrayList = new ArrayList(list.size());
        arrayList.addAll(list);
        Collections.sort(arrayList, Element.f79181c);
        int i3 = startTag.f79185b;
        int length = 0;
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            if ("rt".equals(((Element) arrayList.get(i4)).f79182a.f79184a)) {
                Element element = (Element) arrayList.get(i4);
                int iM72552g = m72552g(m72554i(list2, str, element.f79182a), iM72554i, 1);
                int i5 = element.f79182a.f79185b - length;
                int i6 = element.f79183b - length;
                CharSequence charSequenceSubSequence = spannableStringBuilder.subSequence(i5, i6);
                spannableStringBuilder.delete(i5, i6);
                spannableStringBuilder.setSpan(new RubySpan(charSequenceSubSequence.toString(), iM72552g), i3, i5, 33);
                length += charSequenceSubSequence.length();
                i3 = i5;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    private static void m72549d(String str, StartTag startTag, List list, SpannableStringBuilder spannableStringBuilder, List list2) {
        int i3 = startTag.f79185b;
        int length = spannableStringBuilder.length();
        String str2 = startTag.f79184a;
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
                m72546a(spannableStringBuilder, startTag.f79187d, i3, length);
                break;
            case "i":
                spannableStringBuilder.setSpan(new StyleSpan(2), i3, length, 33);
                break;
            case "u":
                spannableStringBuilder.setSpan(new UnderlineSpan(), i3, length, 33);
                break;
            case "ruby":
                m72548c(spannableStringBuilder, str, startTag, list, list2);
                break;
            default:
                return;
        }
        List listM72553h = m72553h(list2, str, startTag);
        for (int i4 = 0; i4 < listM72553h.size(); i4++) {
            m72550e(spannableStringBuilder, ((StyleMatch) listM72553h.get(i4)).f79189c, i3, length);
        }
    }

    /* JADX INFO: renamed from: e */
    private static void m72550e(SpannableStringBuilder spannableStringBuilder, WebvttCssStyle webvttCssStyle, int i3, int i4) {
        if (webvttCssStyle == null) {
            return;
        }
        if (webvttCssStyle.m72528i() != -1) {
            SpanUtil.m72387a(spannableStringBuilder, new StyleSpan(webvttCssStyle.m72528i()), i3, i4, 33);
        }
        if (webvttCssStyle.m72531l()) {
            spannableStringBuilder.setSpan(new StrikethroughSpan(), i3, i4, 33);
        }
        if (webvttCssStyle.m72532m()) {
            spannableStringBuilder.setSpan(new UnderlineSpan(), i3, i4, 33);
        }
        if (webvttCssStyle.m72530k()) {
            SpanUtil.m72387a(spannableStringBuilder, new ForegroundColorSpan(webvttCssStyle.m72522c()), i3, i4, 33);
        }
        if (webvttCssStyle.m72529j()) {
            SpanUtil.m72387a(spannableStringBuilder, new BackgroundColorSpan(webvttCssStyle.m72520a()), i3, i4, 33);
        }
        if (webvttCssStyle.m72523d() != null) {
            SpanUtil.m72387a(spannableStringBuilder, new TypefaceSpan(webvttCssStyle.m72523d()), i3, i4, 33);
        }
        int iM72525f = webvttCssStyle.m72525f();
        if (iM72525f == 1) {
            SpanUtil.m72387a(spannableStringBuilder, new AbsoluteSizeSpan((int) webvttCssStyle.m72524e(), true), i3, i4, 33);
        } else if (iM72525f == 2) {
            SpanUtil.m72387a(spannableStringBuilder, new RelativeSizeSpan(webvttCssStyle.m72524e()), i3, i4, 33);
        } else if (iM72525f == 3) {
            SpanUtil.m72387a(spannableStringBuilder, new RelativeSizeSpan(webvttCssStyle.m72524e() / 100.0f), i3, i4, 33);
        }
        if (webvttCssStyle.m72521b()) {
            spannableStringBuilder.setSpan(new HorizontalTextInVerticalContextSpan(), i3, i4, 33);
        }
    }

    /* JADX INFO: renamed from: f */
    private static int m72551f(String str, int i3) {
        int iIndexOf = str.indexOf(62, i3);
        return iIndexOf == -1 ? str.length() : iIndexOf + 1;
    }

    /* JADX INFO: renamed from: g */
    private static int m72552g(int i3, int i4, int i5) {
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
    private static List m72553h(List list, String str, StartTag startTag) {
        ArrayList arrayList = new ArrayList();
        for (int i3 = 0; i3 < list.size(); i3++) {
            WebvttCssStyle webvttCssStyle = (WebvttCssStyle) list.get(i3);
            int iM72527h = webvttCssStyle.m72527h(str, startTag.f79184a, startTag.f79187d, startTag.f79186c);
            if (iM72527h > 0) {
                arrayList.add(new StyleMatch(iM72527h, webvttCssStyle));
            }
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    /* JADX INFO: renamed from: i */
    private static int m72554i(List list, String str, StartTag startTag) {
        List listM72553h = m72553h(list, str, startTag);
        for (int i3 = 0; i3 < listM72553h.size(); i3++) {
            WebvttCssStyle webvttCssStyle = ((StyleMatch) listM72553h.get(i3)).f79189c;
            if (webvttCssStyle.m72526g() != -1) {
                return webvttCssStyle.m72526g();
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: j */
    private static String m72555j(String str) {
        String strTrim = str.trim();
        Assertions.m73582a(!strTrim.isEmpty());
        return Util.m74000V0(strTrim, "[ \\.]")[0];
    }

    /* JADX INFO: renamed from: k */
    private static boolean m72556k(String str) {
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
    static Cue m72557l(CharSequence charSequence) {
        WebvttCueInfoBuilder webvttCueInfoBuilder = new WebvttCueInfoBuilder();
        webvttCueInfoBuilder.f79192c = charSequence;
        return webvttCueInfoBuilder.m72583g().m72209a();
    }

    /* JADX INFO: renamed from: m */
    public static WebvttCueInfo m72558m(ParsableByteArray parsableByteArray, List list) {
        String strM73870s = parsableByteArray.m73870s();
        if (strM73870s == null) {
            return null;
        }
        Pattern pattern = f79177a;
        Matcher matcher = pattern.matcher(strM73870s);
        if (matcher.matches()) {
            return m72559n(null, matcher, parsableByteArray, list);
        }
        String strM73870s2 = parsableByteArray.m73870s();
        if (strM73870s2 == null) {
            return null;
        }
        Matcher matcher2 = pattern.matcher(strM73870s2);
        if (matcher2.matches()) {
            return m72559n(strM73870s.trim(), matcher2, parsableByteArray, list);
        }
        return null;
    }

    /* JADX INFO: renamed from: n */
    private static WebvttCueInfo m72559n(String str, Matcher matcher, ParsableByteArray parsableByteArray, List list) {
        WebvttCueInfoBuilder webvttCueInfoBuilder = new WebvttCueInfoBuilder();
        try {
            webvttCueInfoBuilder.f79190a = WebvttParserUtil.m72589d((String) Assertions.m73586e(matcher.group(1)));
            webvttCueInfoBuilder.f79191b = WebvttParserUtil.m72589d((String) Assertions.m73586e(matcher.group(2)));
            m72561p((String) Assertions.m73586e(matcher.group(3)), webvttCueInfoBuilder);
            StringBuilder sb = new StringBuilder();
            String strM73870s = parsableByteArray.m73870s();
            while (!TextUtils.isEmpty(strM73870s)) {
                if (sb.length() > 0) {
                    sb.append("\n");
                }
                sb.append(strM73870s.trim());
                strM73870s = parsableByteArray.m73870s();
            }
            webvttCueInfoBuilder.f79192c = m72562q(str, sb.toString(), list);
            return webvttCueInfoBuilder.m72582a();
        } catch (NumberFormatException unused) {
            Log.m73742i("WebvttCueParser", "Skipping cue with bad header: " + matcher.group());
            return null;
        }
    }

    /* JADX INFO: renamed from: o */
    static Cue.Builder m72560o(String str) {
        WebvttCueInfoBuilder webvttCueInfoBuilder = new WebvttCueInfoBuilder();
        m72561p(str, webvttCueInfoBuilder);
        return webvttCueInfoBuilder.m72583g();
    }

    /* JADX INFO: renamed from: p */
    private static void m72561p(String str, WebvttCueInfoBuilder webvttCueInfoBuilder) {
        Matcher matcher = f79178b.matcher(str);
        while (matcher.find()) {
            String str2 = (String) Assertions.m73586e(matcher.group(1));
            String str3 = (String) Assertions.m73586e(matcher.group(2));
            try {
                if ("line".equals(str2)) {
                    m72564s(str3, webvttCueInfoBuilder);
                } else if ("align".equals(str2)) {
                    webvttCueInfoBuilder.f79193d = m72567v(str3);
                } else if (C14170v8.h.f104147L.equals(str2)) {
                    m72566u(str3, webvttCueInfoBuilder);
                } else if ("size".equals(str2)) {
                    webvttCueInfoBuilder.f79199j = WebvttParserUtil.m72588c(str3);
                } else if ("vertical".equals(str2)) {
                    webvttCueInfoBuilder.f79200k = m72568w(str3);
                } else {
                    Log.m73742i("WebvttCueParser", "Unknown cue setting " + str2 + StringUtils.PROCESS_POSTFIX_DELIMITER + str3);
                }
            } catch (NumberFormatException unused) {
                Log.m73742i("WebvttCueParser", "Skipping bad cue setting: " + matcher.group());
            }
        }
    }

    /* JADX INFO: renamed from: q */
    static SpannedString m72562q(String str, String str2, List list) {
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
                    m72547b(str2.substring(i3, iIndexOf), spannableStringBuilder);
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
                int iM72551f = i3 + 1;
                if (iM72551f < str2.length()) {
                    boolean z2 = str2.charAt(iM72551f) == '/';
                    iM72551f = m72551f(str2, iM72551f);
                    int i4 = iM72551f - 2;
                    boolean z3 = str2.charAt(i4) == '/';
                    int i5 = i3 + (z2 ? 2 : 1);
                    if (!z3) {
                        i4 = iM72551f - 1;
                    }
                    String strSubstring = str2.substring(i5, i4);
                    if (!strSubstring.trim().isEmpty()) {
                        String strM72555j = m72555j(strSubstring);
                        if (m72556k(strM72555j)) {
                            if (z2) {
                                while (!arrayDeque.isEmpty()) {
                                    StartTag startTag = (StartTag) arrayDeque.pop();
                                    m72549d(str, startTag, arrayList, spannableStringBuilder, list);
                                    if (arrayDeque.isEmpty()) {
                                        arrayList.clear();
                                    } else {
                                        arrayList.add(new Element(startTag, spannableStringBuilder.length()));
                                    }
                                    if (startTag.f79184a.equals(strM72555j)) {
                                        break;
                                    }
                                }
                            } else if (!z3) {
                                arrayDeque.push(StartTag.m72574a(strSubstring, spannableStringBuilder.length()));
                            }
                        }
                    }
                }
                i3 = iM72551f;
            }
        }
        while (!arrayDeque.isEmpty()) {
            m72549d(str, (StartTag) arrayDeque.pop(), arrayList, spannableStringBuilder, list);
        }
        m72549d(str, StartTag.m72575b(), Collections.emptyList(), spannableStringBuilder, list);
        return SpannedString.valueOf(spannableStringBuilder);
    }

    /* JADX INFO: renamed from: r */
    private static int m72563r(String str) {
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
                Log.m73742i("WebvttCueParser", "Invalid anchor value: " + str);
                return Integer.MIN_VALUE;
        }
    }

    /* JADX INFO: renamed from: s */
    private static void m72564s(String str, WebvttCueInfoBuilder webvttCueInfoBuilder) {
        int iIndexOf = str.indexOf(44);
        if (iIndexOf != -1) {
            webvttCueInfoBuilder.f79196g = m72563r(str.substring(iIndexOf + 1));
            str = str.substring(0, iIndexOf);
        }
        if (str.endsWith("%")) {
            webvttCueInfoBuilder.f79194e = WebvttParserUtil.m72588c(str);
            webvttCueInfoBuilder.f79195f = 0;
        } else {
            webvttCueInfoBuilder.f79194e = Integer.parseInt(str);
            webvttCueInfoBuilder.f79195f = 1;
        }
    }

    /* JADX INFO: renamed from: t */
    private static int m72565t(String str) {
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
                Log.m73742i("WebvttCueParser", "Invalid anchor value: " + str);
                return Integer.MIN_VALUE;
        }
    }

    /* JADX INFO: renamed from: u */
    private static void m72566u(String str, WebvttCueInfoBuilder webvttCueInfoBuilder) {
        int iIndexOf = str.indexOf(44);
        if (iIndexOf != -1) {
            webvttCueInfoBuilder.f79198i = m72565t(str.substring(iIndexOf + 1));
            str = str.substring(0, iIndexOf);
        }
        webvttCueInfoBuilder.f79197h = WebvttParserUtil.m72588c(str);
    }

    /* JADX INFO: renamed from: v */
    private static int m72567v(String str) {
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
                Log.m73742i("WebvttCueParser", "Invalid alignment value: " + str);
                return 2;
        }
    }

    /* JADX INFO: renamed from: w */
    private static int m72568w(String str) {
        str.hashCode();
        if (str.equals("lr")) {
            return 2;
        }
        if (str.equals("rl")) {
            return 1;
        }
        Log.m73742i("WebvttCueParser", "Invalid 'vertical' value: " + str);
        return Integer.MIN_VALUE;
    }
}
