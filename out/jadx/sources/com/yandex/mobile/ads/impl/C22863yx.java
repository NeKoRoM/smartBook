package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.graphics.Point;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.Spatializer;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Pair;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.media3.exoplayer.audio.ExecutorC2760x0;
import com.json.C14244x8;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.RandomAccess;
import okhttp3.internal.http2.Http2;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.yx */
/* JADX INFO: loaded from: classes6.dex */
public final class C22863yx extends mp0 {

    /* JADX INFO: renamed from: i */
    private static final m91<Integer> f161609i = m91.m138818a(new Comparator() { // from class: com.yandex.mobile.ads.impl.gz2
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return C22863yx.m143357a((Integer) obj, (Integer) obj2);
        }
    });

    /* JADX INFO: renamed from: j */
    private static final m91<Integer> f161610j = m91.m138818a(new Comparator() { // from class: com.yandex.mobile.ads.impl.hz2
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return C22863yx.m143368b((Integer) obj, (Integer) obj2);
        }
    });

    /* JADX INFO: renamed from: c */
    private final Object f161611c;

    /* JADX INFO: renamed from: d */
    private final o30.InterfaceC22161b f161612d;

    /* JADX INFO: renamed from: e */
    private final boolean f161613e;

    /* JADX INFO: renamed from: f */
    @GuardedBy
    private c f161614f;

    /* JADX INFO: renamed from: g */
    @Nullable
    @GuardedBy
    private e f161615g;

    /* JADX INFO: renamed from: h */
    @GuardedBy
    private C22443sf f161616h;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.yx$a */
    static final class a extends g<a> implements Comparable<a> {

        /* JADX INFO: renamed from: f */
        private final int f161617f;

        /* JADX INFO: renamed from: g */
        private final boolean f161618g;

        /* JADX INFO: renamed from: h */
        @Nullable
        private final String f161619h;

        /* JADX INFO: renamed from: i */
        private final c f161620i;

        /* JADX INFO: renamed from: j */
        private final boolean f161621j;

        /* JADX INFO: renamed from: k */
        private final int f161622k;

        /* JADX INFO: renamed from: l */
        private final int f161623l;

        /* JADX INFO: renamed from: m */
        private final int f161624m;

        /* JADX INFO: renamed from: n */
        private final boolean f161625n;

        /* JADX INFO: renamed from: o */
        private final int f161626o;

        /* JADX INFO: renamed from: p */
        private final int f161627p;

        /* JADX INFO: renamed from: q */
        private final boolean f161628q;

        /* JADX INFO: renamed from: r */
        private final int f161629r;

        /* JADX INFO: renamed from: s */
        private final int f161630s;

        /* JADX INFO: renamed from: t */
        private final int f161631t;

        /* JADX INFO: renamed from: u */
        private final int f161632u;

        /* JADX INFO: renamed from: v */
        private final boolean f161633v;

        /* JADX INFO: renamed from: w */
        private final boolean f161634w;

        public a(int i3, ry1 ry1Var, int i4, c cVar, int i5, boolean z2, vd1<k80> vd1Var) {
            int i6;
            int iM143356a;
            int iM143356a2;
            super(i3, i4, ry1Var);
            this.f161620i = cVar;
            this.f161619h = C22863yx.m143369b(this.f161689e.f154446d);
            this.f161621j = C22863yx.m143367a(false, i5);
            int i7 = 0;
            while (true) {
                i6 = Integer.MAX_VALUE;
                if (i7 >= cVar.f161112o.size()) {
                    i7 = Integer.MAX_VALUE;
                    iM143356a = 0;
                    break;
                } else {
                    iM143356a = C22863yx.m143356a(this.f161689e, cVar.f161112o.get(i7), false);
                    if (iM143356a > 0) {
                        break;
                    } else {
                        i7++;
                    }
                }
            }
            this.f161623l = i7;
            this.f161622k = iM143356a;
            this.f161624m = C22863yx.m143355a(this.f161689e.f154448f, cVar.f161113p);
            k80 k80Var = this.f161689e;
            int i8 = k80Var.f154448f;
            this.f161625n = i8 == 0 || (i8 & 1) != 0;
            this.f161628q = (k80Var.f154447e & 1) != 0;
            int i9 = k80Var.f154468z;
            this.f161629r = i9;
            this.f161630s = k80Var.f154437A;
            int i10 = k80Var.f154451i;
            this.f161631t = i10;
            this.f161618g = (i10 == -1 || i10 <= cVar.f161115r) && (i9 == -1 || i9 <= cVar.f161114q) && vd1Var.apply(k80Var);
            String[] strArrM141322d = u12.m141322d();
            int i11 = 0;
            while (true) {
                if (i11 >= strArrM141322d.length) {
                    i11 = Integer.MAX_VALUE;
                    iM143356a2 = 0;
                    break;
                } else {
                    iM143356a2 = C22863yx.m143356a(this.f161689e, strArrM141322d[i11], false);
                    if (iM143356a2 > 0) {
                        break;
                    } else {
                        i11++;
                    }
                }
            }
            this.f161626o = i11;
            this.f161627p = iM143356a2;
            for (int i12 = 0; i12 < cVar.f161116s.size(); i12++) {
                String str = this.f161689e.f154455m;
                if (str != null && str.equals(cVar.f161116s.get(i12))) {
                    i6 = i12;
                    break;
                }
            }
            this.f161632u = i6;
            this.f161633v = yo2.m143304a(i5) == 128;
            this.f161634w = yo2.m143306c(i5) == 64;
            this.f161617f = m143386a(z2, i5);
        }

        /* JADX INFO: renamed from: a */
        public static int m143385a(List<a> list, List<a> list2) {
            return ((a) Collections.max(list)).compareTo((a) Collections.max(list2));
        }

        /* JADX INFO: renamed from: a */
        private int m143386a(boolean z2, int i3) {
            if (!C22863yx.m143367a(this.f161620i.f161648M, i3)) {
                return 0;
            }
            if (!this.f161618g && !this.f161620i.f161642G) {
                return 0;
            }
            if (C22863yx.m143367a(false, i3) && this.f161618g && this.f161689e.f154451i != -1) {
                c cVar = this.f161620i;
                if (!cVar.f161122y && !cVar.f161121x && (cVar.f161650O || !z2)) {
                    return 2;
                }
            }
            return 1;
        }

        @Override // com.yandex.mobile.ads.impl.C22863yx.g
        /* JADX INFO: renamed from: a */
        public final int mo143387a() {
            return this.f161617f;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final int compareTo(a aVar) {
            m91 m91VarMo134965b = (this.f161618g && this.f161621j) ? C22863yx.f161609i : C22863yx.f161609i.mo134965b();
            AbstractC22139no abstractC22139noMo139208a = AbstractC22139no.m139201b().mo139209a(this.f161621j, aVar.f161621j).mo139208a(Integer.valueOf(this.f161623l), Integer.valueOf(aVar.f161623l), m91.m138817a().mo134965b()).mo139206a(this.f161622k, aVar.f161622k).mo139206a(this.f161624m, aVar.f161624m).mo139209a(this.f161628q, aVar.f161628q).mo139209a(this.f161625n, aVar.f161625n).mo139208a(Integer.valueOf(this.f161626o), Integer.valueOf(aVar.f161626o), m91.m138817a().mo134965b()).mo139206a(this.f161627p, aVar.f161627p).mo139209a(this.f161618g, aVar.f161618g).mo139208a(Integer.valueOf(this.f161632u), Integer.valueOf(aVar.f161632u), m91.m138817a().mo134965b()).mo139208a(Integer.valueOf(this.f161631t), Integer.valueOf(aVar.f161631t), this.f161620i.f161121x ? C22863yx.f161609i.mo134965b() : C22863yx.f161610j).mo139209a(this.f161633v, aVar.f161633v).mo139209a(this.f161634w, aVar.f161634w).mo139208a(Integer.valueOf(this.f161629r), Integer.valueOf(aVar.f161629r), m91VarMo134965b).mo139208a(Integer.valueOf(this.f161630s), Integer.valueOf(aVar.f161630s), m91VarMo134965b);
            Integer numValueOf = Integer.valueOf(this.f161631t);
            Integer numValueOf2 = Integer.valueOf(aVar.f161631t);
            if (!u12.m141302a(this.f161619h, aVar.f161619h)) {
                m91VarMo134965b = C22863yx.f161610j;
            }
            return abstractC22139noMo139208a.mo139208a(numValueOf, numValueOf2, m91VarMo134965b).mo139205a();
        }

        @Override // com.yandex.mobile.ads.impl.C22863yx.g
        /* JADX INFO: renamed from: a */
        public final boolean mo143389a(g gVar) {
            int i3;
            String str;
            int i4;
            a aVar = (a) gVar;
            c cVar = this.f161620i;
            if ((cVar.f161645J || ((i4 = this.f161689e.f154468z) != -1 && i4 == aVar.f161689e.f154468z)) && (cVar.f161643H || ((str = this.f161689e.f154455m) != null && TextUtils.equals(str, aVar.f161689e.f154455m)))) {
                c cVar2 = this.f161620i;
                if ((cVar2.f161644I || ((i3 = this.f161689e.f154437A) != -1 && i3 == aVar.f161689e.f154437A)) && (cVar2.f161646K || (this.f161633v == aVar.f161633v && this.f161634w == aVar.f161634w))) {
                    return true;
                }
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.yx$b */
    /* JADX INFO: loaded from: classes5.dex */
    private static final class b implements Comparable<b> {

        /* JADX INFO: renamed from: b */
        private final boolean f161635b;

        /* JADX INFO: renamed from: c */
        private final boolean f161636c;

        public b(k80 k80Var, int i3) {
            this.f161635b = (k80Var.f154447e & 1) != 0;
            this.f161636c = C22863yx.m143367a(false, i3);
        }

        @Override // java.lang.Comparable
        public final int compareTo(b bVar) {
            b bVar2 = bVar;
            return AbstractC22139no.m139201b().mo139209a(this.f161636c, bVar2.f161636c).mo139209a(this.f161635b, bVar2.f161635b).mo139205a();
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.yx$c */
    /* JADX INFO: loaded from: classes12.dex */
    public static final class c extends xy1 {

        /* JADX INFO: renamed from: R */
        public static final c f161637R = new c(new a());

        /* JADX INFO: renamed from: C */
        public final boolean f161638C;

        /* JADX INFO: renamed from: D */
        public final boolean f161639D;

        /* JADX INFO: renamed from: E */
        public final boolean f161640E;

        /* JADX INFO: renamed from: F */
        public final boolean f161641F;

        /* JADX INFO: renamed from: G */
        public final boolean f161642G;

        /* JADX INFO: renamed from: H */
        public final boolean f161643H;

        /* JADX INFO: renamed from: I */
        public final boolean f161644I;

        /* JADX INFO: renamed from: J */
        public final boolean f161645J;

        /* JADX INFO: renamed from: K */
        public final boolean f161646K;

        /* JADX INFO: renamed from: L */
        public final boolean f161647L;

        /* JADX INFO: renamed from: M */
        public final boolean f161648M;

        /* JADX INFO: renamed from: N */
        public final boolean f161649N;

        /* JADX INFO: renamed from: O */
        public final boolean f161650O;

        /* JADX INFO: renamed from: P */
        private final SparseArray<Map<sy1, d>> f161651P;

        /* JADX INFO: renamed from: Q */
        private final SparseBooleanArray f161652Q;

        /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.yx$c$a */
        /* JADX INFO: loaded from: classes3.dex */
        public static final class a extends xy1.C22793a {

            /* JADX INFO: renamed from: A */
            private boolean f161653A;

            /* JADX INFO: renamed from: B */
            private boolean f161654B;

            /* JADX INFO: renamed from: C */
            private boolean f161655C;

            /* JADX INFO: renamed from: D */
            private boolean f161656D;

            /* JADX INFO: renamed from: E */
            private boolean f161657E;

            /* JADX INFO: renamed from: F */
            private boolean f161658F;

            /* JADX INFO: renamed from: G */
            private boolean f161659G;

            /* JADX INFO: renamed from: H */
            private boolean f161660H;

            /* JADX INFO: renamed from: I */
            private boolean f161661I;

            /* JADX INFO: renamed from: J */
            private boolean f161662J;

            /* JADX INFO: renamed from: K */
            private boolean f161663K;

            /* JADX INFO: renamed from: L */
            private boolean f161664L;

            /* JADX INFO: renamed from: M */
            private boolean f161665M;

            /* JADX INFO: renamed from: N */
            private final SparseArray<Map<sy1, d>> f161666N;

            /* JADX INFO: renamed from: O */
            private final SparseBooleanArray f161667O;

            @Deprecated
            public a() {
                this.f161666N = new SparseArray<>();
                this.f161667O = new SparseBooleanArray();
                m143413a();
            }

            public a(Context context) {
                super(context);
                this.f161666N = new SparseArray<>();
                this.f161667O = new SparseBooleanArray();
                m143413a();
            }

            private a(Bundle bundle) {
                super(bundle);
                m143413a();
                c cVar = c.f161637R;
                m143426l(bundle.getBoolean(xy1.m142889a(1000), cVar.f161638C));
                m143421g(bundle.getBoolean(xy1.m142889a(1001), cVar.f161639D));
                m143422h(bundle.getBoolean(xy1.m142889a(1002), cVar.f161640E));
                m143420f(bundle.getBoolean(xy1.m142889a(C14244x8.f104565j), cVar.f161641F));
                m143424j(bundle.getBoolean(xy1.m142889a(1003), cVar.f161642G));
                m143417c(bundle.getBoolean(xy1.m142889a(1004), cVar.f161643H));
                m143418d(bundle.getBoolean(xy1.m142889a(1005), cVar.f161644I));
                m143415a(bundle.getBoolean(xy1.m142889a(1006), cVar.f161645J));
                m143416b(bundle.getBoolean(xy1.m142889a(1015), cVar.f161646K));
                m143423i(bundle.getBoolean(xy1.m142889a(C14244x8.f104567l), cVar.f161647L));
                m143425k(bundle.getBoolean(xy1.m142889a(1007), cVar.f161648M));
                m143427m(bundle.getBoolean(xy1.m142889a(1008), cVar.f161649N));
                m143419e(bundle.getBoolean(xy1.m142889a(1009), cVar.f161650O));
                this.f161666N = new SparseArray<>();
                m143414a(bundle);
                this.f161667O = m143412a(bundle.getIntArray(xy1.m142889a(C14244x8.f104564i)));
            }

            /* JADX INFO: renamed from: a */
            private static SparseBooleanArray m143412a(@Nullable int[] iArr) {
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
            private void m143413a() {
                this.f161653A = true;
                this.f161654B = false;
                this.f161655C = true;
                this.f161656D = false;
                this.f161657E = true;
                this.f161658F = false;
                this.f161659G = false;
                this.f161660H = false;
                this.f161661I = false;
                this.f161662J = true;
                this.f161663K = true;
                this.f161664L = false;
                this.f161665M = true;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX INFO: renamed from: a */
            private void m143414a(Bundle bundle) {
                SparseArray sparseArray;
                int[] intArray = bundle.getIntArray(Integer.toString(1010, 36));
                ArrayList parcelableArrayList = bundle.getParcelableArrayList(Integer.toString(1011, 36));
                yf0 yf0VarM143224h = parcelableArrayList == null ? yf0.m143224h() : C21677gk.m136727a(sy1.f158521f, parcelableArrayList);
                SparseArray sparseParcelableArray = bundle.getSparseParcelableArray(Integer.toString(1012, 36));
                if (sparseParcelableArray == null) {
                    sparseArray = new SparseArray();
                } else {
                    InterfaceC21614fk.a<d> aVar = d.f161668e;
                    SparseArray sparseArray2 = new SparseArray(sparseParcelableArray.size());
                    for (int i3 = 0; i3 < sparseParcelableArray.size(); i3++) {
                        sparseArray2.put(sparseParcelableArray.keyAt(i3), aVar.fromBundle((Bundle) sparseParcelableArray.valueAt(i3)));
                    }
                    sparseArray = sparseArray2;
                }
                if (intArray == null || intArray.length != yf0VarM143224h.size()) {
                    return;
                }
                for (int i4 = 0; i4 < intArray.length; i4++) {
                    int i5 = intArray[i4];
                    sy1 sy1Var = (sy1) yf0VarM143224h.get(i4);
                    d dVar = (d) sparseArray.get(i4);
                    Map<sy1, d> map = this.f161666N.get(i5);
                    if (map == null) {
                        map = new HashMap<>();
                        this.f161666N.put(i5, map);
                    }
                    if (!map.containsKey(sy1Var) || !u12.m141302a(map.get(sy1Var), dVar)) {
                        map.put(sy1Var, dVar);
                    }
                }
            }

            @Override // com.yandex.mobile.ads.impl.xy1.C22793a
            /* JADX INFO: renamed from: a */
            public final xy1.C22793a mo142917a(int i3, int i4) {
                super.mo142917a(i3, i4);
                return this;
            }

            @Override // com.yandex.mobile.ads.impl.xy1.C22793a
            /* JADX INFO: renamed from: a */
            public final void mo142918a(Context context) {
                super.mo142918a(context);
            }

            /* JADX INFO: renamed from: a */
            public final void m143415a(boolean z2) {
                this.f161660H = z2;
            }

            @Override // com.yandex.mobile.ads.impl.xy1.C22793a
            /* JADX INFO: renamed from: b */
            public final void mo142919b(Context context) {
                Point pointM141316c = u12.m141316c(context);
                super.mo142917a(pointM141316c.x, pointM141316c.y);
            }

            /* JADX INFO: renamed from: b */
            public final void m143416b(boolean z2) {
                this.f161661I = z2;
            }

            /* JADX INFO: renamed from: c */
            public final void m143417c(boolean z2) {
                this.f161658F = z2;
            }

            /* JADX INFO: renamed from: d */
            public final void m143418d(boolean z2) {
                this.f161659G = z2;
            }

            /* JADX INFO: renamed from: e */
            public final void m143419e(boolean z2) {
                this.f161665M = z2;
            }

            /* JADX INFO: renamed from: f */
            public final void m143420f(boolean z2) {
                this.f161656D = z2;
            }

            /* JADX INFO: renamed from: g */
            public final void m143421g(boolean z2) {
                this.f161654B = z2;
            }

            /* JADX INFO: renamed from: h */
            public final void m143422h(boolean z2) {
                this.f161655C = z2;
            }

            /* JADX INFO: renamed from: i */
            public final void m143423i(boolean z2) {
                this.f161662J = z2;
            }

            /* JADX INFO: renamed from: j */
            public final void m143424j(boolean z2) {
                this.f161657E = z2;
            }

            /* JADX INFO: renamed from: k */
            public final void m143425k(boolean z2) {
                this.f161663K = z2;
            }

            /* JADX INFO: renamed from: l */
            public final void m143426l(boolean z2) {
                this.f161653A = z2;
            }

            /* JADX INFO: renamed from: m */
            public final void m143427m(boolean z2) {
                this.f161664L = z2;
            }
        }

        static {
            new InterfaceC21614fk.a() { // from class: com.yandex.mobile.ads.impl.kz2
                @Override // com.yandex.mobile.ads.impl.InterfaceC21614fk.a
                public final InterfaceC21614fk fromBundle(Bundle bundle) {
                    return C22863yx.c.m143393b(bundle);
                }
            };
        }

        private c(a aVar) {
            super(aVar);
            this.f161638C = aVar.f161653A;
            this.f161639D = aVar.f161654B;
            this.f161640E = aVar.f161655C;
            this.f161641F = aVar.f161656D;
            this.f161642G = aVar.f161657E;
            this.f161643H = aVar.f161658F;
            this.f161644I = aVar.f161659G;
            this.f161645J = aVar.f161660H;
            this.f161646K = aVar.f161661I;
            this.f161647L = aVar.f161662J;
            this.f161648M = aVar.f161663K;
            this.f161649N = aVar.f161664L;
            this.f161650O = aVar.f161665M;
            this.f161651P = aVar.f161666N;
            this.f161652Q = aVar.f161667O;
        }

        /* JADX INFO: renamed from: a */
        public static c m143392a(Context context) {
            return new c(new a(context));
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public static c m143393b(Bundle bundle) {
            return new c(new a(bundle));
        }

        @Override // com.yandex.mobile.ads.impl.xy1
        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || c.class != obj.getClass()) {
                return false;
            }
            c cVar = (c) obj;
            if (super.equals(cVar) && this.f161638C == cVar.f161638C && this.f161639D == cVar.f161639D && this.f161640E == cVar.f161640E && this.f161641F == cVar.f161641F && this.f161642G == cVar.f161642G && this.f161643H == cVar.f161643H && this.f161644I == cVar.f161644I && this.f161645J == cVar.f161645J && this.f161646K == cVar.f161646K && this.f161647L == cVar.f161647L && this.f161648M == cVar.f161648M && this.f161649N == cVar.f161649N && this.f161650O == cVar.f161650O) {
                SparseBooleanArray sparseBooleanArray = this.f161652Q;
                SparseBooleanArray sparseBooleanArray2 = cVar.f161652Q;
                int size = sparseBooleanArray.size();
                if (sparseBooleanArray2.size() == size) {
                    for (int i3 = 0; i3 < size; i3++) {
                        if (sparseBooleanArray2.indexOfKey(sparseBooleanArray.keyAt(i3)) >= 0) {
                        }
                    }
                    SparseArray<Map<sy1, d>> sparseArray = this.f161651P;
                    SparseArray<Map<sy1, d>> sparseArray2 = cVar.f161651P;
                    int size2 = sparseArray.size();
                    if (sparseArray2.size() == size2) {
                        for (int i4 = 0; i4 < size2; i4++) {
                            int iIndexOfKey = sparseArray2.indexOfKey(sparseArray.keyAt(i4));
                            if (iIndexOfKey >= 0) {
                                Map<sy1, d> mapValueAt = sparseArray.valueAt(i4);
                                Map<sy1, d> mapValueAt2 = sparseArray2.valueAt(iIndexOfKey);
                                if (mapValueAt2.size() == mapValueAt.size()) {
                                    for (Map.Entry<sy1, d> entry : mapValueAt.entrySet()) {
                                        sy1 key = entry.getKey();
                                        if (!mapValueAt2.containsKey(key) || !u12.m141302a(entry.getValue(), mapValueAt2.get(key))) {
                                        }
                                    }
                                }
                            }
                        }
                        return true;
                    }
                }
            }
            return false;
        }

        @Override // com.yandex.mobile.ads.impl.xy1
        public final int hashCode() {
            return ((((((((((((((((((((((((((super.hashCode() + 31) * 31) + (this.f161638C ? 1 : 0)) * 31) + (this.f161639D ? 1 : 0)) * 31) + (this.f161640E ? 1 : 0)) * 31) + (this.f161641F ? 1 : 0)) * 31) + (this.f161642G ? 1 : 0)) * 31) + (this.f161643H ? 1 : 0)) * 31) + (this.f161644I ? 1 : 0)) * 31) + (this.f161645J ? 1 : 0)) * 31) + (this.f161646K ? 1 : 0)) * 31) + (this.f161647L ? 1 : 0)) * 31) + (this.f161648M ? 1 : 0)) * 31) + (this.f161649N ? 1 : 0)) * 31) + (this.f161650O ? 1 : 0);
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.yx$d */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class d implements InterfaceC21614fk {

        /* JADX INFO: renamed from: e */
        public static final InterfaceC21614fk.a<d> f161668e = new InterfaceC21614fk.a() { // from class: com.yandex.mobile.ads.impl.lz2
            @Override // com.yandex.mobile.ads.impl.InterfaceC21614fk.a
            public final InterfaceC21614fk fromBundle(Bundle bundle) {
                return C22863yx.d.m143428a(bundle);
            }
        };

        /* JADX INFO: renamed from: b */
        public final int f161669b;

        /* JADX INFO: renamed from: c */
        public final int[] f161670c;

        /* JADX INFO: renamed from: d */
        public final int f161671d;

        public d(int i3, int i4, int[] iArr) {
            this.f161669b = i3;
            int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length);
            this.f161670c = iArrCopyOf;
            this.f161671d = i4;
            Arrays.sort(iArrCopyOf);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public static d m143428a(Bundle bundle) {
            int i3 = bundle.getInt(Integer.toString(0, 36), -1);
            int[] intArray = bundle.getIntArray(Integer.toString(1, 36));
            int i4 = bundle.getInt(Integer.toString(2, 36), -1);
            if (i3 < 0 || i4 < 0) {
                throw new IllegalArgumentException();
            }
            intArray.getClass();
            return new d(i3, i4, intArray);
        }

        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || d.class != obj.getClass()) {
                return false;
            }
            d dVar = (d) obj;
            return this.f161669b == dVar.f161669b && Arrays.equals(this.f161670c, dVar.f161670c) && this.f161671d == dVar.f161671d;
        }

        public final int hashCode() {
            return ((Arrays.hashCode(this.f161670c) + (this.f161669b * 31)) * 31) + this.f161671d;
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.yx$e */
    /* JADX INFO: loaded from: classes8.dex */
    @RequiresApi
    private static class e {

        /* JADX INFO: renamed from: a */
        private final Spatializer f161672a;

        /* JADX INFO: renamed from: b */
        private final boolean f161673b;

        /* JADX INFO: renamed from: c */
        @Nullable
        private Handler f161674c;

        /* JADX INFO: renamed from: d */
        @Nullable
        private Spatializer.OnSpatializerStateChangedListener f161675d;

        /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.yx$e$a */
        /* JADX INFO: loaded from: classes13.dex */
        final class a implements Spatializer.OnSpatializerStateChangedListener {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ C22863yx f161676a;

            a(C22863yx c22863yx) {
                this.f161676a = c22863yx;
            }

            @Override // android.media.Spatializer.OnSpatializerStateChangedListener
            public final void onSpatializerAvailableChanged(Spatializer spatializer, boolean z2) {
                this.f161676a.m143370e();
            }

            @Override // android.media.Spatializer.OnSpatializerStateChangedListener
            public final void onSpatializerEnabledChanged(Spatializer spatializer, boolean z2) {
                this.f161676a.m143370e();
            }
        }

        private e(Spatializer spatializer) {
            this.f161672a = spatializer;
            this.f161673b = spatializer.getImmersiveAudioLevel() != 0;
        }

        @Nullable
        /* JADX INFO: renamed from: a */
        public static e m143430a(Context context) {
            AudioManager audioManager = (AudioManager) context.getSystemService("audio");
            if (audioManager == null) {
                return null;
            }
            return new e(audioManager.getSpatializer());
        }

        /* JADX INFO: renamed from: a */
        public final void m143432a(C22863yx c22863yx, Looper looper) {
            if (this.f161675d == null && this.f161674c == null) {
                this.f161675d = new a(c22863yx);
                Handler handler = new Handler(looper);
                this.f161674c = handler;
                this.f161672a.addOnSpatializerStateChangedListener(new ExecutorC2760x0(handler), this.f161675d);
            }
        }

        /* JADX INFO: renamed from: a */
        public final boolean m143433a() {
            return this.f161672a.isAvailable();
        }

        /* JADX INFO: renamed from: a */
        public final boolean m143434a(k80 k80Var, C22443sf c22443sf) {
            AudioFormat.Builder channelMask = new AudioFormat.Builder().setEncoding(2).setChannelMask(u12.m141275a((MimeTypes.AUDIO_E_AC3_JOC.equals(k80Var.f154455m) && k80Var.f154468z == 16) ? 12 : k80Var.f154468z));
            int i3 = k80Var.f154437A;
            if (i3 != -1) {
                channelMask.setSampleRate(i3);
            }
            return this.f161672a.canBeSpatialized(c22443sf.m140710a().f158340a, channelMask.build());
        }

        /* JADX INFO: renamed from: b */
        public final boolean m143435b() {
            return this.f161672a.isEnabled();
        }

        /* JADX INFO: renamed from: c */
        public final void m143436c() {
            Spatializer.OnSpatializerStateChangedListener onSpatializerStateChangedListener = this.f161675d;
            if (onSpatializerStateChangedListener == null || this.f161674c == null) {
                return;
            }
            this.f161672a.removeOnSpatializerStateChangedListener(onSpatializerStateChangedListener);
            Handler handler = this.f161674c;
            int i3 = u12.f159069a;
            handler.removeCallbacksAndMessages(null);
            this.f161674c = null;
            this.f161675d = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.yx$f */
    /* JADX INFO: loaded from: classes5.dex */
    static final class f extends g<f> implements Comparable<f> {

        /* JADX INFO: renamed from: f */
        private final int f161677f;

        /* JADX INFO: renamed from: g */
        private final boolean f161678g;

        /* JADX INFO: renamed from: h */
        private final boolean f161679h;

        /* JADX INFO: renamed from: i */
        private final boolean f161680i;

        /* JADX INFO: renamed from: j */
        private final int f161681j;

        /* JADX INFO: renamed from: k */
        private final int f161682k;

        /* JADX INFO: renamed from: l */
        private final int f161683l;

        /* JADX INFO: renamed from: m */
        private final int f161684m;

        /* JADX INFO: renamed from: n */
        private final boolean f161685n;

        public f(int i3, ry1 ry1Var, int i4, c cVar, int i5, @Nullable String str) {
            int iM143356a;
            super(i3, i4, ry1Var);
            int i6 = 0;
            this.f161678g = C22863yx.m143367a(false, i5);
            int i7 = this.f161689e.f154447e & (~cVar.f161119v);
            this.f161679h = (i7 & 1) != 0;
            this.f161680i = (i7 & 2) != 0;
            yf0<String> yf0VarM143217a = cVar.f161117t.isEmpty() ? yf0.m143217a("") : cVar.f161117t;
            int i8 = 0;
            while (true) {
                if (i8 >= yf0VarM143217a.size()) {
                    i8 = Integer.MAX_VALUE;
                    iM143356a = 0;
                    break;
                } else {
                    iM143356a = C22863yx.m143356a(this.f161689e, yf0VarM143217a.get(i8), cVar.f161120w);
                    if (iM143356a > 0) {
                        break;
                    } else {
                        i8++;
                    }
                }
            }
            this.f161681j = i8;
            this.f161682k = iM143356a;
            int iM143355a = C22863yx.m143355a(this.f161689e.f154448f, cVar.f161118u);
            this.f161683l = iM143355a;
            this.f161685n = (this.f161689e.f154448f & 1088) != 0;
            int iM143356a2 = C22863yx.m143356a(this.f161689e, str, C22863yx.m143369b(str) == null);
            this.f161684m = iM143356a2;
            boolean z2 = iM143356a > 0 || (cVar.f161117t.isEmpty() && iM143355a > 0) || this.f161679h || (this.f161680i && iM143356a2 > 0);
            if (C22863yx.m143367a(cVar.f161648M, i5) && z2) {
                i6 = 1;
            }
            this.f161677f = i6;
        }

        /* JADX INFO: renamed from: a */
        public static int m143437a(List<f> list, List<f> list2) {
            return list.get(0).compareTo(list2.get(0));
        }

        @Override // com.yandex.mobile.ads.impl.C22863yx.g
        /* JADX INFO: renamed from: a */
        public final int mo143387a() {
            return this.f161677f;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final int compareTo(f fVar) {
            AbstractC22139no abstractC22139noMo139206a = AbstractC22139no.m139201b().mo139209a(this.f161678g, fVar.f161678g).mo139208a(Integer.valueOf(this.f161681j), Integer.valueOf(fVar.f161681j), m91.m138817a().mo134965b()).mo139206a(this.f161682k, fVar.f161682k).mo139206a(this.f161683l, fVar.f161683l).mo139209a(this.f161679h, fVar.f161679h).mo139208a(Boolean.valueOf(this.f161680i), Boolean.valueOf(fVar.f161680i), this.f161682k == 0 ? m91.m138817a() : m91.m138817a().mo134965b()).mo139206a(this.f161684m, fVar.f161684m);
            if (this.f161683l == 0) {
                abstractC22139noMo139206a = abstractC22139noMo139206a.mo139210b(this.f161685n, fVar.f161685n);
            }
            return abstractC22139noMo139206a.mo139205a();
        }

        @Override // com.yandex.mobile.ads.impl.C22863yx.g
        /* JADX INFO: renamed from: a */
        public final /* bridge */ /* synthetic */ boolean mo143389a(g gVar) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.yx$g */
    static abstract class g<T extends g<T>> {

        /* JADX INFO: renamed from: b */
        public final int f161686b;

        /* JADX INFO: renamed from: c */
        public final ry1 f161687c;

        /* JADX INFO: renamed from: d */
        public final int f161688d;

        /* JADX INFO: renamed from: e */
        public final k80 f161689e;

        /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.yx$g$a */
        /* JADX INFO: loaded from: classes3.dex */
        public interface a<T extends g<T>> {
            /* JADX INFO: renamed from: a */
            List<T> mo134658a(int i3, ry1 ry1Var, int[] iArr);
        }

        public g(int i3, int i4, ry1 ry1Var) {
            this.f161686b = i3;
            this.f161687c = ry1Var;
            this.f161688d = i4;
            this.f161689e = ry1Var.m140585a(i4);
        }

        /* JADX INFO: renamed from: a */
        public abstract int mo143387a();

        /* JADX INFO: renamed from: a */
        public abstract boolean mo143389a(T t2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.yx$h */
    /* JADX INFO: loaded from: classes2.dex */
    static final class h extends g<h> {

        /* JADX INFO: renamed from: f */
        private final boolean f161690f;

        /* JADX INFO: renamed from: g */
        private final c f161691g;

        /* JADX INFO: renamed from: h */
        private final boolean f161692h;

        /* JADX INFO: renamed from: i */
        private final boolean f161693i;

        /* JADX INFO: renamed from: j */
        private final int f161694j;

        /* JADX INFO: renamed from: k */
        private final int f161695k;

        /* JADX INFO: renamed from: l */
        private final int f161696l;

        /* JADX INFO: renamed from: m */
        private final int f161697m;

        /* JADX INFO: renamed from: n */
        private final boolean f161698n;

        /* JADX INFO: renamed from: o */
        private final boolean f161699o;

        /* JADX INFO: renamed from: p */
        private final int f161700p;

        /* JADX INFO: renamed from: q */
        private final boolean f161701q;

        /* JADX INFO: renamed from: r */
        private final boolean f161702r;

        /* JADX INFO: renamed from: s */
        private final int f161703s;

        /* JADX WARN: Code duplicated, block: B:31:0x004b  */
        /* JADX WARN: Code duplicated, block: B:51:0x0079  */
        public h(int i3, ry1 ry1Var, int i4, c cVar, int i5, int i6, boolean z2) {
            boolean z3;
            boolean z4;
            k80 k80Var;
            int i7;
            int i8;
            int i9;
            k80 k80Var2;
            int i10;
            int i11;
            int i12;
            super(i3, i4, ry1Var);
            this.f161691g = cVar;
            int i13 = cVar.f161640E ? 24 : 16;
            this.f161699o = cVar.f161639D && (i6 & i13) != 0;
            if (!z2 || (((i10 = (k80Var2 = this.f161689e).f154460r) != -1 && i10 > cVar.f161099b) || ((i11 = k80Var2.f154461s) != -1 && i11 > cVar.f161100c))) {
                z3 = false;
            } else {
                float f3 = k80Var2.f154462t;
                if ((f3 == -1.0f || f3 <= cVar.f161101d) && ((i12 = k80Var2.f154451i) == -1 || i12 <= cVar.f161102e)) {
                    z3 = true;
                } else {
                    z3 = false;
                }
            }
            this.f161690f = z3;
            if (!z2 || (((i7 = (k80Var = this.f161689e).f154460r) != -1 && i7 < cVar.f161103f) || ((i8 = k80Var.f154461s) != -1 && i8 < cVar.f161104g))) {
                z4 = false;
            } else {
                float f4 = k80Var.f154462t;
                if ((f4 == -1.0f || f4 >= cVar.f161105h) && ((i9 = k80Var.f154451i) == -1 || i9 >= cVar.f161106i)) {
                    z4 = true;
                } else {
                    z4 = false;
                }
            }
            this.f161692h = z4;
            this.f161693i = C22863yx.m143367a(false, i5);
            k80 k80Var3 = this.f161689e;
            this.f161694j = k80Var3.f154451i;
            this.f161695k = k80Var3.m137957b();
            this.f161697m = C22863yx.m143355a(this.f161689e.f154448f, cVar.f161111n);
            int i14 = this.f161689e.f154448f;
            this.f161698n = i14 == 0 || (i14 & 1) != 0;
            int i15 = 0;
            while (true) {
                if (i15 >= cVar.f161110m.size()) {
                    i15 = Integer.MAX_VALUE;
                    break;
                }
                String str = this.f161689e.f154455m;
                if (str != null && str.equals(cVar.f161110m.get(i15))) {
                    break;
                } else {
                    i15++;
                }
            }
            this.f161696l = i15;
            this.f161701q = yo2.m143304a(i5) == 128;
            this.f161702r = yo2.m143306c(i5) == 64;
            this.f161703s = C22863yx.m143358a(this.f161689e.f154455m);
            this.f161700p = m143439a(i5, i13);
        }

        /* JADX INFO: renamed from: a */
        private int m143439a(int i3, int i4) {
            if ((this.f161689e.f154448f & Http2.INITIAL_MAX_FRAME_SIZE) != 0 || !C22863yx.m143367a(this.f161691g.f161648M, i3)) {
                return 0;
            }
            if (!this.f161690f && !this.f161691g.f161638C) {
                return 0;
            }
            if (C22863yx.m143367a(false, i3) && this.f161692h && this.f161690f && this.f161689e.f154451i != -1) {
                c cVar = this.f161691g;
                if (!cVar.f161122y && !cVar.f161121x && (i3 & i4) != 0) {
                    return 2;
                }
            }
            return 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public static int m143440a(h hVar, h hVar2) {
            AbstractC22139no abstractC22139noMo139209a = AbstractC22139no.m139201b().mo139209a(hVar.f161693i, hVar2.f161693i).mo139206a(hVar.f161697m, hVar2.f161697m).mo139209a(hVar.f161698n, hVar2.f161698n).mo139209a(hVar.f161690f, hVar2.f161690f).mo139209a(hVar.f161692h, hVar2.f161692h).mo139208a(Integer.valueOf(hVar.f161696l), Integer.valueOf(hVar2.f161696l), m91.m138817a().mo134965b()).mo139209a(hVar.f161701q, hVar2.f161701q).mo139209a(hVar.f161702r, hVar2.f161702r);
            if (hVar.f161701q && hVar.f161702r) {
                abstractC22139noMo139209a = abstractC22139noMo139209a.mo139206a(hVar.f161703s, hVar2.f161703s);
            }
            return abstractC22139noMo139209a.mo139205a();
        }

        /* JADX INFO: renamed from: a */
        public static int m143441a(List<h> list, List<h> list2) {
            return AbstractC22139no.m139201b().mo139208a((h) Collections.max(list, new Comparator() { // from class: com.yandex.mobile.ads.impl.mz2
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return C22863yx.h.m143440a((C22863yx.h) obj, (C22863yx.h) obj2);
                }
            }), (h) Collections.max(list2, new Comparator() { // from class: com.yandex.mobile.ads.impl.mz2
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return C22863yx.h.m143440a((C22863yx.h) obj, (C22863yx.h) obj2);
                }
            }), new Comparator() { // from class: com.yandex.mobile.ads.impl.mz2
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return C22863yx.h.m143440a((C22863yx.h) obj, (C22863yx.h) obj2);
                }
            }).mo139206a(list.size(), list2.size()).mo139208a((h) Collections.max(list, new Comparator() { // from class: com.yandex.mobile.ads.impl.nz2
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return C22863yx.h.m143442b((C22863yx.h) obj, (C22863yx.h) obj2);
                }
            }), (h) Collections.max(list2, new Comparator() { // from class: com.yandex.mobile.ads.impl.nz2
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return C22863yx.h.m143442b((C22863yx.h) obj, (C22863yx.h) obj2);
                }
            }), new Comparator() { // from class: com.yandex.mobile.ads.impl.nz2
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return C22863yx.h.m143442b((C22863yx.h) obj, (C22863yx.h) obj2);
                }
            }).mo139205a();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public static int m143442b(h hVar, h hVar2) {
            m91 m91VarMo134965b = (hVar.f161690f && hVar.f161693i) ? C22863yx.f161609i : C22863yx.f161609i.mo134965b();
            return AbstractC22139no.m139201b().mo139208a(Integer.valueOf(hVar.f161694j), Integer.valueOf(hVar2.f161694j), hVar.f161691g.f161121x ? C22863yx.f161609i.mo134965b() : C22863yx.f161610j).mo139208a(Integer.valueOf(hVar.f161695k), Integer.valueOf(hVar2.f161695k), m91VarMo134965b).mo139208a(Integer.valueOf(hVar.f161694j), Integer.valueOf(hVar2.f161694j), m91VarMo134965b).mo139205a();
        }

        @Override // com.yandex.mobile.ads.impl.C22863yx.g
        /* JADX INFO: renamed from: a */
        public final int mo143387a() {
            return this.f161700p;
        }

        @Override // com.yandex.mobile.ads.impl.C22863yx.g
        /* JADX INFO: renamed from: a */
        public final boolean mo143389a(g gVar) {
            h hVar = (h) gVar;
            return (this.f161699o || u12.m141302a(this.f161689e.f154455m, hVar.f161689e.f154455m)) && (this.f161691g.f161641F || (this.f161701q == hVar.f161701q && this.f161702r == hVar.f161702r));
        }
    }

    public C22863yx(Context context, c cVar, C22547u9.b bVar) {
        this(cVar, bVar, context);
    }

    private C22863yx(c cVar, C22547u9.b bVar, @Nullable Context context) {
        this.f161611c = new Object();
        if (context != null) {
            context.getApplicationContext();
        }
        this.f161612d = bVar;
        this.f161614f = cVar;
        this.f161616h = C22443sf.f158333h;
        boolean z2 = context != null && u12.m141321d(context);
        this.f161613e = z2;
        if (!z2 && context != null && u12.f159069a >= 32) {
            this.f161615g = e.m143430a(context);
        }
        if (this.f161614f.f161647L && context == null) {
            oo0.m139506d("DefaultTrackSelector", "Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context argument.");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static int m143355a(int i3, int i4) {
        if (i3 == 0 || i3 != i4) {
            return Integer.bitCount(i3 & i4);
        }
        return Integer.MAX_VALUE;
    }

    /* JADX INFO: renamed from: a */
    protected static int m143356a(k80 k80Var, @Nullable String str, boolean z2) {
        if (!TextUtils.isEmpty(str) && str.equals(k80Var.f154446d)) {
            return 4;
        }
        String strM143369b = m143369b(str);
        String strM143369b2 = m143369b(k80Var.f154446d);
        if (strM143369b2 == null || strM143369b == null) {
            return (z2 && strM143369b2 == null) ? 1 : 0;
        }
        if (strM143369b2.startsWith(strM143369b) || strM143369b.startsWith(strM143369b2)) {
            return 3;
        }
        int i3 = u12.f159069a;
        return strM143369b2.split("-", 2)[0].equals(strM143369b.split("-", 2)[0]) ? 2 : 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ int m143357a(Integer num, Integer num2) {
        if (num.intValue() == -1) {
            return num2.intValue() == -1 ? 0 : -1;
        }
        if (num2.intValue() == -1) {
            return 1;
        }
        return num.intValue() - num2.intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static int m143358a(@Nullable String str) {
        if (str == null) {
            return 0;
        }
        switch (str) {
            case "video/av01":
                return 4;
            case "video/hevc":
                return 3;
            case "video/avc":
                return 1;
            case "video/x-vnd.on2.vp9":
                return 2;
            default:
                return 0;
        }
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    private static Pair m143359a(int i3, mp0.C22083a c22083a, int[][][] iArr, g.a aVar, Comparator comparator) {
        int i4;
        RandomAccess randomAccessM143217a;
        ArrayList arrayList = new ArrayList();
        int iM138929a = c22083a.m138929a();
        int i5 = 0;
        while (i5 < iM138929a) {
            if (i3 == c22083a.m138930a(i5)) {
                sy1 sy1VarM138934b = c22083a.m138934b(i5);
                for (int i6 = 0; i6 < sy1VarM138934b.f158522b; i6++) {
                    ry1 ry1VarM140896a = sy1VarM138934b.m140896a(i6);
                    List listMo134658a = aVar.mo134658a(i5, ry1VarM140896a, iArr[i5][i6]);
                    boolean[] zArr = new boolean[ry1VarM140896a.f158134b];
                    int i7 = 0;
                    while (i7 < ry1VarM140896a.f158134b) {
                        g gVar = (g) listMo134658a.get(i7);
                        int iMo143387a = gVar.mo143387a();
                        if (zArr[i7] || iMo143387a == 0) {
                            i4 = iM138929a;
                        } else {
                            if (iMo143387a == 1) {
                                randomAccessM143217a = yf0.m143217a(gVar);
                                i4 = iM138929a;
                            } else {
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add(gVar);
                                int i8 = i7 + 1;
                                while (i8 < ry1VarM140896a.f158134b) {
                                    g gVar2 = (g) listMo134658a.get(i8);
                                    int i9 = iM138929a;
                                    if (gVar2.mo143387a() == 2 && gVar.mo143389a(gVar2)) {
                                        arrayList2.add(gVar2);
                                        zArr[i8] = true;
                                    }
                                    i8++;
                                    iM138929a = i9;
                                }
                                i4 = iM138929a;
                                randomAccessM143217a = arrayList2;
                            }
                            arrayList.add(randomAccessM143217a);
                        }
                        i7++;
                        iM138929a = i4;
                    }
                }
            }
            i5++;
            iM138929a = iM138929a;
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        List list = (List) Collections.max(arrayList, comparator);
        int[] iArr2 = new int[list.size()];
        for (int i10 = 0; i10 < list.size(); i10++) {
            iArr2[i10] = ((g) list.get(i10)).f161688d;
        }
        g gVar3 = (g) list.get(0);
        return Pair.create(new o30.C22160a(0, gVar3.f161687c, iArr2), Integer.valueOf(gVar3.f161686b));
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    protected static Pair m143360a(mp0.C22083a c22083a, int[][][] iArr, final c cVar, @Nullable final String str) throws t20 {
        return m143359a(3, c22083a, iArr, new g.a() { // from class: com.yandex.mobile.ads.impl.bz2
            @Override // com.yandex.mobile.ads.impl.C22863yx.g.a
            /* JADX INFO: renamed from: a */
            public final List mo134658a(int i3, ry1 ry1Var, int[] iArr2) {
                return C22863yx.m143362a(cVar, str, i3, ry1Var, iArr2);
            }
        }, new Comparator() { // from class: com.yandex.mobile.ads.impl.cz2
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return C22863yx.f.m143437a((List) obj, (List) obj2);
            }
        });
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    protected static Pair m143361a(mp0.C22083a c22083a, int[][][] iArr, final int[] iArr2, final c cVar) throws t20 {
        return m143359a(2, c22083a, iArr, new g.a() { // from class: com.yandex.mobile.ads.impl.iz2
            @Override // com.yandex.mobile.ads.impl.C22863yx.g.a
            /* JADX INFO: renamed from: a */
            public final List mo134658a(int i3, ry1 ry1Var, int[] iArr3) {
                return C22863yx.m143364a(cVar, iArr2, i3, ry1Var, iArr3);
            }
        }, new Comparator() { // from class: com.yandex.mobile.ads.impl.jz2
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return C22863yx.h.m143441a((List<C22863yx.h>) obj, (List<C22863yx.h>) obj2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static List m143362a(c cVar, String str, int i3, ry1 ry1Var, int[] iArr) {
        int i4 = yf0.f161414d;
        yf0.C22831a c22831a = new yf0.C22831a();
        for (int i5 = 0; i5 < ry1Var.f158134b; i5++) {
            c22831a.m142412b(new f(i3, ry1Var, i5, cVar, iArr[i5], str));
        }
        return c22831a.m143227a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public List m143363a(c cVar, boolean z2, int i3, ry1 ry1Var, int[] iArr) {
        vd1 vd1Var = new vd1() { // from class: com.yandex.mobile.ads.impl.fz2
            @Override // com.yandex.mobile.ads.impl.vd1
            public final boolean apply(Object obj) {
                return this.f152582b.m143366a((k80) obj);
            }
        };
        int i4 = yf0.f161414d;
        yf0.C22831a c22831a = new yf0.C22831a();
        for (int i5 = 0; i5 < ry1Var.f158134b; i5++) {
            c22831a.m142412b(new a(i3, ry1Var, i5, cVar, iArr[i5], z2, vd1Var));
        }
        return c22831a.m143227a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:22:0x003b  */
    /* JADX INFO: renamed from: a */
    public static List m143364a(c cVar, int[] iArr, int i3, ry1 ry1Var, int[] iArr2) {
        int i4;
        int i5;
        int i6;
        int i7;
        Point point;
        int i8 = iArr[i3];
        int i9 = cVar.f161107j;
        int i10 = cVar.f161108k;
        boolean z2 = cVar.f161109l;
        if (i9 == Integer.MAX_VALUE || i10 == Integer.MAX_VALUE) {
            i4 = Integer.MAX_VALUE;
        } else {
            int i11 = Integer.MAX_VALUE;
            for (int i12 = 0; i12 < ry1Var.f158134b; i12++) {
                k80 k80VarM140585a = ry1Var.m140585a(i12);
                int i13 = k80VarM140585a.f154460r;
                if (i13 > 0 && (i5 = k80VarM140585a.f154461s) > 0) {
                    if (!z2) {
                        i6 = i9;
                        i7 = i10;
                    } else if ((i13 > i5) != (i9 > i10)) {
                        i7 = i9;
                        i6 = i10;
                    } else {
                        i6 = i9;
                        i7 = i10;
                    }
                    int i14 = i13 * i7;
                    int i15 = i5 * i6;
                    if (i14 >= i15) {
                        int i16 = u12.f159069a;
                        point = new Point(i6, ((i15 + i13) - 1) / i13);
                    } else {
                        int i17 = u12.f159069a;
                        point = new Point(((i14 + i5) - 1) / i5, i7);
                    }
                    int i18 = k80VarM140585a.f154460r;
                    int i19 = k80VarM140585a.f154461s;
                    int i20 = i18 * i19;
                    if (i18 >= ((int) (point.x * 0.98f)) && i19 >= ((int) (point.y * 0.98f)) && i20 < i11) {
                        i11 = i20;
                    }
                }
            }
            i4 = i11;
        }
        int i21 = yf0.f161414d;
        yf0.C22831a c22831a = new yf0.C22831a();
        for (int i22 = 0; i22 < ry1Var.f158134b; i22++) {
            int iM137957b = ry1Var.m140585a(i22).m137957b();
            c22831a.m142412b(new h(i3, ry1Var, i22, cVar, iArr2[i22], i8, i4 == Integer.MAX_VALUE || (iM137957b != -1 && iM137957b <= i4)));
        }
        return c22831a.m143227a();
    }

    /* JADX INFO: renamed from: a */
    private static void m143365a(sy1 sy1Var, c cVar, HashMap map) {
        wy1 wy1Var;
        for (int i3 = 0; i3 < sy1Var.f158522b; i3++) {
            wy1 wy1Var2 = cVar.f161123z.get(sy1Var.m140896a(i3));
            if (wy1Var2 != null && ((wy1Var = (wy1) map.get(Integer.valueOf(wy1Var2.f160697b.f158136d))) == null || (wy1Var.f160698c.isEmpty() && !wy1Var2.f160698c.isEmpty()))) {
                map.put(Integer.valueOf(wy1Var2.f160697b.f158136d), wy1Var2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:16:0x0023  */
    /* JADX WARN: Code duplicated, block: B:40:0x0060 A[Catch: all -> 0x0087, FALL_THROUGH, TryCatch #0 {all -> 0x0087, blocks: (B:4:0x0006, B:6:0x000c, B:8:0x0010, B:10:0x0014, B:34:0x0052, B:36:0x0056, B:38:0x005a, B:40:0x0060, B:42:0x0064, B:44:0x0068, B:46:0x006e, B:48:0x0074, B:50:0x007c, B:56:0x008a), top: B:60:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x0089  */
    /* JADX INFO: renamed from: a */
    public boolean m143366a(k80 k80Var) {
        e eVar;
        e eVar2;
        boolean z2 = true;
        synchronized (this.f161611c) {
            try {
                if (this.f161614f.f161647L && !this.f161613e && k80Var.f154468z > 2) {
                    String str = k80Var.f154455m;
                    if (str != null) {
                        switch (str) {
                            case "audio/eac3-joc":
                            case "audio/ac3":
                            case "audio/ac4":
                            case "audio/eac3":
                                if (u12.f159069a >= 32 && (eVar2 = this.f161615g) != null && eVar2.f161673b) {
                                }
                            default:
                                if (u12.f159069a < 32) {
                                    z2 = false;
                                    break;
                                } else {
                                    z2 = false;
                                    break;
                                }
                                break;
                        }
                    } else if (u12.f159069a < 32 || (eVar = this.f161615g) == null || !eVar.f161673b || !eVar.m143433a() || !this.f161615g.m143435b() || !this.f161615g.m143434a(k80Var, this.f161616h)) {
                        z2 = false;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z2;
    }

    /* JADX INFO: renamed from: a */
    protected static boolean m143367a(boolean z2, int i3) {
        int i4 = i3 & 7;
        return i4 == 4 || (z2 && i4 == 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static /* synthetic */ int m143368b(Integer num, Integer num2) {
        return 0;
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    protected static String m143369b(@Nullable String str) {
        if (TextUtils.isEmpty(str) || TextUtils.equals(str, C16907C.LANGUAGE_UNDETERMINED)) {
            return null;
        }
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public void m143370e() {
        boolean z2;
        e eVar;
        synchronized (this.f161611c) {
            try {
                z2 = this.f161614f.f161647L && !this.f161613e && u12.f159069a >= 32 && (eVar = this.f161615g) != null && eVar.f161673b;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z2) {
            m143456b();
        }
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    protected final Pair m143382a(mp0.C22083a c22083a, int[][][] iArr, final c cVar) throws t20 {
        final boolean z2 = false;
        for (int i3 = 0; i3 < c22083a.m138929a(); i3++) {
            if (2 == c22083a.m138930a(i3) && c22083a.m138934b(i3).f158522b > 0) {
                z2 = true;
                break;
            }
        }
        return m143359a(1, c22083a, iArr, new g.a() { // from class: com.yandex.mobile.ads.impl.dz2
            @Override // com.yandex.mobile.ads.impl.C22863yx.g.a
            /* JADX INFO: renamed from: a */
            public final List mo134658a(int i4, ry1 ry1Var, int[] iArr2) {
                return this.f151764a.m143363a(cVar, z2, i4, ry1Var, iArr2);
            }
        }, new Comparator() { // from class: com.yandex.mobile.ads.impl.ez2
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return C22863yx.a.m143385a((List<C22863yx.a>) obj, (List<C22863yx.a>) obj2);
            }
        });
    }

    @Override // com.yandex.mobile.ads.impl.mp0
    /* JADX INFO: renamed from: a */
    protected final Pair<pi1[], o30[]> mo138923a(mp0.C22083a c22083a, int[][][] iArr, int[] iArr2, ds0.C21498b c21498b, cy1 cy1Var) throws t20 {
        c cVar;
        String str;
        int i3;
        int i4;
        boolean z2;
        int i5;
        ry1 ry1Var;
        sy1 sy1Var;
        e eVar;
        synchronized (this.f161611c) {
            try {
                cVar = this.f161614f;
                if (cVar.f161647L && u12.f159069a >= 32 && (eVar = this.f161615g) != null) {
                    Looper looperMyLooper = Looper.myLooper();
                    if (looperMyLooper == null) {
                        throw new IllegalStateException();
                    }
                    eVar.m143432a(this, looperMyLooper);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        int iM138929a = c22083a.m138929a();
        int iM138929a2 = c22083a.m138929a();
        o30.C22160a[] c22160aArr = new o30.C22160a[iM138929a2];
        Pair pairM143361a = m143361a(c22083a, iArr, iArr2, cVar);
        if (pairM143361a != null) {
            c22160aArr[((Integer) pairM143361a.second).intValue()] = (o30.C22160a) pairM143361a.first;
        }
        Pair pairM143382a = m143382a(c22083a, iArr, cVar);
        if (pairM143382a != null) {
            c22160aArr[((Integer) pairM143382a.second).intValue()] = (o30.C22160a) pairM143382a.first;
        }
        if (pairM143382a == null) {
            str = null;
        } else {
            o30.C22160a c22160a = (o30.C22160a) pairM143382a.first;
            str = c22160a.f156154a.m140585a(c22160a.f156155b[0]).f154446d;
        }
        Pair pairM143360a = m143360a(c22083a, iArr, cVar, str);
        if (pairM143360a != null) {
            c22160aArr[((Integer) pairM143360a.second).intValue()] = (o30.C22160a) pairM143360a.first;
        }
        int i6 = 0;
        while (true) {
            i3 = 2;
            if (i6 >= iM138929a2) {
                break;
            }
            int iM138930a = c22083a.m138930a(i6);
            if (iM138930a == 2 || iM138930a == 1 || iM138930a == 3) {
                i5 = iM138929a2;
            } else {
                sy1 sy1VarM138934b = c22083a.m138934b(i6);
                int[][] iArr3 = iArr[i6];
                ry1 ry1Var2 = null;
                int i7 = 0;
                b bVar = null;
                for (int i8 = 0; i8 < sy1VarM138934b.f158522b; i8++) {
                    ry1 ry1VarM140896a = sy1VarM138934b.m140896a(i8);
                    int[] iArr4 = iArr3[i8];
                    int i9 = 0;
                    while (i9 < ry1VarM140896a.f158134b) {
                        int i10 = iM138929a2;
                        if (m143367a(cVar.f161648M, iArr4[i9])) {
                            ry1Var = ry1VarM140896a;
                            b bVar2 = new b(ry1VarM140896a.m140585a(i9), iArr4[i9]);
                            if (bVar != null) {
                                sy1Var = sy1VarM138934b;
                                if (AbstractC22139no.m139201b().mo139209a(bVar2.f161636c, bVar.f161636c).mo139209a(bVar2.f161635b, bVar.f161635b).mo139205a() > 0) {
                                }
                            } else {
                                sy1Var = sy1VarM138934b;
                            }
                            i7 = i9;
                            bVar = bVar2;
                            ry1Var2 = ry1Var;
                        } else {
                            ry1Var = ry1VarM140896a;
                            sy1Var = sy1VarM138934b;
                        }
                        i9++;
                        iM138929a2 = i10;
                        ry1VarM140896a = ry1Var;
                        sy1VarM138934b = sy1Var;
                    }
                }
                i5 = iM138929a2;
                c22160aArr[i6] = ry1Var2 == null ? null : new o30.C22160a(0, ry1Var2, new int[]{i7});
            }
            i6++;
            iM138929a2 = i5;
        }
        int iM138929a3 = c22083a.m138929a();
        HashMap map = new HashMap();
        for (int i11 = 0; i11 < iM138929a3; i11++) {
            m143365a(c22083a.m138934b(i11), cVar, map);
        }
        m143365a(c22083a.m138933b(), cVar, map);
        for (int i12 = 0; i12 < iM138929a3; i12++) {
            wy1 wy1Var = (wy1) map.get(Integer.valueOf(c22083a.m138930a(i12)));
            if (wy1Var != null) {
                c22160aArr[i12] = (wy1Var.f160698c.isEmpty() || c22083a.m138934b(i12).m140895a(wy1Var.f160697b) == -1) ? null : new o30.C22160a(0, wy1Var.f160697b, sl0.m140782a(wy1Var.f160698c));
            }
        }
        int iM138929a4 = c22083a.m138929a();
        for (int i13 = 0; i13 < iM138929a4; i13++) {
            sy1 sy1VarM138934b2 = c22083a.m138934b(i13);
            Map map2 = (Map) cVar.f161651P.get(i13);
            if (map2 != null && map2.containsKey(sy1VarM138934b2)) {
                Map map3 = (Map) cVar.f161651P.get(i13);
                d dVar = map3 != null ? (d) map3.get(sy1VarM138934b2) : null;
                c22160aArr[i13] = (dVar == null || dVar.f161670c.length == 0) ? null : new o30.C22160a(dVar.f161671d, sy1VarM138934b2.m140896a(dVar.f161669b), dVar.f161670c);
            }
        }
        for (int i14 = 0; i14 < iM138929a; i14++) {
            int iM138930a2 = c22083a.m138930a(i14);
            if (cVar.f161652Q.get(i14) || cVar.f161098A.contains(Integer.valueOf(iM138930a2))) {
                c22160aArr[i14] = null;
            }
        }
        o30[] o30VarArrM141375a = ((C22547u9.b) this.f161612d).m141375a(c22160aArr, m143454a());
        pi1[] pi1VarArr = new pi1[iM138929a];
        for (int i15 = 0; i15 < iM138929a; i15++) {
            pi1VarArr[i15] = (cVar.f161652Q.get(i15) || cVar.f161098A.contains(Integer.valueOf(c22083a.m138930a(i15))) || (c22083a.m138930a(i15) != -2 && o30VarArrM141375a[i15] == null)) ? null : pi1.f156759b;
        }
        if (cVar.f161649N) {
            int i16 = -1;
            int i17 = -1;
            int i18 = 0;
            while (true) {
                if (i18 >= c22083a.m138929a()) {
                    i4 = -1;
                    z2 = true;
                    break;
                }
                int iM138930a3 = c22083a.m138930a(i18);
                o30 o30Var = o30VarArrM141375a[i18];
                if ((iM138930a3 == 1 || iM138930a3 == i3) && o30Var != null) {
                    int[][] iArr5 = iArr[i18];
                    int iM140895a = c22083a.m138934b(i18).m140895a(o30Var.mo140745a());
                    int i19 = 0;
                    while (true) {
                        if (i19 >= o30Var.mo140746b()) {
                            if (iM138930a3 != 1) {
                                i4 = -1;
                                if (i17 == -1) {
                                    i17 = i18;
                                    break;
                                }
                                z2 = false;
                                break;
                            }
                            i4 = -1;
                            if (i16 == -1) {
                                i16 = i18;
                                break;
                            }
                            z2 = false;
                            break;
                        }
                        if ((iArr5[iM140895a][o30Var.mo140747b(i19)] & 32) != 32) {
                            break;
                        }
                        i19++;
                    }
                }
                i18++;
                i3 = 2;
            }
            if (z2 & ((i16 == i4 || i17 == i4) ? false : true)) {
                pi1 pi1Var = new pi1(true);
                pi1VarArr[i16] = pi1Var;
                pi1VarArr[i17] = pi1Var;
            }
        }
        return Pair.create(pi1VarArr, o30VarArrM141375a);
    }

    @Override // com.yandex.mobile.ads.impl.yy1
    /* JADX INFO: renamed from: a */
    public final void mo143383a(C22443sf c22443sf) {
        boolean zEquals;
        synchronized (this.f161611c) {
            zEquals = this.f161616h.equals(c22443sf);
            this.f161616h = c22443sf;
        }
        if (zEquals) {
            return;
        }
        m143370e();
    }

    @Override // com.yandex.mobile.ads.impl.yy1
    /* JADX INFO: renamed from: d */
    public final void mo143384d() {
        e eVar;
        synchronized (this.f161611c) {
            try {
                if (u12.f159069a >= 32 && (eVar = this.f161615g) != null) {
                    eVar.m143436c();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        super.mo143384d();
    }
}
