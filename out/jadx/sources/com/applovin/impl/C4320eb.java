package com.applovin.impl;

import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: com.applovin.impl.eb */
/* JADX INFO: loaded from: classes4.dex */
public class C4320eb extends AbstractC4394gb implements InterfaceC4321ec {

    /* JADX INFO: renamed from: com.applovin.impl.eb$a */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class a extends AbstractC4394gb.b {
        @Override // com.applovin.impl.AbstractC4394gb.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public a mo47580a(Object obj, Iterable iterable) {
            super.mo47580a(obj, iterable);
            return this;
        }

        /* JADX INFO: renamed from: b */
        public a m47582b(Object obj, Object... objArr) {
            super.m48243a(obj, objArr);
            return this;
        }

        /* JADX INFO: renamed from: c */
        public C4320eb m47583c() {
            return (C4320eb) super.m48244a();
        }
    }

    C4320eb(AbstractC4357fb abstractC4357fb, int i3) {
        super(abstractC4357fb, i3);
    }

    /* JADX INFO: renamed from: a */
    static C4320eb m47576a(Collection collection, Comparator comparator) {
        if (collection.isEmpty()) {
            return m47578l();
        }
        AbstractC4357fb.a aVar = new AbstractC4357fb.a(collection.size());
        Iterator it = collection.iterator();
        int size = 0;
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Object key = entry.getKey();
            Collection collection2 = (Collection) entry.getValue();
            AbstractC4283db abstractC4283dbM47264a = comparator == null ? AbstractC4283db.m47264a(collection2) : AbstractC4283db.m47265a(comparator, (Iterable) collection2);
            if (!abstractC4283dbM47264a.isEmpty()) {
                aVar.m47815a(key, abstractC4283dbM47264a);
                size += abstractC4283dbM47264a.size();
            }
        }
        return new C4320eb(aVar.m47817a(), size);
    }

    /* JADX INFO: renamed from: k */
    public static a m47577k() {
        return new a();
    }

    /* JADX INFO: renamed from: l */
    public static C4320eb m47578l() {
        return C4866q7.f57511g;
    }

    /* JADX INFO: renamed from: b */
    public AbstractC4283db m47579b(Object obj) {
        AbstractC4283db abstractC4283db = (AbstractC4283db) this.f54694d.get(obj);
        return abstractC4283db == null ? AbstractC4283db.m47271h() : abstractC4283db;
    }
}
