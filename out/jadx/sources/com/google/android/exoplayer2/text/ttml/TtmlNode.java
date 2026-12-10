package com.google.android.exoplayer2.text.ttml;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.SpannableStringBuilder;
import android.util.Base64;
import android.util.Pair;
import com.google.android.exoplayer2.text.Cue;
import com.google.android.exoplayer2.util.Assertions;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;

/* JADX INFO: loaded from: classes5.dex */
@Deprecated
final class TtmlNode {

    /* JADX INFO: renamed from: a */
    public final String f79095a;

    /* JADX INFO: renamed from: b */
    public final String f79096b;

    /* JADX INFO: renamed from: c */
    public final boolean f79097c;

    /* JADX INFO: renamed from: d */
    public final long f79098d;

    /* JADX INFO: renamed from: e */
    public final long f79099e;

    /* JADX INFO: renamed from: f */
    public final TtmlStyle f79100f;

    /* JADX INFO: renamed from: g */
    private final String[] f79101g;

    /* JADX INFO: renamed from: h */
    public final String f79102h;

    /* JADX INFO: renamed from: i */
    public final String f79103i;

    /* JADX INFO: renamed from: j */
    public final TtmlNode f79104j;

    /* JADX INFO: renamed from: k */
    private final HashMap f79105k;

    /* JADX INFO: renamed from: l */
    private final HashMap f79106l;

    /* JADX INFO: renamed from: m */
    private List f79107m;

    private TtmlNode(String str, String str2, long j3, long j4, TtmlStyle ttmlStyle, String[] strArr, String str3, String str4, TtmlNode ttmlNode) {
        this.f79095a = str;
        this.f79096b = str2;
        this.f79103i = str4;
        this.f79100f = ttmlStyle;
        this.f79101g = strArr;
        this.f79097c = str2 != null;
        this.f79098d = j3;
        this.f79099e = j4;
        this.f79102h = (String) Assertions.m73586e(str3);
        this.f79104j = ttmlNode;
        this.f79105k = new HashMap();
        this.f79106l = new HashMap();
    }

