package com.yandex.mobile.ads.impl;

import java.util.Comparator;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.no */
/* JADX INFO: loaded from: classes11.dex */
public abstract class AbstractC22139no {

    /* JADX INFO: renamed from: a */
    private static final AbstractC22139no f155969a = new a();

    /* JADX INFO: renamed from: b */
    private static final AbstractC22139no f155970b = new b(-1);

    /* JADX INFO: renamed from: c */
    private static final AbstractC22139no f155971c = new b(1);

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.no$a */
    /* JADX INFO: loaded from: classes9.dex */
    final class a extends AbstractC22139no {
        a() {
            super();
        }

        @Override // com.yandex.mobile.ads.impl.AbstractC22139no
        /* JADX INFO: renamed from: a */
        public final int mo139205a() {
            return 0;
        }

        @Override // com.yandex.mobile.ads.impl.AbstractC22139no
        /* JADX INFO: renamed from: a */
        public final AbstractC22139no mo139206a(int i3, int i4) {
            byte b3;
            if (i3 < i4) {
                b3 = -1;
            } else {
                b3 = i3 > i4 ? (byte) 1 : (byte) 0;
            }
            if (b3 < 0) {
                return AbstractC22139no.f155970b;
            }
            return b3 > 0 ? AbstractC22139no.f155971c : AbstractC22139no.f155969a;
        }

        @Override // com.yandex.mobile.ads.impl.AbstractC22139no
        /* JADX INFO: renamed from: a */
        public final AbstractC22139no mo139207a(long j3, long j4) {
            byte b3;
            if (j3 < j4) {
                b3 = -1;
            } else {
                b3 = j3 > j4 ? (byte) 1 : (byte) 0;
            }
            if (b3 < 0) {
                return AbstractC22139no.f155970b;
            }
            return b3 > 0 ? AbstractC22139no.f155971c : AbstractC22139no.f155969a;
        }

        @Override // com.yandex.mobile.ads.impl.AbstractC22139no
        /* JADX INFO: renamed from: a */
        public final <T> AbstractC22139no mo139208a(T t2, T t3, Comparator<T> comparator) {
            int iCompare = comparator.compare(t2, t3);
            if (iCompare < 0) {
                return AbstractC22139no.f155970b;
            }
            return iCompare > 0 ? AbstractC22139no.f155971c : AbstractC22139no.f155969a;
        }

        @Override // com.yandex.mobile.ads.impl.AbstractC22139no
        /* JADX INFO: renamed from: a */
        public final AbstractC22139no mo139209a(boolean z2, boolean z3) {
            byte b3;
            if (z2 == z3) {
                b3 = 0;
            } else {
                b3 = z2 ? (byte) 1 : (byte) -1;
            }
            if (b3 < 0) {
                return AbstractC22139no.f155970b;
            }
            return b3 > 0 ? AbstractC22139no.f155971c : AbstractC22139no.f155969a;
        }

        @Override // com.yandex.mobile.ads.impl.AbstractC22139no
        /* JADX INFO: renamed from: b */
        public final AbstractC22139no mo139210b(boolean z2, boolean z3) {
            byte b3;
            if (z3 == z2) {
                b3 = 0;
            } else {
                b3 = z3 ? (byte) 1 : (byte) -1;
            }
            if (b3 < 0) {
                return AbstractC22139no.f155970b;
            }
            return b3 > 0 ? AbstractC22139no.f155971c : AbstractC22139no.f155969a;
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.no$b */
    /* JADX INFO: loaded from: classes12.dex */
    private static final class b extends AbstractC22139no {

        /* JADX INFO: renamed from: d */
        final int f155972d;

        b(int i3) {
            super();
            this.f155972d = i3;
        }

        @Override // com.yandex.mobile.ads.impl.AbstractC22139no
        /* JADX INFO: renamed from: a */
        public final int mo139205a() {
            return this.f155972d;
        }

        @Override // com.yandex.mobile.ads.impl.AbstractC22139no
        /* JADX INFO: renamed from: a */
        public final AbstractC22139no mo139206a(int i3, int i4) {
            return this;
        }

        @Override // com.yandex.mobile.ads.impl.AbstractC22139no
        /* JADX INFO: renamed from: a */
        public final AbstractC22139no mo139207a(long j3, long j4) {
            return this;
        }

        @Override // com.yandex.mobile.ads.impl.AbstractC22139no
        /* JADX INFO: renamed from: a */
        public final <T> AbstractC22139no mo139208a(T t2, T t3, Comparator<T> comparator) {
            return this;
        }

        @Override // com.yandex.mobile.ads.impl.AbstractC22139no
        /* JADX INFO: renamed from: a */
        public final AbstractC22139no mo139209a(boolean z2, boolean z3) {
            return this;
        }

        @Override // com.yandex.mobile.ads.impl.AbstractC22139no
        /* JADX INFO: renamed from: b */
        public final AbstractC22139no mo139210b(boolean z2, boolean z3) {
            return this;
        }
    }

    private AbstractC22139no() {
    }

    /* JADX INFO: renamed from: b */
    public static AbstractC22139no m139201b() {
        return f155969a;
    }

    /* JADX INFO: renamed from: a */
    public abstract int mo139205a();

    /* JADX INFO: renamed from: a */
    public abstract AbstractC22139no mo139206a(int i3, int i4);

    /* JADX INFO: renamed from: a */
    public abstract AbstractC22139no mo139207a(long j3, long j4);

    /* JADX INFO: renamed from: a */
    public abstract <T> AbstractC22139no mo139208a(T t2, T t3, Comparator<T> comparator);

    /* JADX INFO: renamed from: a */
    public abstract AbstractC22139no mo139209a(boolean z2, boolean z3);

    /* JADX INFO: renamed from: b */
    public abstract AbstractC22139no mo139210b(boolean z2, boolean z3);
}
