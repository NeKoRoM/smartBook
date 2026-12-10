package com.bykv.p040vk.openvk.preload.p054a;

import com.bykv.p040vk.openvk.preload.p054a.p056b.C5534c;
import com.bykv.p040vk.openvk.preload.p054a.p056b.C5535d;
import com.bykv.p040vk.openvk.preload.p054a.p056b.C5542k;
import com.bykv.p040vk.openvk.preload.p054a.p056b.p057a.C5515a;
import com.bykv.p040vk.openvk.preload.p054a.p056b.p057a.C5517b;
import com.bykv.p040vk.openvk.preload.p054a.p056b.p057a.C5518c;
import com.bykv.p040vk.openvk.preload.p054a.p056b.p057a.C5519d;
import com.bykv.p040vk.openvk.preload.p054a.p056b.p057a.C5522g;
import com.bykv.p040vk.openvk.preload.p054a.p056b.p057a.C5523h;
import com.bykv.p040vk.openvk.preload.p054a.p056b.p057a.C5524i;
import com.bykv.p040vk.openvk.preload.p054a.p056b.p057a.C5525j;
import com.bykv.p040vk.openvk.preload.p054a.p056b.p057a.C5526k;
import com.bykv.p040vk.openvk.preload.p054a.p056b.p057a.C5529n;
import com.bykv.p040vk.openvk.preload.p054a.p060c.C5545a;
import com.bykv.p040vk.openvk.preload.p054a.p061d.C5547a;
import com.bykv.p040vk.openvk.preload.p054a.p061d.C5549c;
import com.bykv.p040vk.openvk.preload.p054a.p061d.C5550d;
import com.bykv.p040vk.openvk.preload.p054a.p061d.EnumC5548b;
import java.io.EOFException;
import java.io.IOException;
import java.io.StringWriter;
import java.io.Writer;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicLongArray;

/* JADX INFO: renamed from: com.bykv.vk.openvk.preload.a.f */
/* JADX INFO: loaded from: classes9.dex */
public final class C5552f {

    /* JADX INFO: renamed from: r */
    private static final C5545a<?> f62593r = C5545a.m55908a(Object.class);

    /* JADX INFO: renamed from: a */
    final List<InterfaceC5567u> f62594a;

    /* JADX INFO: renamed from: b */
    final C5535d f62595b;

    /* JADX INFO: renamed from: c */
    final InterfaceC5551e f62596c;

    /* JADX INFO: renamed from: d */
    final Map<Type, InterfaceC5554h<?>> f62597d;

    /* JADX INFO: renamed from: e */
    final boolean f62598e;

    /* JADX INFO: renamed from: f */
    final boolean f62599f;

    /* JADX INFO: renamed from: g */
    final boolean f62600g;

    /* JADX INFO: renamed from: h */
    final boolean f62601h;

    /* JADX INFO: renamed from: i */
    final boolean f62602i;

    /* JADX INFO: renamed from: j */
    public final boolean f62603j;

    /* JADX INFO: renamed from: k */
    final boolean f62604k;

    /* JADX INFO: renamed from: l */
    final String f62605l;

    /* JADX INFO: renamed from: m */
    final int f62606m;

    /* JADX INFO: renamed from: n */
    final int f62607n;

    /* JADX INFO: renamed from: o */
    final EnumC5565s f62608o;

    /* JADX INFO: renamed from: p */
    final List<InterfaceC5567u> f62609p;

    /* JADX INFO: renamed from: q */
    final List<InterfaceC5567u> f62610q;

    /* JADX INFO: renamed from: s */
    private final ThreadLocal<Map<C5545a<?>, a<?>>> f62611s;

    /* JADX INFO: renamed from: t */
    private final Map<C5545a<?>, AbstractC5566t<?>> f62612t;

    /* JADX INFO: renamed from: u */
    private final C5534c f62613u;

    /* JADX INFO: renamed from: v */
    private final C5519d f62614v;

    /* JADX INFO: renamed from: com.bykv.vk.openvk.preload.a.f$a */
    /* JADX INFO: loaded from: classes2.dex */
    static class a<T> extends AbstractC5566t<T> {

        /* JADX INFO: renamed from: a */
        AbstractC5566t<T> f62619a;

        a() {
        }

