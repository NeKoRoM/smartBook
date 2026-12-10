package com.applovin.impl;

import java.util.Comparator;

/* JADX INFO: renamed from: com.applovin.impl.y3 */
/* JADX INFO: loaded from: classes11.dex */
public abstract class AbstractC5303y3 {

    /* JADX INFO: renamed from: a */
    private static final AbstractC5303y3 f60612a = new a();

    /* JADX INFO: renamed from: b */
    private static final AbstractC5303y3 f60613b = new b(-1);

    /* JADX INFO: renamed from: c */
    private static final AbstractC5303y3 f60614c = new b(1);

    /* JADX INFO: renamed from: com.applovin.impl.y3$a */
    /* JADX INFO: loaded from: classes12.dex */
    class a extends AbstractC5303y3 {
        a() {
            super(null);
        }

        /* JADX INFO: renamed from: a */
        AbstractC5303y3 m54118a(int i3) {
            if (i3 < 0) {
                return AbstractC5303y3.f60613b;
            }
            return i3 > 0 ? AbstractC5303y3.f60614c : AbstractC5303y3.f60612a;
        }

        @Override // com.applovin.impl.AbstractC5303y3
        /* JADX INFO: renamed from: a */
        public AbstractC5303y3 mo54112a(int i3, int i4) {
            return m54118a(AbstractC5126tb.m52614a(i3, i4));
        }

        @Override // com.applovin.impl.AbstractC5303y3
        /* JADX INFO: renamed from: a */
        public AbstractC5303y3 mo54113a(long j3, long j4) {
            return m54118a(AbstractC4908rc.m51215a(j3, j4));
        }

        @Override // com.applovin.impl.AbstractC5303y3
        /* JADX INFO: renamed from: a */
        public AbstractC5303y3 mo54114a(Object obj, Object obj2, Comparator comparator) {
            return m54118a(comparator.compare(obj, obj2));
        }

        @Override // com.applovin.impl.AbstractC5303y3
        /* JADX INFO: renamed from: a */
        public AbstractC5303y3 mo54115a(boolean z2, boolean z3) {
            return m54118a(AbstractC4532k2.m49208a(z2, z3));
        }

        @Override // com.applovin.impl.AbstractC5303y3
        /* JADX INFO: renamed from: b */
        public AbstractC5303y3 mo54116b(boolean z2, boolean z3) {
            return m54118a(AbstractC4532k2.m49208a(z3, z2));
        }

        @Override // com.applovin.impl.AbstractC5303y3
        /* JADX INFO: renamed from: d */
        public int mo54117d() {
            return 0;
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.y3$b */
    /* JADX INFO: loaded from: classes6.dex */
    private static final class b extends AbstractC5303y3 {

        /* JADX INFO: renamed from: d */
        final int f60615d;

        b(int i3) {
            super(null);
            this.f60615d = i3;
        }

        @Override // com.applovin.impl.AbstractC5303y3
        /* JADX INFO: renamed from: a */
        public AbstractC5303y3 mo54112a(int i3, int i4) {
            return this;
        }

        @Override // com.applovin.impl.AbstractC5303y3
        /* JADX INFO: renamed from: a */
        public AbstractC5303y3 mo54113a(long j3, long j4) {
            return this;
        }

        @Override // com.applovin.impl.AbstractC5303y3
        /* JADX INFO: renamed from: a */
        public AbstractC5303y3 mo54114a(Object obj, Object obj2, Comparator comparator) {
            return this;
        }

        @Override // com.applovin.impl.AbstractC5303y3
        /* JADX INFO: renamed from: a */
        public AbstractC5303y3 mo54115a(boolean z2, boolean z3) {
            return this;
        }

        @Override // com.applovin.impl.AbstractC5303y3
        /* JADX INFO: renamed from: b */
        public AbstractC5303y3 mo54116b(boolean z2, boolean z3) {
            return this;
        }

        @Override // com.applovin.impl.AbstractC5303y3
        /* JADX INFO: renamed from: d */
        public int mo54117d() {
            return this.f60615d;
        }
    }

    private AbstractC5303y3() {
    }

    /* synthetic */ AbstractC5303y3(a aVar) {
        this();
    }

    /* JADX INFO: renamed from: e */
    public static AbstractC5303y3 m54111e() {
        return f60612a;
    }

    /* JADX INFO: renamed from: a */
    public abstract AbstractC5303y3 mo54112a(int i3, int i4);

    /* JADX INFO: renamed from: a */
    public abstract AbstractC5303y3 mo54113a(long j3, long j4);

    /* JADX INFO: renamed from: a */
    public abstract AbstractC5303y3 mo54114a(Object obj, Object obj2, Comparator comparator);

    /* JADX INFO: renamed from: a */
    public abstract AbstractC5303y3 mo54115a(boolean z2, boolean z3);

    /* JADX INFO: renamed from: b */
    public abstract AbstractC5303y3 mo54116b(boolean z2, boolean z3);

    /* JADX INFO: renamed from: d */
    public abstract int mo54117d();
}
