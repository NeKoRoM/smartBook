package com.yandex.mobile.ads.impl;

import android.os.Handler;
import androidx.annotation.Nullable;
import com.monetization.ads.exo.drm.InterfaceC17577f;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes11.dex */
final class gs0 {

    /* JADX INFO: renamed from: a */
    private final lc1 f152909a;

    /* JADX INFO: renamed from: e */
    private final InterfaceC21690d f152913e;

    /* JADX INFO: renamed from: f */
    private final es0.C21567a f152914f;

    /* JADX INFO: renamed from: g */
    private final InterfaceC17577f.a f152915g;

    /* JADX INFO: renamed from: h */
    private final HashMap<C21689c, C21688b> f152916h;

    /* JADX INFO: renamed from: i */
    private final HashSet f152917i;

    /* JADX INFO: renamed from: k */
    private boolean f152919k;

    /* JADX INFO: renamed from: l */
    @Nullable
    private uz1 f152920l;

    /* JADX INFO: renamed from: j */
    private or1 f152918j = new or1.C22207a();

    /* JADX INFO: renamed from: c */
    private final IdentityHashMap<xr0, C21689c> f152911c = new IdentityHashMap<>();

    /* JADX INFO: renamed from: d */
    private final HashMap f152912d = new HashMap();

    /* JADX INFO: renamed from: b */
    private final ArrayList f152910b = new ArrayList();

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.gs0$a */
    /* JADX INFO: loaded from: classes7.dex */
    private final class C21687a implements es0, InterfaceC17577f {

        /* JADX INFO: renamed from: a */
        private final C21689c f152921a;

        /* JADX INFO: renamed from: b */
        private es0.C21567a f152922b;

        /* JADX INFO: renamed from: c */
        private InterfaceC17577f.a f152923c;

        public C21687a(C21689c c21689c) {
            this.f152922b = gs0.this.f152914f;
            this.f152923c = gs0.this.f152915g;
            this.f152921a = c21689c;
        }

        /* JADX INFO: renamed from: e */
        private boolean m136814e(int i3, @Nullable ds0.C21498b c21498b) {
            ds0.C21498b c21498b2 = null;
            if (c21498b != null) {
                C21689c c21689c = this.f152921a;
                for (int i4 = 0; i4 < c21689c.f152930c.size(); i4++) {
                    if (((ds0.C21498b) c21689c.f152930c.get(i4)).f162000d == c21498b.f162000d) {
                        c21498b2 = new ds0.C21498b(c21498b.m143604a(AbstractC21708h.m136860a(c21689c.f152929b, c21498b.f161997a)));
                        break;
                    }
                }
                if (c21498b2 == null) {
                    return false;
                }
            }
            int i5 = i3 + this.f152921a.f152931d;
            es0.C21567a c21567a = this.f152922b;
            if (c21567a.f152118a != i5 || !u12.m141302a(c21567a.f152119b, c21498b2)) {
                this.f152922b = gs0.this.f152914f.m135970a(i5, c21498b2);
            }
            InterfaceC17577f.a aVar = this.f152923c;
            if (aVar.f127448a == i5 && u12.m141302a(aVar.f127449b, c21498b2)) {
                return true;
            }
            this.f152923c = gs0.this.f152915g.m116189a(i5, c21498b2);
            return true;
        }

        @Override // com.monetization.ads.exo.drm.InterfaceC17577f
        /* JADX INFO: renamed from: a */
        public final void mo116171a(int i3, @Nullable ds0.C21498b c21498b) {
            if (m136814e(i3, c21498b)) {
                this.f152923c.m116195c();
            }
        }

        @Override // com.monetization.ads.exo.drm.InterfaceC17577f
        /* JADX INFO: renamed from: a */
        public final void mo116172a(int i3, @Nullable ds0.C21498b c21498b, int i4) {
            if (m136814e(i3, c21498b)) {
                this.f152923c.m116191a(i4);
            }
        }

        @Override // com.yandex.mobile.ads.impl.es0
        /* JADX INFO: renamed from: a */
        public final void mo135954a(int i3, @Nullable ds0.C21498b c21498b, on0 on0Var, tr0 tr0Var) {
            if (m136814e(i3, c21498b)) {
                this.f152922b.m135977a(on0Var, tr0Var);
            }
        }

        @Override // com.yandex.mobile.ads.impl.es0
        /* JADX INFO: renamed from: a */
        public final void mo135955a(int i3, @Nullable ds0.C21498b c21498b, on0 on0Var, tr0 tr0Var, IOException iOException, boolean z2) {
            if (m136814e(i3, c21498b)) {
                this.f152922b.m135978a(on0Var, tr0Var, iOException, z2);
            }
        }

