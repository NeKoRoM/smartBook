package com.yandex.mobile.ads.impl;

import android.os.Looper;
import android.util.SparseArray;
import androidx.annotation.CallSuper;
import androidx.annotation.Nullable;
import com.json.C14244x8;
import com.json.mediationsdk.logger.IronSourceError;
import com.monetization.ads.exo.metadata.Metadata;
import java.io.IOException;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ow */
/* JADX INFO: loaded from: classes9.dex */
public final class C22212ow implements InterfaceC22431sb {

    /* JADX INFO: renamed from: a */
    private final InterfaceC22899zm f156485a;

    /* JADX INFO: renamed from: b */
    private final cy1.C21439b f156486b;

    /* JADX INFO: renamed from: c */
    private final cy1.C21441d f156487c;

    /* JADX INFO: renamed from: d */
    private final a f156488d;

    /* JADX INFO: renamed from: e */
    private final SparseArray<InterfaceC22492tb.a> f156489e;

    /* JADX INFO: renamed from: f */
    private kn0<InterfaceC22492tb> f156490f;

    /* JADX INFO: renamed from: g */
    private gc1 f156491g;

    /* JADX INFO: renamed from: h */
    private eb0 f156492h;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ow$a */
    /* JADX INFO: loaded from: classes.dex */
    private static final class a {

        /* JADX INFO: renamed from: a */
        private final cy1.C21439b f156493a;

        /* JADX INFO: renamed from: b */
        private yf0<ds0.C21498b> f156494b = yf0.m143224h();

        /* JADX INFO: renamed from: c */
        private zf0<ds0.C21498b, cy1> f156495c = zf0.m143544g();

        /* JADX INFO: renamed from: d */
        @Nullable
        private ds0.C21498b f156496d;

        /* JADX INFO: renamed from: e */
        private ds0.C21498b f156497e;

        /* JADX INFO: renamed from: f */
        private ds0.C21498b f156498f;

        public a(cy1.C21439b c21439b) {
            this.f156493a = c21439b;
        }

