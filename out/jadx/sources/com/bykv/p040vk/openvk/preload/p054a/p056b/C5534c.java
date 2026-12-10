package com.bykv.p040vk.openvk.preload.p054a.p056b;

import com.bykv.p040vk.openvk.preload.p054a.C5558l;
import com.bykv.p040vk.openvk.preload.p054a.InterfaceC5554h;
import com.bykv.p040vk.openvk.preload.p054a.p056b.p059b.AbstractC5532b;
import com.bykv.p040vk.openvk.preload.p054a.p060c.C5545a;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ConcurrentNavigableMap;
import java.util.concurrent.ConcurrentSkipListMap;

/* JADX INFO: renamed from: com.bykv.vk.openvk.preload.a.b.c */
/* JADX INFO: loaded from: classes13.dex */
public final class C5534c {

    /* JADX INFO: renamed from: a */
    private final Map<Type, InterfaceC5554h<?>> f62471a;

    /* JADX INFO: renamed from: b */
    private final AbstractC5532b f62472b = AbstractC5532b.m55867a();

    public C5534c(Map<Type, InterfaceC5554h<?>> map) {
        this.f62471a = map;
    }

    /* JADX INFO: renamed from: a */
    private <T> InterfaceC5540i<T> m55871a(Class<? super T> cls) {
        try {
            final Constructor<? super T> declaredConstructor = cls.getDeclaredConstructor(null);
            if (!declaredConstructor.isAccessible()) {
                this.f62472b.mo55866a(declaredConstructor);
            }
            return new InterfaceC5540i<T>() { // from class: com.bykv.vk.openvk.preload.a.b.c.8
                @Override // com.bykv.p040vk.openvk.preload.p054a.p056b.InterfaceC5540i
                /* JADX INFO: renamed from: a */
                public final T mo55873a() {
                    try {
                        return (T) declaredConstructor.newInstance(null);
                    } catch (IllegalAccessException e3) {
                        throw new AssertionError(e3);
                    } catch (InstantiationException e4) {
                        throw new RuntimeException("Failed to invoke " + declaredConstructor + " with no args", e4);
                    } catch (InvocationTargetException e5) {
                        throw new RuntimeException("Failed to invoke " + declaredConstructor + " with no args", e5.getTargetException());
                    }
                }
            };
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public final <T> InterfaceC5540i<T> m55872a(C5545a<T> c5545a) {
        InterfaceC5540i<T> interfaceC5540i;
        final Type type = c5545a.f62547c;
        final Class<? super T> cls = c5545a.f62546b;
        final InterfaceC5554h<?> interfaceC5554h = this.f62471a.get(type);
        if (interfaceC5554h != null) {
            return new InterfaceC5540i<T>() { // from class: com.bykv.vk.openvk.preload.a.b.c.1
                @Override // com.bykv.p040vk.openvk.preload.p054a.p056b.InterfaceC5540i
                /* JADX INFO: renamed from: a */
                public final T mo55873a() {
                    return (T) interfaceC5554h.m55956a();
                }
            };
        }
        final InterfaceC5554h<?> interfaceC5554h2 = this.f62471a.get(cls);
        if (interfaceC5554h2 != null) {
            return new InterfaceC5540i<T>() { // from class: com.bykv.vk.openvk.preload.a.b.c.7
                @Override // com.bykv.p040vk.openvk.preload.p054a.p056b.InterfaceC5540i
                /* JADX INFO: renamed from: a */
                public final T mo55873a() {
                    return (T) interfaceC5554h2.m55956a();
                }
            };
        }
        InterfaceC5540i<T> interfaceC5540iM55871a = m55871a(cls);
        if (interfaceC5540iM55871a != null) {
            return interfaceC5540iM55871a;
        }
        if (Collection.class.isAssignableFrom(cls)) {
            if (SortedSet.class.isAssignableFrom(cls)) {
                interfaceC5540i = new InterfaceC5540i() { // from class: com.bykv.vk.openvk.preload.a.b.c.9
                    @Override // com.bykv.p040vk.openvk.preload.p054a.p056b.InterfaceC5540i
                    /* JADX INFO: renamed from: a */
                    public final Object mo55873a() {
                        return new TreeSet();
                    }
                };
            } else if (EnumSet.class.isAssignableFrom(cls)) {
                interfaceC5540i = new InterfaceC5540i() { // from class: com.bykv.vk.openvk.preload.a.b.c.10
                    @Override // com.bykv.p040vk.openvk.preload.p054a.p056b.InterfaceC5540i
                    /* JADX INFO: renamed from: a */
                    public final Object mo55873a() {
                        Type type2 = type;
                        if (!(type2 instanceof ParameterizedType)) {
                            throw new C5558l("Invalid EnumSet type: " + type.toString());
                        }
                        Type type3 = ((ParameterizedType) type2).getActualTypeArguments()[0];
                        if (type3 instanceof Class) {
                            return EnumSet.noneOf((Class) type3);
                        }
                        throw new C5558l("Invalid EnumSet type: " + type.toString());
                    }
                };
            } else if (Set.class.isAssignableFrom(cls)) {
                interfaceC5540i = new InterfaceC5540i() { // from class: com.bykv.vk.openvk.preload.a.b.c.11
                    @Override // com.bykv.p040vk.openvk.preload.p054a.p056b.InterfaceC5540i
                    /* JADX INFO: renamed from: a */
                    public final Object mo55873a() {
                        return new LinkedHashSet();
                    }
                };
            } else {
                interfaceC5540i = Queue.class.isAssignableFrom(cls) ? new InterfaceC5540i() { // from class: com.bykv.vk.openvk.preload.a.b.c.12
                    @Override // com.bykv.p040vk.openvk.preload.p054a.p056b.InterfaceC5540i
                    /* JADX INFO: renamed from: a */
                    public final Object mo55873a() {
                        return new ArrayDeque();
                    }
                } : new InterfaceC5540i() { // from class: com.bykv.vk.openvk.preload.a.b.c.13
                    @Override // com.bykv.p040vk.openvk.preload.p054a.p056b.InterfaceC5540i
                    /* JADX INFO: renamed from: a */
                    public final Object mo55873a() {
                        return new ArrayList();
                    }
                };
            }
        } else if (!Map.class.isAssignableFrom(cls)) {
            interfaceC5540i = null;
        } else if (ConcurrentNavigableMap.class.isAssignableFrom(cls)) {
            interfaceC5540i = new InterfaceC5540i() { // from class: com.bykv.vk.openvk.preload.a.b.c.14
                @Override // com.bykv.p040vk.openvk.preload.p054a.p056b.InterfaceC5540i
                /* JADX INFO: renamed from: a */
                public final Object mo55873a() {
                    return new ConcurrentSkipListMap();
                }
            };
        } else if (ConcurrentMap.class.isAssignableFrom(cls)) {
            interfaceC5540i = new InterfaceC5540i() { // from class: com.bykv.vk.openvk.preload.a.b.c.2
                @Override // com.bykv.p040vk.openvk.preload.p054a.p056b.InterfaceC5540i
                /* JADX INFO: renamed from: a */
                public final Object mo55873a() {
                    return new ConcurrentHashMap();
                }
            };
        } else if (SortedMap.class.isAssignableFrom(cls)) {
            interfaceC5540i = new InterfaceC5540i() { // from class: com.bykv.vk.openvk.preload.a.b.c.3
                @Override // com.bykv.p040vk.openvk.preload.p054a.p056b.InterfaceC5540i
                /* JADX INFO: renamed from: a */
                public final Object mo55873a() {
                    return new TreeMap();
                }
            };
        } else {
            interfaceC5540i = (!(type instanceof ParameterizedType) || String.class.isAssignableFrom(C5545a.m55909a(((ParameterizedType) type).getActualTypeArguments()[0]).f62546b)) ? new InterfaceC5540i() { // from class: com.bykv.vk.openvk.preload.a.b.c.5
                @Override // com.bykv.p040vk.openvk.preload.p054a.p056b.InterfaceC5540i
                /* JADX INFO: renamed from: a */
                public final Object mo55873a() {
                    return new C5539h();
                }
            } : new InterfaceC5540i() { // from class: com.bykv.vk.openvk.preload.a.b.c.4
                @Override // com.bykv.p040vk.openvk.preload.p054a.p056b.InterfaceC5540i
                /* JADX INFO: renamed from: a */
                public final Object mo55873a() {
                    return new LinkedHashMap();
                }
            };
        }
        return interfaceC5540i != null ? interfaceC5540i : new InterfaceC5540i() { // from class: com.bykv.vk.openvk.preload.a.b.c.6

            /* JADX INFO: renamed from: d */
            private final AbstractC5543l f62489d = AbstractC5543l.m55905a();

            @Override // com.bykv.p040vk.openvk.preload.p054a.p056b.InterfaceC5540i
            /* JADX INFO: renamed from: a */
            public final Object mo55873a() {
                try {
                    return this.f62489d.mo55907a(cls);
                } catch (Exception e3) {
                    throw new RuntimeException("Unable to invoke no-args constructor for " + type + ". Registering an InstanceCreator with Gson for this type may fix this problem.", e3);
                }
            }
        };
    }

    public final String toString() {
        return this.f62471a.toString();
    }
}
