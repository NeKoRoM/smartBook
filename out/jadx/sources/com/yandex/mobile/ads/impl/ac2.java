package com.yandex.mobile.ads.impl;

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
import androidx.annotation.Nullable;
import com.json.C14170v8;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes2.dex */
public final class ac2 {

    /* JADX INFO: renamed from: a */
    public static final Pattern f149887a = Pattern.compile("^(\\S+)\\s+-->\\s+(\\S+)(.*)?$");

    /* JADX INFO: renamed from: b */
    private static final Pattern f149888b = Pattern.compile("(\\S+?):(\\S+)");

    /* JADX INFO: renamed from: c */
    private static final Map<String, Integer> f149889c;

    /* JADX INFO: renamed from: d */
    private static final Map<String, Integer> f149890d;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ac2$a */
    /* JADX INFO: loaded from: classes7.dex */
    static class C21259a {

        /* JADX INFO: renamed from: c */
        private static final Comparator<C21259a> f149891c = new Comparator() { // from class: com.yandex.mobile.ads.impl.jh2
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return ac2.C21259a.m133913a((ac2.C21259a) obj, (ac2.C21259a) obj2);
            }
        };

        /* JADX INFO: renamed from: a */
        private final C21260b f149892a;

        /* JADX INFO: renamed from: b */
        private final int f149893b;

