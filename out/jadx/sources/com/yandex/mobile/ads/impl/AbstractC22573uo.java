package com.yandex.mobile.ads.impl;

import android.os.Handler;
import androidx.annotation.CallSuper;
import androidx.annotation.Nullable;
import com.monetization.ads.exo.drm.InterfaceC17577f;
import java.io.IOException;
import java.util.HashMap;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.uo */
/* JADX INFO: loaded from: classes11.dex */
public abstract class AbstractC22573uo<T> extends AbstractC22131ni {

    /* JADX INFO: renamed from: h */
    private final HashMap<T, b<T>> f159457h = new HashMap<>();

    /* JADX INFO: renamed from: i */
    @Nullable
    private Handler f159458i;

    /* JADX INFO: renamed from: j */
    @Nullable
    private uz1 f159459j;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.uo$a */
    /* JADX INFO: loaded from: classes7.dex */
    private final class a implements es0, InterfaceC17577f {

        /* JADX INFO: renamed from: a */
        private final T f159460a;

        /* JADX INFO: renamed from: b */
        private es0.C21567a f159461b;

        /* JADX INFO: renamed from: c */
        private InterfaceC17577f.a f159462c;

        public a(T t2) {
            this.f159461b = AbstractC22573uo.this.m139135b((ds0.C21498b) null);
            this.f159462c = AbstractC22573uo.this.m139130a((ds0.C21498b) null);
            this.f159460a = t2;
        }

        /* JADX INFO: renamed from: a */
        private tr0 m141638a(tr0 tr0Var) {
            AbstractC22573uo abstractC22573uo = AbstractC22573uo.this;
            long j3 = tr0Var.f158916f;
            abstractC22573uo.getClass();
            AbstractC22573uo abstractC22573uo2 = AbstractC22573uo.this;
            long j4 = tr0Var.f158917g;
            abstractC22573uo2.getClass();
            return (j3 == tr0Var.f158916f && j4 == tr0Var.f158917g) ? tr0Var : new tr0(tr0Var.f158911a, tr0Var.f158912b, tr0Var.f158913c, tr0Var.f158914d, tr0Var.f158915e, j3, j4);
        }

        /* JADX INFO: renamed from: e */
        private boolean m141639e(int i3, @Nullable ds0.C21498b c21498b) {
            ds0.C21498b c21498bMo141141a;
            if (c21498b != null) {
                c21498bMo141141a = AbstractC22573uo.this.mo141141a(this.f159460a, c21498b);
                if (c21498bMo141141a == null) {
                    return false;
                }
            } else {
                c21498bMo141141a = null;
            }
            AbstractC22573uo.this.getClass();
            es0.C21567a c21567a = this.f159461b;
            if (c21567a.f152118a != i3 || !u12.m141302a(c21567a.f152119b, c21498bMo141141a)) {
                this.f159461b = AbstractC22573uo.this.m139134b(i3, c21498bMo141141a);
            }
            InterfaceC17577f.a aVar = this.f159462c;
            if (aVar.f127448a == i3 && u12.m141302a(aVar.f127449b, c21498bMo141141a)) {
                return true;
            }
            this.f159462c = AbstractC22573uo.this.m139129a(i3, c21498bMo141141a);
            return true;
        }

        @Override // com.monetization.ads.exo.drm.InterfaceC17577f
        /* JADX INFO: renamed from: a */
        public final void mo116171a(int i3, @Nullable ds0.C21498b c21498b) {
            if (m141639e(i3, c21498b)) {
                this.f159462c.m116195c();
            }
        }

        @Override // com.monetization.ads.exo.drm.InterfaceC17577f
        /* JADX INFO: renamed from: a */
        public final void mo116172a(int i3, @Nullable ds0.C21498b c21498b, int i4) {
            if (m141639e(i3, c21498b)) {
                this.f159462c.m116191a(i4);
            }
        }

        @Override // com.yandex.mobile.ads.impl.es0
        /* JADX INFO: renamed from: a */
        public final void mo135954a(int i3, @Nullable ds0.C21498b c21498b, on0 on0Var, tr0 tr0Var) {
            if (m141639e(i3, c21498b)) {
                this.f159461b.m135977a(on0Var, m141638a(tr0Var));
            }
        }

        @Override // com.yandex.mobile.ads.impl.es0
        /* JADX INFO: renamed from: a */
        public final void mo135955a(int i3, @Nullable ds0.C21498b c21498b, on0 on0Var, tr0 tr0Var, IOException iOException, boolean z2) {
            if (m141639e(i3, c21498b)) {
                this.f159461b.m135978a(on0Var, m141638a(tr0Var), iOException, z2);
            }
        }

        @Override // com.yandex.mobile.ads.impl.es0
        /* JADX INFO: renamed from: a */
        public final void mo135956a(int i3, @Nullable ds0.C21498b c21498b, tr0 tr0Var) {
            if (m141639e(i3, c21498b)) {
                this.f159461b.m135979a(m141638a(tr0Var));
            }
        }

        @Override // com.monetization.ads.exo.drm.InterfaceC17577f
        /* JADX INFO: renamed from: a */
        public final void mo116173a(int i3, @Nullable ds0.C21498b c21498b, Exception exc) {
            if (m141639e(i3, c21498b)) {
                this.f159462c.m116193a(exc);
            }
        }