        @Override // com.yandex.mobile.ads.impl.es0
        /* JADX INFO: renamed from: a */
        public final void mo135956a(int i3, @Nullable ds0.C21498b c21498b, tr0 tr0Var) {
            if (m136814e(i3, c21498b)) {
                this.f152922b.m135979a(tr0Var);
            }
        }

        @Override // com.monetization.ads.exo.drm.InterfaceC17577f
        /* JADX INFO: renamed from: a */
        public final void mo116173a(int i3, @Nullable ds0.C21498b c21498b, Exception exc) {
            if (m136814e(i3, c21498b)) {
                this.f152923c.m116193a(exc);
            }
        }

        @Override // com.monetization.ads.exo.drm.InterfaceC17577f
        /* JADX INFO: renamed from: b */
        public final void mo116174b(int i3, @Nullable ds0.C21498b c21498b) {
            if (m136814e(i3, c21498b)) {
                this.f152923c.m116196d();
            }
        }

        @Override // com.yandex.mobile.ads.impl.es0
        /* JADX INFO: renamed from: b */
        public final void mo135957b(int i3, @Nullable ds0.C21498b c21498b, on0 on0Var, tr0 tr0Var) {
            if (m136814e(i3, c21498b)) {
                this.f152922b.m135981b(on0Var, tr0Var);
            }
        }

        @Override // com.monetization.ads.exo.drm.InterfaceC17577f
        /* JADX INFO: renamed from: c */
        public final void mo116175c(int i3, @Nullable ds0.C21498b c21498b) {
            if (m136814e(i3, c21498b)) {
                this.f152923c.m116190a();
            }
        }

        @Override // com.yandex.mobile.ads.impl.es0
        /* JADX INFO: renamed from: c */
        public final void mo135958c(int i3, @Nullable ds0.C21498b c21498b, on0 on0Var, tr0 tr0Var) {
            if (m136814e(i3, c21498b)) {
                this.f152922b.m135982c(on0Var, tr0Var);
            }
        }

