package androidx.media3.extractor.text.ttml;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.SpannableStringBuilder;
import android.util.Base64;
import android.util.Pair;
import androidx.media3.common.text.Cue;
import androidx.media3.common.util.Assertions;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;

/* JADX INFO: loaded from: classes5.dex */
final class TtmlNode {

    /* JADX INFO: renamed from: a */
    public final String f45092a;

    /* JADX INFO: renamed from: b */
    public final String f45093b;

    /* JADX INFO: renamed from: c */
    public final boolean f45094c;

    /* JADX INFO: renamed from: d */
    public final long f45095d;

    /* JADX INFO: renamed from: e */
    public final long f45096e;

    /* JADX INFO: renamed from: f */
    public final TtmlStyle f45097f;

    /* JADX INFO: renamed from: g */
    private final String[] f45098g;

    /* JADX INFO: renamed from: h */
    public final String f45099h;

    /* JADX INFO: renamed from: i */
    public final String f45100i;

    /* JADX INFO: renamed from: j */
    public final TtmlNode f45101j;

    /* JADX INFO: renamed from: k */
    private final HashMap f45102k;

    /* JADX INFO: renamed from: l */
    private final HashMap f45103l;

    /* JADX INFO: renamed from: m */
    private List f45104m;

    private TtmlNode(String str, String str2, long j3, long j4, TtmlStyle ttmlStyle, String[] strArr, String str3, String str4, TtmlNode ttmlNode) {
        this.f45092a = str;
        this.f45093b = str2;
        this.f45100i = str4;
        this.f45097f = ttmlStyle;
        this.f45098g = strArr;
        this.f45094c = str2 != null;
        this.f45095d = j3;
        this.f45096e = j4;
        this.f45099h = (String) Assertions.m32644e(str3);
        this.f45101j = ttmlNode;
        this.f45102k = new HashMap();
        this.f45103l = new HashMap();
    }