        @Override // com.monetization.ads.exo.drm.InterfaceC17577f
        /* JADX INFO: renamed from: b */
        public final void mo116174b(int i3, @Nullable ds0.C21498b c21498b) {
            if (m141639e(i3, c21498b)) {
                this.f159462c.m116196d();
            }
        }

        @Override // com.yandex.mobile.ads.impl.es0
        /* JADX INFO: renamed from: b */
        public final void mo135957b(int i3, @Nullable ds0.C21498b c21498b, on0 on0Var, tr0 tr0Var) {
            if (m141639e(i3, c21498b)) {
                this.f159461b.m135981b(on0Var, m141638a(tr0Var));
            }
        }

        @Override // com.monetization.ads.exo.drm.InterfaceC17577f
        /* JADX INFO: renamed from: c */
        public final void mo116175c(int i3, @Nullable ds0.C21498b c21498b) {
            if (m141639e(i3, c21498b)) {
                this.f159462c.m116190a();
            }
        }

        @Override // com.yandex.mobile.ads.impl.es0
        /* JADX INFO: renamed from: c */
        public final void mo135958c(int i3, @Nullable ds0.C21498b c21498b, on0 on0Var, tr0 tr0Var) {
            if (m141639e(i3, c21498b)) {
                this.f159461b.m135982c(on0Var, m141638a(tr0Var));
            }
        }

        @Override // com.monetization.ads.exo.drm.InterfaceC17577f
        /* JADX INFO: renamed from: d */
        public final void mo116176d(int i3, @Nullable ds0.C21498b c21498b) {
            if (m141639e(i3, c21498b)) {
                this.f159462c.m116194b();
            }
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.uo$b */
    /* JADX INFO: loaded from: classes3.dex */
    private static final class b<T> {

        /* JADX INFO: renamed from: a */
        public final ds0 f159464a;

        /* JADX INFO: renamed from: b */
        public final ds0.InterfaceC21499c f159465b;

        /* JADX INFO: renamed from: c */
        public final AbstractC22573uo<T>.a f159466c;

        public b(ds0 ds0Var, ds0.InterfaceC21499c interfaceC21499c, AbstractC22573uo<T>.a aVar) {
            this.f159464a = ds0Var;
            this.f159465b = interfaceC21499c;
            this.f159466c = aVar;
        }
    }

    protected AbstractC22573uo() {
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    protected abstract ds0.C21498b mo141141a(T t2, ds0.C21498b c21498b);

    @Override // com.yandex.mobile.ads.impl.AbstractC22131ni
    @CallSuper
    /* JADX INFO: renamed from: a */
    protected final void mo139131a() {
        for (b<T> bVar : this.f159457h.values()) {
            bVar.f159464a.mo135552b(bVar.f159465b);
        }
    }

    @Override // com.yandex.mobile.ads.impl.AbstractC22131ni
    @CallSuper
    /* JADX INFO: renamed from: a */
    protected void mo139133a(@Nullable uz1 uz1Var) {
        this.f159459j = uz1Var;
        this.f159458i = u12.m141289a((Handler.Callback) null);
    }

    /* JADX INFO: renamed from: a */
    protected final void m141637a(final T t2, ds0 ds0Var) {
        if (this.f159457h.containsKey(t2)) {
            throw new IllegalArgumentException();
        }
        ds0.InterfaceC21499c interfaceC21499c = new ds0.InterfaceC21499c() { // from class: com.yandex.mobile.ads.impl.qu2
            @Override // com.yandex.mobile.ads.impl.ds0.InterfaceC21499c
            /* JADX INFO: renamed from: a */
            public final void mo135554a(ds0 ds0Var2, cy1 cy1Var) {
                this.f157458a.m141635a(t2, ds0Var2, cy1Var);
            }
        };
        a aVar = new a(t2);
        this.f159457h.put(t2, new b<>(ds0Var, interfaceC21499c, aVar));
        Handler handler = this.f159458i;
        handler.getClass();
        ds0Var.mo135546a(handler, (es0) aVar);
        Handler handler2 = this.f159458i;
        handler2.getClass();
        ds0Var.mo135545a(handler2, (InterfaceC17577f) aVar);
        ds0Var.mo135549a(interfaceC21499c, this.f159459j, m139137c());
        if (m139138d()) {
            return;
        }
        ds0Var.mo135552b(interfaceC21499c);
    }

    @Override // com.yandex.mobile.ads.impl.AbstractC22131ni
    @CallSuper
    /* JADX INFO: renamed from: b */
    protected final void mo139136b() {
        for (b<T> bVar : this.f159457h.values()) {
            bVar.f159464a.mo135553c(bVar.f159465b);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public abstract void m141635a(T t2, ds0 ds0Var, cy1 cy1Var);

    @Override // com.yandex.mobile.ads.impl.AbstractC22131ni
    @CallSuper
    /* JADX INFO: renamed from: e */
    protected void mo139139e() {
        for (b<T> bVar : this.f159457h.values()) {
            bVar.f159464a.mo135548a(bVar.f159465b);
            bVar.f159464a.mo135550a((es0) bVar.f159466c);
            bVar.f159464a.mo135547a((InterfaceC17577f) bVar.f159466c);
        }
        this.f159457h.clear();
    }
}
