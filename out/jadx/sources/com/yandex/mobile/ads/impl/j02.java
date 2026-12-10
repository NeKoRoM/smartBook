package com.yandex.mobile.ads.impl;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.SpannableStringBuilder;
import android.util.Base64;
import android.util.Pair;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;

/* JADX INFO: loaded from: classes8.dex */
final class j02 {

    /* JADX INFO: renamed from: a */
    @Nullable
    public final String f153989a;

    /* JADX INFO: renamed from: b */
    @Nullable
    public final String f153990b;

    /* JADX INFO: renamed from: c */
    public final boolean f153991c;

    /* JADX INFO: renamed from: d */
    public final long f153992d;

    /* JADX INFO: renamed from: e */
    public final long f153993e;

    /* JADX INFO: renamed from: f */
    @Nullable
    public final m02 f153994f;

    /* JADX INFO: renamed from: g */
    @Nullable
    private final String[] f153995g;

    /* JADX INFO: renamed from: h */
    public final String f153996h;

    /* JADX INFO: renamed from: i */
    @Nullable
    public final String f153997i;

    /* JADX INFO: renamed from: j */
    @Nullable
    public final j02 f153998j;

    /* JADX INFO: renamed from: k */
    private final HashMap<String, Integer> f153999k;

    /* JADX INFO: renamed from: l */
    private final HashMap<String, Integer> f154000l;

    /* JADX INFO: renamed from: m */
    private ArrayList f154001m;

    private j02(@Nullable String str, @Nullable String str2, long j3, long j4, @Nullable m02 m02Var, @Nullable String[] strArr, String str3, @Nullable String str4, @Nullable j02 j02Var) {
        this.f153989a = str;
        this.f153990b = str2;
        this.f153997i = str4;
        this.f153994f = m02Var;
        this.f153995g = strArr;
        this.f153991c = str2 != null;
        this.f153992d = j3;
        this.f153993e = j4;
        this.f153996h = (String) C21988le.m138527a(str3);
        this.f153998j = j02Var;
        this.f153999k = new HashMap<>();
        this.f154000l = new HashMap<>();
    }

    /* JADX INFO: renamed from: a */
    private static SpannableStringBuilder m137633a(String str, TreeMap treeMap) {
        if (!treeMap.containsKey(str)) {
            C22460ss.a aVar = new C22460ss.a();
            aVar.m140851a(new SpannableStringBuilder());
            treeMap.put(str, aVar);
        }
        CharSequence charSequenceM140863d = ((C22460ss.a) treeMap.get(str)).m140863d();
        charSequenceM140863d.getClass();
        return (SpannableStringBuilder) charSequenceM140863d;
    }

    /* JADX INFO: renamed from: a */
    public static j02 m137634a(String str) {
        return new j02(null, str.replaceAll("\r\n", "\n").replaceAll(" *\n *", "\n").replaceAll("\n", " ").replaceAll("[ \t\\x0B\f\r]+", " "), C16907C.TIME_UNSET, C16907C.TIME_UNSET, null, null, "", null, null);
    }

    /* JADX INFO: renamed from: a */
    public static j02 m137635a(@Nullable String str, long j3, long j4, @Nullable m02 m02Var, @Nullable String[] strArr, String str2, @Nullable String str3, @Nullable j02 j02Var) {
        return new j02(str, null, j3, j4, m02Var, strArr, str2, str3, j02Var);
    }