    /* JADX INFO: renamed from: b */
    private void m38089b(Map map, Cue.Builder builder, int i3, int i4, int i5) {
        TtmlStyle ttmlStyleM38125f = TtmlRenderUtil.m38125f(this.f45097f, this.f45098g, map);
        SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) builder.m32621e();
        if (spannableStringBuilder == null) {
            spannableStringBuilder = new SpannableStringBuilder();
            builder.m32631o(spannableStringBuilder);
        }
        SpannableStringBuilder spannableStringBuilder2 = spannableStringBuilder;
        if (ttmlStyleM38125f != null) {
            TtmlRenderUtil.m38120a(spannableStringBuilder2, i3, i4, ttmlStyleM38125f, this.f45101j, map, i5);
            if (com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_P.equals(this.f45092a)) {
                if (ttmlStyleM38125f.m38148k() != Float.MAX_VALUE) {
                    builder.m32629m((ttmlStyleM38125f.m38148k() * (-90.0f)) / 100.0f);
                }
                if (ttmlStyleM38125f.m38150m() != null) {
                    builder.m32632p(ttmlStyleM38125f.m38150m());
                }
                if (ttmlStyleM38125f.m38145h() != null) {
                    builder.m32626j(ttmlStyleM38125f.m38145h());
                }
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static TtmlNode m38090c(String str, long j3, long j4, TtmlStyle ttmlStyle, String[] strArr, String str2, String str3, TtmlNode ttmlNode) {
        return new TtmlNode(str, null, j3, j4, ttmlStyle, strArr, str2, str3, ttmlNode);
    }

    /* JADX INFO: renamed from: d */
    public static TtmlNode m38091d(String str) {
        return new TtmlNode(null, TtmlRenderUtil.m38121b(str), C16907C.TIME_UNSET, C16907C.TIME_UNSET, null, null, "", null, null);
    }

    /* JADX INFO: renamed from: e */
    private static void m38092e(SpannableStringBuilder spannableStringBuilder) {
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
    private void m38093i(TreeSet treeSet, boolean z2) {
        boolean zEquals = com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_P.equals(this.f45092a);
        boolean zEquals2 = com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_DIV.equals(this.f45092a);
        if (z2 || zEquals || (zEquals2 && this.f45100i != null)) {
            long j3 = this.f45095d;
            if (j3 != C16907C.TIME_UNSET) {
                treeSet.add(Long.valueOf(j3));
            }
            long j4 = this.f45096e;
            if (j4 != C16907C.TIME_UNSET) {
                treeSet.add(Long.valueOf(j4));
            }
        }
        if (this.f45104m == null) {
            return;
        }
        for (int i3 = 0; i3 < this.f45104m.size(); i3++) {
            ((TtmlNode) this.f45104m.get(i3)).m38093i(treeSet, z2 || zEquals);
        }
    }

    /* JADX INFO: renamed from: k */
    private static SpannableStringBuilder m38094k(String str, Map map) {
        if (!map.containsKey(str)) {
            Cue.Builder builder = new Cue.Builder();
            builder.m32631o(new SpannableStringBuilder());
            map.put(str, builder);
        }
        return (SpannableStringBuilder) Assertions.m32644e(((Cue.Builder) map.get(str)).m32621e());
    }

    /* JADX INFO: renamed from: n */
    private void m38095n(long j3, String str, List list) {
        if (!"".equals(this.f45099h)) {
            str = this.f45099h;
        }
        if (m38104m(j3) && com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_DIV.equals(this.f45092a) && this.f45100i != null) {
            list.add(new Pair(str, this.f45100i));
            return;
        }
        for (int i3 = 0; i3 < m38100g(); i3++) {
            m38099f(i3).m38095n(j3, str, list);
        }
    }

    /* JADX INFO: renamed from: o */
    private void m38096o(long j3, Map map, Map map2, String str, Map map3) {
        int i3;
        if (m38104m(j3)) {
            String str2 = "".equals(this.f45099h) ? str : this.f45099h;
            Iterator it = this.f45103l.entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry entry = (Map.Entry) it.next();
                String str3 = (String) entry.getKey();
                int iIntValue = this.f45102k.containsKey(str3) ? ((Integer) this.f45102k.get(str3)).intValue() : 0;
                int iIntValue2 = ((Integer) entry.getValue()).intValue();
                if (iIntValue != iIntValue2) {
                    m38089b(map, (Cue.Builder) Assertions.m32644e((Cue.Builder) map3.get(str3)), iIntValue, iIntValue2, ((TtmlRegion) Assertions.m32644e((TtmlRegion) map2.get(str2))).f45128j);
                }
            }
            for (i3 = 0; i3 < m38100g(); i3++) {
                m38099f(i3).m38096o(j3, map, map2, str2, map3);
            }
        }
    }

    /* JADX INFO: renamed from: p */
    private void m38097p(long j3, boolean z2, String str, Map map) {
        this.f45102k.clear();
        this.f45103l.clear();
        if (com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_METADATA.equals(this.f45092a)) {
            return;
        }
        if (!"".equals(this.f45099h)) {
            str = this.f45099h;
        }
        if (this.f45094c && z2) {
            m38094k(str, map).append((CharSequence) Assertions.m32644e(this.f45093b));
            return;
        }
        if (com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_BR.equals(this.f45092a) && z2) {
            m38094k(str, map).append('\n');
            return;
        }
        if (m38104m(j3)) {
            for (Map.Entry entry : map.entrySet()) {
                this.f45102k.put((String) entry.getKey(), Integer.valueOf(((CharSequence) Assertions.m32644e(((Cue.Builder) entry.getValue()).m32621e())).length()));
            }
            boolean zEquals = com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_P.equals(this.f45092a);
            for (int i3 = 0; i3 < m38100g(); i3++) {
                m38099f(i3).m38097p(j3, z2 || zEquals, str, map);
            }
            if (zEquals) {
                TtmlRenderUtil.m38122c(m38094k(str, map));
            }
            for (Map.Entry entry2 : map.entrySet()) {
                this.f45103l.put((String) entry2.getKey(), Integer.valueOf(((CharSequence) Assertions.m32644e(((Cue.Builder) entry2.getValue()).m32621e())).length()));
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m38098a(TtmlNode ttmlNode) {
        if (this.f45104m == null) {
            this.f45104m = new ArrayList();
        }
        this.f45104m.add(ttmlNode);
    }

    /* JADX INFO: renamed from: f */
    public TtmlNode m38099f(int i3) {
        List list = this.f45104m;
        if (list != null) {
            return (TtmlNode) list.get(i3);
        }
        throw new IndexOutOfBoundsException();
    }

    /* JADX INFO: renamed from: g */
    public int m38100g() {
        List list = this.f45104m;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    /* JADX INFO: renamed from: h */
    public List m38101h(long j3, Map map, Map map2, Map map3) {
        List<Pair> arrayList = new ArrayList();
        m38095n(j3, this.f45099h, arrayList);
        TreeMap treeMap = new TreeMap();
        m38097p(j3, false, this.f45099h, treeMap);
        m38096o(j3, map, map2, this.f45099h, treeMap);
        ArrayList arrayList2 = new ArrayList();
        for (Pair pair : arrayList) {
            String str = (String) map3.get(pair.second);
            if (str != null) {
                byte[] bArrDecode = Base64.decode(str, 0);
                Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length);
                TtmlRegion ttmlRegion = (TtmlRegion) Assertions.m32644e((TtmlRegion) map2.get(pair.first));
                arrayList2.add(new Cue.Builder().m32622f(bitmapDecodeByteArray).m32627k(ttmlRegion.f45120b).m32628l(0).m32624h(ttmlRegion.f45121c, 0).m32625i(ttmlRegion.f45123e).m32630n(ttmlRegion.f45124f).m32623g(ttmlRegion.f45125g).m32634r(ttmlRegion.f45128j).m32617a());
            }
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            TtmlRegion ttmlRegion2 = (TtmlRegion) Assertions.m32644e((TtmlRegion) map2.get(entry.getKey()));
            Cue.Builder builder = (Cue.Builder) entry.getValue();
            m38092e((SpannableStringBuilder) Assertions.m32644e(builder.m32621e()));
            builder.m32624h(ttmlRegion2.f45121c, ttmlRegion2.f45122d);
            builder.m32625i(ttmlRegion2.f45123e);
            builder.m32627k(ttmlRegion2.f45120b);
            builder.m32630n(ttmlRegion2.f45124f);
            builder.m32633q(ttmlRegion2.f45127i, ttmlRegion2.f45126h);
            builder.m32634r(ttmlRegion2.f45128j);
            arrayList2.add(builder.m32617a());
        }
        return arrayList2;
    }

    /* JADX INFO: renamed from: j */
    public long[] m38102j() {
        TreeSet treeSet = new TreeSet();
        int i3 = 0;
        m38093i(treeSet, false);
        long[] jArr = new long[treeSet.size()];
        Iterator it = treeSet.iterator();
        while (it.hasNext()) {
            jArr[i3] = ((Long) it.next()).longValue();
            i3++;
        }
        return jArr;
    }

    /* JADX INFO: renamed from: l */
    public String[] m38103l() {
        return this.f45098g;
    }

    /* JADX INFO: renamed from: m */
    public boolean m38104m(long j3) {
        long j4 = this.f45095d;
        return (j4 == C16907C.TIME_UNSET && this.f45096e == C16907C.TIME_UNSET) || (j4 <= j3 && this.f45096e == C16907C.TIME_UNSET) || ((j4 == C16907C.TIME_UNSET && j3 < this.f45096e) || (j4 <= j3 && j3 < this.f45096e));
    }
}