        /* JADX INFO: Access modifiers changed from: private */
        @Nullable
        /* JADX INFO: renamed from: a */
        public static ds0.C21498b m139698a(gc1 gc1Var, yf0<ds0.C21498b> yf0Var, @Nullable ds0.C21498b c21498b, cy1.C21439b c21439b) {
            cy1 currentTimeline = gc1Var.getCurrentTimeline();
            int currentPeriodIndex = gc1Var.getCurrentPeriodIndex();
            Object objMo135136a = currentTimeline.m135140c() ? null : currentTimeline.mo135136a(currentPeriodIndex);
            int iM135146a = (gc1Var.isPlayingAd() || currentTimeline.m135140c()) ? -1 : currentTimeline.m135132a(currentPeriodIndex, c21439b).m135146a(u12.m141286a(gc1Var.getCurrentPosition()) - c21439b.m135154c());
            for (int i3 = 0; i3 < yf0Var.size(); i3++) {
                ds0.C21498b c21498b2 = yf0Var.get(i3);
                if (m139701a(c21498b2, objMo135136a, gc1Var.isPlayingAd(), gc1Var.getCurrentAdGroupIndex(), gc1Var.getCurrentAdIndexInAdGroup(), iM135146a)) {
                    return c21498b2;
                }
            }
            if (yf0Var.isEmpty() && c21498b != null) {
                if (m139701a(c21498b, objMo135136a, gc1Var.isPlayingAd(), gc1Var.getCurrentAdGroupIndex(), gc1Var.getCurrentAdIndexInAdGroup(), iM135146a)) {
                    return c21498b;
                }
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public void m139699a(cy1 cy1Var) {
            zf0.C22888a<ds0.C21498b, cy1> c22888aM143542a = zf0.m143542a();
            if (this.f156494b.isEmpty()) {
                m139700a(c22888aM143542a, this.f156497e, cy1Var);
                if (!e81.m135727a(this.f156498f, this.f156497e)) {
                    m139700a(c22888aM143542a, this.f156498f, cy1Var);
                }
                if (!e81.m135727a(this.f156496d, this.f156497e) && !e81.m135727a(this.f156496d, this.f156498f)) {
                    m139700a(c22888aM143542a, this.f156496d, cy1Var);
                }
            } else {
                for (int i3 = 0; i3 < this.f156494b.size(); i3++) {
                    m139700a(c22888aM143542a, this.f156494b.get(i3), cy1Var);
                }
                if (!this.f156494b.contains(this.f156496d)) {
                    m139700a(c22888aM143542a, this.f156496d, cy1Var);
                }
            }
            this.f156495c = c22888aM143542a.m143551a();
        }

        /* JADX INFO: renamed from: a */
        private void m139700a(zf0.C22888a<ds0.C21498b, cy1> c22888a, @Nullable ds0.C21498b c21498b, cy1 cy1Var) {
            if (c21498b == null) {
                return;
            }
            if (cy1Var.mo135128a(c21498b.f161997a) != -1) {
                c22888a.m143550a(c21498b, cy1Var);
                return;
            }
            cy1 cy1Var2 = this.f156495c.get(c21498b);
            if (cy1Var2 != null) {
                c22888a.m143550a(c21498b, cy1Var2);
            }
        }

        /* JADX INFO: renamed from: a */
        private static boolean m139701a(ds0.C21498b c21498b, @Nullable Object obj, boolean z2, int i3, int i4, int i5) {
            if (c21498b.f161997a.equals(obj)) {
                return (z2 && c21498b.f161998b == i3 && c21498b.f161999c == i4) || (!z2 && c21498b.f161998b == -1 && c21498b.f162001e == i5);
            }
            return false;
        }
    }

    public C22212ow(InterfaceC22899zm interfaceC22899zm) {
        this.f156485a = (InterfaceC22899zm) C21988le.m138527a(interfaceC22899zm);
        this.f156490f = new kn0<>(u12.m141317c(), interfaceC22899zm, new kn0.InterfaceC21944b() { // from class: com.yandex.mobile.ads.impl.eq2
            @Override // com.yandex.mobile.ads.impl.kn0.InterfaceC21944b
            /* JADX INFO: renamed from: a */
            public final void mo135887a(Object obj, c80 c80Var) {
                C22212ow.m139613a((InterfaceC22492tb) obj, c80Var);
            }
        });
        cy1.C21439b c21439b = new cy1.C21439b();
        this.f156486b = c21439b;
        this.f156487c = new cy1.C21441d();
        this.f156488d = new a(c21439b);
        this.f156489e = new SparseArray<>();
    }

    /* JADX INFO: renamed from: a */
    private InterfaceC22492tb.a m139579a(@Nullable ds0.C21498b c21498b) {
        this.f156491g.getClass();
        cy1 cy1Var = c21498b == null ? null : (cy1) this.f156488d.f156495c.get(c21498b);
        if (c21498b != null && cy1Var != null) {
            return m139673a(cy1Var, cy1Var.mo135134a(c21498b.f161997a, this.f156486b).f151188d, c21498b);
        }
        int currentMediaItemIndex = this.f156491g.getCurrentMediaItemIndex();
        cy1 currentTimeline = this.f156491g.getCurrentTimeline();
        if (currentMediaItemIndex >= currentTimeline.mo135137b()) {
            currentTimeline = cy1.f151184b;
        }
        return m139673a(currentTimeline, currentMediaItemIndex, (ds0.C21498b) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m139580a(gc1 gc1Var, InterfaceC22492tb interfaceC22492tb, c80 c80Var) {
        ((vr0) interfaceC22492tb).m142225a(gc1Var, new InterfaceC22492tb.b(c80Var, this.f156489e));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m139585a(InterfaceC22492tb.a aVar, int i3, gc1.C21665c c21665c, gc1.C21665c c21665c2, InterfaceC22492tb interfaceC22492tb) {
        interfaceC22492tb.getClass();
        ((vr0) interfaceC22492tb).m142222a(i3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m139593a(InterfaceC22492tb.a aVar, d82 d82Var, InterfaceC22492tb interfaceC22492tb) {
        ((vr0) interfaceC22492tb).m142224a(d82Var);
        int i3 = d82Var.f151330b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m139597a(InterfaceC22492tb.a aVar, on0 on0Var, tr0 tr0Var, IOException iOException, boolean z2, InterfaceC22492tb interfaceC22492tb) {
        ((vr0) interfaceC22492tb).m142229a(tr0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m139602a(InterfaceC22492tb.a aVar, tr0 tr0Var, InterfaceC22492tb interfaceC22492tb) {
        ((vr0) interfaceC22492tb).m142227a(aVar, tr0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m139605a(InterfaceC22492tb.a aVar, xb1 xb1Var, InterfaceC22492tb interfaceC22492tb) {
        ((vr0) interfaceC22492tb).m142230a(xb1Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m139613a(InterfaceC22492tb interfaceC22492tb, c80 c80Var) {
    }

    /* JADX INFO: renamed from: b */
    private InterfaceC22492tb.a m139615b() {
        return m139579a(this.f156488d.f156498f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m139616b(InterfaceC22492tb.a aVar, int i3, long j3, long j4, InterfaceC22492tb interfaceC22492tb) {
        ((vr0) interfaceC22492tb).m142226a(aVar, i3, j3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public void m139630c() {
        final InterfaceC22492tb.a aVarM139672a = m139672a();
        m139680a(aVarM139672a, IronSourceError.ERROR_RV_LOAD_SUCCESS_UNEXPECTED, new kn0.InterfaceC21943a() { // from class: com.yandex.mobile.ads.impl.kp2
            @Override // com.yandex.mobile.ads.impl.kn0.InterfaceC21943a
            public final void invoke(Object obj) {
                InterfaceC22492tb.a aVar = aVarM139672a;
                ((InterfaceC22492tb) obj).getClass();
            }
        });
        this.f156490f.m138283b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static /* synthetic */ void m139632c(InterfaceC22492tb.a aVar, C21297aw c21297aw, InterfaceC22492tb interfaceC22492tb) {
        ((vr0) interfaceC22492tb).m142223a(c21297aw);
    }

    /* JADX INFO: renamed from: e */
    private InterfaceC22492tb.a m139645e(int i3, @Nullable ds0.C21498b c21498b) {
        this.f156491g.getClass();
        if (c21498b != null) {
            return ((cy1) this.f156488d.f156495c.get(c21498b)) != null ? m139579a(c21498b) : m139673a(cy1.f151184b, i3, c21498b);
        }
        cy1 currentTimeline = this.f156491g.getCurrentTimeline();
        if (i3 >= currentTimeline.mo135137b()) {
            currentTimeline = cy1.f151184b;
        }
        return m139673a(currentTimeline, i3, (ds0.C21498b) null);
    }

    /* JADX INFO: renamed from: a */
    protected final InterfaceC22492tb.a m139672a() {
        return m139579a(this.f156488d.f156496d);
    }

    @RequiresNonNull
    /* JADX INFO: renamed from: a */
    protected final InterfaceC22492tb.a m139673a(cy1 cy1Var, int i3, @Nullable ds0.C21498b c21498b) {
        ds0.C21498b c21498b2 = cy1Var.m135140c() ? null : c21498b;
        long jMo142258b = this.f156485a.mo142258b();
        boolean z2 = cy1Var.equals(this.f156491g.getCurrentTimeline()) && i3 == this.f156491g.getCurrentMediaItemIndex();
        long jM141309b = 0;
        if (c21498b2 == null || !c21498b2.m143605a()) {
            if (z2) {
                jM141309b = this.f156491g.getContentPosition();
            } else if (!cy1Var.m135140c()) {
                jM141309b = u12.m141309b(cy1Var.mo135135a(i3, this.f156487c, 0L).f151213n);
            }
        } else if (z2 && this.f156491g.getCurrentAdGroupIndex() == c21498b2.f161998b && this.f156491g.getCurrentAdIndexInAdGroup() == c21498b2.f161999c) {
            jM141309b = this.f156491g.getCurrentPosition();
        }
        return new InterfaceC22492tb.a(jMo142258b, cy1Var, i3, c21498b2, jM141309b, this.f156491g.getCurrentTimeline(), this.f156491g.getCurrentMediaItemIndex(), this.f156488d.f156496d, this.f156491g.getCurrentPosition(), this.f156491g.getTotalBufferedDuration());
    }

    @Override // com.yandex.mobile.ads.impl.gc1.InterfaceC21664b
    /* JADX INFO: renamed from: a */
    public final void mo136652a(final int i3) {
        a aVar = this.f156488d;
        gc1 gc1Var = this.f156491g;
        gc1Var.getClass();
        aVar.f156496d = a.m139698a(gc1Var, aVar.f156494b, aVar.f156497e, aVar.f156493a);
        aVar.m139699a(gc1Var.getCurrentTimeline());
        final InterfaceC22492tb.a aVarM139672a = m139672a();
        m139680a(aVarM139672a, 0, new kn0.InterfaceC21943a() { // from class: com.yandex.mobile.ads.impl.xp2
            @Override // com.yandex.mobile.ads.impl.kn0.InterfaceC21943a
            public final void invoke(Object obj) {
                InterfaceC22492tb.a aVar2 = aVarM139672a;
                int i4 = i3;
                ((InterfaceC22492tb) obj).getClass();
            }
        });
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22431sb
    /* JADX INFO: renamed from: a */
    public final void mo139674a(final int i3, final long j3) {
        final InterfaceC22492tb.a aVarM139579a = m139579a(this.f156488d.f156497e);
        m139680a(aVarM139579a, 1021, new kn0.InterfaceC21943a() { // from class: com.yandex.mobile.ads.impl.sq2
            @Override // com.yandex.mobile.ads.impl.kn0.InterfaceC21943a
            public final void invoke(Object obj) {
                InterfaceC22492tb.a aVar = aVarM139579a;
                long j4 = j3;
                int i4 = i3;
                ((InterfaceC22492tb) obj).getClass();
            }
        });
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22431sb
    /* JADX INFO: renamed from: a */
    public final void mo139675a(final int i3, final long j3, final long j4) {
        final InterfaceC22492tb.a aVarM139615b = m139615b();
        m139680a(aVarM139615b, 1011, new kn0.InterfaceC21943a() { // from class: com.yandex.mobile.ads.impl.aq2
            @Override // com.yandex.mobile.ads.impl.kn0.InterfaceC21943a
            public final void invoke(Object obj) {
                InterfaceC22492tb.a aVar = aVarM139615b;
                int i4 = i3;
                long j5 = j3;
                long j6 = j4;
                ((InterfaceC22492tb) obj).getClass();
            }
        });
    }

    @Override // com.monetization.ads.exo.drm.InterfaceC17577f
    /* JADX INFO: renamed from: a */
    public final void mo116171a(int i3, @Nullable ds0.C21498b c21498b) {
        final InterfaceC22492tb.a aVarM139645e = m139645e(i3, c21498b);
        m139680a(aVarM139645e, IronSourceError.ERROR_LOAD_FAILED_TIMEOUT, new kn0.InterfaceC21943a() { // from class: com.yandex.mobile.ads.impl.vp2
            @Override // com.yandex.mobile.ads.impl.kn0.InterfaceC21943a
            public final void invoke(Object obj) {
                InterfaceC22492tb.a aVar = aVarM139645e;
                ((InterfaceC22492tb) obj).getClass();
            }
        });
    }

    @Override // com.monetization.ads.exo.drm.InterfaceC17577f
    /* JADX INFO: renamed from: a */
    public final void mo116172a(int i3, @Nullable ds0.C21498b c21498b, final int i4) {
        final InterfaceC22492tb.a aVarM139645e = m139645e(i3, c21498b);
        m139680a(aVarM139645e, 1022, new kn0.InterfaceC21943a() { // from class: com.yandex.mobile.ads.impl.xq2
            @Override // com.yandex.mobile.ads.impl.kn0.InterfaceC21943a
            public final void invoke(Object obj) {
                InterfaceC22492tb.a aVar = aVarM139645e;
                int i5 = i4;
                ((InterfaceC22492tb) obj).getClass();
            }
        });
    }

    @Override // com.yandex.mobile.ads.impl.es0
    /* JADX INFO: renamed from: a */
    public final void mo135954a(int i3, @Nullable ds0.C21498b c21498b, final on0 on0Var, final tr0 tr0Var) {
        final InterfaceC22492tb.a aVarM139645e = m139645e(i3, c21498b);
        m139680a(aVarM139645e, 1002, new kn0.InterfaceC21943a() { // from class: com.yandex.mobile.ads.impl.vq2
            @Override // com.yandex.mobile.ads.impl.kn0.InterfaceC21943a
            public final void invoke(Object obj) {
                InterfaceC22492tb.a aVar = aVarM139645e;
                on0 on0Var2 = on0Var;
                tr0 tr0Var2 = tr0Var;
                ((InterfaceC22492tb) obj).getClass();
            }
        });
    }

    @Override // com.yandex.mobile.ads.impl.es0
    /* JADX INFO: renamed from: a */
    public final void mo135955a(int i3, @Nullable ds0.C21498b c21498b, final on0 on0Var, final tr0 tr0Var, final IOException iOException, final boolean z2) {
        final InterfaceC22492tb.a aVarM139645e = m139645e(i3, c21498b);
        m139680a(aVarM139645e, 1003, new kn0.InterfaceC21943a() { // from class: com.yandex.mobile.ads.impl.lp2
            @Override // com.yandex.mobile.ads.impl.kn0.InterfaceC21943a
            public final void invoke(Object obj) {
                C22212ow.m139597a(aVarM139645e, on0Var, tr0Var, iOException, z2, (InterfaceC22492tb) obj);
            }
        });
    }

    @Override // com.yandex.mobile.ads.impl.es0
    /* JADX INFO: renamed from: a */
    public final void mo135956a(int i3, @Nullable ds0.C21498b c21498b, final tr0 tr0Var) {
        final InterfaceC22492tb.a aVarM139645e = m139645e(i3, c21498b);
        m139680a(aVarM139645e, 1004, new kn0.InterfaceC21943a() { // from class: com.yandex.mobile.ads.impl.zp2
            @Override // com.yandex.mobile.ads.impl.kn0.InterfaceC21943a
            public final void invoke(Object obj) {
                C22212ow.m139602a(aVarM139645e, tr0Var, (InterfaceC22492tb) obj);
            }
        });
    }

    @Override // com.monetization.ads.exo.drm.InterfaceC17577f
    /* JADX INFO: renamed from: a */
    public final void mo116173a(int i3, @Nullable ds0.C21498b c21498b, final Exception exc) {
        final InterfaceC22492tb.a aVarM139645e = m139645e(i3, c21498b);
        m139680a(aVarM139645e, 1024, new kn0.InterfaceC21943a() { // from class: com.yandex.mobile.ads.impl.ip2
            @Override // com.yandex.mobile.ads.impl.kn0.InterfaceC21943a
            public final void invoke(Object obj) {
                InterfaceC22492tb.a aVar = aVarM139645e;
                Exception exc2 = exc;
                ((InterfaceC22492tb) obj).getClass();
            }
        });
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22431sb
    /* JADX INFO: renamed from: a */
    public final void mo139676a(final long j3) {
        final InterfaceC22492tb.a aVarM139615b = m139615b();
        m139680a(aVarM139615b, 1010, new kn0.InterfaceC21943a() { // from class: com.yandex.mobile.ads.impl.iq2
            @Override // com.yandex.mobile.ads.impl.kn0.InterfaceC21943a
            public final void invoke(Object obj) {
                InterfaceC22492tb.a aVar = aVarM139615b;
                long j4 = j3;
                ((InterfaceC22492tb) obj).getClass();
            }
        });
    }

    @Override // com.yandex.mobile.ads.impl.gc1.InterfaceC21664b
    /* JADX INFO: renamed from: a */
    public final void mo136653a(final Metadata metadata) {
        final InterfaceC22492tb.a aVarM139672a = m139672a();
        m139680a(aVarM139672a, 28, new kn0.InterfaceC21943a() { // from class: com.yandex.mobile.ads.impl.mq2
            @Override // com.yandex.mobile.ads.impl.kn0.InterfaceC21943a
            public final void invoke(Object obj) {
                InterfaceC22492tb.a aVar = aVarM139672a;
                Metadata metadata2 = metadata;
                ((InterfaceC22492tb) obj).getClass();
            }
        });
    }

    @Override // com.yandex.mobile.ads.impl.gc1.InterfaceC21664b
    /* JADX INFO: renamed from: a */
    public final void mo136654a(final ac1 ac1Var) {
        final InterfaceC22492tb.a aVarM139672a = m139672a();
        m139680a(aVarM139672a, 12, new kn0.InterfaceC21943a() { // from class: com.yandex.mobile.ads.impl.er2
            @Override // com.yandex.mobile.ads.impl.kn0.InterfaceC21943a
            public final void invoke(Object obj) {
                InterfaceC22492tb.a aVar = aVarM139672a;
                ac1 ac1Var2 = ac1Var;
                ((InterfaceC22492tb) obj).getClass();
            }
        });
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22431sb
    /* JADX INFO: renamed from: a */
    public final void mo139677a(final C21297aw c21297aw) {
        final InterfaceC22492tb.a aVarM139579a = m139579a(this.f156488d.f156497e);
        m139680a(aVarM139579a, C14244x8.f104564i, new kn0.InterfaceC21943a() { // from class: com.yandex.mobile.ads.impl.ar2
            @Override // com.yandex.mobile.ads.impl.kn0.InterfaceC21943a
            public final void invoke(Object obj) {
                InterfaceC22492tb.a aVar = aVarM139579a;
                C21297aw c21297aw2 = c21297aw;
                ((InterfaceC22492tb) obj).getClass();
            }
        });
    }

    @Override // com.yandex.mobile.ads.impl.gc1.InterfaceC21664b
    /* JADX INFO: renamed from: a */
    public final void mo136655a(final d82 d82Var) {
        final InterfaceC22492tb.a aVarM139615b = m139615b();
        m139680a(aVarM139615b, 25, new kn0.InterfaceC21943a() { // from class: com.yandex.mobile.ads.impl.yq2
            @Override // com.yandex.mobile.ads.impl.kn0.InterfaceC21943a
            public final void invoke(Object obj) {
                C22212ow.m139593a(aVarM139615b, d82Var, (InterfaceC22492tb) obj);
            }
        });
    }

    @Override // com.yandex.mobile.ads.impl.gc1.InterfaceC21664b
    /* JADX INFO: renamed from: a */
    public final void mo136656a(final gc1.C21663a c21663a) {
        final InterfaceC22492tb.a aVarM139672a = m139672a();
        m139680a(aVarM139672a, 13, new kn0.InterfaceC21943a() { // from class: com.yandex.mobile.ads.impl.pq2
            @Override // com.yandex.mobile.ads.impl.kn0.InterfaceC21943a
            public final void invoke(Object obj) {
                InterfaceC22492tb.a aVar = aVarM139672a;
                gc1.C21663a c21663a2 = c21663a;
                ((InterfaceC22492tb) obj).getClass();
            }
        });
    }

    @Override // com.yandex.mobile.ads.impl.gc1.InterfaceC21664b
    /* JADX INFO: renamed from: a */
    public final void mo136657a(final gc1.C21665c c21665c, final gc1.C21665c c21665c2, final int i3) {
        a aVar = this.f156488d;
        gc1 gc1Var = this.f156491g;
        gc1Var.getClass();
        aVar.f156496d = a.m139698a(gc1Var, aVar.f156494b, aVar.f156497e, aVar.f156493a);
        final InterfaceC22492tb.a aVarM139672a = m139672a();
        m139680a(aVarM139672a, 11, new kn0.InterfaceC21943a() { // from class: com.yandex.mobile.ads.impl.cp2
            @Override // com.yandex.mobile.ads.impl.kn0.InterfaceC21943a
            public final void invoke(Object obj) {
                C22212ow.m139585a(aVarM139672a, i3, c21665c, c21665c2, (InterfaceC22492tb) obj);
            }
        });
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22431sb
    @CallSuper
    /* JADX INFO: renamed from: a */
    public final void mo139678a(final gc1 gc1Var, Looper looper) {
        if (this.f156491g != null && !this.f156488d.f156494b.isEmpty()) {
            throw new IllegalStateException();
        }
        this.f156491g = gc1Var;
        this.f156492h = this.f156485a.mo142257a(looper, null);
        this.f156490f = this.f156490f.m138279a(looper, new kn0.InterfaceC21944b() { // from class: com.yandex.mobile.ads.impl.hr2
            @Override // com.yandex.mobile.ads.impl.kn0.InterfaceC21944b
            /* JADX INFO: renamed from: a */
            public final void mo135887a(Object obj, c80 c80Var) {
                this.f153308a.m139580a(gc1Var, (InterfaceC22492tb) obj, c80Var);
            }
        });
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22431sb
    /* JADX INFO: renamed from: a */
    public final void mo139679a(final k80 k80Var, @Nullable final C21571ew c21571ew) {
        final InterfaceC22492tb.a aVarM139615b = m139615b();
        m139680a(aVarM139615b, 1009, new kn0.InterfaceC21943a() { // from class: com.yandex.mobile.ads.impl.zq2
            @Override // com.yandex.mobile.ads.impl.kn0.InterfaceC21943a
            public final void invoke(Object obj) {
                InterfaceC22492tb.a aVar = aVarM139615b;
                k80 k80Var2 = k80Var;
                C21571ew c21571ew2 = c21571ew;
                ((InterfaceC22492tb) obj).getClass();
            }
        });
    }

    @Override // com.yandex.mobile.ads.impl.gc1.InterfaceC21664b
    /* JADX INFO: renamed from: a */
    public final void mo136658a(final C22280py c22280py) {
        final InterfaceC22492tb.a aVarM139672a = m139672a();
        m139680a(aVarM139672a, 29, new kn0.InterfaceC21943a() { // from class: com.yandex.mobile.ads.impl.hp2
            @Override // com.yandex.mobile.ads.impl.kn0.InterfaceC21943a
            public final void invoke(Object obj) {
                InterfaceC22492tb.a aVar = aVarM139672a;
                C22280py c22280py2 = c22280py;
                ((InterfaceC22492tb) obj).getClass();
            }
        });
    }

    @Override // com.yandex.mobile.ads.impl.gc1.InterfaceC21664b
    /* JADX INFO: renamed from: a */
    public final void mo136659a(@Nullable final rr0 rr0Var, final int i3) {
        final InterfaceC22492tb.a aVarM139672a = m139672a();
        m139680a(aVarM139672a, 1, new kn0.InterfaceC21943a() { // from class: com.yandex.mobile.ads.impl.mp2
            @Override // com.yandex.mobile.ads.impl.kn0.InterfaceC21943a
            public final void invoke(Object obj) {
                InterfaceC22492tb.a aVar = aVarM139672a;
                rr0 rr0Var2 = rr0Var;
                int i4 = i3;
                ((InterfaceC22492tb) obj).getClass();
            }
        });
    }

    @Override // com.yandex.mobile.ads.impl.gc1.InterfaceC21664b
    /* JADX INFO: renamed from: a */
    public final void mo136660a(final sz1 sz1Var) {
        final InterfaceC22492tb.a aVarM139672a = m139672a();
        m139680a(aVarM139672a, 2, new kn0.InterfaceC21943a() { // from class: com.yandex.mobile.ads.impl.bq2
            @Override // com.yandex.mobile.ads.impl.kn0.InterfaceC21943a
            public final void invoke(Object obj) {
                InterfaceC22492tb.a aVar = aVarM139672a;
                sz1 sz1Var2 = sz1Var;
                ((InterfaceC22492tb) obj).getClass();
            }
        });
    }

    @Override // com.yandex.mobile.ads.impl.gc1.InterfaceC21664b
    /* JADX INFO: renamed from: a */
    public final void mo136661a(@Nullable final t20 t20Var) {
        zr0 zr0Var;
        final InterfaceC22492tb.a aVarM139672a = (!(t20Var instanceof t20) || (zr0Var = t20Var.f158569i) == null) ? m139672a() : m139579a(new ds0.C21498b(zr0Var));
        m139680a(aVarM139672a, 10, new kn0.InterfaceC21943a() { // from class: com.yandex.mobile.ads.impl.fp2
            @Override // com.yandex.mobile.ads.impl.kn0.InterfaceC21943a
            public final void invoke(Object obj) {
                InterfaceC22492tb.a aVar = aVarM139672a;
                xb1 xb1Var = t20Var;
                ((InterfaceC22492tb) obj).getClass();
            }
        });
    }

    /* JADX INFO: renamed from: a */
    protected final void m139680a(InterfaceC22492tb.a aVar, int i3, kn0.InterfaceC21943a<InterfaceC22492tb> interfaceC21943a) {
        this.f156489e.put(i3, aVar);
        kn0<InterfaceC22492tb> kn0Var = this.f156490f;
        kn0Var.m138281a(i3, interfaceC21943a);
        kn0Var.m138280a();
    }

    @Override // com.yandex.mobile.ads.impl.gc1.InterfaceC21664b
    /* JADX INFO: renamed from: a */
    public final void mo136662a(final ur0 ur0Var) {
        final InterfaceC22492tb.a aVarM139672a = m139672a();
        m139680a(aVarM139672a, 14, new kn0.InterfaceC21943a() { // from class: com.yandex.mobile.ads.impl.uq2
            @Override // com.yandex.mobile.ads.impl.kn0.InterfaceC21943a
            public final void invoke(Object obj) {
                InterfaceC22492tb.a aVar = aVarM139672a;
                ur0 ur0Var2 = ur0Var;
                ((InterfaceC22492tb) obj).getClass();
            }
        });
    }

    @Override // com.yandex.mobile.ads.impl.gc1.InterfaceC21664b
    /* JADX INFO: renamed from: a */
    public final void mo136663a(final C22580us c22580us) {
        final InterfaceC22492tb.a aVarM139672a = m139672a();
        m139680a(aVarM139672a, 27, new kn0.InterfaceC21943a() { // from class: com.yandex.mobile.ads.impl.yp2
            @Override // com.yandex.mobile.ads.impl.kn0.InterfaceC21943a
            public final void invoke(Object obj) {
                InterfaceC22492tb.a aVar = aVarM139672a;
                C22580us c22580us2 = c22580us;
                ((InterfaceC22492tb) obj).getClass();
            }
        });
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22431sb
    @CallSuper
    /* JADX INFO: renamed from: a */
    public final void mo139681a(vr0 vr0Var) {
        this.f156490f.m138282a(vr0Var);
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22431sb
    /* JADX INFO: renamed from: a */
    public final void mo139682a(final Exception exc) {
        final InterfaceC22492tb.a aVarM139615b = m139615b();
        m139680a(aVarM139615b, C14244x8.f104565j, new kn0.InterfaceC21943a() { // from class: com.yandex.mobile.ads.impl.qp2
            @Override // com.yandex.mobile.ads.impl.kn0.InterfaceC21943a
            public final void invoke(Object obj) {
                InterfaceC22492tb.a aVar = aVarM139615b;
                Exception exc2 = exc;
                ((InterfaceC22492tb) obj).getClass();
            }
        });
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22431sb
    /* JADX INFO: renamed from: a */
    public final void mo139683a(final Object obj, final long j3) {
        final InterfaceC22492tb.a aVarM139615b = m139615b();
        m139680a(aVarM139615b, 26, new kn0.InterfaceC21943a() { // from class: com.yandex.mobile.ads.impl.hq2
            @Override // com.yandex.mobile.ads.impl.kn0.InterfaceC21943a
            public final void invoke(Object obj2) {
                InterfaceC22492tb.a aVar = aVarM139615b;
                Object obj3 = obj;
                long j4 = j3;
                ((InterfaceC22492tb) obj2).getClass();
            }
        });
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22431sb
    /* JADX INFO: renamed from: a */
    public final void mo139684a(final String str) {
        final InterfaceC22492tb.a aVarM139615b = m139615b();
        m139680a(aVarM139615b, 1019, new kn0.InterfaceC21943a() { // from class: com.yandex.mobile.ads.impl.cr2
            @Override // com.yandex.mobile.ads.impl.kn0.InterfaceC21943a
            public final void invoke(Object obj) {
                InterfaceC22492tb.a aVar = aVarM139615b;
                String str2 = str;
                ((InterfaceC22492tb) obj).getClass();
            }
        });
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22431sb
    /* JADX INFO: renamed from: a */
    public final void mo139685a(final String str, final long j3, final long j4) {
        final InterfaceC22492tb.a aVarM139615b = m139615b();
        m139680a(aVarM139615b, C14244x8.f104567l, new kn0.InterfaceC21943a() { // from class: com.yandex.mobile.ads.impl.br2
            @Override // com.yandex.mobile.ads.impl.kn0.InterfaceC21943a
            public final void invoke(Object obj) {
                InterfaceC22492tb.a aVar = aVarM139615b;
                String str2 = str;
                long j5 = j4;
                long j6 = j3;
                ((InterfaceC22492tb) obj).getClass();
            }
        });
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22431sb
    /* JADX INFO: renamed from: a */
    public final void mo139686a(List<ds0.C21498b> list, @Nullable ds0.C21498b c21498b) {
        a aVar = this.f156488d;
        gc1 gc1Var = this.f156491g;
        gc1Var.getClass();
        aVar.getClass();
        aVar.f156494b = yf0.m143219a((Collection) list);
        if (!list.isEmpty()) {
            aVar.f156497e = list.get(0);
            c21498b.getClass();
            aVar.f156498f = c21498b;
        }
        if (aVar.f156496d == null) {
            aVar.f156496d = a.m139698a(gc1Var, aVar.f156494b, aVar.f156497e, aVar.f156493a);
        }
        aVar.m139699a(gc1Var.getCurrentTimeline());
    }

    @Override // com.yandex.mobile.ads.impl.gc1.InterfaceC21664b
    /* JADX INFO: renamed from: a */
    public final void mo136664a(final boolean z2, final int i3) {
        final InterfaceC22492tb.a aVarM139672a = m139672a();
        m139680a(aVarM139672a, 30, new kn0.InterfaceC21943a() { // from class: com.yandex.mobile.ads.impl.fq2
            @Override // com.yandex.mobile.ads.impl.kn0.InterfaceC21943a
            public final void invoke(Object obj) {
                InterfaceC22492tb.a aVar = aVarM139672a;
                int i4 = i3;
                boolean z3 = z2;
                ((InterfaceC22492tb) obj).getClass();
            }
        });
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22431sb
    /* JADX INFO: renamed from: b */
    public final void mo139687b(final int i3, final long j3) {
        final InterfaceC22492tb.a aVarM139579a = m139579a(this.f156488d.f156497e);
        m139680a(aVarM139579a, 1018, new kn0.InterfaceC21943a() { // from class: com.yandex.mobile.ads.impl.kq2
            @Override // com.yandex.mobile.ads.impl.kn0.InterfaceC21943a
            public final void invoke(Object obj) {
                InterfaceC22492tb.a aVar = aVarM139579a;
                int i4 = i3;
                long j4 = j3;
                ((InterfaceC22492tb) obj).getClass();
            }
        });
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22835yg.a
    /* JADX INFO: renamed from: b */
    public final void mo139688b(final int i3, final long j3, final long j4) {
        Object next;
        Object obj;
        ds0.C21498b c21498b;
        a aVar = this.f156488d;
        if (aVar.f156494b.isEmpty()) {
            c21498b = null;
        } else {
            yf0 yf0Var = aVar.f156494b;
            if (!(yf0Var instanceof List)) {
                Iterator<E> it = yf0Var.iterator();
                do {
                    next = it.next();
                } while (it.hasNext());
                obj = next;
            } else {
                if (yf0Var.isEmpty()) {
                    throw new NoSuchElementException();
                }
                obj = yf0Var.get(yf0Var.size() - 1);
            }
            c21498b = (ds0.C21498b) obj;
        }
        final InterfaceC22492tb.a aVarM139579a = m139579a(c21498b);
        m139680a(aVarM139579a, 1006, new kn0.InterfaceC21943a() { // from class: com.yandex.mobile.ads.impl.dr2
            @Override // com.yandex.mobile.ads.impl.kn0.InterfaceC21943a
            public final void invoke(Object obj2) {
                C22212ow.m139616b(aVarM139579a, i3, j3, j4, (InterfaceC22492tb) obj2);
            }
        });
    }

    @Override // com.monetization.ads.exo.drm.InterfaceC17577f
    /* JADX INFO: renamed from: b */
    public final void mo116174b(int i3, @Nullable ds0.C21498b c21498b) {
        final InterfaceC22492tb.a aVarM139645e = m139645e(i3, c21498b);
        m139680a(aVarM139645e, IronSourceError.ERROR_RV_LOAD_DURING_SHOW, new kn0.InterfaceC21943a() { // from class: com.yandex.mobile.ads.impl.pp2
            @Override // com.yandex.mobile.ads.impl.kn0.InterfaceC21943a
            public final void invoke(Object obj) {
                InterfaceC22492tb.a aVar = aVarM139645e;
                ((InterfaceC22492tb) obj).getClass();
            }
        });
    }

    @Override // com.yandex.mobile.ads.impl.es0
    /* JADX INFO: renamed from: b */
    public final void mo135957b(int i3, @Nullable ds0.C21498b c21498b, final on0 on0Var, final tr0 tr0Var) {
        final InterfaceC22492tb.a aVarM139645e = m139645e(i3, c21498b);
        m139680a(aVarM139645e, 1001, new kn0.InterfaceC21943a() { // from class: com.yandex.mobile.ads.impl.gq2
            @Override // com.yandex.mobile.ads.impl.kn0.InterfaceC21943a
            public final void invoke(Object obj) {
                InterfaceC22492tb.a aVar = aVarM139645e;
                on0 on0Var2 = on0Var;
                tr0 tr0Var2 = tr0Var;
                ((InterfaceC22492tb) obj).getClass();
            }
        });
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22431sb
    /* JADX INFO: renamed from: b */
    public final void mo139689b(final C21297aw c21297aw) {
        final InterfaceC22492tb.a aVarM139615b = m139615b();
        m139680a(aVarM139615b, 1007, new kn0.InterfaceC21943a() { // from class: com.yandex.mobile.ads.impl.rq2
            @Override // com.yandex.mobile.ads.impl.kn0.InterfaceC21943a
            public final void invoke(Object obj) {
                InterfaceC22492tb.a aVar = aVarM139615b;
                C21297aw c21297aw2 = c21297aw;
                ((InterfaceC22492tb) obj).getClass();
            }
        });
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22431sb
    /* JADX INFO: renamed from: b */
    public final void mo139690b(final k80 k80Var, @Nullable final C21571ew c21571ew) {
        final InterfaceC22492tb.a aVarM139615b = m139615b();
        m139680a(aVarM139615b, 1017, new kn0.InterfaceC21943a() { // from class: com.yandex.mobile.ads.impl.wp2
            @Override // com.yandex.mobile.ads.impl.kn0.InterfaceC21943a
            public final void invoke(Object obj) {
                InterfaceC22492tb.a aVar = aVarM139615b;
                k80 k80Var2 = k80Var;
                C21571ew c21571ew2 = c21571ew;
                ((InterfaceC22492tb) obj).getClass();
            }
        });
    }

    @Override // com.yandex.mobile.ads.impl.gc1.InterfaceC21664b
    /* JADX INFO: renamed from: b */
    public final void mo136665b(final t20 t20Var) {
        zr0 zr0Var;
        final InterfaceC22492tb.a aVarM139672a = (!(t20Var instanceof t20) || (zr0Var = t20Var.f158569i) == null) ? m139672a() : m139579a(new ds0.C21498b(zr0Var));
        m139680a(aVarM139672a, 10, new kn0.InterfaceC21943a() { // from class: com.yandex.mobile.ads.impl.cq2
            @Override // com.yandex.mobile.ads.impl.kn0.InterfaceC21943a
            public final void invoke(Object obj) {
                C22212ow.m139605a(aVarM139672a, t20Var, (InterfaceC22492tb) obj);
            }
        });
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22431sb
    /* JADX INFO: renamed from: b */
    public final void mo139691b(final Exception exc) {
        final InterfaceC22492tb.a aVarM139615b = m139615b();
        m139680a(aVarM139615b, IronSourceError.ERROR_RV_LOAD_SUCCESS_WRONG_AUCTION_ID, new kn0.InterfaceC21943a() { // from class: com.yandex.mobile.ads.impl.np2
            @Override // com.yandex.mobile.ads.impl.kn0.InterfaceC21943a
            public final void invoke(Object obj) {
                InterfaceC22492tb.a aVar = aVarM139615b;
                Exception exc2 = exc;
                ((InterfaceC22492tb) obj).getClass();
            }
        });
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22431sb
    /* JADX INFO: renamed from: b */
    public final void mo139692b(final String str) {
        final InterfaceC22492tb.a aVarM139615b = m139615b();
        m139680a(aVarM139615b, 1012, new kn0.InterfaceC21943a() { // from class: com.yandex.mobile.ads.impl.oq2
            @Override // com.yandex.mobile.ads.impl.kn0.InterfaceC21943a
            public final void invoke(Object obj) {
                InterfaceC22492tb.a aVar = aVarM139615b;
                String str2 = str;
                ((InterfaceC22492tb) obj).getClass();
            }
        });
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22431sb
    /* JADX INFO: renamed from: b */
    public final void mo139693b(final String str, final long j3, final long j4) {
        final InterfaceC22492tb.a aVarM139615b = m139615b();
        m139680a(aVarM139615b, 1008, new kn0.InterfaceC21943a() { // from class: com.yandex.mobile.ads.impl.gp2
            @Override // com.yandex.mobile.ads.impl.kn0.InterfaceC21943a
            public final void invoke(Object obj) {
                InterfaceC22492tb.a aVar = aVarM139615b;
                String str2 = str;
                long j5 = j4;
                long j6 = j3;
                ((InterfaceC22492tb) obj).getClass();
            }
        });
    }

    @Override // com.monetization.ads.exo.drm.InterfaceC17577f
    /* JADX INFO: renamed from: c */
    public final void mo116175c(int i3, @Nullable ds0.C21498b c21498b) {
        final InterfaceC22492tb.a aVarM139645e = m139645e(i3, c21498b);
        m139680a(aVarM139645e, 1023, new kn0.InterfaceC21943a() { // from class: com.yandex.mobile.ads.impl.qq2
            @Override // com.yandex.mobile.ads.impl.kn0.InterfaceC21943a
            public final void invoke(Object obj) {
                InterfaceC22492tb.a aVar = aVarM139645e;
                ((InterfaceC22492tb) obj).getClass();
            }
        });
    }

    @Override // com.yandex.mobile.ads.impl.es0
    /* JADX INFO: renamed from: c */
    public final void mo135958c(int i3, @Nullable ds0.C21498b c21498b, final on0 on0Var, final tr0 tr0Var) {
        final InterfaceC22492tb.a aVarM139645e = m139645e(i3, c21498b);
        m139680a(aVarM139645e, 1000, new kn0.InterfaceC21943a() { // from class: com.yandex.mobile.ads.impl.up2
            @Override // com.yandex.mobile.ads.impl.kn0.InterfaceC21943a
            public final void invoke(Object obj) {
                InterfaceC22492tb.a aVar = aVarM139645e;
                on0 on0Var2 = on0Var;
                tr0 tr0Var2 = tr0Var;
                ((InterfaceC22492tb) obj).getClass();
            }
        });
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22431sb
    /* JADX INFO: renamed from: c */
    public final void mo139694c(final C21297aw c21297aw) {
        final InterfaceC22492tb.a aVarM139579a = m139579a(this.f156488d.f156497e);
        m139680a(aVarM139579a, 1020, new kn0.InterfaceC21943a() { // from class: com.yandex.mobile.ads.impl.jp2
            @Override // com.yandex.mobile.ads.impl.kn0.InterfaceC21943a
            public final void invoke(Object obj) {
                C22212ow.m139632c(aVarM139579a, c21297aw, (InterfaceC22492tb) obj);
            }
        });
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22431sb
    /* JADX INFO: renamed from: c */
    public final void mo139695c(final Exception exc) {
        final InterfaceC22492tb.a aVarM139615b = m139615b();
        m139680a(aVarM139615b, IronSourceError.ERROR_RV_LOAD_FAIL_UNEXPECTED, new kn0.InterfaceC21943a() { // from class: com.yandex.mobile.ads.impl.dq2
            @Override // com.yandex.mobile.ads.impl.kn0.InterfaceC21943a
            public final void invoke(Object obj) {
                InterfaceC22492tb.a aVar = aVarM139615b;
                Exception exc2 = exc;
                ((InterfaceC22492tb) obj).getClass();
            }
        });
    }

    @Override // com.monetization.ads.exo.drm.InterfaceC17577f
    /* JADX INFO: renamed from: d */
    public final void mo116176d(int i3, @Nullable ds0.C21498b c21498b) {
        final InterfaceC22492tb.a aVarM139645e = m139645e(i3, c21498b);
        m139680a(aVarM139645e, IronSourceError.ERROR_RV_LOAD_DURING_LOAD, new kn0.InterfaceC21943a() { // from class: com.yandex.mobile.ads.impl.nq2
            @Override // com.yandex.mobile.ads.impl.kn0.InterfaceC21943a
            public final void invoke(Object obj) {
                InterfaceC22492tb.a aVar = aVarM139645e;
                ((InterfaceC22492tb) obj).getClass();
            }
        });
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22431sb
    /* JADX INFO: renamed from: d */
    public final void mo139696d(final C21297aw c21297aw) {
        final InterfaceC22492tb.a aVarM139615b = m139615b();
        m139680a(aVarM139615b, 1015, new kn0.InterfaceC21943a() { // from class: com.yandex.mobile.ads.impl.wq2
            @Override // com.yandex.mobile.ads.impl.kn0.InterfaceC21943a
            public final void invoke(Object obj) {
                InterfaceC22492tb.a aVar = aVarM139615b;
                C21297aw c21297aw2 = c21297aw;
                ((InterfaceC22492tb) obj).getClass();
            }
        });
    }

    @Override // com.yandex.mobile.ads.impl.gc1.InterfaceC21664b
    public final void onCues(final List<C22460ss> list) {
        final InterfaceC22492tb.a aVarM139672a = m139672a();
        m139680a(aVarM139672a, 27, new kn0.InterfaceC21943a() { // from class: com.yandex.mobile.ads.impl.fr2
            @Override // com.yandex.mobile.ads.impl.kn0.InterfaceC21943a
            public final void invoke(Object obj) {
                InterfaceC22492tb.a aVar = aVarM139672a;
                List list2 = list;
                ((InterfaceC22492tb) obj).getClass();
            }
        });
    }

    @Override // com.yandex.mobile.ads.impl.gc1.InterfaceC21664b
    public final void onIsLoadingChanged(final boolean z2) {
        final InterfaceC22492tb.a aVarM139672a = m139672a();
        m139680a(aVarM139672a, 3, new kn0.InterfaceC21943a() { // from class: com.yandex.mobile.ads.impl.op2
            @Override // com.yandex.mobile.ads.impl.kn0.InterfaceC21943a
            public final void invoke(Object obj) {
                InterfaceC22492tb.a aVar = aVarM139672a;
                boolean z3 = z2;
                ((InterfaceC22492tb) obj).getClass();
            }
        });
    }

    @Override // com.yandex.mobile.ads.impl.gc1.InterfaceC21664b
    public final void onIsPlayingChanged(final boolean z2) {
        final InterfaceC22492tb.a aVarM139672a = m139672a();
        m139680a(aVarM139672a, 7, new kn0.InterfaceC21943a() { // from class: com.yandex.mobile.ads.impl.jq2
            @Override // com.yandex.mobile.ads.impl.kn0.InterfaceC21943a
            public final void invoke(Object obj) {
                InterfaceC22492tb.a aVar = aVarM139672a;
                boolean z3 = z2;
                ((InterfaceC22492tb) obj).getClass();
            }
        });
    }

    @Override // com.yandex.mobile.ads.impl.gc1.InterfaceC21664b
    public final void onPlayWhenReadyChanged(final boolean z2, final int i3) {
        final InterfaceC22492tb.a aVarM139672a = m139672a();
        m139680a(aVarM139672a, 5, new kn0.InterfaceC21943a() { // from class: com.yandex.mobile.ads.impl.dp2
            @Override // com.yandex.mobile.ads.impl.kn0.InterfaceC21943a
            public final void invoke(Object obj) {
                InterfaceC22492tb.a aVar = aVarM139672a;
                boolean z3 = z2;
                int i4 = i3;
                ((InterfaceC22492tb) obj).getClass();
            }
        });
    }

    @Override // com.yandex.mobile.ads.impl.gc1.InterfaceC21664b
    public final void onPlaybackStateChanged(final int i3) {
        final InterfaceC22492tb.a aVarM139672a = m139672a();
        m139680a(aVarM139672a, 4, new kn0.InterfaceC21943a() { // from class: com.yandex.mobile.ads.impl.sp2
            @Override // com.yandex.mobile.ads.impl.kn0.InterfaceC21943a
            public final void invoke(Object obj) {
                InterfaceC22492tb.a aVar = aVarM139672a;
                int i4 = i3;
                ((InterfaceC22492tb) obj).getClass();
            }
        });
    }

    @Override // com.yandex.mobile.ads.impl.gc1.InterfaceC21664b
    public final void onPlaybackSuppressionReasonChanged(final int i3) {
        final InterfaceC22492tb.a aVarM139672a = m139672a();
        m139680a(aVarM139672a, 6, new kn0.InterfaceC21943a() { // from class: com.yandex.mobile.ads.impl.gr2
            @Override // com.yandex.mobile.ads.impl.kn0.InterfaceC21943a
            public final void invoke(Object obj) {
                InterfaceC22492tb.a aVar = aVarM139672a;
                int i4 = i3;
                ((InterfaceC22492tb) obj).getClass();
            }
        });
    }

    @Override // com.yandex.mobile.ads.impl.gc1.InterfaceC21664b
    public final void onPlayerStateChanged(final boolean z2, final int i3) {
        final InterfaceC22492tb.a aVarM139672a = m139672a();
        m139680a(aVarM139672a, -1, new kn0.InterfaceC21943a() { // from class: com.yandex.mobile.ads.impl.lq2
            @Override // com.yandex.mobile.ads.impl.kn0.InterfaceC21943a
            public final void invoke(Object obj) {
                InterfaceC22492tb.a aVar = aVarM139672a;
                boolean z3 = z2;
                int i4 = i3;
                ((InterfaceC22492tb) obj).getClass();
            }
        });
    }

    @Override // com.yandex.mobile.ads.impl.gc1.InterfaceC21664b
    public final void onRenderedFirstFrame() {
    }

    @Override // com.yandex.mobile.ads.impl.gc1.InterfaceC21664b
    public final void onSkipSilenceEnabledChanged(final boolean z2) {
        final InterfaceC22492tb.a aVarM139615b = m139615b();
        m139680a(aVarM139615b, 23, new kn0.InterfaceC21943a() { // from class: com.yandex.mobile.ads.impl.tq2
            @Override // com.yandex.mobile.ads.impl.kn0.InterfaceC21943a
            public final void invoke(Object obj) {
                InterfaceC22492tb.a aVar = aVarM139615b;
                boolean z3 = z2;
                ((InterfaceC22492tb) obj).getClass();
            }
        });
    }

    @Override // com.yandex.mobile.ads.impl.gc1.InterfaceC21664b
    public final void onSurfaceSizeChanged(final int i3, final int i4) {
        final InterfaceC22492tb.a aVarM139615b = m139615b();
        m139680a(aVarM139615b, 24, new kn0.InterfaceC21943a() { // from class: com.yandex.mobile.ads.impl.tp2
            @Override // com.yandex.mobile.ads.impl.kn0.InterfaceC21943a
            public final void invoke(Object obj) {
                InterfaceC22492tb.a aVar = aVarM139615b;
                int i5 = i3;
                int i6 = i4;
                ((InterfaceC22492tb) obj).getClass();
            }
        });
    }

    @Override // com.yandex.mobile.ads.impl.gc1.InterfaceC21664b
    public final void onVolumeChanged(final float f3) {
        final InterfaceC22492tb.a aVarM139615b = m139615b();
        m139680a(aVarM139615b, 22, new kn0.InterfaceC21943a() { // from class: com.yandex.mobile.ads.impl.rp2
            @Override // com.yandex.mobile.ads.impl.kn0.InterfaceC21943a
            public final void invoke(Object obj) {
                InterfaceC22492tb.a aVar = aVarM139615b;
                float f4 = f3;
                ((InterfaceC22492tb) obj).getClass();
            }
        });
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22431sb
    @CallSuper
    public final void release() {
        eb0 eb0Var = this.f156492h;
        if (eb0Var == null) {
            throw new IllegalStateException();
        }
        eb0Var.mo135744a(new Runnable() { // from class: com.yandex.mobile.ads.impl.ep2
            @Override // java.lang.Runnable
            public final void run() {
                this.f152044b.m139630c();
            }
        });
    }
}
