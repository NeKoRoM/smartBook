package com.bykv.p040vk.openvk.preload.p054a.p056b.p057a;

import com.bykv.p040vk.openvk.preload.p054a.AbstractC5557k;
import com.bykv.p040vk.openvk.preload.p054a.AbstractC5566t;
import com.bykv.p040vk.openvk.preload.p054a.C5552f;
import com.bykv.p040vk.openvk.preload.p054a.C5555i;
import com.bykv.p040vk.openvk.preload.p054a.C5559m;
import com.bykv.p040vk.openvk.preload.p054a.C5560n;
import com.bykv.p040vk.openvk.preload.p054a.C5562p;
import com.bykv.p040vk.openvk.preload.p054a.C5564r;
import com.bykv.p040vk.openvk.preload.p054a.InterfaceC5567u;
import com.bykv.p040vk.openvk.preload.p054a.p056b.AbstractC5537f;
import com.bykv.p040vk.openvk.preload.p054a.p056b.C5530b;
import com.bykv.p040vk.openvk.preload.p054a.p056b.C5534c;
import com.bykv.p040vk.openvk.preload.p054a.p056b.C5542k;
import com.bykv.p040vk.openvk.preload.p054a.p056b.InterfaceC5540i;
import com.bykv.p040vk.openvk.preload.p054a.p060c.C5545a;
import com.bykv.p040vk.openvk.preload.p054a.p061d.C5547a;
import com.bykv.p040vk.openvk.preload.p054a.p061d.C5549c;
import com.bykv.p040vk.openvk.preload.p054a.p061d.EnumC5548b;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: renamed from: com.bykv.vk.openvk.preload.a.b.a.g */
/* JADX INFO: loaded from: classes7.dex */
public final class C5522g implements InterfaceC5567u {

    /* JADX INFO: renamed from: a */
    final boolean f62348a;

    /* JADX INFO: renamed from: b */
    private final C5534c f62349b;

    /* JADX INFO: renamed from: com.bykv.vk.openvk.preload.a.b.a.g$a */
    /* JADX INFO: loaded from: classes4.dex */
    final class a<K, V> extends AbstractC5566t<Map<K, V>> {

        /* JADX INFO: renamed from: b */
        private final AbstractC5566t<K> f62351b;

        /* JADX INFO: renamed from: c */
        private final AbstractC5566t<V> f62352c;

        /* JADX INFO: renamed from: d */
        private final InterfaceC5540i<? extends Map<K, V>> f62353d;

        public a(C5552f c5552f, Type type, AbstractC5566t<K> abstractC5566t, Type type2, AbstractC5566t<V> abstractC5566t2, InterfaceC5540i<? extends Map<K, V>> interfaceC5540i) {
            this.f62351b = new C5528m(c5552f, abstractC5566t, type);
            this.f62352c = new C5528m(c5552f, abstractC5566t2, type2);
            this.f62353d = interfaceC5540i;
        }

        @Override // com.bykv.p040vk.openvk.preload.p054a.AbstractC5566t
        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object mo55774a(C5547a c5547a) throws IOException {
            EnumC5548b enumC5548bMo55804f = c5547a.mo55804f();
            if (enumC5548bMo55804f == EnumC5548b.NULL) {
                c5547a.mo55809k();
                return null;
            }
            Map<K, V> mapMo55873a = this.f62353d.mo55873a();
            if (enumC5548bMo55804f == EnumC5548b.BEGIN_ARRAY) {
                c5547a.mo55797a();
                while (c5547a.mo55803e()) {
                    c5547a.mo55797a();
                    K kMo55774a = this.f62351b.mo55774a(c5547a);
                    if (mapMo55873a.put(kMo55774a, this.f62352c.mo55774a(c5547a)) != null) {
                        throw new C5564r("duplicate key: ".concat(String.valueOf(kMo55774a)));
                    }
                    c5547a.mo55800b();
                }
                c5547a.mo55800b();
            } else {
                c5547a.mo55801c();
                while (c5547a.mo55803e()) {
                    AbstractC5537f.f62510a.mo55888a(c5547a);
                    K kMo55774a2 = this.f62351b.mo55774a(c5547a);
                    if (mapMo55873a.put(kMo55774a2, this.f62352c.mo55774a(c5547a)) != null) {
                        throw new C5564r("duplicate key: ".concat(String.valueOf(kMo55774a2)));
                    }
                }
                c5547a.mo55802d();
            }
            return mapMo55873a;
        }