        @Override // com.monetization.ads.exo.drm.InterfaceC17577f
        /* JADX INFO: renamed from: d */
        public final void mo116176d(int i3, @Nullable ds0.C21498b c21498b) {
            if (m136814e(i3, c21498b)) {
                this.f152923c.m116194b();
            }
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.gs0$b */
    /* JADX INFO: loaded from: classes12.dex */
    private static final class C21688b {

        /* JADX INFO: renamed from: a */
        public final ds0 f152925a;

        /* JADX INFO: renamed from: b */
        public final ds0.InterfaceC21499c f152926b;

        /* JADX INFO: renamed from: c */
        public final C21687a f152927c;

        public C21688b(tp0 tp0Var, ds0.InterfaceC21499c interfaceC21499c, C21687a c21687a) {
            this.f152925a = tp0Var;
            this.f152926b = interfaceC21499c;
            this.f152927c = c21687a;
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.gs0$c */
    /* JADX INFO: loaded from: classes12.dex */
    static final class C21689c implements fs0 {

        /* JADX INFO: renamed from: a */
        public final tp0 f152928a;

        /* JADX INFO: renamed from: d */
        public int f152931d;

        /* JADX INFO: renamed from: e */
        public boolean f152932e;

        /* JADX INFO: renamed from: c */
        public final ArrayList f152930c = new ArrayList();

        /* JADX INFO: renamed from: b */
        public final Object f152929b = new Object();

        public C21689c(ds0 ds0Var, boolean z2) {
            this.f152928a = new tp0(ds0Var, z2);
        }

        @Override // com.yandex.mobile.ads.impl.fs0
        /* JADX INFO: renamed from: a */
        public final Object mo136460a() {
            return this.f152929b;
        }

        @Override // com.yandex.mobile.ads.impl.fs0
        /* JADX INFO: renamed from: b */
        public final cy1 mo136461b() {
            return this.f152928a.m141144f();
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.gs0$d */
    /* JADX INFO: loaded from: classes12.dex */
    public interface InterfaceC21690d {
    }

    public gs0(InterfaceC21690d interfaceC21690d, InterfaceC22431sb interfaceC22431sb, Handler handler, lc1 lc1Var) {
        this.f152909a = lc1Var;
        this.f152913e = interfaceC21690d;
        es0.C21567a c21567a = new es0.C21567a();
        this.f152914f = c21567a;
        InterfaceC17577f.a aVar = new InterfaceC17577f.a();
        this.f152915g = aVar;
        this.f152916h = new HashMap<>();
        this.f152917i = new HashSet();
        c21567a.m135972a(handler, interfaceC22431sb);
        aVar.m116192a(handler, interfaceC22431sb);
    }

    /* JADX INFO: renamed from: a */
    private void m136796a(int i3, int i4) {
        for (int i5 = i4 - 1; i5 >= i3; i5--) {
            C21689c c21689c = (C21689c) this.f152910b.remove(i5);
            this.f152912d.remove(c21689c.f152929b);
            int i6 = -c21689c.f152928a.m141144f().mo135137b();
            for (int i7 = i5; i7 < this.f152910b.size(); i7++) {
                ((C21689c) this.f152910b.get(i7)).f152931d += i6;
            }
            c21689c.f152932e = true;
            if (this.f152919k && c21689c.f152930c.isEmpty()) {
                C21688b c21688bRemove = this.f152916h.remove(c21689c);
                c21688bRemove.getClass();
                c21688bRemove.f152925a.mo135548a(c21688bRemove.f152926b);
                c21688bRemove.f152925a.mo135550a((es0) c21688bRemove.f152927c);
                c21688bRemove.f152925a.mo135547a((InterfaceC17577f) c21688bRemove.f152927c);
                this.f152917i.remove(c21689c);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m136797a(ds0 ds0Var, cy1 cy1Var) {
        ((a30) this.f152913e).m133771h();
    }

    /* JADX INFO: renamed from: a */
    private void m136798a(C21689c c21689c) {
        tp0 tp0Var = c21689c.f152928a;
        ds0.InterfaceC21499c interfaceC21499c = new ds0.InterfaceC21499c() { // from class: com.yandex.mobile.ads.impl.xk2
            @Override // com.yandex.mobile.ads.impl.ds0.InterfaceC21499c
            /* JADX INFO: renamed from: a */
            public final void mo135554a(ds0 ds0Var, cy1 cy1Var) {
                this.f160978a.m136797a(ds0Var, cy1Var);
            }
        };
        C21687a c21687a = new C21687a(c21689c);
        this.f152916h.put(c21689c, new C21688b(tp0Var, interfaceC21499c, c21687a));
        tp0Var.mo135546a(u12.m141311b((Handler.Callback) null), (es0) c21687a);
        tp0Var.mo135545a(u12.m141311b((Handler.Callback) null), (InterfaceC17577f) c21687a);
        tp0Var.mo135549a(interfaceC21499c, this.f152920l, this.f152909a);
    }

    /* JADX INFO: renamed from: a */
    public final cy1 m136802a() {
        if (this.f152910b.isEmpty()) {
            return cy1.f151184b;
        }
        int iMo135137b = 0;
        for (int i3 = 0; i3 < this.f152910b.size(); i3++) {
            C21689c c21689c = (C21689c) this.f152910b.get(i3);
            c21689c.f152931d = iMo135137b;
            iMo135137b += c21689c.f152928a.m141144f().mo135137b();
        }
        return new hd1(this.f152910b, this.f152918j);
    }

    /* JADX INFO: renamed from: a */
    public final cy1 m136803a(int i3, int i4, or1 or1Var) {
        if (i3 < 0 || i3 > i4 || i4 > this.f152910b.size()) {
            throw new IllegalArgumentException();
        }
        this.f152918j = or1Var;
        m136796a(i3, i4);
        return m136802a();
    }

    /* JADX INFO: renamed from: a */
    public final cy1 m136804a(int i3, List<C21689c> list, or1 or1Var) {
        if (!list.isEmpty()) {
            this.f152918j = or1Var;
            for (int i4 = i3; i4 < list.size() + i3; i4++) {
                C21689c c21689c = list.get(i4 - i3);
                if (i4 > 0) {
                    C21689c c21689c2 = (C21689c) this.f152910b.get(i4 - 1);
                    c21689c.f152931d = c21689c2.f152928a.m141144f().mo135137b() + c21689c2.f152931d;
                    c21689c.f152932e = false;
                    c21689c.f152930c.clear();
                } else {
                    c21689c.f152931d = 0;
                    c21689c.f152932e = false;
                    c21689c.f152930c.clear();
                }
                int iMo135137b = c21689c.f152928a.m141144f().mo135137b();
                for (int i5 = i4; i5 < this.f152910b.size(); i5++) {
                    ((C21689c) this.f152910b.get(i5)).f152931d += iMo135137b;
                }
                this.f152910b.add(i4, c21689c);
                this.f152912d.put(c21689c.f152929b, c21689c);
                if (this.f152919k) {
                    m136798a(c21689c);
                    if (this.f152911c.isEmpty()) {
                        this.f152917i.add(c21689c);
                    } else {
                        C21688b c21688b = this.f152916h.get(c21689c);
                        if (c21688b != null) {
                            c21688b.f152925a.mo135552b(c21688b.f152926b);
                        }
                    }
                }
            }
        }
        return m136802a();
    }

    /* JADX INFO: renamed from: a */
    public final cy1 m136805a(or1 or1Var) {
        int size = this.f152910b.size();
        if (or1Var.mo139526b() != size) {
            or1Var = or1Var.mo139531d().mo139527b(size);
        }
        this.f152918j = or1Var;
        return m136802a();
    }

    /* JADX INFO: renamed from: a */
    public final cy1 m136806a(List<C21689c> list, or1 or1Var) {
        m136796a(0, this.f152910b.size());
        return m136804a(this.f152910b.size(), list, or1Var);
    }

    /* JADX INFO: renamed from: a */
    public final sp0 m136807a(ds0.C21498b c21498b, InterfaceC22307qb interfaceC22307qb, long j3) {
        Object objM136862d = AbstractC21708h.m136862d(c21498b.f161997a);
        ds0.C21498b c21498b2 = new ds0.C21498b(c21498b.m143604a(AbstractC21708h.m136861c(c21498b.f161997a)));
        C21689c c21689c = (C21689c) this.f152912d.get(objM136862d);
        c21689c.getClass();
        this.f152917i.add(c21689c);
        C21688b c21688b = this.f152916h.get(c21689c);
        if (c21688b != null) {
            c21688b.f152925a.mo135553c(c21688b.f152926b);
        }
        c21689c.f152930c.add(c21498b2);
        sp0 sp0VarM141142b = c21689c.f152928a.mo135544a(c21498b2, interfaceC22307qb, j3);
        this.f152911c.put(sp0VarM141142b, c21689c);
        Iterator it = this.f152917i.iterator();
        while (it.hasNext()) {
            C21689c c21689c2 = (C21689c) it.next();
            if (c21689c2.f152930c.isEmpty()) {
                C21688b c21688b2 = this.f152916h.get(c21689c2);
                if (c21688b2 != null) {
                    c21688b2.f152925a.mo135552b(c21688b2.f152926b);
                }
                it.remove();
            }
        }
        return sp0VarM141142b;
    }

    /* JADX INFO: renamed from: a */
    public final void m136808a(@Nullable uz1 uz1Var) {
        if (this.f152919k) {
            throw new IllegalStateException();
        }
        this.f152920l = uz1Var;
        for (int i3 = 0; i3 < this.f152910b.size(); i3++) {
            C21689c c21689c = (C21689c) this.f152910b.get(i3);
            m136798a(c21689c);
            this.f152917i.add(c21689c);
        }
        this.f152919k = true;
    }

    /* JADX INFO: renamed from: a */
    public final void m136809a(xr0 xr0Var) {
        C21689c c21689cRemove = this.f152911c.remove(xr0Var);
        c21689cRemove.getClass();
        c21689cRemove.f152928a.mo135551a(xr0Var);
        c21689cRemove.f152930c.remove(((sp0) xr0Var).f158418b);
        if (!this.f152911c.isEmpty()) {
            Iterator it = this.f152917i.iterator();
            while (it.hasNext()) {
                C21689c c21689c = (C21689c) it.next();
                if (c21689c.f152930c.isEmpty()) {
                    C21688b c21688b = this.f152916h.get(c21689c);
                    if (c21688b != null) {
                        c21688b.f152925a.mo135552b(c21688b.f152926b);
                    }
                    it.remove();
                }
            }
        }
        if (c21689cRemove.f152932e && c21689cRemove.f152930c.isEmpty()) {
            C21688b c21688bRemove = this.f152916h.remove(c21689cRemove);
            c21688bRemove.getClass();
            c21688bRemove.f152925a.mo135548a(c21688bRemove.f152926b);
            c21688bRemove.f152925a.mo135550a((es0) c21688bRemove.f152927c);
            c21688bRemove.f152925a.mo135547a((InterfaceC17577f) c21688bRemove.f152927c);
            this.f152917i.remove(c21689cRemove);
        }
    }

    /* JADX INFO: renamed from: b */
    public final int m136810b() {
        return this.f152910b.size();
    }

    /* JADX INFO: renamed from: c */
    public final boolean m136811c() {
        return this.f152919k;
    }

    /* JADX INFO: renamed from: d */
    public final cy1 m136812d() {
        if (this.f152910b.size() < 0) {
            throw new IllegalArgumentException();
        }
        this.f152918j = null;
        return m136802a();
    }

    /* JADX INFO: renamed from: e */
    public final void m136813e() {
        for (C21688b c21688b : this.f152916h.values()) {
            try {
                c21688b.f152925a.mo135548a(c21688b.f152926b);
            } catch (RuntimeException e3) {
                oo0.m139502a("MediaSourceList", "Failed to release child source.", e3);
            }
            c21688b.f152925a.mo135550a((es0) c21688b.f152927c);
            c21688b.f152925a.mo135547a((InterfaceC17577f) c21688b.f152927c);
        }
        this.f152916h.clear();
        this.f152917i.clear();
        this.f152919k = false;
    }
}
