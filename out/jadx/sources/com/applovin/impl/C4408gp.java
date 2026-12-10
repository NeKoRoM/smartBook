package com.applovin.impl;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.SpannableStringBuilder;
import android.util.Base64;
import android.util.Pair;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;

/* JADX INFO: renamed from: com.applovin.impl.gp */
/* JADX INFO: loaded from: classes8.dex */
final class C4408gp {

    /* JADX INFO: renamed from: a */
    public final String f54779a;

    /* JADX INFO: renamed from: b */
    public final String f54780b;

    /* JADX INFO: renamed from: c */
    public final boolean f54781c;

    /* JADX INFO: renamed from: d */
    public final long f54782d;

    /* JADX INFO: renamed from: e */
    public final long f54783e;

    /* JADX INFO: renamed from: f */
    public final C4518jp f54784f;

    /* JADX INFO: renamed from: g */
    private final String[] f54785g;

    /* JADX INFO: renamed from: h */
    public final String f54786h;

    /* JADX INFO: renamed from: i */
    public final String f54787i;

    /* JADX INFO: renamed from: j */
    public final C4408gp f54788j;

    /* JADX INFO: renamed from: k */
    private final HashMap f54789k;

    /* JADX INFO: renamed from: l */
    private final HashMap f54790l;

    /* JADX INFO: renamed from: m */
    private List f54791m;

    private C4408gp(String str, String str2, long j3, long j4, C4518jp c4518jp, String[] strArr, String str3, String str4, C4408gp c4408gp) {
        this.f54779a = str;
        this.f54780b = str2;
        this.f54787i = str4;
        this.f54784f = c4518jp;
        this.f54785g = strArr;
        this.f54781c = str2 != null;
        this.f54782d = j3;
        this.f54783e = j4;
        this.f54786h = (String) AbstractC4198b1.m46363a((Object) str3);
        this.f54788j = c4408gp;
        this.f54789k = new HashMap();
        this.f54790l = new HashMap();
    }

    /* JADX INFO: renamed from: a */
    private static SpannableStringBuilder m48329a(String str, Map map) {
        if (!map.containsKey(str)) {
            C4124a5.b bVar = new C4124a5.b();
            bVar.m45780a(new SpannableStringBuilder());
            map.put(str, bVar);
        }
        return (SpannableStringBuilder) AbstractC4198b1.m46363a(((C4124a5.b) map.get(str)).m45793e());
    }

    /* JADX INFO: renamed from: a */
    public static C4408gp m48330a(String str) {
        return new C4408gp(null, AbstractC4482ip.m48862a(str), C16907C.TIME_UNSET, C16907C.TIME_UNSET, null, null, "", null, null);
    }

    /* JADX INFO: renamed from: a */
    public static C4408gp m48331a(String str, long j3, long j4, C4518jp c4518jp, String[] strArr, String str2, String str3, C4408gp c4408gp) {
        return new C4408gp(str, null, j3, j4, c4518jp, strArr, str2, str3, c4408gp);
    }