    /* JADX INFO: renamed from: b */
    private void m72438b(Map map, Cue.Builder builder, int i3, int i4, int i5) {
        TtmlStyle ttmlStyleM72459f = TtmlRenderUtil.m72459f(this.f79100f, this.f79101g, map);
        SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) builder.m72213e();
        if (spannableStringBuilder == null) {
            spannableStringBuilder = new SpannableStringBuilder();
            builder.m72223o(spannableStringBuilder);
        }
        SpannableStringBuilder spannableStringBuilder2 = spannableStringBuilder;
        if (ttmlStyleM72459f != null) {
            TtmlRenderUtil.m72454a(spannableStringBuilder2, i3, i4, ttmlStyleM72459f, this.f79104j, map, i5);
            if (com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_P.equals(this.f79095a)) {
                if (ttmlStyleM72459f.m72482k() != Float.MAX_VALUE) {
                    builder.m72221m((ttmlStyleM72459f.m72482k() * (-90.0f)) / 100.0f);
                }
                if (ttmlStyleM72459f.m72484m() != null) {
                    builder.m72224p(ttmlStyleM72459f.m72484m());
                }
                if (ttmlStyleM72459f.m72479h() != null) {
                    builder.m72218j(ttmlStyleM72459f.m72479h());
                }
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static TtmlNode m72439c(String str, long j3, long j4, TtmlStyle ttmlStyle, String[] strArr, String str2, String str3, TtmlNode ttmlNode) {
        return new TtmlNode(str, null, j3, j4, ttmlStyle, strArr, str2, str3, ttmlNode);
    }

    /* JADX INFO: renamed from: d */
    public static TtmlNode m72440d(String str) {
        return new TtmlNode(null, TtmlRenderUtil.m72455b(str), C16907C.TIME_UNSET, C16907C.TIME_UNSET, null, null, "", null, null);
    }

    /* JADX INFO: renamed from: e */
    private static void m72441e(SpannableStringBuilder spannableStringBuilder) {
        for (DeleteTextSpan deleteTextSpan : (DeleteTextSpan[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), DeleteTextSpan.class)) {
            spannableStringBuilder.replace(spannableStringBuilder.getSpanStart(deleteTextSpan), spannableStringBuilder.getSpanEnd(deleteTextSpan), "");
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

    /* JADX INFO: renamed from: i */
    private void m72442i(TreeSet treeSet, boolean z2) {
        boolean zEquals = com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_P.equals(this.f79095a);
        boolean zEquals2 = com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_DIV.equals(this.f79095a);
        if (z2 || zEquals || (zEquals2 && this.f79103i != null)) {
            long j3 = this.f79098d;
            if (j3 != C16907C.TIME_UNSET) {
                treeSet.add(Long.valueOf(j3));
            }
            long j4 = this.f79099e;
            if (j4 != C16907C.TIME_UNSET) {
                treeSet.add(Long.valueOf(j4));
            }
        }
        if (this.f79107m == null) {
            return;
        }
        for (int i3 = 0; i3 < this.f79107m.size(); i3++) {
            ((TtmlNode) this.f79107m.get(i3)).m72442i(treeSet, z2 || zEquals);
        }
    }

    /* JADX INFO: renamed from: k */
    private static SpannableStringBuilder m72443k(String str, Map map) {
        if (!map.containsKey(str)) {
            Cue.Builder builder = new Cue.Builder();
            builder.m72223o(new SpannableStringBuilder());
            map.put(str, builder);
        }
        return (SpannableStringBuilder) Assertions.m73586e(((Cue.Builder) map.get(str)).m72213e());
    }

    /* JADX INFO: renamed from: n */
    private void m72444n(long j3, String str, List list) {
        if (!"".equals(this.f79102h)) {
            str = this.f79102h;
        }
        if (m72453m(j3) && com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_DIV.equals(this.f79095a) && this.f79103i != null) {
            list.add(new Pair(str, this.f79103i));
            return;
        }
        for (int i3 = 0; i3 < m72449g(); i3++) {
            m72448f(i3).m72444n(j3, str, list);
        }
    }

    /* JADX INFO: renamed from: o */
    private void m72445o(long j3, Map map, Map map2, String str, Map map3) {
        int i3;
        if (m72453m(j3)) {
            String str2 = "".equals(this.f79102h) ? str : this.f79102h;
            Iterator it = this.f79106l.entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry entry = (Map.Entry) it.next();
                String str3 = (String) entry.getKey();
                int iIntValue = this.f79105k.containsKey(str3) ? ((Integer) this.f79105k.get(str3)).intValue() : 0;
                int iIntValue2 = ((Integer) entry.getValue()).intValue();
                if (iIntValue != iIntValue2) {
                    m72438b(map, (Cue.Builder) Assertions.m73586e((Cue.Builder) map3.get(str3)), iIntValue, iIntValue2, ((TtmlRegion) Assertions.m73586e((TtmlRegion) map2.get(str2))).f79117j);
                }
            }
            for (i3 = 0; i3 < m72449g(); i3++) {
                m72448f(i3).m72445o(j3, map, map2, str2, map3);
            }
        }
    }

    /* JADX INFO: renamed from: p */
    private void m72446p(long j3, boolean z2, String str, Map map) {
        this.f79105k.clear();
        this.f79106l.clear();
        if (com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_METADATA.equals(this.f79095a)) {
            return;
        }
        if (!"".equals(this.f79102h)) {
            str = this.f79102h;
        }
        if (this.f79097c && z2) {
            m72443k(str, map).append((CharSequence) Assertions.m73586e(this.f79096b));
            return;
        }
        if (com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_BR.equals(this.f79095a) && z2) {
            m72443k(str, map).append('\n');
            return;
        }
        if (m72453m(j3)) {
            for (Map.Entry entry : map.entrySet()) {
                this.f79105k.put((String) entry.getKey(), Integer.valueOf(((CharSequence) Assertions.m73586e(((Cue.Builder) entry.getValue()).m72213e())).length()));
            }
            boolean zEquals = com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_P.equals(this.f79095a);
            for (int i3 = 0; i3 < m72449g(); i3++) {
                m72448f(i3).m72446p(j3, z2 || zEquals, str, map);
            }
            if (zEquals) {
                TtmlRenderUtil.m72456c(m72443k(str, map));
            }
            for (Map.Entry entry2 : map.entrySet()) {
                this.f79106l.put((String) entry2.getKey(), Integer.valueOf(((CharSequence) Assertions.m73586e(((Cue.Builder) entry2.getValue()).m72213e())).length()));
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m72447a(TtmlNode ttmlNode) {
        if (this.f79107m == null) {
            this.f79107m = new ArrayList();
        }
        this.f79107m.add(ttmlNode);
    }

    /* JADX INFO: renamed from: f */
    public TtmlNode m72448f(int i3) {
        List list = this.f79107m;
        if (list != null) {
            return (TtmlNode) list.get(i3);
        }
        throw new IndexOutOfBoundsException();
    }

    /* JADX INFO: renamed from: g */
    public int m72449g() {
        List list = this.f79107m;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    /* JADX INFO: renamed from: h */
    public List m72450h(long j3, Map map, Map map2, Map map3) {
        List<Pair> arrayList = new ArrayList();
        m72444n(j3, this.f79102h, arrayList);
        TreeMap treeMap = new TreeMap();
        m72446p(j3, false, this.f79102h, treeMap);
        m72445o(j3, map, map2, this.f79102h, treeMap);
        ArrayList arrayList2 = new ArrayList();
        for (Pair pair : arrayList) {
            String str = (String) map3.get(pair.second);
            if (str != null) {
                byte[] bArrDecode = Base64.decode(str, 0);
                Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length);
                TtmlRegion ttmlRegion = (TtmlRegion) Assertions.m73586e((TtmlRegion) map2.get(pair.first));
                arrayList2.add(new Cue.Builder().m72214f(bitmapDecodeByteArray).m72219k(ttmlRegion.f79109b).m72220l(0).m72216h(ttmlRegion.f79110c, 0).m72217i(ttmlRegion.f79112e).m72222n(ttmlRegion.f79113f).m72215g(ttmlRegion.f79114g).m72226r(ttmlRegion.f79117j).m72209a());
            }
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            TtmlRegion ttmlRegion2 = (TtmlRegion) Assertions.m73586e((TtmlRegion) map2.get(entry.getKey()));
            Cue.Builder builder = (Cue.Builder) entry.getValue();
            m72441e((SpannableStringBuilder) Assertions.m73586e(builder.m72213e()));
            builder.m72216h(ttmlRegion2.f79110c, ttmlRegion2.f79111d);
            builder.m72217i(ttmlRegion2.f79112e);
            builder.m72219k(ttmlRegion2.f79109b);
            builder.m72222n(ttmlRegion2.f79113f);
            builder.m72225q(ttmlRegion2.f79116i, ttmlRegion2.f79115h);
            builder.m72226r(ttmlRegion2.f79117j);
            arrayList2.add(builder.m72209a());
        }
        return arrayList2;
    }

    /* JADX INFO: renamed from: j */
    public long[] m72451j() {
        TreeSet treeSet = new TreeSet();
        int i3 = 0;
        m72442i(treeSet, false);
        long[] jArr = new long[treeSet.size()];
        Iterator it = treeSet.iterator();
        while (it.hasNext()) {
            jArr[i3] = ((Long) it.next()).longValue();
            i3++;
        }
        return jArr;
    }

    /* JADX INFO: renamed from: l */
    public String[] m72452l() {
        return this.f79101g;
    }

    /* JADX INFO: renamed from: m */
    public boolean m72453m(long j3) {
        long j4 = this.f79098d;
        return (j4 == C16907C.TIME_UNSET && this.f79099e == C16907C.TIME_UNSET) || (j4 <= j3 && this.f79099e == C16907C.TIME_UNSET) || ((j4 == C16907C.TIME_UNSET && j3 < this.f79099e) || (j4 <= j3 && j3 < this.f79099e));
    }
}