    /* JADX INFO: renamed from: a */
    private void m137636a(long j3, String str, ArrayList arrayList) {
        if (!"".equals(this.f153996h)) {
            str = this.f153996h;
        }
        if (m137644a(j3) && TtmlNode.TAG_DIV.equals(this.f153989a) && this.f153997i != null) {
            arrayList.add(new Pair(str, this.f153997i));
            return;
        }
        for (int i3 = 0; i3 < m137640a(); i3++) {
            m137641a(i3).m137636a(j3, str, arrayList);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m137637a(long j3, Map map, Map map2, String str, TreeMap treeMap) {
        if (m137644a(j3)) {
            String str2 = "".equals(this.f153996h) ? str : this.f153996h;
            for (Map.Entry<String, Integer> entry : this.f154000l.entrySet()) {
                String key = entry.getKey();
                int iIntValue = this.f153999k.containsKey(key) ? this.f153999k.get(key).intValue() : 0;
                int iIntValue2 = entry.getValue().intValue();
                if (iIntValue != iIntValue2) {
                    C22460ss.a aVar = (C22460ss.a) treeMap.get(key);
                    aVar.getClass();
                    k02 k02Var = (k02) map2.get(str2);
                    k02Var.getClass();
                    int i3 = k02Var.f154366j;
                    m02 m02VarM138352a = l02.m138352a(this.f153994f, this.f153995g, map);
                    SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) aVar.m140863d();
                    if (spannableStringBuilder == null) {
                        spannableStringBuilder = new SpannableStringBuilder();
                        aVar.m140851a(spannableStringBuilder);
                    }
                    SpannableStringBuilder spannableStringBuilder2 = spannableStringBuilder;
                    if (m02VarM138352a != null) {
                        l02.m138353a(spannableStringBuilder2, iIntValue, iIntValue2, m02VarM138352a, this.f153998j, map, i3);
                        if (TtmlNode.TAG_P.equals(this.f153989a)) {
                            if (m02VarM138352a.m138733j() != Float.MAX_VALUE) {
                                aVar.m140861c((m02VarM138352a.m138733j() * (-90.0f)) / 100.0f);
                            }
                            if (m02VarM138352a.m138735l() != null) {
                                aVar.m140857b(m02VarM138352a.m138735l());
                            }
                            if (m02VarM138352a.m138730g() != null) {
                                aVar.m140853a(m02VarM138352a.m138730g());
                            }
                        }
                    }
                }
            }
            for (int i4 = 0; i4 < m137640a(); i4++) {
                m137641a(i4).m137637a(j3, map, map2, str2, treeMap);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m137638a(long j3, boolean z2, String str, TreeMap treeMap) {
        this.f153999k.clear();
        this.f154000l.clear();
        if (TtmlNode.TAG_METADATA.equals(this.f153989a)) {
            return;
        }
        if (!"".equals(this.f153996h)) {
            str = this.f153996h;
        }
        if (this.f153991c && z2) {
            SpannableStringBuilder spannableStringBuilderM137633a = m137633a(str, treeMap);
            String str2 = this.f153990b;
            str2.getClass();
            spannableStringBuilderM137633a.append((CharSequence) str2);
            return;
        }
        if (TtmlNode.TAG_BR.equals(this.f153989a) && z2) {
            m137633a(str, treeMap).append('\n');
            return;
        }
        if (m137644a(j3)) {
            for (Map.Entry entry : treeMap.entrySet()) {
                HashMap<String, Integer> map = this.f153999k;
                String str3 = (String) entry.getKey();
                CharSequence charSequenceM140863d = ((C22460ss.a) entry.getValue()).m140863d();
                charSequenceM140863d.getClass();
                map.put(str3, Integer.valueOf(charSequenceM140863d.length()));
            }
            boolean zEquals = TtmlNode.TAG_P.equals(this.f153989a);
            for (int i3 = 0; i3 < m137640a(); i3++) {
                m137641a(i3).m137638a(j3, z2 || zEquals, str, treeMap);
            }
            if (zEquals) {
                SpannableStringBuilder spannableStringBuilderM137633a2 = m137633a(str, treeMap);
                int length = spannableStringBuilderM137633a2.length() - 1;
                while (length >= 0 && spannableStringBuilderM137633a2.charAt(length) == ' ') {
                    length--;
                }
                if (length >= 0 && spannableStringBuilderM137633a2.charAt(length) != '\n') {
                    spannableStringBuilderM137633a2.append('\n');
                }
            }
            for (Map.Entry entry2 : treeMap.entrySet()) {
                HashMap<String, Integer> map2 = this.f154000l;
                String str4 = (String) entry2.getKey();
                CharSequence charSequenceM140863d2 = ((C22460ss.a) entry2.getValue()).m140863d();
                charSequenceM140863d2.getClass();
                map2.put(str4, Integer.valueOf(charSequenceM140863d2.length()));
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m137639a(TreeSet<Long> treeSet, boolean z2) {
        boolean zEquals = TtmlNode.TAG_P.equals(this.f153989a);
        boolean zEquals2 = TtmlNode.TAG_DIV.equals(this.f153989a);
        if (z2 || zEquals || (zEquals2 && this.f153997i != null)) {
            long j3 = this.f153992d;
            if (j3 != C16907C.TIME_UNSET) {
                treeSet.add(Long.valueOf(j3));
            }
            long j4 = this.f153993e;
            if (j4 != C16907C.TIME_UNSET) {
                treeSet.add(Long.valueOf(j4));
            }
        }
        if (this.f154001m == null) {
            return;
        }
        for (int i3 = 0; i3 < this.f154001m.size(); i3++) {
            ((j02) this.f154001m.get(i3)).m137639a(treeSet, z2 || zEquals);
        }
    }

    /* JADX INFO: renamed from: a */
    public final int m137640a() {
        ArrayList arrayList = this.f154001m;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    /* JADX INFO: renamed from: a */
    public final j02 m137641a(int i3) {
        ArrayList arrayList = this.f154001m;
        if (arrayList != null) {
            return (j02) arrayList.get(i3);
        }
        throw new IndexOutOfBoundsException();
    }

    /* JADX INFO: renamed from: a */
    public final ArrayList m137642a(long j3, Map map, Map map2, Map map3) {
        ArrayList<Pair> arrayList = new ArrayList();
        m137636a(j3, this.f153996h, arrayList);
        TreeMap treeMap = new TreeMap();
        m137638a(j3, false, this.f153996h, treeMap);
        m137637a(j3, map, map2, this.f153996h, treeMap);
        ArrayList arrayList2 = new ArrayList();
        for (Pair pair : arrayList) {
            String str = (String) map3.get(pair.second);
            if (str != null) {
                byte[] bArrDecode = Base64.decode(str, 0);
                Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length);
                k02 k02Var = (k02) map2.get(pair.first);
                k02Var.getClass();
                arrayList2.add(new C22460ss.a().m140850a(bitmapDecodeByteArray).m140855b(k02Var.f154358b).m140856b(0).m140849a(0, k02Var.f154359c).m140848a(k02Var.f154361e).m140862d(k02Var.f154362f).m140847a(k02Var.f154363g).m140860c(k02Var.f154366j).m140852a());
            }
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            k02 k02Var2 = (k02) map2.get(entry.getKey());
            k02Var2.getClass();
            C22460ss.a aVar = (C22460ss.a) entry.getValue();
            CharSequence charSequenceM140863d = aVar.m140863d();
            charSequenceM140863d.getClass();
            SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) charSequenceM140863d;
            for (C21705gy c21705gy : (C21705gy[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), C21705gy.class)) {
                spannableStringBuilder.replace(spannableStringBuilder.getSpanStart(c21705gy), spannableStringBuilder.getSpanEnd(c21705gy), (CharSequence) "");
            }
            for (int i3 = 0; i3 < spannableStringBuilder.length(); i3++) {
                if (spannableStringBuilder.charAt(i3) == ' ') {
                    int i4 = i3 + 1;
                    int i5 = i4;
                    while (i5 < spannableStringBuilder.length() && spannableStringBuilder.charAt(i5) == ' ') {
                        i5++;
                    }
                    int i6 = i5 - i4;
                    if (i6 > 0) {
                        spannableStringBuilder.delete(i3, i6 + i3);
                    }
                }
            }
            if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(0) == ' ') {
                spannableStringBuilder.delete(0, 1);
            }
            for (int i7 = 0; i7 < spannableStringBuilder.length() - 1; i7++) {
                if (spannableStringBuilder.charAt(i7) == '\n') {
                    int i8 = i7 + 1;
                    if (spannableStringBuilder.charAt(i8) == ' ') {
                        spannableStringBuilder.delete(i8, i7 + 2);
                    }
                }
            }
            if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) == ' ') {
                spannableStringBuilder.delete(spannableStringBuilder.length() - 1, spannableStringBuilder.length());
            }
            for (int i9 = 0; i9 < spannableStringBuilder.length() - 1; i9++) {
                if (spannableStringBuilder.charAt(i9) == ' ') {
                    int i10 = i9 + 1;
                    if (spannableStringBuilder.charAt(i10) == '\n') {
                        spannableStringBuilder.delete(i9, i10);
                    }
                }
            }
            if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) == '\n') {
                spannableStringBuilder.delete(spannableStringBuilder.length() - 1, spannableStringBuilder.length());
            }
            aVar.m140849a(k02Var2.f154360d, k02Var2.f154359c);
            aVar.m140848a(k02Var2.f154361e);
            aVar.m140855b(k02Var2.f154358b);
            aVar.m140862d(k02Var2.f154362f);
            aVar.m140858b(k02Var2.f154364h, k02Var2.f154365i);
            aVar.m140860c(k02Var2.f154366j);
            arrayList2.add(aVar.m140852a());
        }
        return arrayList2;
    }

    /* JADX INFO: renamed from: a */
    public final void m137643a(j02 j02Var) {
        if (this.f154001m == null) {
            this.f154001m = new ArrayList();
        }
        this.f154001m.add(j02Var);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m137644a(long j3) {
        long j4 = this.f153992d;
        return (j4 == C16907C.TIME_UNSET && this.f153993e == C16907C.TIME_UNSET) || (j4 <= j3 && this.f153993e == C16907C.TIME_UNSET) || ((j4 == C16907C.TIME_UNSET && j3 < this.f153993e) || (j4 <= j3 && j3 < this.f153993e));
    }

    /* JADX INFO: renamed from: b */
    public final long[] m137645b() {
        TreeSet<Long> treeSet = new TreeSet<>();
        int i3 = 0;
        m137639a(treeSet, false);
        long[] jArr = new long[treeSet.size()];
        Iterator<Long> it = treeSet.iterator();
        while (it.hasNext()) {
            jArr[i3] = it.next().longValue();
            i3++;
        }
        return jArr;
    }

    @Nullable
    /* JADX INFO: renamed from: c */
    public final String[] m137646c() {
        return this.f153995g;
    }
}
