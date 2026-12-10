package com.bykv.p040vk.openvk.preload.p062b;

import com.bykv.p040vk.openvk.preload.p062b.p064b.AbstractC5571a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.bykv.vk.openvk.preload.b.l */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC5582l<IN, OUT> extends AbstractC5574d<IN, OUT> {

    /* JADX INFO: renamed from: g */
    Map<String, a> f62671g;

    /* JADX INFO: renamed from: com.bykv.vk.openvk.preload.b.l$a */
    /* JADX INFO: loaded from: classes2.dex */
    public static final class a {

        /* JADX INFO: renamed from: a */
        List<C5578h> f62672a = new ArrayList();

        /* JADX INFO: renamed from: a */
        public final a m55998a(C5578h c5578h) {
            this.f62672a.add(c5578h);
            return this;
        }

        /* JADX INFO: renamed from: a */
        public final a m55999a(List<C5578h> list) {
            this.f62672a.addAll(list);
            return this;
        }
    }

    /* JADX INFO: renamed from: com.bykv.vk.openvk.preload.b.l$b */
    /* JADX INFO: loaded from: classes6.dex */
    public static final class b {

        /* JADX INFO: renamed from: a */
        private Map<String, a> f62673a = new HashMap();

        /* JADX INFO: renamed from: b */
        private AbstractC5571a f62674b;

        /* JADX INFO: renamed from: a */
        public final C5578h m56000a(Class<? extends AbstractC5582l> cls) {
            C5578h.a aVarM55989a = new C5578h.a().m55989a(cls);
            aVarM55989a.f62664c = new Object[]{this.f62673a};
            aVarM55989a.f62663b = this.f62674b;
            return aVarM55989a.m55990a();
        }

        /* JADX INFO: renamed from: a */
        public final a m56001a(String str) {
            if (this.f62673a.containsKey(str)) {
                throw new IllegalArgumentException("duplicated branch name");
            }
            a aVar = new a();
            this.f62673a.put(str, aVar);
            return aVar;
        }
    }

    AbstractC5582l() {
    }

    /* JADX INFO: renamed from: a */
    static boolean m55997a(List<C5578h> list) {
        return !list.isEmpty() && list.get(list.size() - 1).f62659a == C5576f.class;
    }

    @Override // com.bykv.p040vk.openvk.preload.p062b.AbstractC5574d
    /* JADX INFO: renamed from: a */
    protected final void mo55986a(Object... objArr) {
        Object obj;
        super.mo55986a(objArr);
        if (objArr == null || objArr.length != 1 || (obj = objArr[0]) == null) {
            throw new IllegalStateException("args error");
        }
        try {
            this.f62671g = (Map) obj;
        } catch (ClassCastException e3) {
            throw new IllegalArgumentException(e3);
        }
    }
}