    /* JADX INFO: renamed from: a */
    private void m48332a(long j3, String str, List list) {
        if (!"".equals(this.f54786h)) {
            str = this.f54786h;
        }
        if (m48342a(j3) && TtmlNode.TAG_DIV.equals(this.f54779a) && this.f54787i != null) {
            list.add(new Pair(str, this.f54787i));
            return;
        }
        for (int i3 = 0; i3 < m48338a(); i3++) {
            m48339a(i3).m48332a(j3, str, list);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m48333a(long j3, Map map, Map map2, String str, Map map3) {
        int i3;
        if (m48342a(j3)) {
            String str2 = "".equals(this.f54786h) ? str : this.f54786h;
            Iterator it = this.f54790l.entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry entry = (Map.Entry) it.next();
                String str3 = (String) entry.getKey();
                int iIntValue = this.f54789k.containsKey(str3) ? ((Integer) this.f54789k.get(str3)).intValue() : 0;
                int iIntValue2 = ((Integer) entry.getValue()).intValue();
                if (iIntValue != iIntValue2) {
                    m48336a(map, (C4124a5.b) AbstractC4198b1.m46363a((C4124a5.b) map3.get(str3)), iIntValue, iIntValue2, ((C4445hp) AbstractC4198b1.m46363a((C4445hp) map2.get(str2))).f54998j);
                }
            }
            for (i3 = 0; i3 < m48338a(); i3++) {
                m48339a(i3).m48333a(j3, map, map2, str2, map3);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m48334a(long j3, boolean z2, String str, Map map) {
        this.f54789k.clear();
        this.f54790l.clear();
        if (TtmlNode.TAG_METADATA.equals(this.f54779a)) {
            return;
        }
        if (!"".equals(this.f54786h)) {
            str = this.f54786h;
        }
        if (this.f54781c && z2) {
            m48329a(str, map).append((CharSequence) AbstractC4198b1.m46363a((Object) this.f54780b));
            return;
        }
        if (TtmlNode.TAG_BR.equals(this.f54779a) && z2) {
            m48329a(str, map).append('\n');
            return;
        }
        if (m48342a(j3)) {
            for (Map.Entry entry : map.entrySet()) {
                this.f54789k.put((String) entry.getKey(), Integer.valueOf(((CharSequence) AbstractC4198b1.m46363a(((C4124a5.b) entry.getValue()).m45793e())).length()));
            }
            boolean zEquals = TtmlNode.TAG_P.equals(this.f54779a);
            for (int i3 = 0; i3 < m48338a(); i3++) {
                m48339a(i3).m48334a(j3, z2 || zEquals, str, map);
            }
            if (zEquals) {
                AbstractC4482ip.m48864a(m48329a(str, map));
            }
            for (Map.Entry entry2 : map.entrySet()) {
                this.f54790l.put((String) entry2.getKey(), Integer.valueOf(((CharSequence) AbstractC4198b1.m46363a(((C4124a5.b) entry2.getValue()).m45793e())).length()));
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m48335a(SpannableStringBuilder spannableStringBuilder) {
        for (C4748n6 c4748n6 : (C4748n6[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), C4748n6.class)) {
            spannableStringBuilder.replace(spannableStringBuilder.getSpanStart(c4748n6), spannableStringBuilder.getSpanEnd(c4748n6), "");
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
        if (spannableStringBuilder.length() <= 0 || spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) != '\n') {
            return;
        }
        spannableStringBuilder.delete(spannableStringBuilder.length() - 1, spannableStringBuilder.length());
    }

    /* JADX INFO: renamed from: a */
    private void m48336a(Map map, C4124a5.b bVar, int i3, int i4, int i5) {
        C4518jp c4518jpM48861a = AbstractC4482ip.m48861a(this.f54784f, this.f54785g, map);
        SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) bVar.m45793e();
        if (spannableStringBuilder == null) {
            spannableStringBuilder = new SpannableStringBuilder();
            bVar.m45780a(spannableStringBuilder);
        }
        SpannableStringBuilder spannableStringBuilder2 = spannableStringBuilder;
        if (c4518jpM48861a != null) {
            AbstractC4482ip.m48863a(spannableStringBuilder2, i3, i4, c4518jpM48861a, this.f54788j, map, i5);
            if (TtmlNode.TAG_P.equals(this.f54779a)) {
                if (c4518jpM48861a.m49132j() != Float.MAX_VALUE) {
                    bVar.m45788c((c4518jpM48861a.m49132j() * (-90.0f)) / 100.0f);
                }
                if (c4518jpM48861a.m49134l() != null) {
                    bVar.m45786b(c4518jpM48861a.m49134l());
                }
                if (c4518jpM48861a.m49129g() != null) {
                    bVar.m45779a(c4518jpM48861a.m49129g());
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m48337a(TreeSet treeSet, boolean z2) {
        boolean zEquals = TtmlNode.TAG_P.equals(this.f54779a);
        boolean zEquals2 = TtmlNode.TAG_DIV.equals(this.f54779a);
        if (z2 || zEquals || (zEquals2 && this.f54787i != null)) {
            long j3 = this.f54782d;
            if (j3 != C16907C.TIME_UNSET) {
                treeSet.add(Long.valueOf(j3));
            }
            long j4 = this.f54783e;
            if (j4 != C16907C.TIME_UNSET) {
                treeSet.add(Long.valueOf(j4));
            }
        }
        if (this.f54791m == null) {
            return;
        }
        for (int i3 = 0; i3 < this.f54791m.size(); i3++) {
            ((C4408gp) this.f54791m.get(i3)).m48337a(treeSet, z2 || zEquals);
        }
    }

    /* JADX INFO: renamed from: a */
    public int m48338a() {
        List list = this.f54791m;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    /* JADX INFO: renamed from: a */
    public C4408gp m48339a(int i3) {
        List list = this.f54791m;
        if (list != null) {
            return (C4408gp) list.get(i3);
        }
        throw new IndexOutOfBoundsException();
    }

    /* JADX INFO: renamed from: a */
    public List m48340a(long j3, Map map, Map map2, Map map3) {
        List<Pair> arrayList = new ArrayList();
        m48332a(j3, this.f54786h, arrayList);
        TreeMap treeMap = new TreeMap();
        m48334a(j3, false, this.f54786h, (Map) treeMap);
        m48333a(j3, map, map2, this.f54786h, treeMap);
        ArrayList arrayList2 = new ArrayList();
        for (Pair pair : arrayList) {
            String str = (String) map3.get(pair.second);
            if (str != null) {
                byte[] bArrDecode = Base64.decode(str, 0);
                Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length);
                C4445hp c4445hp = (C4445hp) AbstractC4198b1.m46363a((C4445hp) map2.get(pair.first));
                arrayList2.add(new C4124a5.b().m45778a(bitmapDecodeByteArray).m45783b(c4445hp.f54990b).m45785b(0).m45776a(c4445hp.f54991c, 0).m45777a(c4445hp.f54993e).m45791d(c4445hp.f54994f).m45775a(c4445hp.f54995g).m45789c(c4445hp.f54998j).m45781a());
            }
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            C4445hp c4445hp2 = (C4445hp) AbstractC4198b1.m46363a((C4445hp) map2.get(entry.getKey()));
            C4124a5.b bVar = (C4124a5.b) entry.getValue();
            m48335a((SpannableStringBuilder) AbstractC4198b1.m46363a(bVar.m45793e()));
            bVar.m45776a(c4445hp2.f54991c, c4445hp2.f54992d);
            bVar.m45777a(c4445hp2.f54993e);
            bVar.m45783b(c4445hp2.f54990b);
            bVar.m45791d(c4445hp2.f54994f);
            bVar.m45784b(c4445hp2.f54997i, c4445hp2.f54996h);
            bVar.m45789c(c4445hp2.f54998j);
            arrayList2.add(bVar.m45781a());
        }
        return arrayList2;
    }

    /* JADX INFO: renamed from: a */
    public void m48341a(C4408gp c4408gp) {
        if (this.f54791m == null) {
            this.f54791m = new ArrayList();
        }
        this.f54791m.add(c4408gp);
    }

    /* JADX INFO: renamed from: a */
    public boolean m48342a(long j3) {
        long j4 = this.f54782d;
        return (j4 == C16907C.TIME_UNSET && this.f54783e == C16907C.TIME_UNSET) || (j4 <= j3 && this.f54783e == C16907C.TIME_UNSET) || ((j4 == C16907C.TIME_UNSET && j3 < this.f54783e) || (j4 <= j3 && j3 < this.f54783e));
    }

    /* JADX INFO: renamed from: b */
    public long[] m48343b() {
        TreeSet treeSet = new TreeSet();
        int i3 = 0;
        m48337a(treeSet, false);
        long[] jArr = new long[treeSet.size()];
        Iterator it = treeSet.iterator();
        while (it.hasNext()) {
            jArr[i3] = ((Long) it.next()).longValue();
            i3++;
        }
        return jArr;
    }

    /* JADX INFO: renamed from: c */
    public String[] m48344c() {
        return this.f54785g;
    }
}
