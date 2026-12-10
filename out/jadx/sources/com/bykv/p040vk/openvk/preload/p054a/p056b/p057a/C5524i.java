package com.bykv.p040vk.openvk.preload.p054a.p056b.p057a;

import com.bykv.p040vk.openvk.preload.p054a.AbstractC5566t;
import com.bykv.p040vk.openvk.preload.p054a.C5544c;
import com.bykv.p040vk.openvk.preload.p054a.C5552f;
import com.bykv.p040vk.openvk.preload.p054a.C5564r;
import com.bykv.p040vk.openvk.preload.p054a.InterfaceC5513b;
import com.bykv.p040vk.openvk.preload.p054a.InterfaceC5551e;
import com.bykv.p040vk.openvk.preload.p054a.InterfaceC5567u;
import com.bykv.p040vk.openvk.preload.p054a.p055a.InterfaceC5508a;
import com.bykv.p040vk.openvk.preload.p054a.p055a.InterfaceC5509b;
import com.bykv.p040vk.openvk.preload.p054a.p055a.InterfaceC5510c;
import com.bykv.p040vk.openvk.preload.p054a.p055a.InterfaceC5511d;
import com.bykv.p040vk.openvk.preload.p054a.p055a.InterfaceC5512e;
import com.bykv.p040vk.openvk.preload.p054a.p056b.C5530b;
import com.bykv.p040vk.openvk.preload.p054a.p056b.C5534c;
import com.bykv.p040vk.openvk.preload.p054a.p056b.C5535d;
import com.bykv.p040vk.openvk.preload.p054a.p056b.InterfaceC5540i;
import com.bykv.p040vk.openvk.preload.p054a.p056b.p059b.AbstractC5532b;
import com.bykv.p040vk.openvk.preload.p054a.p060c.C5545a;
import com.bykv.p040vk.openvk.preload.p054a.p061d.C5547a;
import com.bykv.p040vk.openvk.preload.p054a.p061d.C5549c;
import com.bykv.p040vk.openvk.preload.p054a.p061d.EnumC5548b;
import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.bykv.vk.openvk.preload.a.b.a.i */
/* JADX INFO: loaded from: classes7.dex */
public final class C5524i implements InterfaceC5567u {

    /* JADX INFO: renamed from: a */
    private final C5534c f62357a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC5551e f62358b;

    /* JADX INFO: renamed from: c */
    private final C5535d f62359c;

    /* JADX INFO: renamed from: d */
    private final C5519d f62360d;

    /* JADX INFO: renamed from: e */
    private final AbstractC5532b f62361e = AbstractC5532b.m55867a();

    /* JADX INFO: renamed from: com.bykv.vk.openvk.preload.a.b.a.i$a */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class a<T> extends AbstractC5566t<T> {

        /* JADX INFO: renamed from: a */
        private final InterfaceC5540i<T> f62369a;

        /* JADX INFO: renamed from: b */
        private final Map<String, b> f62370b;

        a(InterfaceC5540i<T> interfaceC5540i, Map<String, b> map) {
            this.f62369a = interfaceC5540i;
            this.f62370b = map;
        }

        @Override // com.bykv.p040vk.openvk.preload.p054a.AbstractC5566t
        /* JADX INFO: renamed from: a */
        public final T mo55774a(C5547a c5547a) throws IOException {
            if (c5547a.mo55804f() == EnumC5548b.NULL) {
                c5547a.mo55809k();
                return null;
            }
            T tMo55873a = this.f62369a.mo55873a();
            try {
                c5547a.mo55801c();
                while (c5547a.mo55803e()) {
                    b bVar = this.f62370b.get(c5547a.mo55806h());
                    if (bVar == null || !bVar.f62373j) {
                        c5547a.mo55813o();
                    } else {
                        bVar.mo55831a(c5547a, tMo55873a);
                    }
                }
                c5547a.mo55802d();
                return tMo55873a;
            } catch (IllegalAccessException e3) {
                throw new AssertionError(e3);
            } catch (IllegalStateException e4) {
                throw new C5564r(e4);
            }
        }

        @Override // com.bykv.p040vk.openvk.preload.p054a.AbstractC5566t
        /* JADX INFO: renamed from: a */
        public final void mo55775a(C5549c c5549c, T t2) throws IOException {
            if (t2 == null) {
                c5549c.mo55827e();
                return;
            }
            c5549c.mo55825c();
            try {
                for (b bVar : this.f62370b.values()) {
                    if (bVar.mo55833a(t2)) {
                        c5549c.mo55821a(bVar.f62371h);
                        bVar.mo55832a(c5549c, t2);
                    }
                }
                c5549c.mo55826d();
            } catch (IllegalAccessException e3) {
                throw new AssertionError(e3);
            }
        }
    }

