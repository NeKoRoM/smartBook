package com.yandex.mobile.ads.impl;

import android.util.Pair;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: loaded from: classes9.dex */
public final class tp0 extends AbstractC22573uo<Void> {

    /* JADX INFO: renamed from: k */
    private final ds0 f158861k;

    /* JADX INFO: renamed from: l */
    private final boolean f158862l;

    /* JADX INFO: renamed from: m */
    private final cy1.C21441d f158863m;

    /* JADX INFO: renamed from: n */
    private final cy1.C21439b f158864n;

    /* JADX INFO: renamed from: o */
    private C22513a f158865o;

    /* JADX INFO: renamed from: p */
    @Nullable
    private sp0 f158866p;

    /* JADX INFO: renamed from: q */
    private boolean f158867q;

    /* JADX INFO: renamed from: r */
    private boolean f158868r;

    /* JADX INFO: renamed from: s */
    private boolean f158869s;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.tp0$a */
    /* JADX INFO: loaded from: classes4.dex */
    private static final class C22513a extends p80 {

        /* JADX INFO: renamed from: f */
        public static final Object f158870f = new Object();

        /* JADX INFO: renamed from: d */
        @Nullable
        private final Object f158871d;

        /* JADX INFO: renamed from: e */
        @Nullable
        private final Object f158872e;

        private C22513a(cy1 cy1Var, @Nullable Object obj, @Nullable Object obj2) {
            super(cy1Var);
            this.f158871d = obj;
            this.f158872e = obj2;
        }

        /* JADX INFO: renamed from: a */
        public static C22513a m141145a(rr0 rr0Var) {
            return new C22513a(new C22514b(rr0Var), cy1.C21441d.f151197s, f158870f);
        }

        @Override // com.yandex.mobile.ads.impl.p80, com.yandex.mobile.ads.impl.cy1
        /* JADX INFO: renamed from: a */
        public final int mo135128a(Object obj) {
            Object obj2;
            cy1 cy1Var = this.f156626c;
            if (f158870f.equals(obj) && (obj2 = this.f158872e) != null) {
                obj = obj2;
            }
            return cy1Var.mo135128a(obj);
        }

        @Override // com.yandex.mobile.ads.impl.cy1
        /* JADX INFO: renamed from: a */
        public final cy1.C21439b mo135133a(int i3, cy1.C21439b c21439b, boolean z2) {
            this.f156626c.mo135133a(i3, c21439b, z2);
            if (u12.m141302a(c21439b.f151187c, this.f158872e) && z2) {
                c21439b.f151187c = f158870f;
            }
            return c21439b;
        }

        @Override // com.yandex.mobile.ads.impl.p80, com.yandex.mobile.ads.impl.cy1
        /* JADX INFO: renamed from: a */
        public final cy1.C21441d mo135135a(int i3, cy1.C21441d c21441d, long j3) {
            this.f156626c.mo135135a(i3, c21441d, j3);
            if (u12.m141302a(c21441d.f151201b, this.f158871d)) {
                c21441d.f151201b = cy1.C21441d.f151197s;
            }
            return c21441d;
        }