        private C21259a(C21260b c21260b, int i3) {
            this.f149892a = c21260b;
            this.f149893b = i3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public static /* synthetic */ int m133913a(C21259a c21259a, C21259a c21259a2) {
            return Integer.compare(c21259a.f149892a.f149895b, c21259a2.f149892a.f149895b);
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ac2$b */
    /* JADX INFO: loaded from: classes8.dex */
    private static final class C21260b {

        /* JADX INFO: renamed from: a */
        public final String f149894a;

        /* JADX INFO: renamed from: b */
        public final int f149895b;

        /* JADX INFO: renamed from: c */
        public final String f149896c;

        /* JADX INFO: renamed from: d */
        public final Set<String> f149897d;

        private C21260b(String str, int i3, String str2, Set<String> set) {
            this.f149895b = i3;
            this.f149894a = str;
            this.f149896c = str2;
            this.f149897d = set;
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ac2$c */
    /* JADX INFO: loaded from: classes10.dex */
    private static final class C21261c implements Comparable<C21261c> {

        /* JADX INFO: renamed from: b */
        public final int f149898b;

        /* JADX INFO: renamed from: c */
        public final yb2 f149899c;

        public C21261c(int i3, yb2 yb2Var) {
            this.f149898b = i3;
            this.f149899c = yb2Var;
        }

        @Override // java.lang.Comparable
        public final int compareTo(C21261c c21261c) {
            return Integer.compare(this.f149898b, c21261c.f149898b);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ac2$d */
    /* JADX INFO: loaded from: classes8.dex */
    static final class C21262d {

        /* JADX INFO: renamed from: c */
        public CharSequence f149902c;

        /* JADX INFO: renamed from: a */
        public long f149900a = 0;

        /* JADX INFO: renamed from: b */
        public long f149901b = 0;

        /* JADX INFO: renamed from: d */
        public int f149903d = 2;

        /* JADX INFO: renamed from: e */
        public float f149904e = -3.4028235E38f;

        /* JADX INFO: renamed from: f */
        public int f149905f = 1;

        /* JADX INFO: renamed from: g */
        public int f149906g = 0;

        /* JADX INFO: renamed from: h */
        public float f149907h = -3.4028235E38f;

        /* JADX INFO: renamed from: i */
        public int f149908i = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: j */
        public float f149909j = 1.0f;

        /* JADX INFO: renamed from: k */
        public int f149910k = Integer.MIN_VALUE;

        /* JADX WARN: Code duplicated, block: B:20:0x0034  */
        /* JADX WARN: Code duplicated, block: B:21:0x0036  */
        /* JADX WARN: Code duplicated, block: B:29:0x0051  */
        /* JADX WARN: Code duplicated, block: B:31:0x0057  */
        /* JADX WARN: Code duplicated, block: B:43:0x0076  */
        /* JADX INFO: renamed from: a */
        public final C22460ss.a m133918a() {
            Layout.Alignment alignment;
            float f3 = this.f149907h;
            float f4 = -3.4028235E38f;
            if (f3 == -3.4028235E38f) {
                int i3 = this.f149903d;
                if (i3 != 4) {
                    f3 = i3 != 5 ? 0.5f : 1.0f;
                } else {
                    f3 = 0.0f;
                }
            }
            int i4 = this.f149908i;
            if (i4 == Integer.MIN_VALUE) {
                int i5 = this.f149903d;
                if (i5 == 1) {
                    i4 = 0;
                } else if (i5 == 3) {
                    i4 = 2;
                } else if (i5 == 4) {
                    i4 = 0;
                } else if (i5 != 5) {
                    i4 = 1;
                } else {
                    i4 = 2;
                }
            }
            C22460ss.a aVar = new C22460ss.a();
            int i6 = this.f149903d;
            if (i6 == 1) {
                alignment = Layout.Alignment.ALIGN_NORMAL;
            } else if (i6 == 2) {
                alignment = Layout.Alignment.ALIGN_CENTER;
            } else if (i6 == 3) {
                alignment = Layout.Alignment.ALIGN_OPPOSITE;
            } else if (i6 == 4) {
                alignment = Layout.Alignment.ALIGN_NORMAL;
            } else if (i6 != 5) {
                hn0.m137068a("Unknown textAlignment: ", i6, "WebvttCueParser");
                alignment = null;
            } else {
                alignment = Layout.Alignment.ALIGN_OPPOSITE;
            }
            C22460ss.a aVarM140857b = aVar.m140857b(alignment);
            float f5 = this.f149904e;
            int i7 = this.f149905f;
            if (f5 != -3.4028235E38f && i7 == 0 && (f5 < 0.0f || f5 > 1.0f)) {
                f4 = 1.0f;
            } else if (f5 != -3.4028235E38f) {
                f4 = f5;
            } else if (i7 == 0) {
                f4 = 1.0f;
            }
            C22460ss.a aVarM140856b = aVarM140857b.m140849a(i7, f4).m140848a(this.f149906g).m140855b(f3).m140856b(i4);
            float f6 = this.f149909j;
            if (i4 == 0) {
                f3 = 1.0f - f3;
            } else if (i4 == 1) {
                f3 = f3 <= 0.5f ? f3 * 2.0f : (1.0f - f3) * 2.0f;
            } else if (i4 != 2) {
                throw new IllegalStateException(String.valueOf(i4));
            }
            C22460ss.a aVarM140860c = aVarM140856b.m140862d(Math.min(f6, f3)).m140860c(this.f149910k);
            CharSequence charSequence = this.f149902c;
            if (charSequence != null) {
                aVarM140860c.m140851a(charSequence);
            }
            return aVarM140860c;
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
        f149889c = Collections.unmodifiableMap(map);
        HashMap map2 = new HashMap();
        map2.put("bg_white", Integer.valueOf(Color.rgb(255, 255, 255)));
        map2.put("bg_lime", Integer.valueOf(Color.rgb(0, 255, 0)));
        map2.put("bg_cyan", Integer.valueOf(Color.rgb(0, 255, 255)));
        map2.put("bg_red", Integer.valueOf(Color.rgb(255, 0, 0)));
        map2.put("bg_yellow", Integer.valueOf(Color.rgb(255, 255, 0)));
        map2.put("bg_magenta", Integer.valueOf(Color.rgb(255, 0, 255)));
        map2.put("bg_blue", Integer.valueOf(Color.rgb(0, 0, 255)));
        map2.put("bg_black", Integer.valueOf(Color.rgb(0, 0, 0)));
        f149890d = Collections.unmodifiableMap(map2);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:110:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:38:0x009a  */
    /* JADX INFO: renamed from: a */
    static SpannedString m133906a(@Nullable String str, String str2, List<yb2> list) {
        String str3;
        int i3 = -1;
        int i4 = 2;
        int i5 = 1;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        ArrayDeque arrayDeque = new ArrayDeque();
        ArrayList arrayList = new ArrayList();
        int i6 = 0;
        int i7 = 0;
        while (i7 < str2.length()) {
            char cCharAt = str2.charAt(i7);
            if (cCharAt == '&') {
                i7 += i5;
                int iIndexOf = str2.indexOf(59, i7);
                int iIndexOf2 = str2.indexOf(32, i7);
                if (iIndexOf == -1) {
                    iIndexOf = iIndexOf2;
                } else if (iIndexOf2 != -1) {
                    iIndexOf = Math.min(iIndexOf, iIndexOf2);
                }
                if (iIndexOf != -1) {
                    String strSubstring = str2.substring(i7, iIndexOf);
                    strSubstring.getClass();
                    switch (strSubstring) {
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
                            oo0.m139506d("WebvttCueParser", "ignoring unsupported entity: '&" + strSubstring + ";'");
                            break;
                    }
                    if (iIndexOf == iIndexOf2) {
                        spannableStringBuilder.append((CharSequence) " ");
                    }
                    i7 = iIndexOf + 1;
                } else {
                    spannableStringBuilder.append(cCharAt);
                }
                i3 = -1;
                i4 = 2;
                i5 = 1;
                i6 = 0;
            } else if (cCharAt != '<') {
                spannableStringBuilder.append(cCharAt);
                i7 += i5;
            } else {
                int length = i7 + 1;
                if (length < str2.length()) {
                    boolean z2 = str2.charAt(length) == '/';
                    int iIndexOf3 = str2.indexOf(62, length);
                    length = iIndexOf3 == i3 ? str2.length() : iIndexOf3 + i5;
                    int i8 = length - 2;
                    boolean z3 = str2.charAt(i8) == '/';
                    int i9 = i7 + (z2 ? 2 : 1);
                    if (!z3) {
                        i8 = length - 1;
                    }
                    String strSubstring2 = str2.substring(i9, i8);
                    if (!strSubstring2.trim().isEmpty()) {
                        String strTrim = strSubstring2.trim();
                        if (strTrim.isEmpty()) {
                            throw new IllegalArgumentException();
                        }
                        int i10 = u12.f159069a;
                        String str4 = strTrim.split("[ \\.]", i4)[i6];
                        str4.getClass();
                        switch (str4) {
                            case "b":
                            case "c":
                            case "i":
                            case "u":
                            case "v":
                            case "rt":
                            case "lang":
                            case "ruby":
                                if (!z2) {
                                    if (!z3) {
                                        int length2 = spannableStringBuilder.length();
                                        String strTrim2 = strSubstring2.trim();
                                        if (strTrim2.isEmpty()) {
                                            throw new IllegalArgumentException();
                                        }
                                        int iIndexOf4 = strTrim2.indexOf(" ");
                                        if (iIndexOf4 == -1) {
                                            str3 = "";
                                        } else {
                                            String strTrim3 = strTrim2.substring(iIndexOf4).trim();
                                            strTrim2 = strTrim2.substring(i6, iIndexOf4);
                                            str3 = strTrim3;
                                        }
                                        String[] strArrSplit = strTrim2.split("\\.", -1);
                                        String str5 = strArrSplit[i6];
                                        HashSet hashSet = new HashSet();
                                        for (int i11 = 1; i11 < strArrSplit.length; i11 += i5) {
                                            hashSet.add(strArrSplit[i11]);
                                        }
                                        arrayDeque.push(new C21260b(str5, length2, str3, hashSet));
                                    }
                                    break;
                                } else {
                                    while (!arrayDeque.isEmpty()) {
                                        C21260b c21260b = (C21260b) arrayDeque.pop();
                                        m133910a(spannableStringBuilder, c21260b, str, arrayList, list);
                                        if (arrayDeque.isEmpty()) {
                                            arrayList.clear();
                                        } else {
                                            arrayList.add(new C21259a(c21260b, spannableStringBuilder.length()));
                                        }
                                        if (c21260b.f149894a.equals(str4)) {
                                            break;
                                        }
                                    }
                                    break;
                                }
                            default:
                                i7 = length;
                                i3 = -1;
                                break;
                        }
                    }
                }
                i7 = length;
                i3 = -1;
            }
        }
        while (!arrayDeque.isEmpty()) {
            m133910a(spannableStringBuilder, (C21260b) arrayDeque.pop(), str, arrayList, list);
        }
        m133910a(spannableStringBuilder, new C21260b("", 0, "", Collections.emptySet()), str, Collections.emptyList(), list);
        return SpannedString.valueOf(spannableStringBuilder);
    }

    /* JADX INFO: renamed from: a */
    static C22460ss.a m133907a(String str) {
        C21262d c21262d = new C21262d();
        m133911a(str, c21262d);
        return c21262d.m133918a();
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public static zb2 m133908a(ca1 ca1Var, ArrayList arrayList) {
        String strM134772j = ca1Var.m134772j();
        if (strM134772j == null) {
            return null;
        }
        Pattern pattern = f149887a;
        Matcher matcher = pattern.matcher(strM134772j);
        if (matcher.matches()) {
            return m133909a(null, matcher, ca1Var, arrayList);
        }
        String strM134772j2 = ca1Var.m134772j();
        if (strM134772j2 == null) {
            return null;
        }
        Matcher matcher2 = pattern.matcher(strM134772j2);
        if (matcher2.matches()) {
            return m133909a(strM134772j.trim(), matcher2, ca1Var, arrayList);
        }
        return null;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    private static zb2 m133909a(@Nullable String str, Matcher matcher, ca1 ca1Var, ArrayList arrayList) {
        C21262d c21262d = new C21262d();
        try {
            String strGroup = matcher.group(1);
            strGroup.getClass();
            c21262d.f149900a = cc2.m134872a(strGroup);
            String strGroup2 = matcher.group(2);
            strGroup2.getClass();
            c21262d.f149901b = cc2.m134872a(strGroup2);
            String strGroup3 = matcher.group(3);
            strGroup3.getClass();
            m133911a(strGroup3, c21262d);
            StringBuilder sb = new StringBuilder();
            String strM134772j = ca1Var.m134772j();
            while (!TextUtils.isEmpty(strM134772j)) {
                if (sb.length() > 0) {
                    sb.append("\n");
                }
                sb.append(strM134772j.trim());
                strM134772j = ca1Var.m134772j();
            }
            c21262d.f149902c = m133906a(str, sb.toString(), arrayList);
            return new zb2(c21262d.m133918a().m140852a(), c21262d.f149900a, c21262d.f149901b);
        } catch (NumberFormatException unused) {
            oo0.m139506d("WebvttCueParser", "Skipping cue with bad header: " + matcher.group());
            return null;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:4:0x001c  */
    /* JADX INFO: renamed from: a */
    private static void m133910a(SpannableStringBuilder spannableStringBuilder, C21260b c21260b, @Nullable String str, List list, List list2) {
        int i3;
        int i4;
        ArrayList arrayList;
        int i5;
        List list3 = list2;
        int i6 = c21260b.f149895b;
        int length = spannableStringBuilder.length();
        String str2 = c21260b.f149894a;
        str2.getClass();
        switch (str2) {
            case "":
            case "v":
            case "lang":
                break;
            case "b":
                spannableStringBuilder.setSpan(new StyleSpan(1), i6, length, 33);
                break;
            case "c":
                for (String str3 : c21260b.f149897d) {
                    Map<String, Integer> map = f149889c;
                    if (map.containsKey(str3)) {
                        spannableStringBuilder.setSpan(new ForegroundColorSpan(map.get(str3).intValue()), i6, length, 33);
                    } else {
                        Map<String, Integer> map2 = f149890d;
                        if (map2.containsKey(str3)) {
                            spannableStringBuilder.setSpan(new BackgroundColorSpan(map2.get(str3).intValue()), i6, length, 33);
                        }
                    }
                }
                break;
            case "i":
                spannableStringBuilder.setSpan(new StyleSpan(2), i6, length, 33);
                break;
            case "u":
                spannableStringBuilder.setSpan(new UnderlineSpan(), i6, length, 33);
                break;
            case "ruby":
                ArrayList arrayList2 = new ArrayList();
                for (int i7 = 0; i7 < list2.size(); i7++) {
                    yb2 yb2Var = (yb2) list3.get(i7);
                    int iM143147a = yb2Var.m143147a(str, c21260b.f149894a, c21260b.f149897d, c21260b.f149896c);
                    if (iM143147a > 0) {
                        arrayList2.add(new C21261c(iM143147a, yb2Var));
                    }
                }
                Collections.sort(arrayList2);
                for (int i8 = 0; i8 < arrayList2.size() && ((C21261c) arrayList2.get(i8)).f149899c.m143164g() == -1; i8++) {
                }
                ArrayList arrayList3 = new ArrayList(list.size());
                arrayList3.addAll(list);
                Collections.sort(arrayList3, C21259a.f149891c);
                int i9 = c21260b.f149895b;
                int i10 = 0;
                int length2 = 0;
                while (i10 < arrayList3.size()) {
                    if ("rt".equals(((C21259a) arrayList3.get(i10)).f149892a.f149894a)) {
                        C21259a c21259a = (C21259a) arrayList3.get(i10);
                        C21260b c21260b2 = c21259a.f149892a;
                        ArrayList arrayList4 = new ArrayList();
                        int i11 = 0;
                        while (i11 < list2.size()) {
                            yb2 yb2Var2 = (yb2) list3.get(i11);
                            ArrayList arrayList5 = arrayList3;
                            int iM143147a2 = yb2Var2.m143147a(str, c21260b2.f149894a, c21260b2.f149897d, c21260b2.f149896c);
                            if (iM143147a2 > 0) {
                                arrayList4.add(new C21261c(iM143147a2, yb2Var2));
                            }
                            i11++;
                            list3 = list2;
                            arrayList3 = arrayList5;
                        }
                        arrayList = arrayList3;
                        Collections.sort(arrayList4);
                        for (int i12 = 0; i12 < arrayList4.size(); i12++) {
                            yb2 yb2Var3 = ((C21261c) arrayList4.get(i12)).f149899c;
                            if (yb2Var3.m143164g() != -1) {
                                yb2Var3.m143164g();
                                int i13 = c21259a.f149892a.f149895b - length2;
                                int i14 = c21259a.f149893b - length2;
                                CharSequence charSequenceSubSequence = spannableStringBuilder.subSequence(i13, i14);
                                spannableStringBuilder.delete(i13, i14);
                                charSequenceSubSequence.toString();
                                spannableStringBuilder.setSpan(new km1(), i9, i13, 33);
                                length2 += charSequenceSubSequence.length();
                                i9 = i13;
                                i5 = 1;
                            }
                        }
                        int i15 = c21259a.f149892a.f149895b - length2;
                        int i16 = c21259a.f149893b - length2;
                        CharSequence charSequenceSubSequence2 = spannableStringBuilder.subSequence(i15, i16);
                        spannableStringBuilder.delete(i15, i16);
                        charSequenceSubSequence2.toString();
                        spannableStringBuilder.setSpan(new km1(), i9, i15, 33);
                        length2 += charSequenceSubSequence2.length();
                        i9 = i15;
                        i5 = 1;
                    } else {
                        arrayList = arrayList3;
                        i5 = 1;
                    }
                    i10 += i5;
                    list3 = list2;
                    arrayList3 = arrayList;
                }
                break;
            default:
                return;
        }
        ArrayList arrayList6 = new ArrayList();
        for (int i17 = 0; i17 < list2.size(); i17++) {
            yb2 yb2Var4 = (yb2) list2.get(i17);
            int iM143147a3 = yb2Var4.m143147a(str, c21260b.f149894a, c21260b.f149897d, c21260b.f149896c);
            if (iM143147a3 > 0) {
                arrayList6.add(new C21261c(iM143147a3, yb2Var4));
            }
        }
        Collections.sort(arrayList6);
        for (int i18 = 0; i18 < arrayList6.size(); i18 += i4) {
            yb2 yb2Var5 = ((C21261c) arrayList6.get(i18)).f149899c;
            if (yb2Var5 == null) {
                i4 = 1;
            } else {
                if (yb2Var5.m143165h() != -1) {
                    su1.m140878a(spannableStringBuilder, new StyleSpan(yb2Var5.m143165h()), i6, length);
                }
                if (yb2Var5.m143168k()) {
                    i3 = 33;
                    spannableStringBuilder.setSpan(new StrikethroughSpan(), i6, length, 33);
                } else {
                    i3 = 33;
                }
                if (yb2Var5.m143169l()) {
                    spannableStringBuilder.setSpan(new UnderlineSpan(), i6, length, i3);
                }
                if (yb2Var5.m143167j()) {
                    su1.m140878a(spannableStringBuilder, new ForegroundColorSpan(yb2Var5.m143156c()), i6, length);
                }
                if (yb2Var5.m143166i()) {
                    su1.m140878a(spannableStringBuilder, new BackgroundColorSpan(yb2Var5.m143146a()), i6, length);
                }
                if (yb2Var5.m143159d() != null) {
                    su1.m140878a(spannableStringBuilder, new TypefaceSpan(yb2Var5.m143159d()), i6, length);
                }
                int iM143163f = yb2Var5.m143163f();
                if (iM143163f != 1) {
                    if (iM143163f == 2) {
                        su1.m140878a(spannableStringBuilder, new RelativeSizeSpan(yb2Var5.m143162e()), i6, length);
                    } else if (iM143163f == 3) {
                        su1.m140878a(spannableStringBuilder, new RelativeSizeSpan(yb2Var5.m143162e() / 100.0f), i6, length);
                    }
                    i4 = 1;
                } else {
                    i4 = 1;
                    su1.m140878a(spannableStringBuilder, new AbsoluteSizeSpan((int) yb2Var5.m143162e(), true), i6, length);
                }
                if (yb2Var5.m143155b()) {
                    spannableStringBuilder.setSpan(new vb0(), i6, length, 33);
                }
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:13:0x0047  */
    /* JADX WARN: Code duplicated, block: B:78:0x00fc  */
    /* JADX INFO: renamed from: a */
    private static void m133911a(String str, C21262d c21262d) {
        int i3;
        int i4;
        int i5;
        Matcher matcher = f149888b.matcher(str);
        while (matcher.find()) {
            String strGroup = matcher.group(1);
            strGroup.getClass();
            String strGroup2 = matcher.group(2);
            strGroup2.getClass();
            try {
                if ("line".equals(strGroup)) {
                    m133912b(strGroup2, c21262d);
                } else if ("align".equals(strGroup)) {
                    switch (strGroup2) {
                        case "center":
                        case "middle":
                            i3 = 2;
                            break;
                        case "end":
                            i3 = 3;
                            break;
                        case "left":
                            i3 = 4;
                            break;
                        case "right":
                            i3 = 5;
                            break;
                        case "start":
                            i3 = 1;
                            break;
                        default:
                            oo0.m139506d("WebvttCueParser", "Invalid alignment value: ".concat(strGroup2));
                            i3 = 2;
                            break;
                    }
                    c21262d.f149903d = i3;
                } else {
                    if (C14170v8.h.f104147L.equals(strGroup)) {
                        int iIndexOf = strGroup2.indexOf(44);
                        if (iIndexOf != r9) {
                            String strSubstring = strGroup2.substring(iIndexOf + 1);
                            strSubstring.getClass();
                            switch (strSubstring) {
                                case "line-left":
                                case "start":
                                    i5 = 0;
                                    break;
                                case "center":
                                case "middle":
                                    i5 = 1;
                                    break;
                                case "line-right":
                                case "end":
                                    i5 = 2;
                                    break;
                                default:
                                    oo0.m139506d("WebvttCueParser", "Invalid anchor value: ".concat(strSubstring));
                                    i5 = Integer.MIN_VALUE;
                                    break;
                            }
                            c21262d.f149908i = i5;
                            strGroup2 = strGroup2.substring(0, iIndexOf);
                        }
                        int i6 = cc2.f150934a;
                        if (!strGroup2.endsWith("%")) {
                            throw new NumberFormatException("Percentages must end with %");
                        }
                        c21262d.f149907h = Float.parseFloat(strGroup2.substring(0, strGroup2.length() - 1)) / 100.0f;
                    } else if ("size".equals(strGroup)) {
                        int i7 = cc2.f150934a;
                        if (!strGroup2.endsWith("%")) {
                            throw new NumberFormatException("Percentages must end with %");
                        }
                        c21262d.f149909j = Float.parseFloat(strGroup2.substring(0, strGroup2.length() - 1)) / 100.0f;
                    } else if ("vertical".equals(strGroup)) {
                        if (strGroup2.equals("lr")) {
                            i4 = 2;
                        } else if (strGroup2.equals("rl")) {
                            i4 = 1;
                        } else {
                            oo0.m139506d("WebvttCueParser", "Invalid 'vertical' value: ".concat(strGroup2));
                            i4 = Integer.MIN_VALUE;
                        }
                        c21262d.f149910k = i4;
                    } else {
                        oo0.m139506d("WebvttCueParser", "Unknown cue setting " + strGroup + StringUtils.PROCESS_POSTFIX_DELIMITER + strGroup2);
                    }
                }
            } catch (NumberFormatException unused) {
                oo0.m139506d("WebvttCueParser", "Skipping bad cue setting: " + matcher.group());
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private static void m133912b(String str, C21262d c21262d) {
        int i3 = 2;
        int iIndexOf = str.indexOf(44);
        if (iIndexOf != -1) {
            String strSubstring = str.substring(iIndexOf + 1);
            strSubstring.getClass();
            switch (strSubstring) {
                case "center":
                case "middle":
                    i3 = 1;
                    break;
                case "end":
                    break;
                case "start":
                    i3 = 0;
                    break;
                default:
                    oo0.m139506d("WebvttCueParser", "Invalid anchor value: ".concat(strSubstring));
                    i3 = Integer.MIN_VALUE;
                    break;
            }
            c21262d.f149906g = i3;
            str = str.substring(0, iIndexOf);
        }
        if (!str.endsWith("%")) {
            c21262d.f149904e = Integer.parseInt(str);
            c21262d.f149905f = 1;
            return;
        }
        int i4 = cc2.f150934a;
        if (!str.endsWith("%")) {
            throw new NumberFormatException("Percentages must end with %");
        }
        c21262d.f149904e = Float.parseFloat(str.substring(0, str.length() - 1)) / 100.0f;
        c21262d.f149905f = 0;
    }
}
