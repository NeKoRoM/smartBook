package com.applovin.impl;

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

/* JADX INFO: renamed from: com.applovin.impl.xr */
/* JADX INFO: loaded from: classes8.dex */
public abstract class AbstractC5290xr {

    /* JADX INFO: renamed from: a */
    public static final Pattern f60508a = Pattern.compile("^(\\S+)\\s+-->\\s+(\\S+)(.*)?$");

    /* JADX INFO: renamed from: b */
    private static final Pattern f60509b = Pattern.compile("(\\S+?):(\\S+)");

    /* JADX INFO: renamed from: c */
    private static final Map f60510c;

    /* JADX INFO: renamed from: d */
    private static final Map f60511d;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: com.applovin.impl.xr$b */
    /* JADX INFO: loaded from: classes3.dex */
    static class b {

        /* JADX INFO: renamed from: c */
        private static final Comparator f60512c = new Comparator() { // from class: com.applovin.impl.q90
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return AbstractC5290xr.b.m54023a((AbstractC5290xr.b) obj, (AbstractC5290xr.b) obj2);
            }
        };

        /* JADX INFO: renamed from: a */
        private final c f60513a;

        /* JADX INFO: renamed from: b */
        private final int f60514b;

        private b(c cVar, int i3) {
            this.f60513a = cVar;
            this.f60514b = i3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public static /* synthetic */ int m54023a(b bVar, b bVar2) {
            return Integer.compare(bVar.f60513a.f60516b, bVar2.f60513a.f60516b);
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.xr$c */
    private static final class c {

        /* JADX INFO: renamed from: a */
        public final String f60515a;

        /* JADX INFO: renamed from: b */
        public final int f60516b;

        /* JADX INFO: renamed from: c */
        public final String f60517c;

        /* JADX INFO: renamed from: d */
        public final Set f60518d;

        private c(String str, int i3, String str2, Set set) {
            this.f60516b = i3;
            this.f60515a = str;
            this.f60517c = str2;
            this.f60518d = set;
        }

        /* JADX INFO: renamed from: a */
        public static c m54028a() {
            return new c("", 0, "", Collections.emptySet());
        }

        /* JADX INFO: renamed from: a */
        public static c m54029a(String str, int i3) {
            String str2;
            String strTrim = str.trim();
            AbstractC4198b1.m46366a(!strTrim.isEmpty());
            int iIndexOf = strTrim.indexOf(" ");
            if (iIndexOf == -1) {
                str2 = "";
            } else {
                String strTrim2 = strTrim.substring(iIndexOf).trim();
                strTrim = strTrim.substring(0, iIndexOf);
                str2 = strTrim2;
            }
            String[] strArrM53956a = AbstractC5288xp.m53956a(strTrim, "\\.");
            String str3 = strArrM53956a[0];
            HashSet hashSet = new HashSet();
            for (int i4 = 1; i4 < strArrM53956a.length; i4++) {
                hashSet.add(strArrM53956a[i4]);
            }
            return new c(str3, i3, str2, hashSet);
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.xr$d */
    /* JADX INFO: loaded from: classes6.dex */
    private static final class d implements Comparable {

        /* JADX INFO: renamed from: a */
        public final int f60519a;

        /* JADX INFO: renamed from: b */
        public final C5216vr f60520b;

        public d(int i3, C5216vr c5216vr) {
            this.f60519a = i3;
            this.f60520b = c5216vr;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(d dVar) {
            return Integer.compare(this.f60519a, dVar.f60519a);
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.xr$e */
    /* JADX INFO: loaded from: classes13.dex */
    private static final class e {

        /* JADX INFO: renamed from: c */
        public CharSequence f60523c;

        /* JADX INFO: renamed from: a */
        public long f60521a = 0;

        /* JADX INFO: renamed from: b */
        public long f60522b = 0;

        /* JADX INFO: renamed from: d */
        public int f60524d = 2;

        /* JADX INFO: renamed from: e */
        public float f60525e = -3.4028235E38f;

        /* JADX INFO: renamed from: f */
        public int f60526f = 1;

        /* JADX INFO: renamed from: g */
        public int f60527g = 0;

        /* JADX INFO: renamed from: h */
        public float f60528h = -3.4028235E38f;

        /* JADX INFO: renamed from: i */
        public int f60529i = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: j */
        public float f60530j = 1.0f;

        /* JADX INFO: renamed from: k */
        public int f60531k = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: a */
        private static float m54031a(float f3, int i3) {
            if (f3 != -3.4028235E38f && i3 == 0 && (f3 < 0.0f || f3 > 1.0f)) {
                return 1.0f;
            }
            if (f3 != -3.4028235E38f) {
                return f3;
            }
            return i3 == 0 ? 1.0f : -3.4028235E38f;
        }

        /* JADX INFO: renamed from: a */
        private static float m54032a(int i3, float f3) {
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

        /* JADX INFO: renamed from: a */
        private static Layout.Alignment m54033a(int i3) {
            if (i3 != 1) {
                if (i3 == 2) {
                    return Layout.Alignment.ALIGN_CENTER;
                }
                if (i3 != 3) {
                    if (i3 != 4) {
                        if (i3 != 5) {
                            AbstractC4791oc.m50452d("WebvttCueParser", "Unknown textAlignment: " + i3);
                            return null;
                        }
                    }
                }
                return Layout.Alignment.ALIGN_OPPOSITE;
            }
            return Layout.Alignment.ALIGN_NORMAL;
        }

        /* JADX INFO: renamed from: b */
        private static float m54034b(int i3) {
            if (i3 != 4) {
                return i3 != 5 ? 0.5f : 1.0f;
            }
            return 0.0f;
        }

        /* JADX INFO: renamed from: c */
        private static int m54035c(int i3) {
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
        public C5253wr m54036a() {
            return new C5253wr(m54037b().m45781a(), this.f60521a, this.f60522b);
        }

        /* JADX INFO: renamed from: b */
        public C4124a5.b m54037b() {
            float fM54034b = this.f60528h;
            if (fM54034b == -3.4028235E38f) {
                fM54034b = m54034b(this.f60524d);
            }
            int iM54035c = this.f60529i;
            if (iM54035c == Integer.MIN_VALUE) {
                iM54035c = m54035c(this.f60524d);
            }
            C4124a5.b bVarM45789c = new C4124a5.b().m45786b(m54033a(this.f60524d)).m45776a(m54031a(this.f60525e, this.f60526f), this.f60526f).m45777a(this.f60527g).m45783b(fM54034b).m45785b(iM54035c).m45791d(Math.min(this.f60530j, m54032a(iM54035c, fM54034b))).m45789c(this.f60531k);
            CharSequence charSequence = this.f60523c;
            if (charSequence != null) {
                bVarM45789c.m45780a(charSequence);
            }
            return bVarM45789c;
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
        f60510c = Collections.unmodifiableMap(map);
        HashMap map2 = new HashMap();
        map2.put("bg_white", Integer.valueOf(Color.rgb(255, 255, 255)));
        map2.put("bg_lime", Integer.valueOf(Color.rgb(0, 255, 0)));
        map2.put("bg_cyan", Integer.valueOf(Color.rgb(0, 255, 255)));
        map2.put("bg_red", Integer.valueOf(Color.rgb(255, 0, 0)));
        map2.put("bg_yellow", Integer.valueOf(Color.rgb(255, 255, 0)));
        map2.put("bg_magenta", Integer.valueOf(Color.rgb(255, 0, 255)));
        map2.put("bg_blue", Integer.valueOf(Color.rgb(0, 0, 255)));
        map2.put("bg_black", Integer.valueOf(Color.rgb(0, 0, 0)));
        f60511d = Collections.unmodifiableMap(map2);
    }

    /* JADX INFO: renamed from: a */
    private static int m54000a(int i3, int i4, int i5) {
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

    /* JADX INFO: renamed from: a */
    private static int m54001a(String str, int i3) {
        int iIndexOf = str.indexOf(62, i3);
        return iIndexOf == -1 ? str.length() : iIndexOf + 1;
    }

    /* JADX INFO: renamed from: a */
    static SpannedString m54002a(String str, String str2, List list) {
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
                    m54011a(str2.substring(i3, iIndexOf), spannableStringBuilder);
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
                int iM54001a = i3 + 1;
                if (iM54001a < str2.length()) {
                    boolean z2 = str2.charAt(iM54001a) == '/';
                    iM54001a = m54001a(str2, iM54001a);
                    int i4 = iM54001a - 2;
                    boolean z3 = str2.charAt(i4) == '/';
                    int i5 = i3 + (z2 ? 2 : 1);
                    if (!z3) {
                        i4 = iM54001a - 1;
                    }
                    String strSubstring = str2.substring(i5, i4);
                    if (!strSubstring.trim().isEmpty()) {
                        String strM54006a = m54006a(strSubstring);
                        if (m54016b(strM54006a)) {
                            if (z2) {
                                while (!arrayDeque.isEmpty()) {
                                    c cVar = (c) arrayDeque.pop();
                                    m54012a(str, cVar, arrayList, spannableStringBuilder, list);
                                    if (arrayDeque.isEmpty()) {
                                        arrayList.clear();
                                    } else {
                                        arrayList.add(new b(cVar, spannableStringBuilder.length()));
                                    }
                                    if (cVar.f60515a.equals(strM54006a)) {
                                        break;
                                    }
                                }
                            } else if (!z3) {
                                arrayDeque.push(c.m54029a(strSubstring, spannableStringBuilder.length()));
                            }
                        }
                    }
                }
                i3 = iM54001a;
            }
        }
        while (!arrayDeque.isEmpty()) {
            m54012a(str, (c) arrayDeque.pop(), arrayList, spannableStringBuilder, list);
        }
        m54012a(str, c.m54028a(), Collections.emptyList(), spannableStringBuilder, list);
        return SpannedString.valueOf(spannableStringBuilder);
    }

    /* JADX INFO: renamed from: a */
    static C4124a5 m54003a(CharSequence charSequence) {
        e eVar = new e();
        eVar.f60523c = charSequence;
        return eVar.m54037b().m45781a();
    }

    /* JADX INFO: renamed from: a */
    public static C5253wr m54004a(C4177ah c4177ah, List list) {
        String strM46100l = c4177ah.m46100l();
        if (strM46100l == null) {
            return null;
        }
        Pattern pattern = f60508a;
        Matcher matcher = pattern.matcher(strM46100l);
        if (matcher.matches()) {
            return m54005a((String) null, matcher, c4177ah, list);
        }
        String strM46100l2 = c4177ah.m46100l();
        if (strM46100l2 == null) {
            return null;
        }
        Matcher matcher2 = pattern.matcher(strM46100l2);
        if (matcher2.matches()) {
            return m54005a(strM46100l.trim(), matcher2, c4177ah, list);
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    private static C5253wr m54005a(String str, Matcher matcher, C4177ah c4177ah, List list) {
        e eVar = new e();
        try {
            eVar.f60521a = AbstractC5364zr.m54548b((String) AbstractC4198b1.m46363a((Object) matcher.group(1)));
            eVar.f60522b = AbstractC5364zr.m54548b((String) AbstractC4198b1.m46363a((Object) matcher.group(2)));
            m54013a((String) AbstractC4198b1.m46363a((Object) matcher.group(3)), eVar);
            StringBuilder sb = new StringBuilder();
            String strM46100l = c4177ah.m46100l();
            while (!TextUtils.isEmpty(strM46100l)) {
                if (sb.length() > 0) {
                    sb.append("\n");
                }
                sb.append(strM46100l.trim());
                strM46100l = c4177ah.m46100l();
            }
            eVar.f60523c = m54002a(str, sb.toString(), list);
            return eVar.m54036a();
        } catch (NumberFormatException unused) {
            AbstractC4791oc.m50452d("WebvttCueParser", "Skipping cue with bad header: " + matcher.group());
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    private static String m54006a(String str) {
        String strTrim = str.trim();
        AbstractC4198b1.m46366a(!strTrim.isEmpty());
        return AbstractC5288xp.m53974b(strTrim, "[ \\.]")[0];
    }

    /* JADX INFO: renamed from: a */
    private static List m54007a(List list, String str, c cVar) {
        ArrayList arrayList = new ArrayList();
        for (int i3 = 0; i3 < list.size(); i3++) {
            C5216vr c5216vr = (C5216vr) list.get(i3);
            int iM53261a = c5216vr.m53261a(str, cVar.f60515a, cVar.f60518d, cVar.f60517c);
            if (iM53261a > 0) {
                arrayList.add(new d(iM53261a, c5216vr));
            }
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    private static void m54008a(SpannableStringBuilder spannableStringBuilder, C5216vr c5216vr, int i3, int i4) {
        if (c5216vr == null) {
            return;
        }
        if (c5216vr.m53282h() != -1) {
            AbstractC4836pk.m50699a(spannableStringBuilder, new StyleSpan(c5216vr.m53282h()), i3, i4, 33);
        }
        if (c5216vr.m53285k()) {
            spannableStringBuilder.setSpan(new StrikethroughSpan(), i3, i4, 33);
        }
        if (c5216vr.m53286l()) {
            spannableStringBuilder.setSpan(new UnderlineSpan(), i3, i4, 33);
        }
        if (c5216vr.m53284j()) {
            AbstractC4836pk.m50699a(spannableStringBuilder, new ForegroundColorSpan(c5216vr.m53271c()), i3, i4, 33);
        }
        if (c5216vr.m53283i()) {
            AbstractC4836pk.m50699a(spannableStringBuilder, new BackgroundColorSpan(c5216vr.m53260a()), i3, i4, 33);
        }
        if (c5216vr.m53277d() != null) {
            AbstractC4836pk.m50699a(spannableStringBuilder, new TypefaceSpan(c5216vr.m53277d()), i3, i4, 33);
        }
        int iM53280f = c5216vr.m53280f();
        if (iM53280f == 1) {
            AbstractC4836pk.m50699a(spannableStringBuilder, new AbsoluteSizeSpan((int) c5216vr.m53279e(), true), i3, i4, 33);
        } else if (iM53280f == 2) {
            AbstractC4836pk.m50699a(spannableStringBuilder, new RelativeSizeSpan(c5216vr.m53279e()), i3, i4, 33);
        } else if (iM53280f == 3) {
            AbstractC4836pk.m50699a(spannableStringBuilder, new RelativeSizeSpan(c5216vr.m53279e() / 100.0f), i3, i4, 33);
        }
        if (c5216vr.m53270b()) {
            spannableStringBuilder.setSpan(new C4789oa(), i3, i4, 33);
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m54009a(SpannableStringBuilder spannableStringBuilder, String str, c cVar, List list, List list2) {
        int iM54014b = m54014b(list2, str, cVar);
        ArrayList arrayList = new ArrayList(list.size());
        arrayList.addAll(list);
        Collections.sort(arrayList, b.f60512c);
        int i3 = cVar.f60516b;
        int length = 0;
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            if ("rt".equals(((b) arrayList.get(i4)).f60513a.f60515a)) {
                b bVar = (b) arrayList.get(i4);
                int iM54000a = m54000a(m54014b(list2, str, bVar.f60513a), iM54014b, 1);
                int i5 = bVar.f60513a.f60516b - length;
                int i6 = bVar.f60514b - length;
                CharSequence charSequenceSubSequence = spannableStringBuilder.subSequence(i5, i6);
                spannableStringBuilder.delete(i5, i6);
                spannableStringBuilder.setSpan(new C5355zi(charSequenceSubSequence.toString(), iM54000a), i3, i5, 33);
                length += charSequenceSubSequence.length();
                i3 = i5;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m54010a(SpannableStringBuilder spannableStringBuilder, Set set, int i3, int i4) {
        Iterator it = set.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            Map map = f60510c;
            if (map.containsKey(str)) {
                spannableStringBuilder.setSpan(new ForegroundColorSpan(((Integer) map.get(str)).intValue()), i3, i4, 33);
            } else {
                Map map2 = f60511d;
                if (map2.containsKey(str)) {
                    spannableStringBuilder.setSpan(new BackgroundColorSpan(((Integer) map2.get(str)).intValue()), i3, i4, 33);
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m54011a(String str, SpannableStringBuilder spannableStringBuilder) {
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
                AbstractC4791oc.m50452d("WebvttCueParser", "ignoring unsupported entity: '&" + str + ";'");
                break;
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m54012a(String str, c cVar, List list, SpannableStringBuilder spannableStringBuilder, List list2) {
        int i3 = cVar.f60516b;
        int length = spannableStringBuilder.length();
        String str2 = cVar.f60515a;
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
                m54010a(spannableStringBuilder, cVar.f60518d, i3, length);
                break;
            case "i":
                spannableStringBuilder.setSpan(new StyleSpan(2), i3, length, 33);
                break;
            case "u":
                spannableStringBuilder.setSpan(new UnderlineSpan(), i3, length, 33);
                break;
            case "ruby":
                m54009a(spannableStringBuilder, str, cVar, list, list2);
                break;
            default:
                return;
        }
        List listM54007a = m54007a(list2, str, cVar);
        for (int i4 = 0; i4 < listM54007a.size(); i4++) {
            m54008a(spannableStringBuilder, ((d) listM54007a.get(i4)).f60520b, i3, length);
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m54013a(String str, e eVar) {
        Matcher matcher = f60509b.matcher(str);
        while (matcher.find()) {
            String str2 = (String) AbstractC4198b1.m46363a((Object) matcher.group(1));
            String str3 = (String) AbstractC4198b1.m46363a((Object) matcher.group(2));
            try {
                if ("line".equals(str2)) {
                    m54015b(str3, eVar);
                } else if ("align".equals(str2)) {
                    eVar.f60524d = m54021f(str3);
                } else if (C14170v8.h.f104147L.equals(str2)) {
                    m54018c(str3, eVar);
                } else if ("size".equals(str2)) {
                    eVar.f60530j = AbstractC5364zr.m54546a(str3);
                } else if ("vertical".equals(str2)) {
                    eVar.f60531k = m54022g(str3);
                } else {
                    AbstractC4791oc.m50452d("WebvttCueParser", "Unknown cue setting " + str2 + StringUtils.PROCESS_POSTFIX_DELIMITER + str3);
                }
            } catch (NumberFormatException unused) {
                AbstractC4791oc.m50452d("WebvttCueParser", "Skipping bad cue setting: " + matcher.group());
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private static int m54014b(List list, String str, c cVar) {
        List listM54007a = m54007a(list, str, cVar);
        for (int i3 = 0; i3 < listM54007a.size(); i3++) {
            C5216vr c5216vr = ((d) listM54007a.get(i3)).f60520b;
            if (c5216vr.m53281g() != -1) {
                return c5216vr.m53281g();
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: b */
    private static void m54015b(String str, e eVar) {
        int iIndexOf = str.indexOf(44);
        if (iIndexOf != -1) {
            eVar.f60527g = m54019d(str.substring(iIndexOf + 1));
            str = str.substring(0, iIndexOf);
        }
        if (str.endsWith("%")) {
            eVar.f60525e = AbstractC5364zr.m54546a(str);
            eVar.f60526f = 0;
        } else {
            eVar.f60525e = Integer.parseInt(str);
            eVar.f60526f = 1;
        }
    }

    /* JADX INFO: renamed from: b */
    private static boolean m54016b(String str) {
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

    /* JADX INFO: renamed from: c */
    static C4124a5.b m54017c(String str) {
        e eVar = new e();
        m54013a(str, eVar);
        return eVar.m54037b();
    }

    /* JADX INFO: renamed from: c */
    private static void m54018c(String str, e eVar) {
        int iIndexOf = str.indexOf(44);
        if (iIndexOf != -1) {
            eVar.f60529i = m54020e(str.substring(iIndexOf + 1));
            str = str.substring(0, iIndexOf);
        }
        eVar.f60528h = AbstractC5364zr.m54546a(str);
    }

    /* JADX INFO: renamed from: d */
    private static int m54019d(String str) {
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
                AbstractC4791oc.m50452d("WebvttCueParser", "Invalid anchor value: " + str);
                return Integer.MIN_VALUE;
        }
    }

    /* JADX INFO: renamed from: e */
    private static int m54020e(String str) {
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
                AbstractC4791oc.m50452d("WebvttCueParser", "Invalid anchor value: " + str);
                return Integer.MIN_VALUE;
        }
    }

    /* JADX INFO: renamed from: f */
    private static int m54021f(String str) {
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
                AbstractC4791oc.m50452d("WebvttCueParser", "Invalid alignment value: " + str);
                return 2;
        }
    }

    /* JADX INFO: renamed from: g */
    private static int m54022g(String str) {
        str.hashCode();
        if (str.equals("lr")) {
            return 2;
        }
        if (str.equals("rl")) {
            return 1;
        }
        AbstractC4791oc.m50452d("WebvttCueParser", "Invalid 'vertical' value: " + str);
        return Integer.MIN_VALUE;
    }
}
