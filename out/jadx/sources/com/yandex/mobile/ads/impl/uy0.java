package com.yandex.mobile.ads.impl;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public abstract class uy0<K0, V0> {

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.uy0$a */
    /* JADX INFO: loaded from: classes2.dex */
    static final class C22593a<V> implements qw1<List<V>>, Serializable {

        /* JADX INFO: renamed from: b */
        private final int f159635b;

        C22593a(int i3) {
            this.f159635b = C21621fo.m136251a(i3, "expectedValuesPerKey");
        }

        @Override // com.yandex.mobile.ads.impl.qw1
        public final Object get() {
            return new ArrayList(this.f159635b);
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.uy0$b */
    /* JADX INFO: loaded from: classes12.dex */
    public static abstract class AbstractC22594b<K0, V0> extends uy0<K0, V0> {
        AbstractC22594b() {
            super();
        }

        /* JADX INFO: renamed from: b */
        public abstract <K extends K0, V extends V0> jn0<K, V> mo141800b();
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.uy0$c */
    /* JADX INFO: loaded from: classes9.dex */
    public static abstract class AbstractC22595c<K0> {
        AbstractC22595c() {
        }

        /* JADX INFO: renamed from: a */
        public final AbstractC22594b<K0, Object> m141801a() {
            C21621fo.m136251a(2, "expectedValuesPerKey");
            return new vy0(this);
        }

        /* JADX INFO: renamed from: b */
        abstract <K extends K0, V> Map<K, Collection<V>> mo141255b();
    }

    private uy0() {
    }

    /* JADX INFO: renamed from: a */
    public static AbstractC22595c<Comparable> m141799a() {
        w61 w61Var = w61.f160426b;
        w61Var.getClass();
        return new ty0(w61Var);
    }
}
