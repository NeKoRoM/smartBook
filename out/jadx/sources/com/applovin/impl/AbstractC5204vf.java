package com.applovin.impl;

import com.applovin.exoplayer2.common.base.Preconditions;
import com.applovin.exoplayer2.common.base.Supplier;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: renamed from: com.applovin.impl.vf */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC5204vf {

    /* JADX INFO: renamed from: com.applovin.impl.vf$a */
    class a extends d {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Comparator f59838a;

        a(Comparator comparator) {
            this.f59838a = comparator;
        }

        @Override // com.applovin.impl.AbstractC5204vf.d
        /* JADX INFO: renamed from: b */
        Map mo53162b() {
            return new TreeMap(this.f59838a);
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.vf$b */
    private static final class b implements Supplier, Serializable {

        /* JADX INFO: renamed from: a */
        private final int f59839a;

        b(int i3) {
            this.f59839a = AbstractC4819p3.m50632a(i3, "expectedValuesPerKey");
        }

        @Override // com.applovin.exoplayer2.common.base.Supplier
        public List get() {
            return new ArrayList(this.f59839a);
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.vf$c */
    /* JADX INFO: loaded from: classes6.dex */
    public static abstract class c extends AbstractC5204vf {
        c() {
            super(null);
        }

        /* JADX INFO: renamed from: b */
        public abstract InterfaceC4321ec mo53163b();
    }

    /* JADX INFO: renamed from: com.applovin.impl.vf$d */
    /* JADX INFO: loaded from: classes12.dex */
    public static abstract class d {

        /* JADX INFO: renamed from: com.applovin.impl.vf$d$a */
        class a extends c {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ int f59840a;

            a(int i3) {
                this.f59840a = i3;
            }

            @Override // com.applovin.impl.AbstractC5204vf.c
            /* JADX INFO: renamed from: b */
            public InterfaceC4321ec mo53163b() {
                return AbstractC5241wf.m53493a(d.this.mo53162b(), new b(this.f59840a));
            }
        }

        d() {
        }

        /* JADX INFO: renamed from: a */
        public c m53164a() {
            return m53165a(2);
        }

        /* JADX INFO: renamed from: a */
        public c m53165a(int i3) {
            AbstractC4819p3.m50632a(i3, "expectedValuesPerKey");
            return new a(i3);
        }

        /* JADX INFO: renamed from: b */
        abstract Map mo53162b();
    }

    private AbstractC5204vf() {
    }

    /* synthetic */ AbstractC5204vf(AbstractC5167uf abstractC5167uf) {
        this();
    }

    /* JADX INFO: renamed from: a */
    public static d m53160a() {
        return m53161a(AbstractC5205vg.m53166a());
    }

    /* JADX INFO: renamed from: a */
    public static d m53161a(Comparator comparator) {
        Preconditions.checkNotNull(comparator);
        return new a(comparator);
    }
}
