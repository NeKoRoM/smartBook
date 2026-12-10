package com.applovin.impl;

import android.content.Context;
import android.graphics.Point;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import com.json.C14244x8;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import okhttp3.internal.http2.Http2;

/* JADX INFO: renamed from: com.applovin.impl.l6 */
/* JADX INFO: loaded from: classes5.dex */
public class C4573l6 extends AbstractC4945sc {

    /* JADX INFO: renamed from: f */
    private static final int[] f55965f = new int[0];

    /* JADX INFO: renamed from: g */
    private static final AbstractC5205vg f55966g = AbstractC5205vg.m53167a(new Comparator() { // from class: com.applovin.impl.dz
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return C4573l6.m49380a((Integer) obj, (Integer) obj2);
        }
    });

    /* JADX INFO: renamed from: h */
    private static final AbstractC5205vg f55967h = AbstractC5205vg.m53167a(new Comparator() { // from class: com.applovin.impl.ez
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return C4573l6.m49395b((Integer) obj, (Integer) obj2);
        }
    });

    /* JADX INFO: renamed from: d */
    private final InterfaceC4391g8.b f55968d;

    /* JADX INFO: renamed from: e */
    private final AtomicReference f55969e;

    /* JADX INFO: renamed from: com.applovin.impl.l6$b */
    /* JADX INFO: loaded from: classes10.dex */
    protected static final class b implements Comparable {

        /* JADX INFO: renamed from: a */
        public final boolean f55970a;

        /* JADX INFO: renamed from: b */
        private final String f55971b;

        /* JADX INFO: renamed from: c */
        private final d f55972c;

        /* JADX INFO: renamed from: d */
        private final boolean f55973d;

        /* JADX INFO: renamed from: f */
        private final int f55974f;

        /* JADX INFO: renamed from: g */
        private final int f55975g;

        /* JADX INFO: renamed from: h */
        private final int f55976h;

        /* JADX INFO: renamed from: i */
        private final int f55977i;

        /* JADX INFO: renamed from: j */
        private final int f55978j;

        /* JADX INFO: renamed from: k */
        private final boolean f55979k;

        /* JADX INFO: renamed from: l */
        private final int f55980l;

        /* JADX INFO: renamed from: m */
        private final int f55981m;

        /* JADX INFO: renamed from: n */
        private final int f55982n;

        /* JADX INFO: renamed from: o */
        private final int f55983o;

        public b(C4318e9 c4318e9, d dVar, int i3) {
            int i4;
            int iM49379a;
            int iM49379a2;
            this.f55972c = dVar;
            this.f55971b = C4573l6.m49384a(c4318e9.f54137c);
            this.f55973d = C4573l6.m49388a(i3, false);
            int i5 = 0;
            while (true) {
                i4 = Integer.MAX_VALUE;
                if (i5 >= dVar.f59727n.size()) {
                    i5 = Integer.MAX_VALUE;
                    iM49379a = 0;
                    break;
                } else {
                    iM49379a = C4573l6.m49379a(c4318e9, (String) dVar.f59727n.get(i5), false);
                    if (iM49379a > 0) {
                        break;
                    } else {
                        i5++;
                    }
                }
            }
            this.f55975g = i5;
            this.f55974f = iM49379a;
            this.f55976h = Integer.bitCount(c4318e9.f54139f & dVar.f59728o);
            boolean z2 = true;
            this.f55979k = (c4318e9.f54138d & 1) != 0;
            int i6 = c4318e9.f54159z;
            this.f55980l = i6;
            this.f55981m = c4318e9.f54128A;
            int i7 = c4318e9.f54142i;
            this.f55982n = i7;
            if ((i7 != -1 && i7 > dVar.f59730q) || (i6 != -1 && i6 > dVar.f59729p)) {
                z2 = false;
            }
            this.f55970a = z2;
            String[] strArrM53990e = AbstractC5288xp.m53990e();
            int i8 = 0;
            while (true) {
                if (i8 >= strArrM53990e.length) {
                    i8 = Integer.MAX_VALUE;
                    iM49379a2 = 0;
                    break;
                } else {
                    iM49379a2 = C4573l6.m49379a(c4318e9, strArrM53990e[i8], false);
                    if (iM49379a2 > 0) {
                        break;
                    } else {
                        i8++;
                    }
                }
            }
            this.f55977i = i8;
            this.f55978j = iM49379a2;
            for (int i9 = 0; i9 < dVar.f59731r.size(); i9++) {
                String str = c4318e9.f54146m;
                if (str != null && str.equals(dVar.f59731r.get(i9))) {
                    i4 = i9;
                    break;
                }
            }
            this.f55983o = i4;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(b bVar) {
            AbstractC5205vg abstractC5205vgMo53171c = (this.f55970a && this.f55973d) ? C4573l6.f55966g : C4573l6.f55966g.mo53171c();
            AbstractC5303y3 abstractC5303y3Mo54114a = AbstractC5303y3.m54111e().mo54115a(this.f55973d, bVar.f55973d).mo54114a(Integer.valueOf(this.f55975g), Integer.valueOf(bVar.f55975g), AbstractC5205vg.m53166a().mo53171c()).mo54112a(this.f55974f, bVar.f55974f).mo54112a(this.f55976h, bVar.f55976h).mo54115a(this.f55970a, bVar.f55970a).mo54114a(Integer.valueOf(this.f55983o), Integer.valueOf(bVar.f55983o), AbstractC5205vg.m53166a().mo53171c()).mo54114a(Integer.valueOf(this.f55982n), Integer.valueOf(bVar.f55982n), this.f55972c.f59735v ? C4573l6.f55966g.mo53171c() : C4573l6.f55967h).mo54115a(this.f55979k, bVar.f55979k).mo54114a(Integer.valueOf(this.f55977i), Integer.valueOf(bVar.f55977i), AbstractC5205vg.m53166a().mo53171c()).mo54112a(this.f55978j, bVar.f55978j).mo54114a(Integer.valueOf(this.f55980l), Integer.valueOf(bVar.f55980l), abstractC5205vgMo53171c).mo54114a(Integer.valueOf(this.f55981m), Integer.valueOf(bVar.f55981m), abstractC5205vgMo53171c);
            Integer numValueOf = Integer.valueOf(this.f55982n);
            Integer numValueOf2 = Integer.valueOf(bVar.f55982n);
            if (!AbstractC5288xp.m53949a((Object) this.f55971b, (Object) bVar.f55971b)) {
                abstractC5205vgMo53171c = C4573l6.f55967h;
            }
            return abstractC5303y3Mo54114a.mo54114a(numValueOf, numValueOf2, abstractC5205vgMo53171c).mo54117d();
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.l6$c */
    /* JADX INFO: loaded from: classes11.dex */
    protected static final class c implements Comparable {

        /* JADX INFO: renamed from: a */
        private final boolean f55984a;

        /* JADX INFO: renamed from: b */
        private final boolean f55985b;

        public c(C4318e9 c4318e9, int i3) {
            this.f55984a = (c4318e9.f54138d & 1) != 0;
            this.f55985b = C4573l6.m49388a(i3, false);
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(c cVar) {
            return AbstractC5303y3.m54111e().mo54115a(this.f55985b, cVar.f55985b).mo54115a(this.f55984a, cVar.f55984a).mo54117d();
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.l6$d */
    /* JADX INFO: loaded from: classes13.dex */
    public static final class d extends C5176uo implements InterfaceC4781o2 {

        /* JADX INFO: renamed from: O */
        public static final d f55986O;

        /* JADX INFO: renamed from: P */
        public static final d f55987P;

        /* JADX INFO: renamed from: Q */
        public static final InterfaceC4781o2.a f55988Q;

        /* JADX INFO: renamed from: B */
        public final int f55989B;

        /* JADX INFO: renamed from: C */
        public final boolean f55990C;

        /* JADX INFO: renamed from: D */
        public final boolean f55991D;

        /* JADX INFO: renamed from: E */
        public final boolean f55992E;

        /* JADX INFO: renamed from: F */
        public final boolean f55993F;

        /* JADX INFO: renamed from: G */
        public final boolean f55994G;

        /* JADX INFO: renamed from: H */
        public final boolean f55995H;

        /* JADX INFO: renamed from: I */
        public final boolean f55996I;

        /* JADX INFO: renamed from: J */
        public final boolean f55997J;

        /* JADX INFO: renamed from: K */
        public final boolean f55998K;

        /* JADX INFO: renamed from: L */
        public final boolean f55999L;

        /* JADX INFO: renamed from: M */
        private final SparseArray f56000M;

        /* JADX INFO: renamed from: N */
        private final SparseBooleanArray f56001N;

        static {
            d dVarMo49442a = new e().mo49442a();
            f55986O = dVarMo49442a;
            f55987P = dVarMo49442a;
            f55988Q = new InterfaceC4781o2.a() { // from class: com.applovin.impl.fz
                @Override // com.applovin.impl.InterfaceC4781o2.a
                /* JADX INFO: renamed from: a */
                public final InterfaceC4781o2 mo46319a(Bundle bundle) {
                    return C4573l6.d.m49413b(bundle);
                }
            };
        }

        private d(e eVar) {
            super(eVar);
            this.f55990C = eVar.f56012x;
            this.f55991D = eVar.f56013y;
            this.f55992E = eVar.f56014z;
            this.f55993F = eVar.f56002A;
            this.f55994G = eVar.f56003B;
            this.f55995H = eVar.f56004C;
            this.f55996I = eVar.f56005D;
            this.f55989B = eVar.f56006E;
            this.f55997J = eVar.f56007F;
            this.f55998K = eVar.f56008G;
            this.f55999L = eVar.f56009H;
            this.f56000M = eVar.f56010I;
            this.f56001N = eVar.f56011J;
        }

        /* JADX INFO: renamed from: a */
        public static d m49409a(Context context) {
            return new e(context).mo49442a();
        }

        /* JADX INFO: renamed from: a */
        private static boolean m49410a(SparseArray sparseArray, SparseArray sparseArray2) {
            int size = sparseArray.size();
            if (sparseArray2.size() != size) {
                return false;
            }
            for (int i3 = 0; i3 < size; i3++) {
                int iIndexOfKey = sparseArray2.indexOfKey(sparseArray.keyAt(i3));
                if (iIndexOfKey < 0 || !m49412a((Map) sparseArray.valueAt(i3), (Map) sparseArray2.valueAt(iIndexOfKey))) {
                    return false;
                }
            }
            return true;
        }

        /* JADX INFO: renamed from: a */
        private static boolean m49411a(SparseBooleanArray sparseBooleanArray, SparseBooleanArray sparseBooleanArray2) {
            int size = sparseBooleanArray.size();
            if (sparseBooleanArray2.size() != size) {
                return false;
            }
            for (int i3 = 0; i3 < size; i3++) {
                if (sparseBooleanArray2.indexOfKey(sparseBooleanArray.keyAt(i3)) < 0) {
                    return false;
                }
            }
            return true;
        }

        /* JADX INFO: renamed from: a */
        private static boolean m49412a(Map map, Map map2) {
            if (map2.size() != map.size()) {
                return false;
            }
            for (Map.Entry entry : map.entrySet()) {
                C4840po c4840po = (C4840po) entry.getKey();
                if (!map2.containsKey(c4840po) || !AbstractC5288xp.m53949a(entry.getValue(), map2.get(c4840po))) {
                    return false;
                }
            }
            return true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public static /* synthetic */ d m49413b(Bundle bundle) {
            return new e(bundle).mo49442a();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public static String m49414b(int i3) {
            return Integer.toString(i3, 36);
        }

        /* JADX INFO: renamed from: a */
        public final f m49417a(int i3, C4840po c4840po) {
            Map map = (Map) this.f56000M.get(i3);
            if (map != null) {
                return (f) map.get(c4840po);
            }
            return null;
        }

        /* JADX INFO: renamed from: b */
        public final boolean m49418b(int i3, C4840po c4840po) {
            Map map = (Map) this.f56000M.get(i3);
            return map != null && map.containsKey(c4840po);
        }

        /* JADX INFO: renamed from: d */
        public final boolean m49419d(int i3) {
            return this.f56001N.get(i3);
        }

        @Override // com.applovin.impl.C5176uo
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || d.class != obj.getClass()) {
                return false;
            }
            d dVar = (d) obj;
            return super.equals(dVar) && this.f55990C == dVar.f55990C && this.f55991D == dVar.f55991D && this.f55992E == dVar.f55992E && this.f55993F == dVar.f55993F && this.f55994G == dVar.f55994G && this.f55995H == dVar.f55995H && this.f55996I == dVar.f55996I && this.f55989B == dVar.f55989B && this.f55997J == dVar.f55997J && this.f55998K == dVar.f55998K && this.f55999L == dVar.f55999L && m49411a(this.f56001N, dVar.f56001N) && m49410a(this.f56000M, dVar.f56000M);
        }

        @Override // com.applovin.impl.C5176uo
        public int hashCode() {
            return ((((((((((((((((((((((super.hashCode() + 31) * 31) + (this.f55990C ? 1 : 0)) * 31) + (this.f55991D ? 1 : 0)) * 31) + (this.f55992E ? 1 : 0)) * 31) + (this.f55993F ? 1 : 0)) * 31) + (this.f55994G ? 1 : 0)) * 31) + (this.f55995H ? 1 : 0)) * 31) + (this.f55996I ? 1 : 0)) * 31) + this.f55989B) * 31) + (this.f55997J ? 1 : 0)) * 31) + (this.f55998K ? 1 : 0)) * 31) + (this.f55999L ? 1 : 0);
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.l6$e */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class e extends C5176uo.a {

        /* JADX INFO: renamed from: A */
        private boolean f56002A;

        /* JADX INFO: renamed from: B */
        private boolean f56003B;

        /* JADX INFO: renamed from: C */
        private boolean f56004C;

        /* JADX INFO: renamed from: D */
        private boolean f56005D;

        /* JADX INFO: renamed from: E */
        private int f56006E;

        /* JADX INFO: renamed from: F */
        private boolean f56007F;

        /* JADX INFO: renamed from: G */
        private boolean f56008G;

        /* JADX INFO: renamed from: H */
        private boolean f56009H;

        /* JADX INFO: renamed from: I */
        private final SparseArray f56010I;

        /* JADX INFO: renamed from: J */
        private final SparseBooleanArray f56011J;

        /* JADX INFO: renamed from: x */
        private boolean f56012x;

        /* JADX INFO: renamed from: y */
        private boolean f56013y;

        /* JADX INFO: renamed from: z */
        private boolean f56014z;

        public e() {
            this.f56010I = new SparseArray();
            this.f56011J = new SparseBooleanArray();
            m49424c();
        }

        public e(Context context) {
            super(context);
            this.f56010I = new SparseArray();
            this.f56011J = new SparseBooleanArray();
            m49424c();
        }

        private e(Bundle bundle) {
            super(bundle);
            d dVar = d.f55986O;
            m49454i(bundle.getBoolean(d.m49414b(1000), dVar.f55990C));
            m49450e(bundle.getBoolean(d.m49414b(1001), dVar.f55991D));
            m49451f(bundle.getBoolean(d.m49414b(1002), dVar.f55992E));
            m49452g(bundle.getBoolean(d.m49414b(1003), dVar.f55993F));
            m49446b(bundle.getBoolean(d.m49414b(1004), dVar.f55994G));
            m49448c(bundle.getBoolean(d.m49414b(1005), dVar.f55995H));
            m49438a(bundle.getBoolean(d.m49414b(1006), dVar.f55996I));
            m49436a(bundle.getInt(d.m49414b(1007), dVar.f55989B));
            m49453h(bundle.getBoolean(d.m49414b(1008), dVar.f55997J));
            m49455j(bundle.getBoolean(d.m49414b(1009), dVar.f55998K));
            m49449d(bundle.getBoolean(d.m49414b(1010), dVar.f55999L));
            this.f56010I = new SparseArray();
            m49421a(bundle);
            this.f56011J = m49420a(bundle.getIntArray(d.m49414b(C14244x8.f104565j)));
        }

        /* JADX INFO: renamed from: a */
        private SparseBooleanArray m49420a(int[] iArr) {
            if (iArr == null) {
                return new SparseBooleanArray();
            }
            SparseBooleanArray sparseBooleanArray = new SparseBooleanArray(iArr.length);
            for (int i3 : iArr) {
                sparseBooleanArray.append(i3, true);
            }
            return sparseBooleanArray;
        }

        /* JADX INFO: renamed from: a */
        private void m49421a(Bundle bundle) {
            int[] intArray = bundle.getIntArray(d.m49414b(1011));
            List listM50630a = AbstractC4818p2.m50630a(C4840po.f57408f, bundle.getParcelableArrayList(d.m49414b(1012)), AbstractC4283db.m47271h());
            SparseArray sparseArrayM50627a = AbstractC4818p2.m50627a(f.f56015f, bundle.getSparseParcelableArray(d.m49414b(C14244x8.f104564i)), new SparseArray());
            if (intArray == null || intArray.length != listM50630a.size()) {
                return;
            }
            for (int i3 = 0; i3 < intArray.length; i3++) {
                m49437a(intArray[i3], (C4840po) listM50630a.get(i3), (f) sparseArrayM50627a.get(i3));
            }
        }

        /* JADX INFO: renamed from: c */
        private void m49424c() {
            this.f56012x = true;
            this.f56013y = false;
            this.f56014z = true;
            this.f56002A = true;
            this.f56003B = false;
            this.f56004C = false;
            this.f56005D = false;
            this.f56006E = 0;
            this.f56007F = true;
            this.f56008G = false;
            this.f56009H = true;
        }

        /* JADX INFO: renamed from: a */
        public e m49436a(int i3) {
            this.f56006E = i3;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public final e m49437a(int i3, C4840po c4840po, f fVar) {
            Map map = (Map) this.f56010I.get(i3);
            if (map == null) {
                map = new HashMap();
                this.f56010I.put(i3, map);
            }
            if (map.containsKey(c4840po) && AbstractC5288xp.m53949a(map.get(c4840po), fVar)) {
                return this;
            }
            map.put(c4840po, fVar);
            return this;
        }

        /* JADX INFO: renamed from: a */
        public e m49438a(boolean z2) {
            this.f56005D = z2;
            return this;
        }

        @Override // com.applovin.impl.C5176uo.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public d mo49442a() {
            return new d(this);
        }

        @Override // com.applovin.impl.C5176uo.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public e mo49439a(int i3, int i4, boolean z2) {
            super.mo49439a(i3, i4, z2);
            return this;
        }

        @Override // com.applovin.impl.C5176uo.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public e mo49441a(Context context, boolean z2) {
            super.mo49441a(context, z2);
            return this;
        }

        /* JADX INFO: renamed from: b */
        public e m49446b(boolean z2) {
            this.f56003B = z2;
            return this;
        }

        @Override // com.applovin.impl.C5176uo.a
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public e mo49440a(Context context) {
            super.mo49440a(context);
            return this;
        }

        /* JADX INFO: renamed from: c */
        public e m49448c(boolean z2) {
            this.f56004C = z2;
            return this;
        }

        /* JADX INFO: renamed from: d */
        public e m49449d(boolean z2) {
            this.f56009H = z2;
            return this;
        }

        /* JADX INFO: renamed from: e */
        public e m49450e(boolean z2) {
            this.f56013y = z2;
            return this;
        }

        /* JADX INFO: renamed from: f */
        public e m49451f(boolean z2) {
            this.f56014z = z2;
            return this;
        }

        /* JADX INFO: renamed from: g */
        public e m49452g(boolean z2) {
            this.f56002A = z2;
            return this;
        }

        /* JADX INFO: renamed from: h */
        public e m49453h(boolean z2) {
            this.f56007F = z2;
            return this;
        }

        /* JADX INFO: renamed from: i */
        public e m49454i(boolean z2) {
            this.f56012x = z2;
            return this;
        }

        /* JADX INFO: renamed from: j */
        public e m49455j(boolean z2) {
            this.f56008G = z2;
            return this;
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.l6$f */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class f implements InterfaceC4781o2 {

        /* JADX INFO: renamed from: f */
        public static final InterfaceC4781o2.a f56015f = new InterfaceC4781o2.a() { // from class: com.applovin.impl.gz
            @Override // com.applovin.impl.InterfaceC4781o2.a
            /* JADX INFO: renamed from: a */
            public final InterfaceC4781o2 mo46319a(Bundle bundle) {
                return C4573l6.f.m49456a(bundle);
            }
        };

        /* JADX INFO: renamed from: a */
        public final int f56016a;

        /* JADX INFO: renamed from: b */
        public final int[] f56017b;

        /* JADX INFO: renamed from: c */
        public final int f56018c;

        /* JADX INFO: renamed from: d */
        public final int f56019d;

        public f(int i3, int[] iArr, int i4) {
            this.f56016a = i3;
            int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length);
            this.f56017b = iArrCopyOf;
            this.f56018c = iArr.length;
            this.f56019d = i4;
            Arrays.sort(iArrCopyOf);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public static /* synthetic */ f m49456a(Bundle bundle) {
            boolean z2 = false;
            int i3 = bundle.getInt(m49457a(0), -1);
            int[] intArray = bundle.getIntArray(m49457a(1));
            int i4 = bundle.getInt(m49457a(2), -1);
            if (i3 >= 0 && i4 >= 0) {
                z2 = true;
            }
            AbstractC4198b1.m46366a(z2);
            AbstractC4198b1.m46363a(intArray);
            return new f(i3, intArray, i4);
        }

        /* JADX INFO: renamed from: a */
        private static String m49457a(int i3) {
            return Integer.toString(i3, 36);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || f.class != obj.getClass()) {
                return false;
            }
            f fVar = (f) obj;
            return this.f56016a == fVar.f56016a && Arrays.equals(this.f56017b, fVar.f56017b) && this.f56019d == fVar.f56019d;
        }

        public int hashCode() {
            return (((this.f56016a * 31) + Arrays.hashCode(this.f56017b)) * 31) + this.f56019d;
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.l6$g */
    /* JADX INFO: loaded from: classes7.dex */
    protected static final class g implements Comparable {

        /* JADX INFO: renamed from: a */
        public final boolean f56020a;

        /* JADX INFO: renamed from: b */
        private final boolean f56021b;

        /* JADX INFO: renamed from: c */
        private final boolean f56022c;

        /* JADX INFO: renamed from: d */
        private final boolean f56023d;

        /* JADX INFO: renamed from: f */
        private final int f56024f;

        /* JADX INFO: renamed from: g */
        private final int f56025g;

        /* JADX INFO: renamed from: h */
        private final int f56026h;

        /* JADX INFO: renamed from: i */
        private final int f56027i;

        /* JADX INFO: renamed from: j */
        private final boolean f56028j;

        public g(C4318e9 c4318e9, d dVar, int i3, String str) {
            int iM49379a;
            boolean z2 = false;
            this.f56021b = C4573l6.m49388a(i3, false);
            int i4 = c4318e9.f54138d & (~dVar.f55989B);
            this.f56022c = (i4 & 1) != 0;
            this.f56023d = (i4 & 2) != 0;
            AbstractC4283db abstractC4283dbM47260a = dVar.f59732s.isEmpty() ? AbstractC4283db.m47260a("") : dVar.f59732s;
            int i5 = 0;
            while (true) {
                if (i5 >= abstractC4283dbM47260a.size()) {
                    i5 = Integer.MAX_VALUE;
                    iM49379a = 0;
                    break;
                } else {
                    iM49379a = C4573l6.m49379a(c4318e9, (String) abstractC4283dbM47260a.get(i5), dVar.f59734u);
                    if (iM49379a > 0) {
                        break;
                    } else {
                        i5++;
                    }
                }
            }
            this.f56024f = i5;
            this.f56025g = iM49379a;
            int iBitCount = Integer.bitCount(c4318e9.f54139f & dVar.f59733t);
            this.f56026h = iBitCount;
            this.f56028j = (c4318e9.f54139f & 1088) != 0;
            int iM49379a2 = C4573l6.m49379a(c4318e9, str, C4573l6.m49384a(str) == null);
            this.f56027i = iM49379a2;
            if (iM49379a > 0 || ((dVar.f59732s.isEmpty() && iBitCount > 0) || this.f56022c || (this.f56023d && iM49379a2 > 0))) {
                z2 = true;
            }
            this.f56020a = z2;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(g gVar) {
            AbstractC5303y3 abstractC5303y3Mo54112a = AbstractC5303y3.m54111e().mo54115a(this.f56021b, gVar.f56021b).mo54114a(Integer.valueOf(this.f56024f), Integer.valueOf(gVar.f56024f), AbstractC5205vg.m53166a().mo53171c()).mo54112a(this.f56025g, gVar.f56025g).mo54112a(this.f56026h, gVar.f56026h).mo54115a(this.f56022c, gVar.f56022c).mo54114a(Boolean.valueOf(this.f56023d), Boolean.valueOf(gVar.f56023d), this.f56025g == 0 ? AbstractC5205vg.m53166a() : AbstractC5205vg.m53166a().mo53171c()).mo54112a(this.f56027i, gVar.f56027i);
            if (this.f56026h == 0) {
                abstractC5303y3Mo54112a = abstractC5303y3Mo54112a.mo54116b(this.f56028j, gVar.f56028j);
            }
            return abstractC5303y3Mo54112a.mo54117d();
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.l6$h */
    /* JADX INFO: loaded from: classes14.dex */
    protected static final class h implements Comparable {

        /* JADX INFO: renamed from: a */
        public final boolean f56029a;

        /* JADX INFO: renamed from: b */
        private final d f56030b;

        /* JADX INFO: renamed from: c */
        private final boolean f56031c;

        /* JADX INFO: renamed from: d */
        private final boolean f56032d;

        /* JADX INFO: renamed from: f */
        private final int f56033f;

        /* JADX INFO: renamed from: g */
        private final int f56034g;

        /* JADX INFO: renamed from: h */
        private final int f56035h;

        /* JADX WARN: Code duplicated, block: B:21:0x0033  */
        /* JADX WARN: Code duplicated, block: B:41:0x005e  */
        public h(C4318e9 c4318e9, d dVar, int i3, boolean z2) {
            boolean z3;
            int i4;
            int i5;
            int i6;
            int i7;
            int i8;
            int i9;
            this.f56030b = dVar;
            boolean z4 = true;
            int i10 = 0;
            if (!z2 || (((i7 = c4318e9.f54151r) != -1 && i7 > dVar.f59715a) || ((i8 = c4318e9.f54152s) != -1 && i8 > dVar.f59716b))) {
                z3 = false;
            } else {
                float f3 = c4318e9.f54153t;
                if ((f3 == -1.0f || f3 <= dVar.f59717c) && ((i9 = c4318e9.f54142i) == -1 || i9 <= dVar.f59718d)) {
                    z3 = true;
                } else {
                    z3 = false;
                }
            }
            this.f56029a = z3;
            if (!z2 || (((i4 = c4318e9.f54151r) != -1 && i4 < dVar.f59719f) || ((i5 = c4318e9.f54152s) != -1 && i5 < dVar.f59720g))) {
                z4 = false;
            } else {
                float f4 = c4318e9.f54153t;
                if ((f4 != -1.0f && f4 < dVar.f59721h) || ((i6 = c4318e9.f54142i) != -1 && i6 < dVar.f59722i)) {
                    z4 = false;
                }
            }
            this.f56031c = z4;
            this.f56032d = C4573l6.m49388a(i3, false);
            this.f56033f = c4318e9.f54142i;
            this.f56034g = c4318e9.m47509b();
            while (i10 < dVar.f59726m.size()) {
                String str = c4318e9.f54146m;
                if (str != null && str.equals(dVar.f59726m.get(i10))) {
                    this.f56035h = i10;
                }
                i10++;
            }
            i10 = Integer.MAX_VALUE;
            this.f56035h = i10;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(h hVar) {
            AbstractC5205vg abstractC5205vgMo53171c = (this.f56029a && this.f56032d) ? C4573l6.f55966g : C4573l6.f55966g.mo53171c();
            return AbstractC5303y3.m54111e().mo54115a(this.f56032d, hVar.f56032d).mo54115a(this.f56029a, hVar.f56029a).mo54115a(this.f56031c, hVar.f56031c).mo54114a(Integer.valueOf(this.f56035h), Integer.valueOf(hVar.f56035h), AbstractC5205vg.m53166a().mo53171c()).mo54114a(Integer.valueOf(this.f56033f), Integer.valueOf(hVar.f56033f), this.f56030b.f59735v ? C4573l6.f55966g.mo53171c() : C4573l6.f55967h).mo54114a(Integer.valueOf(this.f56034g), Integer.valueOf(hVar.f56034g), abstractC5205vgMo53171c).mo54114a(Integer.valueOf(this.f56033f), Integer.valueOf(hVar.f56033f), abstractC5205vgMo53171c).mo54117d();
        }
    }

    public C4573l6(Context context) {
        this(context, new C4457i0.b());
    }

    public C4573l6(Context context, InterfaceC4391g8.b bVar) {
        this(d.m49409a(context), bVar);
    }

    public C4573l6(d dVar, InterfaceC4391g8.b bVar) {
        this.f55968d = bVar;
        this.f55969e = new AtomicReference(dVar);
    }

    /* JADX INFO: renamed from: a */
    protected static int m49379a(C4318e9 c4318e9, String str, boolean z2) {
        if (!TextUtils.isEmpty(str) && str.equals(c4318e9.f54137c)) {
            return 4;
        }
        String strM49384a = m49384a(str);
        String strM49384a2 = m49384a(c4318e9.f54137c);
        if (strM49384a2 == null || strM49384a == null) {
            return (z2 && strM49384a2 == null) ? 1 : 0;
        }
        if (strM49384a2.startsWith(strM49384a) || strM49384a.startsWith(strM49384a2)) {
            return 3;
        }
        return AbstractC5288xp.m53974b(strM49384a2, "-")[0].equals(AbstractC5288xp.m53974b(strM49384a, "-")[0]) ? 2 : 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ int m49380a(Integer num, Integer num2) {
        if (num.intValue() == -1) {
            return num2.intValue() == -1 ? 0 : -1;
        }
        if (num2.intValue() == -1) {
            return 1;
        }
        return num.intValue() - num2.intValue();
    }

    /* JADX WARN: Code duplicated, block: B:11:0x000f  */
    /* JADX INFO: renamed from: a */
    private static Point m49381a(boolean z2, int i3, int i4, int i5, int i6) {
        if (z2) {
            if ((i5 > i6) == (i3 > i4)) {
                i4 = i3;
                i3 = i4;
            }
        } else {
            i4 = i3;
            i3 = i4;
        }
        int i7 = i5 * i3;
        int i8 = i6 * i4;
        return i7 >= i8 ? new Point(i4, AbstractC5288xp.m53912a(i8, i5)) : new Point(AbstractC5288xp.m53912a(i7, i6), i3);
    }

    /* JADX INFO: renamed from: a */
    private static InterfaceC4391g8.a m49382a(C4840po c4840po, int[][] iArr, int i3, d dVar) {
        d dVar2 = dVar;
        int i4 = dVar2.f55992E ? 24 : 16;
        boolean z2 = dVar2.f55991D && (i3 & i4) != 0;
        int i5 = 0;
        while (i5 < c4840po.f57409a) {
            C4803oo c4803ooM50723a = c4840po.m50723a(i5);
            int i6 = i5;
            int[] iArrM49393a = m49393a(c4803ooM50723a, iArr[i5], z2, i4, dVar2.f59715a, dVar2.f59716b, dVar2.f59717c, dVar2.f59718d, dVar2.f59719f, dVar2.f59720g, dVar2.f59721h, dVar2.f59722i, dVar2.f59723j, dVar2.f59724k, dVar2.f59725l);
            if (iArrM49393a.length > 0) {
                return new InterfaceC4391g8.a(c4803ooM50723a, iArrM49393a);
            }
            i5 = i6 + 1;
            dVar2 = dVar;
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    private static InterfaceC4391g8.a m49383a(C4840po c4840po, int[][] iArr, d dVar) {
        int i3 = -1;
        C4803oo c4803oo = null;
        h hVar = null;
        for (int i4 = 0; i4 < c4840po.f57409a; i4++) {
            C4803oo c4803ooM50723a = c4840po.m50723a(i4);
            List listM49385a = m49385a(c4803ooM50723a, dVar.f59723j, dVar.f59724k, dVar.f59725l);
            int[] iArr2 = iArr[i4];
            for (int i5 = 0; i5 < c4803ooM50723a.f57279a; i5++) {
                C4318e9 c4318e9M50595a = c4803ooM50723a.m50595a(i5);
                if ((c4318e9M50595a.f54139f & Http2.INITIAL_MAX_FRAME_SIZE) == 0 && m49388a(iArr2[i5], dVar.f55997J)) {
                    h hVar2 = new h(c4318e9M50595a, dVar, iArr2[i5], listM49385a.contains(Integer.valueOf(i5)));
                    if ((hVar2.f56029a || dVar.f55990C) && (hVar == null || hVar2.compareTo(hVar) > 0)) {
                        c4803oo = c4803ooM50723a;
                        i3 = i5;
                        hVar = hVar2;
                    }
                }
            }
        }
        if (c4803oo == null) {
            return null;
        }
        return new InterfaceC4391g8.a(c4803oo, i3);
    }

    /* JADX INFO: renamed from: a */
    protected static String m49384a(String str) {
        if (TextUtils.isEmpty(str) || TextUtils.equals(str, C16907C.LANGUAGE_UNDETERMINED)) {
            return null;
        }
        return str;
    }

    /* JADX INFO: renamed from: a */
    private static List m49385a(C4803oo c4803oo, int i3, int i4, boolean z2) {
        int i5;
        ArrayList arrayList = new ArrayList(c4803oo.f57279a);
        for (int i6 = 0; i6 < c4803oo.f57279a; i6++) {
            arrayList.add(Integer.valueOf(i6));
        }
        if (i3 != Integer.MAX_VALUE && i4 != Integer.MAX_VALUE) {
            int i7 = Integer.MAX_VALUE;
            for (int i8 = 0; i8 < c4803oo.f57279a; i8++) {
                C4318e9 c4318e9M50595a = c4803oo.m50595a(i8);
                int i9 = c4318e9M50595a.f54151r;
                if (i9 > 0 && (i5 = c4318e9M50595a.f54152s) > 0) {
                    Point pointM49381a = m49381a(z2, i3, i4, i9, i5);
                    int i10 = c4318e9M50595a.f54151r;
                    int i11 = c4318e9M50595a.f54152s;
                    int i12 = i10 * i11;
                    if (i10 >= ((int) (pointM49381a.x * 0.98f)) && i11 >= ((int) (pointM49381a.y * 0.98f)) && i12 < i7) {
                        i7 = i12;
                    }
                }
            }
            if (i7 != Integer.MAX_VALUE) {
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    int iM47509b = c4803oo.m50595a(((Integer) arrayList.get(size)).intValue()).m47509b();
                    if (iM47509b == -1 || iM47509b > i7) {
                        arrayList.remove(size);
                    }
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    private static void m49386a(C4803oo c4803oo, int[] iArr, int i3, String str, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, List list) {
        for (int size = list.size() - 1; size >= 0; size--) {
            int iIntValue = ((Integer) list.get(size)).intValue();
            if (!m49390a(c4803oo.m50595a(iIntValue), str, iArr[iIntValue], i3, i4, i5, i6, i7, i8, i9, i10, i11)) {
                list.remove(size);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m49387a(AbstractC4945sc.a aVar, int[][][] iArr, C5096si[] c5096siArr, InterfaceC4391g8[] interfaceC4391g8Arr) {
        boolean z2;
        boolean z3 = false;
        int i3 = 0;
        int i4 = -1;
        int i5 = -1;
        while (true) {
            if (i3 >= aVar.m51497a()) {
                z2 = true;
                break;
            }
            int iM51498a = aVar.m51498a(i3);
            InterfaceC4391g8 interfaceC4391g8 = interfaceC4391g8Arr[i3];
            if ((iM51498a == 1 || iM51498a == 2) && interfaceC4391g8 != null && m49391a(iArr[i3], aVar.m51499b(i3), interfaceC4391g8)) {
                if (iM51498a == 1) {
                    if (i5 != -1) {
                        z2 = false;
                        break;
                    }
                    i5 = i3;
                } else {
                    if (i4 != -1) {
                        z2 = false;
                        break;
                    }
                    i4 = i3;
                }
            }
            i3++;
        }
        if (i5 != -1 && i4 != -1) {
            z3 = true;
        }
        if (z2 && z3) {
            C5096si c5096si = new C5096si(true);
            c5096siArr[i5] = c5096si;
            c5096siArr[i4] = c5096si;
        }
    }

    /* JADX INFO: renamed from: a */
    protected static boolean m49388a(int i3, boolean z2) {
        int iM47102d = d50.m47102d(i3);
        return iM47102d == 4 || (z2 && iM47102d == 3);
    }

    /* JADX INFO: renamed from: a */
    private static boolean m49389a(C4318e9 c4318e9, int i3, C4318e9 c4318e10, int i4, boolean z2, boolean z3, boolean z4) {
        int i5;
        int i6;
        String str;
        int i7;
        if (!m49388a(i3, false) || (i5 = c4318e9.f54142i) == -1 || i5 > i4) {
            return false;
        }
        if (!z4 && ((i7 = c4318e9.f54159z) == -1 || i7 != c4318e10.f54159z)) {
            return false;
        }
        if (z2 || ((str = c4318e9.f54146m) != null && TextUtils.equals(str, c4318e10.f54146m))) {
            return z3 || ((i6 = c4318e9.f54128A) != -1 && i6 == c4318e10.f54128A);
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    private static boolean m49390a(C4318e9 c4318e9, String str, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12) {
        int i13;
        if ((c4318e9.f54139f & Http2.INITIAL_MAX_FRAME_SIZE) != 0 || !m49388a(i3, false) || (i3 & i4) == 0) {
            return false;
        }
        if (str != null && !AbstractC5288xp.m53949a((Object) c4318e9.f54146m, (Object) str)) {
            return false;
        }
        int i14 = c4318e9.f54151r;
        if (i14 != -1 && (i9 > i14 || i14 > i5)) {
            return false;
        }
        int i15 = c4318e9.f54152s;
        if (i15 != -1 && (i10 > i15 || i15 > i6)) {
            return false;
        }
        float f3 = c4318e9.f54153t;
        return (f3 == -1.0f || (((float) i11) <= f3 && f3 <= ((float) i7))) && (i13 = c4318e9.f54142i) != -1 && i12 <= i13 && i13 <= i8;
    }

    /* JADX INFO: renamed from: a */
    private static boolean m49391a(int[][] iArr, C4840po c4840po, InterfaceC4391g8 interfaceC4391g8) {
        if (interfaceC4391g8 == null) {
            return false;
        }
        int iM50722a = c4840po.m50722a(interfaceC4391g8.mo47760a());
        for (int i3 = 0; i3 < interfaceC4391g8.mo47763b(); i3++) {
            if (d50.m47101c(iArr[iM50722a][interfaceC4391g8.mo47764b(i3)]) != 32) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: a */
    private static int[] m49392a(C4803oo c4803oo, int[] iArr, int i3, int i4, boolean z2, boolean z3, boolean z4) {
        C4318e9 c4318e9M50595a = c4803oo.m50595a(i3);
        int[] iArr2 = new int[c4803oo.f57279a];
        int i5 = 0;
        for (int i6 = 0; i6 < c4803oo.f57279a; i6++) {
            if (i6 == i3 || m49389a(c4803oo.m50595a(i6), iArr[i6], c4318e9M50595a, i4, z2, z3, z4)) {
                iArr2[i5] = i6;
                i5++;
            }
        }
        return Arrays.copyOf(iArr2, i5);
    }

    /* JADX INFO: renamed from: a */
    private static int[] m49393a(C4803oo c4803oo, int[] iArr, boolean z2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, boolean z3) {
        String str;
        int i14;
        int i15;
        HashSet hashSet;
        if (c4803oo.f57279a < 2) {
            return f55965f;
        }
        List listM49385a = m49385a(c4803oo, i12, i13, z3);
        if (listM49385a.size() < 2) {
            return f55965f;
        }
        if (z2) {
            str = null;
        } else {
            HashSet hashSet2 = new HashSet();
            String str2 = null;
            int i16 = 0;
            int i17 = 0;
            while (i17 < listM49385a.size()) {
                String str3 = c4803oo.m50595a(((Integer) listM49385a.get(i17)).intValue()).f54146m;
                if (hashSet2.add(str3)) {
                    i14 = i16;
                    i15 = i17;
                    hashSet = hashSet2;
                    int iM49394b = m49394b(c4803oo, iArr, i3, str3, i4, i5, i6, i7, i8, i9, i10, i11, listM49385a);
                    if (iM49394b > i14) {
                        i16 = iM49394b;
                        str2 = str3;
                    }
                    i17 = i15 + 1;
                    hashSet2 = hashSet;
                } else {
                    i14 = i16;
                    i15 = i17;
                    hashSet = hashSet2;
                }
                i16 = i14;
                i17 = i15 + 1;
                hashSet2 = hashSet;
            }
            str = str2;
        }
        m49386a(c4803oo, iArr, i3, str, i4, i5, i6, i7, i8, i9, i10, i11, listM49385a);
        return listM49385a.size() < 2 ? f55965f : AbstractC5126tb.m52618a(listM49385a);
    }

    /* JADX INFO: renamed from: b */
    private static int m49394b(C4803oo c4803oo, int[] iArr, int i3, String str, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, List list) {
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            int iIntValue = ((Integer) list.get(i13)).intValue();
            if (m49390a(c4803oo.m50595a(iIntValue), str, iArr[iIntValue], i3, i4, i5, i6, i7, i8, i9, i10, i11)) {
                i12++;
            }
        }
        return i12;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static /* synthetic */ int m49395b(Integer num, Integer num2) {
        return 0;
    }

    /* JADX INFO: renamed from: a */
    protected Pair m49400a(C4840po c4840po, int[][] iArr, int i3, d dVar, boolean z2) {
        InterfaceC4391g8.a aVar = null;
        b bVar = null;
        int i4 = -1;
        int i5 = -1;
        for (int i6 = 0; i6 < c4840po.f57409a; i6++) {
            C4803oo c4803ooM50723a = c4840po.m50723a(i6);
            int[] iArr2 = iArr[i6];
            for (int i7 = 0; i7 < c4803ooM50723a.f57279a; i7++) {
                if (m49388a(iArr2[i7], dVar.f55997J)) {
                    b bVar2 = new b(c4803ooM50723a.m50595a(i7), dVar, iArr2[i7]);
                    if ((bVar2.f55970a || dVar.f55993F) && (bVar == null || bVar2.compareTo(bVar) > 0)) {
                        i4 = i6;
                        i5 = i7;
                        bVar = bVar2;
                    }
                }
            }
        }
        if (i4 == -1) {
            return null;
        }
        C4803oo c4803ooM50723a2 = c4840po.m50723a(i4);
        if (!dVar.f59736w && !dVar.f59735v && z2) {
            int[] iArrM49392a = m49392a(c4803ooM50723a2, iArr[i4], i5, dVar.f59730q, dVar.f55994G, dVar.f55995H, dVar.f55996I);
            if (iArrM49392a.length > 1) {
                aVar = new InterfaceC4391g8.a(c4803ooM50723a2, iArrM49392a);
            }
        }
        if (aVar == null) {
            aVar = new InterfaceC4391g8.a(c4803ooM50723a2, i5);
        }
        return Pair.create(aVar, (b) AbstractC4198b1.m46363a(bVar));
    }

    /* JADX INFO: renamed from: a */
    protected Pair m49401a(C4840po c4840po, int[][] iArr, d dVar, String str) {
        int i3 = -1;
        C4803oo c4803oo = null;
        g gVar = null;
        for (int i4 = 0; i4 < c4840po.f57409a; i4++) {
            C4803oo c4803ooM50723a = c4840po.m50723a(i4);
            int[] iArr2 = iArr[i4];
            for (int i5 = 0; i5 < c4803ooM50723a.f57279a; i5++) {
                if (m49388a(iArr2[i5], dVar.f55997J)) {
                    g gVar2 = new g(c4803ooM50723a.m50595a(i5), dVar, iArr2[i5], str);
                    if (gVar2.f56020a && (gVar == null || gVar2.compareTo(gVar) > 0)) {
                        c4803oo = c4803ooM50723a;
                        i3 = i5;
                        gVar = gVar2;
                    }
                }
            }
        }
        if (c4803oo == null) {
            return null;
        }
        return Pair.create(new InterfaceC4391g8.a(c4803oo, i3), (g) AbstractC4198b1.m46363a(gVar));
    }

    @Override // com.applovin.impl.AbstractC4945sc
    /* JADX INFO: renamed from: a */
    protected final Pair mo49402a(AbstractC4945sc.a aVar, int[][][] iArr, int[] iArr2, InterfaceC4174ae.a aVar2, AbstractC4370fo abstractC4370fo) {
        d dVar = (d) this.f55969e.get();
        int iM51497a = aVar.m51497a();
        InterfaceC4391g8.a[] aVarArrM49404a = m49404a(aVar, iArr, iArr2, dVar);
        int i3 = 0;
        while (true) {
            if (i3 >= iM51497a) {
                break;
            }
            int iM51498a = aVar.m51498a(i3);
            if (dVar.m49419d(i3) || dVar.f59737x.contains(Integer.valueOf(iM51498a))) {
                aVarArrM49404a[i3] = null;
            } else {
                C4840po c4840poM51499b = aVar.m51499b(i3);
                if (dVar.m49418b(i3, c4840poM51499b)) {
                    f fVarM49417a = dVar.m49417a(i3, c4840poM51499b);
                    aVarArrM49404a[i3] = fVarM49417a != null ? new InterfaceC4391g8.a(c4840poM51499b.m50723a(fVarM49417a.f56016a), fVarM49417a.f56017b, fVarM49417a.f56019d) : null;
                }
            }
            i3++;
        }
        InterfaceC4391g8[] interfaceC4391g8ArrMo48216a = this.f55968d.mo48216a(aVarArrM49404a, m53223a(), aVar2, abstractC4370fo);
        C5096si[] c5096siArr = new C5096si[iM51497a];
        for (int i4 = 0; i4 < iM51497a; i4++) {
            c5096siArr[i4] = (dVar.m49419d(i4) || dVar.f59737x.contains(Integer.valueOf(aVar.m51498a(i4))) || (aVar.m51498a(i4) != -2 && interfaceC4391g8ArrMo48216a[i4] == null)) ? null : C5096si.f58718b;
        }
        if (dVar.f55998K) {
            m49387a(aVar, iArr, c5096siArr, interfaceC4391g8ArrMo48216a);
        }
        return Pair.create(c5096siArr, interfaceC4391g8ArrMo48216a);
    }

    /* JADX INFO: renamed from: a */
    protected InterfaceC4391g8.a m49403a(int i3, C4840po c4840po, int[][] iArr, d dVar) {
        C4803oo c4803oo = null;
        c cVar = null;
        int i4 = 0;
        for (int i5 = 0; i5 < c4840po.f57409a; i5++) {
            C4803oo c4803ooM50723a = c4840po.m50723a(i5);
            int[] iArr2 = iArr[i5];
            for (int i6 = 0; i6 < c4803ooM50723a.f57279a; i6++) {
                if (m49388a(iArr2[i6], dVar.f55997J)) {
                    c cVar2 = new c(c4803ooM50723a.m50595a(i6), iArr2[i6]);
                    if (cVar == null || cVar2.compareTo(cVar) > 0) {
                        c4803oo = c4803ooM50723a;
                        i4 = i6;
                        cVar = cVar2;
                    }
                }
            }
        }
        if (c4803oo == null) {
            return null;
        }
        return new InterfaceC4391g8.a(c4803oo, i4);
    }

    /* JADX INFO: renamed from: a */
    protected InterfaceC4391g8.a[] m49404a(AbstractC4945sc.a aVar, int[][][] iArr, int[] iArr2, d dVar) {
        int i3;
        String str;
        int i4;
        String str2;
        b bVar;
        int i5;
        int iM51497a = aVar.m51497a();
        InterfaceC4391g8.a[] aVarArr = new InterfaceC4391g8.a[iM51497a];
        int i6 = 0;
        boolean z2 = false;
        int i7 = 0;
        int i8 = 0;
        while (true) {
            i3 = 1;
            if (i7 >= iM51497a) {
                break;
            }
            if (2 == aVar.m51498a(i7)) {
                if (!z2) {
                    InterfaceC4391g8.a aVarM49405b = m49405b(aVar.m51499b(i7), iArr[i7], iArr2[i7], dVar, true);
                    aVarArr[i7] = aVarM49405b;
                    z2 = aVarM49405b != null;
                }
                i8 |= aVar.m51499b(i7).f57409a <= 0 ? 0 : 1;
            }
            i7++;
        }
        String str3 = null;
        b bVar2 = null;
        int i9 = -1;
        int i10 = 0;
        while (i10 < iM51497a) {
            if (i3 == aVar.m51498a(i10)) {
                i4 = i9;
                str2 = str3;
                bVar = bVar2;
                i5 = i10;
                Pair pairM49400a = m49400a(aVar.m51499b(i10), iArr[i10], iArr2[i10], dVar, dVar.f55999L || i8 == 0);
                if (pairM49400a != null && (bVar == null || ((b) pairM49400a.second).compareTo(bVar) > 0)) {
                    if (i4 != -1) {
                        aVarArr[i4] = null;
                    }
                    InterfaceC4391g8.a aVar2 = (InterfaceC4391g8.a) pairM49400a.first;
                    aVarArr[i5] = aVar2;
                    str3 = aVar2.f54639a.m50595a(aVar2.f54640b[0]).f54137c;
                    bVar2 = (b) pairM49400a.second;
                    i9 = i5;
                }
                i10 = i5 + 1;
                i3 = 1;
            } else {
                i4 = i9;
                str2 = str3;
                bVar = bVar2;
                i5 = i10;
            }
            i9 = i4;
            bVar2 = bVar;
            str3 = str2;
            i10 = i5 + 1;
            i3 = 1;
        }
        String str4 = str3;
        g gVar = null;
        int i11 = -1;
        while (i6 < iM51497a) {
            int iM51498a = aVar.m51498a(i6);
            if (iM51498a == 1) {
                str = str4;
            } else if (iM51498a == 2) {
                str = str4;
            } else if (iM51498a != 3) {
                aVarArr[i6] = m49403a(iM51498a, aVar.m51499b(i6), iArr[i6], dVar);
                str = str4;
            } else {
                str = str4;
                Pair pairM49401a = m49401a(aVar.m51499b(i6), iArr[i6], dVar, str);
                if (pairM49401a != null && (gVar == null || ((g) pairM49401a.second).compareTo(gVar) > 0)) {
                    if (i11 != -1) {
                        aVarArr[i11] = null;
                    }
                    aVarArr[i6] = (InterfaceC4391g8.a) pairM49401a.first;
                    gVar = (g) pairM49401a.second;
                    i11 = i6;
                }
            }
            i6++;
            str4 = str;
        }
        return aVarArr;
    }

    /* JADX INFO: renamed from: b */
    protected InterfaceC4391g8.a m49405b(C4840po c4840po, int[][] iArr, int i3, d dVar, boolean z2) {
        InterfaceC4391g8.a aVarM49382a = (dVar.f59736w || dVar.f59735v || !z2) ? null : m49382a(c4840po, iArr, i3, dVar);
        return aVarM49382a == null ? m49383a(c4840po, iArr, dVar) : aVarM49382a;
    }

    @Override // com.applovin.impl.AbstractC5213vo
    /* JADX INFO: renamed from: b */
    public boolean mo49406b() {
        return true;
    }
}