        @Override // com.yandex.mobile.ads.impl.p80, com.yandex.mobile.ads.impl.cy1
        /* JADX INFO: renamed from: a */
        public final Object mo135136a(int i3) {
            Object objMo135136a = this.f156626c.mo135136a(i3);
            return u12.m141302a(objMo135136a, this.f158872e) ? f158870f : objMo135136a;
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.tp0$b */
    /* JADX INFO: loaded from: classes3.dex */
    @VisibleForTesting
    public static final class C22514b extends cy1 {

        /* JADX INFO: renamed from: c */
        private final rr0 f158873c;

        public C22514b(rr0 rr0Var) {
            this.f158873c = rr0Var;
        }

        @Override // com.yandex.mobile.ads.impl.cy1
        /* JADX INFO: renamed from: a */
        public final int mo135125a() {
            return 1;
        }

        @Override // com.yandex.mobile.ads.impl.cy1
        /* JADX INFO: renamed from: a */
        public final int mo135128a(Object obj) {
            return obj == C22513a.f158870f ? 0 : -1;
        }

        @Override // com.yandex.mobile.ads.impl.cy1
        /* JADX INFO: renamed from: a */
        public final cy1.C21439b mo135133a(int i3, cy1.C21439b c21439b, boolean z2) {
            c21439b.m135148a(z2 ? 0 : null, z2 ? C22513a.f158870f : null, 0, C16907C.TIME_UNSET, 0L, C21650g5.f152669h, true);
            return c21439b;
        }

        @Override // com.yandex.mobile.ads.impl.cy1
        /* JADX INFO: renamed from: a */
        public final cy1.C21441d mo135135a(int i3, cy1.C21441d c21441d, long j3) {
            c21441d.m135162a(cy1.C21441d.f151197s, this.f158873c, null, C16907C.TIME_UNSET, C16907C.TIME_UNSET, C16907C.TIME_UNSET, false, true, null, 0L, C16907C.TIME_UNSET, 0, 0, 0L);
            c21441d.f151212m = true;
            return c21441d;
        }

        @Override // com.yandex.mobile.ads.impl.cy1
        /* JADX INFO: renamed from: a */
        public final Object mo135136a(int i3) {
            return C22513a.f158870f;
        }

        @Override // com.yandex.mobile.ads.impl.cy1
        /* JADX INFO: renamed from: b */
        public final int mo135137b() {
            return 1;
        }
    }

    public tp0(ds0 ds0Var, boolean z2) {
        boolean z3;
        this.f158861k = ds0Var;
        if (z2) {
            ds0Var.getClass();
            z3 = true;
        } else {
            z3 = false;
        }
        this.f158862l = z3;
        this.f158863m = new cy1.C21441d();
        this.f158864n = new cy1.C21439b();
        ds0Var.getClass();
        this.f158865o = C22513a.m141145a(ds0Var.getMediaItem());
    }

    @RequiresNonNull
    /* JADX INFO: renamed from: a */
    private void m141140a(long j3) {
        sp0 sp0Var = this.f158866p;
        int iMo135128a = this.f158865o.mo135128a(sp0Var.f158418b.f161997a);
        if (iMo135128a == -1) {
            return;
        }
        long j4 = this.f158865o.mo135133a(iMo135128a, this.f158864n, false).f151189e;
        if (j4 != C16907C.TIME_UNSET && j3 >= j4) {
            j3 = Math.max(0L, j4 - 1);
        }
        sp0Var.m140803a(j3);
    }

    @Override // com.yandex.mobile.ads.impl.AbstractC22573uo
    @Nullable
    /* JADX INFO: renamed from: a */
    protected final ds0.C21498b mo141141a(Void r2, ds0.C21498b c21498b) {
        Object obj = c21498b.f161997a;
        Object obj2 = this.f158865o.f158872e;
        if (obj2 != null && obj2.equals(obj)) {
            obj = C22513a.f158870f;
        }
        return new ds0.C21498b(c21498b.m143604a(obj));
    }

    @Override // com.yandex.mobile.ads.impl.AbstractC22573uo, com.yandex.mobile.ads.impl.AbstractC22131ni
    /* JADX INFO: renamed from: a */
    public final void mo139133a(@Nullable uz1 uz1Var) {
        super.mo139133a(uz1Var);
        if (this.f158862l) {
            return;
        }
        this.f158867q = true;
        m141637a((Object) null, this.f158861k);
    }

    @Override // com.yandex.mobile.ads.impl.ds0
    /* JADX INFO: renamed from: a */
    public final void mo135551a(xr0 xr0Var) {
        ((sp0) xr0Var).m140808c();
        if (xr0Var == this.f158866p) {
            this.f158866p = null;
        }
    }

    @Override // com.yandex.mobile.ads.impl.ds0
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final sp0 mo135544a(ds0.C21498b c21498b, InterfaceC22307qb interfaceC22307qb, long j3) {
        sp0 sp0Var = new sp0(c21498b, interfaceC22307qb, j3);
        sp0Var.m140805a(this.f158861k);
        if (this.f158868r) {
            Object obj = c21498b.f161997a;
            if (this.f158865o.f158872e != null && obj.equals(C22513a.f158870f)) {
                obj = this.f158865o.f158872e;
            }
            sp0Var.m140804a(new ds0.C21498b(c21498b.m143604a(obj)));
        } else {
            this.f158866p = sp0Var;
            if (!this.f158867q) {
                this.f158867q = true;
                m141637a((Object) null, this.f158861k);
            }
        }
        return sp0Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v0, types: [com.yandex.mobile.ads.impl.ot2] */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.yandex.mobile.ads.impl.AbstractC22573uo
    /* JADX INFO: renamed from: b */
    protected final void m141635a(Void r16, ds0 ds0Var, cy1 cy1Var) {
        C22513a c22513a;
        C22513a c22513a2;
        ds0.C21498b c21498b = 0;
        c21498b = 0;
        c21498b = 0;
        c21498b = 0;
        if (this.f158868r) {
            C22513a c22513a3 = this.f158865o;
            this.f158865o = new C22513a(cy1Var, c22513a3.f158871d, c22513a3.f158872e);
            sp0 sp0Var = this.f158866p;
            if (sp0Var != null) {
                m141140a(sp0Var.m140800a());
            }
        } else if (cy1Var.m135140c()) {
            if (this.f158869s) {
                C22513a c22513a4 = this.f158865o;
                c22513a2 = new C22513a(cy1Var, c22513a4.f158871d, c22513a4.f158872e);
            } else {
                c22513a2 = new C22513a(cy1Var, cy1.C21441d.f151197s, C22513a.f158870f);
            }
            this.f158865o = c22513a2;
        } else {
            cy1Var.mo135135a(0, this.f158863m, 0L);
            cy1.C21441d c21441d = this.f158863m;
            long j3 = c21441d.f151213n;
            Object obj = c21441d.f151201b;
            sp0 sp0Var2 = this.f158866p;
            if (sp0Var2 != null) {
                long jM140807b = sp0Var2.m140807b();
                C22513a c22513a5 = this.f158865o;
                Object obj2 = this.f158866p.f158418b.f161997a;
                c22513a5.mo135133a(c22513a5.mo135128a(obj2), this.f158864n, true);
                long j4 = this.f158864n.f151190f + jM140807b;
                if (j4 != this.f158865o.mo135135a(0, this.f158863m, 0L).f151213n) {
                    j3 = j4;
                }
            }
            Pair<Object, Long> pairM135130a = cy1Var.m135130a(this.f158863m, this.f158864n, 0, j3);
            Object obj3 = pairM135130a.first;
            long jLongValue = ((Long) pairM135130a.second).longValue();
            if (this.f158869s) {
                C22513a c22513a6 = this.f158865o;
                c22513a = new C22513a(cy1Var, c22513a6.f158871d, c22513a6.f158872e);
            } else {
                c22513a = new C22513a(cy1Var, obj, obj3);
            }
            this.f158865o = c22513a;
            sp0 sp0Var3 = this.f158866p;
            if (sp0Var3 != null) {
                m141140a(jLongValue);
                ds0.C21498b c21498b2 = sp0Var3.f158418b;
                Object obj4 = c21498b2.f161997a;
                if (this.f158865o.f158872e != null && obj4.equals(C22513a.f158870f)) {
                    obj4 = this.f158865o.f158872e;
                }
                c21498b = new ds0.C21498b(c21498b2.m143604a(obj4));
            }
        }
        this.f158869s = true;
        this.f158868r = true;
        m139132a(this.f158865o);
        if (c21498b != 0) {
            sp0 sp0Var4 = this.f158866p;
            sp0Var4.getClass();
            sp0Var4.m140804a(c21498b);
        }
    }

    @Override // com.yandex.mobile.ads.impl.AbstractC22573uo, com.yandex.mobile.ads.impl.AbstractC22131ni
    /* JADX INFO: renamed from: e */
    public final void mo139139e() {
        this.f158868r = false;
        this.f158867q = false;
        super.mo139139e();
    }

    /* JADX INFO: renamed from: f */
    public final cy1 m141144f() {
        return this.f158865o;
    }

    @Override // com.yandex.mobile.ads.impl.ds0
    public final rr0 getMediaItem() {
        return this.f158861k.getMediaItem();
    }

    @Override // com.yandex.mobile.ads.impl.ds0
    public final void maybeThrowSourceInfoRefreshError() {
    }
}