        @Override // com.bykv.p040vk.openvk.preload.p054a.AbstractC5566t
        /* JADX INFO: renamed from: a */
        public final T mo55774a(C5547a c5547a) throws IOException {
            AbstractC5566t<T> abstractC5566t = this.f62619a;
            if (abstractC5566t != null) {
                return abstractC5566t.mo55774a(c5547a);
            }
            throw new IllegalStateException();
        }

        @Override // com.bykv.p040vk.openvk.preload.p054a.AbstractC5566t
        /* JADX INFO: renamed from: a */
        public final void mo55775a(C5549c c5549c, T t2) throws IOException {
            AbstractC5566t<T> abstractC5566t = this.f62619a;
            if (abstractC5566t == null) {
                throw new IllegalStateException();
            }
            abstractC5566t.mo55775a(c5549c, t2);
        }
    }

    public C5552f() {
        this(C5535d.f62496a, EnumC5546d.IDENTITY, Collections.emptyMap(), false, false, false, true, false, false, false, EnumC5565s.DEFAULT, null, 2, 2, Collections.emptyList(), Collections.emptyList(), Collections.emptyList());
    }

    public C5552f(C5535d c5535d, InterfaceC5551e interfaceC5551e, Map<Type, InterfaceC5554h<?>> map, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, EnumC5565s enumC5565s, String str, int i3, int i4, List<InterfaceC5567u> list, List<InterfaceC5567u> list2, List<InterfaceC5567u> list3) {
        this.f62611s = new ThreadLocal<>();
        this.f62612t = new ConcurrentHashMap();
        this.f62595b = c5535d;
        this.f62596c = interfaceC5551e;
        this.f62597d = map;
        C5534c c5534c = new C5534c(map);
        this.f62613u = c5534c;
        this.f62598e = z2;
        this.f62599f = z3;
        this.f62600g = z4;
        this.f62601h = z5;
        this.f62602i = z6;
        this.f62603j = z7;
        this.f62604k = z8;
        this.f62608o = enumC5565s;
        this.f62605l = str;
        this.f62606m = i3;
        this.f62607n = i4;
        this.f62609p = list;
        this.f62610q = list2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(C5529n.f62413Y);
        arrayList.add(C5523h.f62354a);
        arrayList.add(c5535d);
        arrayList.addAll(list3);
        arrayList.add(C5529n.f62392D);
        arrayList.add(C5529n.f62427m);
        arrayList.add(C5529n.f62421g);
        arrayList.add(C5529n.f62423i);
        arrayList.add(C5529n.f62425k);
        final AbstractC5566t<Number> abstractC5566t = enumC5565s == EnumC5565s.DEFAULT ? C5529n.f62434t : new AbstractC5566t<Number>() { // from class: com.bykv.vk.openvk.preload.a.f.3
            @Override // com.bykv.p040vk.openvk.preload.p054a.AbstractC5566t
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ Number mo55774a(C5547a c5547a) throws IOException {
                if (c5547a.mo55804f() != EnumC5548b.NULL) {
                    return Long.valueOf(c5547a.mo55811m());
                }
                c5547a.mo55809k();
                return null;
            }

            @Override // com.bykv.p040vk.openvk.preload.p054a.AbstractC5566t
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo55775a(C5549c c5549c, Number number) throws IOException {
                Number number2 = number;
                if (number2 == null) {
                    c5549c.mo55827e();
                } else {
                    c5549c.mo55824b(number2.toString());
                }
            }
        };
        arrayList.add(C5529n.m55839a(Long.TYPE, Long.class, abstractC5566t));
        arrayList.add(C5529n.m55839a(Double.TYPE, Double.class, z8 ? C5529n.f62436v : new AbstractC5566t<Number>() { // from class: com.bykv.vk.openvk.preload.a.f.1
            @Override // com.bykv.p040vk.openvk.preload.p054a.AbstractC5566t
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ Number mo55774a(C5547a c5547a) throws IOException {
                if (c5547a.mo55804f() != EnumC5548b.NULL) {
                    return Double.valueOf(c5547a.mo55810l());
                }
                c5547a.mo55809k();
                return null;
            }

            @Override // com.bykv.p040vk.openvk.preload.p054a.AbstractC5566t
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo55775a(C5549c c5549c, Number number) throws IOException {
                Number number2 = number;
                if (number2 == null) {
                    c5549c.mo55827e();
                } else {
                    C5552f.m55944a(number2.doubleValue());
                    c5549c.mo55820a(number2);
                }
            }
        }));
        arrayList.add(C5529n.m55839a(Float.TYPE, Float.class, z8 ? C5529n.f62435u : new AbstractC5566t<Number>() { // from class: com.bykv.vk.openvk.preload.a.f.2
            @Override // com.bykv.p040vk.openvk.preload.p054a.AbstractC5566t
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ Number mo55774a(C5547a c5547a) throws IOException {
                if (c5547a.mo55804f() != EnumC5548b.NULL) {
                    return Float.valueOf((float) c5547a.mo55810l());
                }
                c5547a.mo55809k();
                return null;
            }

            @Override // com.bykv.p040vk.openvk.preload.p054a.AbstractC5566t
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo55775a(C5549c c5549c, Number number) throws IOException {
                Number number2 = number;
                if (number2 == null) {
                    c5549c.mo55827e();
                } else {
                    C5552f.m55944a(number2.floatValue());
                    c5549c.mo55820a(number2);
                }
            }
        }));
        arrayList.add(C5529n.f62438x);
        arrayList.add(C5529n.f62429o);
        arrayList.add(C5529n.f62431q);
        arrayList.add(C5529n.m55838a(AtomicLong.class, new AbstractC5566t<AtomicLong>() { // from class: com.bykv.vk.openvk.preload.a.f.4
            @Override // com.bykv.p040vk.openvk.preload.p054a.AbstractC5566t
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ AtomicLong mo55774a(C5547a c5547a) throws IOException {
                return new AtomicLong(((Number) abstractC5566t.mo55774a(c5547a)).longValue());
            }

            @Override // com.bykv.p040vk.openvk.preload.p054a.AbstractC5566t
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo55775a(C5549c c5549c, AtomicLong atomicLong) throws IOException {
                abstractC5566t.mo55775a(c5549c, Long.valueOf(atomicLong.get()));
            }
        }.m55970a()));
        arrayList.add(C5529n.m55838a(AtomicLongArray.class, new AbstractC5566t<AtomicLongArray>() { // from class: com.bykv.vk.openvk.preload.a.f.5
            @Override // com.bykv.p040vk.openvk.preload.p054a.AbstractC5566t
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ AtomicLongArray mo55774a(C5547a c5547a) throws IOException {
                ArrayList arrayList2 = new ArrayList();
                c5547a.mo55797a();
                while (c5547a.mo55803e()) {
                    arrayList2.add(Long.valueOf(((Number) abstractC5566t.mo55774a(c5547a)).longValue()));
                }
                c5547a.mo55800b();
                int size = arrayList2.size();
                AtomicLongArray atomicLongArray = new AtomicLongArray(size);
                for (int i5 = 0; i5 < size; i5++) {
                    atomicLongArray.set(i5, ((Long) arrayList2.get(i5)).longValue());
                }
                return atomicLongArray;
            }

            @Override // com.bykv.p040vk.openvk.preload.p054a.AbstractC5566t
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo55775a(C5549c c5549c, AtomicLongArray atomicLongArray) throws IOException {
                AtomicLongArray atomicLongArray2 = atomicLongArray;
                c5549c.mo55817a();
                int length = atomicLongArray2.length();
                for (int i5 = 0; i5 < length; i5++) {
                    abstractC5566t.mo55775a(c5549c, Long.valueOf(atomicLongArray2.get(i5)));
                }
                c5549c.mo55823b();
            }
        }.m55970a()));
        arrayList.add(C5529n.f62433s);
        arrayList.add(C5529n.f62440z);
        arrayList.add(C5529n.f62394F);
        arrayList.add(C5529n.f62396H);
        arrayList.add(C5529n.m55838a(BigDecimal.class, C5529n.f62390B));
        arrayList.add(C5529n.m55838a(BigInteger.class, C5529n.f62391C));
        arrayList.add(C5529n.f62398J);
        arrayList.add(C5529n.f62400L);
        arrayList.add(C5529n.f62404P);
        arrayList.add(C5529n.f62406R);
        arrayList.add(C5529n.f62411W);
        arrayList.add(C5529n.f62402N);
        arrayList.add(C5529n.f62418d);
        arrayList.add(C5518c.f62334a);
        arrayList.add(C5529n.f62409U);
        arrayList.add(C5526k.f62376a);
        arrayList.add(C5525j.f62374a);
        arrayList.add(C5529n.f62407S);
        arrayList.add(C5515a.f62327a);
        arrayList.add(C5529n.f62416b);
        arrayList.add(new C5517b(c5534c));
        arrayList.add(new C5522g(c5534c, z3));
        C5519d c5519d = new C5519d(c5534c);
        this.f62614v = c5519d;
        arrayList.add(c5519d);
        arrayList.add(C5529n.f62414Z);
        arrayList.add(new C5524i(c5534c, interfaceC5551e, c5535d, c5519d));
        this.f62594a = Collections.unmodifiableList(arrayList);
    }

