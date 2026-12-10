package com.bytedance.adsdk.p085Sg;

import android.graphics.Rect;
import android.util.LongSparseArray;
import android.util.SparseArray;
import com.bytedance.adsdk.p085Sg.p088tN.AlY;
import com.bytedance.adsdk.p085Sg.p088tN.C5755tN;
import com.bytedance.adsdk.p085Sg.p088tN.C5765vc;
import com.bytedance.adsdk.p085Sg.p088tN.p090tN.C5764wN;
import com.bytedance.adsdk.p085Sg.p091vc.C5771wN;
import com.bytedance.component.sdk.annotation.RestrictTo;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class DSW {
    private Map<String, C5725nc> AlY;
    private SparseArray<AlY> DSW;

    /* JADX INFO: renamed from: GA */
    private float f62953GA;
    private List<C5764wN> NjR;
    private YFl Wwa;
    private float YoT;

    /* JADX INFO: renamed from: eT */
    private float f62955eT;

    /* JADX INFO: renamed from: nc */
    private Rect f62957nc;
    private boolean pDU;

    /* JADX INFO: renamed from: qO */
    private C5673Sg f62958qO;
    private LongSparseArray<C5764wN> qsH;
    private C5674tN rkt;

    /* JADX INFO: renamed from: tN */
    private Map<String, List<C5764wN>> f62959tN;

    /* JADX INFO: renamed from: vc */
    private List<C5765vc> f62960vc;

    /* JADX INFO: renamed from: wN */
    private Map<String, C5755tN> f62961wN;
    private final Wwa YFl = new Wwa();

    /* JADX INFO: renamed from: Sg */
    private final HashSet<String> f62954Sg = new HashSet<>();

    /* JADX INFO: renamed from: EH */
    private int f62952EH = 0;

    /* JADX INFO: renamed from: lG */
    private String f62956lG = "";

    /* JADX INFO: renamed from: com.bytedance.adsdk.Sg.DSW$Sg */
    /* JADX INFO: loaded from: classes12.dex */
    public static class C5673Sg {

        /* JADX INFO: renamed from: Sg */
        public int[][] f62962Sg;
        public String YFl;
    }

    public static class YFl {

        /* JADX INFO: renamed from: Sg */
        public Map<String, Object> f62963Sg;
        public int YFl;

        /* JADX INFO: renamed from: tN */
        public Map<String, Object> f62964tN;
    }

    /* JADX INFO: renamed from: com.bytedance.adsdk.Sg.DSW$tN */
    /* JADX INFO: loaded from: classes6.dex */
    public static class C5674tN {
        public String AlY;

        /* JADX INFO: renamed from: Sg */
        public String f62965Sg;
        public int YFl;

        /* JADX INFO: renamed from: tN */
        public String f62966tN;

        /* JADX INFO: renamed from: vc */
        public String f62967vc;

        /* JADX INFO: renamed from: wN */
        public int[] f62968wN;
    }

    public Rect AlY() {
        return this.f62957nc;
    }

    public float DSW() {
        return this.YoT;
    }

    /* JADX INFO: renamed from: EH */
    public Map<String, C5755tN> m56142EH() {
        return this.f62961wN;
    }

    /* JADX INFO: renamed from: GA */
    public List<C5764wN> m56143GA() {
        return this.NjR;
    }

    public String NjR() {
        return this.f62956lG;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    /* JADX INFO: renamed from: Sg */
    public int m56144Sg() {
        return this.f62952EH;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    /* JADX INFO: renamed from: Sg */
    public List<C5764wN> m56145Sg(String str) {
        return this.f62959tN.get(str);
    }

    /* JADX INFO: renamed from: Sg */
    public void m56146Sg(boolean z2) {
        this.YFl.YFl(z2);
    }

    public float YFl(float f3) {
        return C5771wN.YFl(this.f62955eT, this.YoT, f3);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public C5764wN YFl(long j3) {
        return this.qsH.get(j3);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public void YFl(int i3) {
        this.f62952EH += i3;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public void YFl(Rect rect, float f3, float f4, float f5, List<C5764wN> list, LongSparseArray<C5764wN> longSparseArray, Map<String, List<C5764wN>> map, Map<String, C5725nc> map2, SparseArray<AlY> sparseArray, Map<String, C5755tN> map3, List<C5765vc> list2, C5674tN c5674tN, String str, YFl yFl, C5673Sg c5673Sg) {
        this.f62957nc = rect;
        this.f62955eT = f3;
        this.YoT = f4;
        this.f62953GA = f5;
        this.NjR = list;
        this.qsH = longSparseArray;
        this.f62959tN = map;
        this.AlY = map2;
        this.DSW = sparseArray;
        this.f62961wN = map3;
        this.f62960vc = list2;
        this.rkt = c5674tN;
        this.f62956lG = str;
        this.Wwa = yFl;
        this.f62958qO = c5673Sg;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public void YFl(String str) {
        this.f62954Sg.add(str);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public void YFl(boolean z2) {
        this.pDU = z2;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public boolean YFl() {
        return this.pDU;
    }

    public float YoT() {
        return this.f62953GA;
    }

    /* JADX INFO: renamed from: eT */
    public YFl m56147eT() {
        return this.Wwa;
    }

    /* JADX INFO: renamed from: lG */
    public float m56148lG() {
        return this.YoT - this.f62955eT;
    }

    /* JADX INFO: renamed from: nc */
    public C5673Sg m56149nc() {
        return this.f62958qO;
    }

    public SparseArray<AlY> pDU() {
        return this.DSW;
    }

    public C5674tN qsH() {
        return this.rkt;
    }

    public Map<String, C5725nc> rkt() {
        return this.AlY;
    }

    /* JADX INFO: renamed from: tN */
    public Wwa m56150tN() {
        return this.YFl;
    }

    /* JADX INFO: renamed from: tN */
    public C5765vc m56151tN(String str) {
        int size = this.f62960vc.size();
        for (int i3 = 0; i3 < size; i3++) {
            C5765vc c5765vc = this.f62960vc.get(i3);
            if (c5765vc.YFl(str)) {
                return c5765vc;
            }
        }
        return null;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("LottieComposition:\n");
        Iterator<C5764wN> it = this.NjR.iterator();
        while (it.hasNext()) {
            sb.append(it.next().YFl("\t"));
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: vc */
    public float m56152vc() {
        return this.f62955eT;
    }

    /* JADX INFO: renamed from: wN */
    public float m56153wN() {
        return (long) ((m56148lG() / this.f62953GA) * 1000.0f);
    }
}
