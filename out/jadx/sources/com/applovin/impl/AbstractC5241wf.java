package com.applovin.impl;

import com.applovin.exoplayer2.common.base.Preconditions;
import com.applovin.exoplayer2.common.base.Supplier;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: com.applovin.impl.wf */
/* JADX INFO: loaded from: classes13.dex */
public abstract class AbstractC5241wf {

    /* JADX INFO: renamed from: com.applovin.impl.wf$a */
    /* JADX INFO: loaded from: classes.dex */
    private static class a extends AbstractC4308e {

        /* JADX INFO: renamed from: g */
        transient Supplier f60081g;

        a(Map map, Supplier supplier) {
            super(map);
            this.f60081g = (Supplier) Preconditions.checkNotNull(supplier);
        }

        @Override // com.applovin.impl.AbstractC4419h
        /* JADX INFO: renamed from: b */
        Map mo48237b() {
            return m47724h();
        }

        @Override // com.applovin.impl.AbstractC4419h
        /* JADX INFO: renamed from: c */
        Set mo48238c() {
            return m47725i();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.applovin.impl.AbstractC4345f
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public List mo47723g() {
            return (List) this.f60081g.get();
        }
    }

    /* JADX INFO: renamed from: a */
    public static InterfaceC4321ec m53493a(Map map, Supplier supplier) {
        return new a(map, supplier);
    }

    /* JADX INFO: renamed from: a */
    static boolean m53494a(InterfaceC5130tf interfaceC5130tf, Object obj) {
        if (obj == interfaceC5130tf) {
            return true;
        }
        if (obj instanceof InterfaceC5130tf) {
            return interfaceC5130tf.mo47403a().equals(((InterfaceC5130tf) obj).mo47403a());
        }
        return false;
    }
}