    /* JADX INFO: renamed from: a */
    private C5549c m55941a(Writer writer) throws IOException {
        if (this.f62600g) {
            writer.write(")]}'\n");
        }
        C5549c c5549c = new C5549c(writer);
        if (this.f62602i) {
            c5549c.m55940c("  ");
        }
        c5549c.f62586e = this.f62598e;
        return c5549c;
    }

    /* JADX INFO: renamed from: a */
    private String m55942a(AbstractC5557k abstractC5557k) {
        StringWriter stringWriter = new StringWriter();
        m55946a(abstractC5557k, stringWriter);
        return stringWriter.toString();
    }

    /* JADX INFO: renamed from: a */
    private String m55943a(Object obj, Type type) {
        StringWriter stringWriter = new StringWriter();
        m55949a(obj, type, stringWriter);
        return stringWriter.toString();
    }

    /* JADX INFO: renamed from: a */
    static void m55944a(double d3) {
        if (Double.isNaN(d3) || Double.isInfinite(d3)) {
            throw new IllegalArgumentException(d3 + " is not a valid double value as per JSON specification. To override this behavior, use GsonBuilder.serializeSpecialFloatingPointValues() method.");
        }
    }

    /* JADX INFO: renamed from: a */
    private void m55945a(AbstractC5557k abstractC5557k, C5549c c5549c) throws C5558l {
        boolean z2 = c5549c.f62584c;
        c5549c.f62584c = true;
        boolean z3 = c5549c.f62585d;
        c5549c.f62585d = this.f62601h;
        boolean z4 = c5549c.f62586e;
        c5549c.f62586e = this.f62598e;
        try {
            try {
                C5542k.m55904a(abstractC5557k, c5549c);
                c5549c.f62584c = z2;
                c5549c.f62585d = z3;
                c5549c.f62586e = z4;
            } catch (IOException e3) {
                throw new C5558l(e3);
            } catch (AssertionError e4) {
                AssertionError assertionError = new AssertionError("AssertionError (GSON pangle-v3200): " + e4.getMessage());
                assertionError.initCause(e4);
                throw assertionError;
            }
        } catch (Throwable th) {
            c5549c.f62584c = z2;
            c5549c.f62585d = z3;
            c5549c.f62586e = z4;
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    private void m55946a(AbstractC5557k abstractC5557k, Appendable appendable) throws C5558l {
        try {
            m55945a(abstractC5557k, m55941a(C5542k.m55903a(appendable)));
        } catch (IOException e3) {
            throw new C5558l(e3);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m55947a(Object obj, C5547a c5547a) {
        if (obj != null) {
            try {
                if (c5547a.mo55804f() == EnumC5548b.END_DOCUMENT) {
                } else {
                    throw new C5558l("JSON document was not fully consumed.");
                }
            } catch (C5550d e3) {
                throw new C5564r(e3);
            } catch (IOException e4) {
                throw new C5558l(e4);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m55948a(Object obj, Type type, C5549c c5549c) throws C5558l {
        AbstractC5566t abstractC5566tM55950a = m55950a((C5545a) C5545a.m55909a(type));
        boolean z2 = c5549c.f62584c;
        c5549c.f62584c = true;
        boolean z3 = c5549c.f62585d;
        c5549c.f62585d = this.f62601h;
        boolean z4 = c5549c.f62586e;
        c5549c.f62586e = this.f62598e;
        try {
            try {
                try {
                    abstractC5566tM55950a.mo55775a(c5549c, obj);
                    c5549c.f62584c = z2;
                    c5549c.f62585d = z3;
                    c5549c.f62586e = z4;
                } catch (IOException e3) {
                    throw new C5558l(e3);
                }
            } catch (AssertionError e4) {
                AssertionError assertionError = new AssertionError("AssertionError (GSON pangle-v3200): " + e4.getMessage());
                assertionError.initCause(e4);
                throw assertionError;
            }
        } catch (Throwable th) {
            c5549c.f62584c = z2;
            c5549c.f62585d = z3;
            c5549c.f62586e = z4;
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    private void m55949a(Object obj, Type type, Appendable appendable) throws C5558l {
        try {
            m55948a(obj, type, m55941a(C5542k.m55903a(appendable)));
        } catch (IOException e3) {
            throw new C5558l(e3);
        }
    }

    /* JADX INFO: renamed from: a */
    public final <T> AbstractC5566t<T> m55950a(C5545a<T> c5545a) {
        boolean z2;
        AbstractC5566t<T> abstractC5566t = (AbstractC5566t) this.f62612t.get(c5545a == null ? f62593r : c5545a);
        if (abstractC5566t != null) {
            return abstractC5566t;
        }
        Map<C5545a<?>, a<?>> map = this.f62611s.get();
        if (map == null) {
            map = new HashMap<>();
            this.f62611s.set(map);
            z2 = true;
        } else {
            z2 = false;
        }
        a<?> aVar = map.get(c5545a);
        if (aVar != null) {
            return aVar;
        }
        try {
            a<?> aVar2 = new a<>();
            map.put(c5545a, aVar2);
            Iterator<InterfaceC5567u> it = this.f62594a.iterator();
            while (it.hasNext()) {
                AbstractC5566t<T> abstractC5566tMo55788a = it.next().mo55788a(this, c5545a);
                if (abstractC5566tMo55788a != null) {
                    if (aVar2.f62619a != null) {
                        throw new AssertionError();
                    }
                    aVar2.f62619a = abstractC5566tMo55788a;
                    this.f62612t.put(c5545a, abstractC5566tMo55788a);
                    map.remove(c5545a);
                    if (z2) {
                        this.f62611s.remove();
                    }
                    return abstractC5566tMo55788a;
                }
            }
            throw new IllegalArgumentException("GSON (pangle-v3200) cannot handle ".concat(String.valueOf(c5545a)));
        } catch (Throwable th) {
            map.remove(c5545a);
            if (z2) {
                this.f62611s.remove();
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    public final <T> AbstractC5566t<T> m55951a(InterfaceC5567u interfaceC5567u, C5545a<T> c5545a) {
        if (!this.f62594a.contains(interfaceC5567u)) {
            interfaceC5567u = this.f62614v;
        }
        boolean z2 = false;
        for (InterfaceC5567u interfaceC5567u2 : this.f62594a) {
            if (z2) {
                AbstractC5566t<T> abstractC5566tMo55788a = interfaceC5567u2.mo55788a(this, c5545a);
                if (abstractC5566tMo55788a != null) {
                    return abstractC5566tMo55788a;
                }
            } else if (interfaceC5567u2 == interfaceC5567u) {
                z2 = true;
            }
        }
        throw new IllegalArgumentException("GSON cannot serialize ".concat(String.valueOf(c5545a)));
    }

    /* JADX INFO: renamed from: a */
    public final <T> AbstractC5566t<T> m55952a(Class<T> cls) {
        return m55950a((C5545a) C5545a.m55908a((Class) cls));
    }

    /* JADX INFO: renamed from: a */
    public final <T> T m55953a(C5547a c5547a, Type type) throws C5558l, C5564r {
        boolean z2 = c5547a.f62556a;
        boolean z3 = true;
        c5547a.f62556a = true;
        try {
            try {
                try {
                    c5547a.mo55804f();
                    z3 = false;
                    T tMo55774a = m55950a((C5545a) C5545a.m55909a(type)).mo55774a(c5547a);
                    c5547a.f62556a = z2;
                    return tMo55774a;
                } catch (AssertionError e3) {
                    AssertionError assertionError = new AssertionError("AssertionError (GSON pangle-v3200): " + e3.getMessage());
                    assertionError.initCause(e3);
                    throw assertionError;
                } catch (IllegalStateException e4) {
                    throw new C5564r(e4);
                }
            } catch (EOFException e5) {
                if (!z3) {
                    throw new C5564r(e5);
                }
                c5547a.f62556a = z2;
                return null;
            } catch (IOException e6) {
                throw new C5564r(e6);
            }
        } catch (Throwable th) {
            c5547a.f62556a = z2;
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    public final String m55954a(Object obj) {
        return obj == null ? m55942a((AbstractC5557k) C5559m.f62637a) : m55943a(obj, obj.getClass());
    }

    public final String toString() {
        return "{serializeNulls:" + this.f62598e + ",factories:" + this.f62594a + ",instanceCreators:" + this.f62613u + "}";
    }
}