    /* JADX INFO: renamed from: com.bykv.vk.openvk.preload.a.b.a.i$b */
    /* JADX INFO: loaded from: classes12.dex */
    static abstract class b {

        /* JADX INFO: renamed from: h */
        final String f62371h;

        /* JADX INFO: renamed from: i */
        final boolean f62372i;

        /* JADX INFO: renamed from: j */
        final boolean f62373j;

        protected b(String str, boolean z2, boolean z3) {
            this.f62371h = str;
            this.f62372i = z2;
            this.f62373j = z3;
        }

        /* JADX INFO: renamed from: a */
        abstract void mo55831a(C5547a c5547a, Object obj) throws IllegalAccessException, IOException;

        /* JADX INFO: renamed from: a */
        abstract void mo55832a(C5549c c5549c, Object obj) throws IllegalAccessException, IOException;

        /* JADX INFO: renamed from: a */
        abstract boolean mo55833a(Object obj) throws IllegalAccessException, IOException;
    }

    public C5524i(C5534c c5534c, InterfaceC5551e interfaceC5551e, C5535d c5535d, C5519d c5519d) {
        this.f62357a = c5534c;
        this.f62358b = interfaceC5551e;
        this.f62359c = c5535d;
        this.f62360d = c5519d;
    }

    /* JADX INFO: renamed from: a */
    private List<String> m55828a(Field field) {
        InterfaceC5510c interfaceC5510c = (InterfaceC5510c) field.getAnnotation(InterfaceC5510c.class);
        if (interfaceC5510c == null) {
            return Collections.singletonList(this.f62358b.mo55912a(field));
        }
        String strM55780a = interfaceC5510c.m55780a();
        String[] strArrM55781b = interfaceC5510c.m55781b();
        if (strArrM55781b.length == 0) {
            return Collections.singletonList(strM55780a);
        }
        ArrayList arrayList = new ArrayList(strArrM55781b.length + 1);
        arrayList.add(strM55780a);
        for (String str : strArrM55781b) {
            arrayList.add(str);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    private Map<String, b> m55829a(final C5552f c5552f, C5545a<?> c5545a, Class<?> cls) {
        int i3;
        int i4;
        Field[] fieldArr;
        Class<?> cls2;
        Type type;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (cls.isInterface()) {
            return linkedHashMap;
        }
        Type type2 = c5545a.f62547c;
        Class<?> cls3 = cls;
        C5545a<?> c5545aM55909a = c5545a;
        while (cls3 != Object.class) {
            Field[] declaredFields = cls3.getDeclaredFields();
            int length = declaredFields.length;
            boolean z2 = false;
            int i5 = 0;
            while (i5 < length) {
                final Field field = declaredFields[i5];
                boolean zM55830a = this.m55830a(field, true);
                boolean zM55830a2 = this.m55830a(field, z2);
                if (zM55830a || zM55830a2) {
                    this.f62361e.mo55866a(field);
                    Type typeM55856a = C5530b.m55856a(c5545aM55909a.f62547c, cls3, field.getGenericType());
                    List<String> listM55828a = this.m55828a(field);
                    int size = listM55828a.size();
                    b bVar = null;
                    int i6 = 0;
                    while (i6 < size) {
                        Type type3 = type2;
                        String str = listM55828a.get(i6);
                        boolean z3 = i6 != 0 ? false : zM55830a;
                        final C5545a<?> c5545aM55909a2 = C5545a.m55909a(typeM55856a);
                        Class<? super Object> cls4 = c5545aM55909a2.f62546b;
                        boolean z4 = (cls4 instanceof Class) && cls4.isPrimitive();
                        InterfaceC5509b interfaceC5509b = (InterfaceC5509b) field.getAnnotation(InterfaceC5509b.class);
                        AbstractC5566t<?> abstractC5566tM55794a = interfaceC5509b != null ? C5519d.m55794a(this.f62357a, c5552f, c5545aM55909a2, interfaceC5509b) : null;
                        boolean z5 = abstractC5566tM55794a != null;
                        if (abstractC5566tM55794a == null) {
                            abstractC5566tM55794a = c5552f.m55950a((C5545a) c5545aM55909a2);
                        }
                        final AbstractC5566t<?> abstractC5566t = abstractC5566tM55794a;
                        int i7 = i6;
                        int i8 = size;
                        List<String> list = listM55828a;
                        Field field2 = field;
                        int i9 = i5;
                        final boolean z6 = z5;
                        int i10 = length;
                        Field[] fieldArr2 = declaredFields;
                        Class<?> cls5 = cls3;
                        final boolean z7 = z4;
                        b bVar2 = (b) linkedHashMap.put(str, new b(str, z3, zM55830a2) { // from class: com.bykv.vk.openvk.preload.a.b.a.i.1
                            @Override // com.bykv.p040vk.openvk.preload.p054a.p056b.p057a.C5524i.b
                            /* JADX INFO: renamed from: a */
                            final void mo55831a(C5547a c5547a, Object obj) throws IllegalAccessException, IOException {
                                Object objMo55774a = abstractC5566t.mo55774a(c5547a);
                                if (objMo55774a == null && z7) {
                                    return;
                                }
                                field.set(obj, objMo55774a);
                            }

                            @Override // com.bykv.p040vk.openvk.preload.p054a.p056b.p057a.C5524i.b
                            /* JADX INFO: renamed from: a */
                            final void mo55832a(C5549c c5549c, Object obj) throws IllegalAccessException, IOException {
                                (z6 ? abstractC5566t : new C5528m(c5552f, abstractC5566t, c5545aM55909a2.f62547c)).mo55775a(c5549c, field.get(obj));
                            }

                            @Override // com.bykv.p040vk.openvk.preload.p054a.p056b.p057a.C5524i.b
                            /* JADX INFO: renamed from: a */
                            public final boolean mo55833a(Object obj) throws IllegalAccessException, IOException {
                                return this.f62372i && field.get(obj) != obj;
                            }
                        });
                        if (bVar == null) {
                            bVar = bVar2;
                        }
                        i6 = i7 + 1;
                        this = this;
                        cls3 = cls5;
                        zM55830a = z3;
                        type2 = type3;
                        length = i10;
                        size = i8;
                        listM55828a = list;
                        field = field2;
                        i5 = i9;
                        declaredFields = fieldArr2;
                    }
                    i3 = i5;
                    i4 = length;
                    fieldArr = declaredFields;
                    cls2 = cls3;
                    type = type2;
                    if (bVar != null) {
                        throw new IllegalArgumentException(type + " declares multiple JSON fields named " + bVar.f62371h);
                    }
                } else {
                    i3 = i5;
                    i4 = length;
                    fieldArr = declaredFields;
                    cls2 = cls3;
                    type = type2;
                }
                i5 = i3 + 1;
                this = this;
                c5545aM55909a = c5545aM55909a;
                cls3 = cls2;
                type2 = type;
                length = i4;
                declaredFields = fieldArr;
                z2 = false;
            }
            Class<?> cls6 = cls3;
            c5545aM55909a = C5545a.m55909a(C5530b.m55856a(c5545aM55909a.f62547c, cls6, cls6.getGenericSuperclass()));
            cls3 = c5545aM55909a.f62546b;
        }
        return linkedHashMap;
    }

    /* JADX INFO: renamed from: a */
    private boolean m55830a(Field field, boolean z2) {
        C5535d c5535d = this.f62359c;
        if (c5535d.m55881a(field.getType()) || c5535d.m55882a(z2) || (c5535d.f62498c & field.getModifiers()) != 0) {
            return false;
        }
        if ((c5535d.f62497b != -1.0d && !c5535d.m55880a((InterfaceC5511d) field.getAnnotation(InterfaceC5511d.class), (InterfaceC5512e) field.getAnnotation(InterfaceC5512e.class))) || field.isSynthetic()) {
            return false;
        }
        if (c5535d.f62500e) {
            InterfaceC5508a interfaceC5508a = (InterfaceC5508a) field.getAnnotation(InterfaceC5508a.class);
            if (interfaceC5508a == null) {
                return false;
            }
            if (z2) {
                if (!interfaceC5508a.m55776a()) {
                    return false;
                }
            } else if (!interfaceC5508a.m55777b()) {
                return false;
            }
        }
        if ((!c5535d.f62499d && C5535d.m55878c(field.getType())) || C5535d.m55877b(field.getType())) {
            return false;
        }
        List<InterfaceC5513b> list = z2 ? c5535d.f62501f : c5535d.f62502g;
        if (list.isEmpty()) {
            return true;
        }
        new C5544c(field);
        Iterator<InterfaceC5513b> it = list.iterator();
        while (it.hasNext()) {
            if (it.next().m55784a()) {
                return false;
            }
        }
        return true;
    }

    @Override // com.bykv.p040vk.openvk.preload.p054a.InterfaceC5567u
    /* JADX INFO: renamed from: a */
    public final <T> AbstractC5566t<T> mo55788a(C5552f c5552f, C5545a<T> c5545a) {
        Class<? super T> cls = c5545a.f62546b;
        if (Object.class.isAssignableFrom(cls)) {
            return new a(this.f62357a.m55872a(c5545a), m55829a(c5552f, c5545a, cls));
        }
        return null;
    }
}