        @Override // com.bykv.p040vk.openvk.preload.p054a.AbstractC5566t
        /* JADX INFO: renamed from: a */
        public final /* synthetic */ void mo55775a(C5549c c5549c, Object obj) throws IOException {
            String strMo55959b;
            Map map = (Map) obj;
            if (map == null) {
                c5549c.mo55827e();
                return;
            }
            if (!C5522g.this.f62348a) {
                c5549c.mo55825c();
                for (Map.Entry<K, V> entry : map.entrySet()) {
                    c5549c.mo55821a(String.valueOf(entry.getKey()));
                    this.f62352c.mo55775a(c5549c, entry.getValue());
                }
                c5549c.mo55826d();
                return;
            }
            ArrayList arrayList = new ArrayList(map.size());
            ArrayList arrayList2 = new ArrayList(map.size());
            int i3 = 0;
            boolean z2 = false;
            for (Map.Entry<K, V> entry2 : map.entrySet()) {
                AbstractC5557k abstractC5557kM55969a = this.f62351b.m55969a(entry2.getKey());
                arrayList.add(abstractC5557kM55969a);
                arrayList2.add(entry2.getValue());
                z2 |= (abstractC5557kM55969a instanceof C5555i) || (abstractC5557kM55969a instanceof C5560n);
            }
            if (z2) {
                c5549c.mo55817a();
                int size = arrayList.size();
                while (i3 < size) {
                    c5549c.mo55817a();
                    C5542k.m55904a((AbstractC5557k) arrayList.get(i3), c5549c);
                    this.f62352c.mo55775a(c5549c, (V) arrayList2.get(i3));
                    c5549c.mo55823b();
                    i3++;
                }
                c5549c.mo55823b();
                return;
            }
            c5549c.mo55825c();
            int size2 = arrayList.size();
            while (i3 < size2) {
                AbstractC5557k abstractC5557k = (AbstractC5557k) arrayList.get(i3);
                if (abstractC5557k instanceof C5562p) {
                    C5562p c5562pM55965g = abstractC5557k.m55965g();
                    Object obj2 = c5562pM55965g.f62639a;
                    if (obj2 instanceof Number) {
                        strMo55959b = String.valueOf(c5562pM55965g.mo55957a());
                    } else if (obj2 instanceof Boolean) {
                        strMo55959b = Boolean.toString(c5562pM55965g.mo55963f());
                    } else {
                        if (!(obj2 instanceof String)) {
                            throw new AssertionError();
                        }
                        strMo55959b = c5562pM55965g.mo55959b();
                    }
                } else {
                    if (!(abstractC5557k instanceof C5559m)) {
                        throw new AssertionError();
                    }
                    strMo55959b = "null";
                }
                c5549c.mo55821a(strMo55959b);
                this.f62352c.mo55775a(c5549c, (V) arrayList2.get(i3));
                i3++;
            }
            c5549c.mo55826d();
        }
    }

    public C5522g(C5534c c5534c, boolean z2) {
        this.f62349b = c5534c;
        this.f62348a = z2;
    }

    @Override // com.bykv.p040vk.openvk.preload.p054a.InterfaceC5567u
    /* JADX INFO: renamed from: a */
    public final <T> AbstractC5566t<T> mo55788a(C5552f c5552f, C5545a<T> c5545a) {
        Type type = c5545a.f62547c;
        if (!Map.class.isAssignableFrom(c5545a.f62546b)) {
            return null;
        }
        Type[] typeArrM55861b = C5530b.m55861b(type, C5530b.m55859b(type));
        Type type2 = typeArrM55861b[0];
        return new a(c5552f, typeArrM55861b[0], (type2 == Boolean.TYPE || type2 == Boolean.class) ? C5529n.f62420f : c5552f.m55950a((C5545a) C5545a.m55909a(type2)), typeArrM55861b[1], c5552f.m55950a((C5545a) C5545a.m55909a(typeArrM55861b[1])), this.f62349b.m55872a(c5545a));
    }
}
