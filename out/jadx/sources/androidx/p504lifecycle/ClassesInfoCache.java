package androidx.p504lifecycle;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes13.dex */
@Deprecated
final class ClassesInfoCache {

    /* JADX INFO: renamed from: c */
    static ClassesInfoCache f38107c = new ClassesInfoCache();

    /* JADX INFO: renamed from: a */
    private final Map f38108a = new HashMap();

    /* JADX INFO: renamed from: b */
    private final Map f38109b = new HashMap();

    /* JADX INFO: loaded from: classes5.dex */
    @Deprecated
    static class CallbackInfo {

        /* JADX INFO: renamed from: a */
        final Map f38110a = new HashMap();

        /* JADX INFO: renamed from: b */
        final Map f38111b;

        CallbackInfo(Map map) {
            this.f38111b = map;
            for (Map.Entry entry : map.entrySet()) {
                Lifecycle.Event event = (Lifecycle.Event) entry.getValue();
                List arrayList = (List) this.f38110a.get(event);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    this.f38110a.put(event, arrayList);
                }
                arrayList.add((MethodReference) entry.getKey());
            }
        }

        /* JADX INFO: renamed from: b */
        private static void m31296b(List list, LifecycleOwner lifecycleOwner, Lifecycle.Event event, Object obj) {
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    ((MethodReference) list.get(size)).m31298a(lifecycleOwner, event, obj);
                }
            }
        }

        /* JADX INFO: renamed from: a */
        void m31297a(LifecycleOwner lifecycleOwner, Lifecycle.Event event, Object obj) {
            m31296b((List) this.f38110a.get(event), lifecycleOwner, event, obj);
            m31296b((List) this.f38110a.get(Lifecycle.Event.ON_ANY), lifecycleOwner, event, obj);
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    @Deprecated
    static final class MethodReference {

        /* JADX INFO: renamed from: a */
        final int f38112a;

        /* JADX INFO: renamed from: b */
        final Method f38113b;

        MethodReference(int i3, Method method) {
            this.f38112a = i3;
            this.f38113b = method;
            method.setAccessible(true);
        }

        /* JADX INFO: renamed from: a */
        void m31298a(LifecycleOwner lifecycleOwner, Lifecycle.Event event, Object obj) {
            try {
                int i3 = this.f38112a;
                if (i3 == 0) {
                    this.f38113b.invoke(obj, null);
                } else if (i3 == 1) {
                    this.f38113b.invoke(obj, lifecycleOwner);
                } else {
                    if (i3 != 2) {
                        return;
                    }
                    this.f38113b.invoke(obj, lifecycleOwner, event);
                }
            } catch (IllegalAccessException e3) {
                throw new RuntimeException(e3);
            } catch (InvocationTargetException e4) {
                throw new RuntimeException("Failed to call observer method", e4.getCause());
            }
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof MethodReference)) {
                return false;
            }
            MethodReference methodReference = (MethodReference) obj;
            return this.f38112a == methodReference.f38112a && this.f38113b.getName().equals(methodReference.f38113b.getName());
        }

        public int hashCode() {
            return (this.f38112a * 31) + this.f38113b.getName().hashCode();
        }
    }

    ClassesInfoCache() {
    }

    /* JADX INFO: renamed from: a */
    private CallbackInfo m31291a(Class cls, Method[] methodArr) {
        int i3;
        CallbackInfo callbackInfoM31294c;
        Class superclass = cls.getSuperclass();
        HashMap map = new HashMap();
        if (superclass != null && (callbackInfoM31294c = m31294c(superclass)) != null) {
            map.putAll(callbackInfoM31294c.f38111b);
        }
        for (Class<?> cls2 : cls.getInterfaces()) {
            for (Map.Entry entry : m31294c(cls2).f38111b.entrySet()) {
                m31293e(map, (MethodReference) entry.getKey(), (Lifecycle.Event) entry.getValue(), cls);
            }
        }
        if (methodArr == null) {
            methodArr = m31292b(cls);
        }
        boolean z2 = false;
        for (Method method : methodArr) {
            OnLifecycleEvent onLifecycleEvent = (OnLifecycleEvent) method.getAnnotation(OnLifecycleEvent.class);
            if (onLifecycleEvent != null) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length <= 0) {
                    i3 = 0;
                } else {
                    if (!LifecycleOwner.class.isAssignableFrom(parameterTypes[0])) {
                        throw new IllegalArgumentException("invalid parameter type. Must be one and instanceof LifecycleOwner");
                    }
                    i3 = 1;
                }
                Lifecycle.Event eventValue = onLifecycleEvent.value();
                if (parameterTypes.length > 1) {
                    if (!Lifecycle.Event.class.isAssignableFrom(parameterTypes[1])) {
                        throw new IllegalArgumentException("invalid parameter type. second arg must be an event");
                    }
                    if (eventValue != Lifecycle.Event.ON_ANY) {
                        throw new IllegalArgumentException("Second arg is supported only for ON_ANY value");
                    }
                    i3 = 2;
                }
                if (parameterTypes.length > 2) {
                    throw new IllegalArgumentException("cannot have more than 2 params");
                }
                m31293e(map, new MethodReference(i3, method), eventValue, cls);
                z2 = true;
            }
        }
        CallbackInfo callbackInfo = new CallbackInfo(map);
        this.f38108a.put(cls, callbackInfo);
        this.f38109b.put(cls, Boolean.valueOf(z2));
        return callbackInfo;
    }

    /* JADX INFO: renamed from: b */
    private Method[] m31292b(Class cls) {
        try {
            return cls.getDeclaredMethods();
        } catch (NoClassDefFoundError e3) {
            throw new IllegalArgumentException("The observer class has some methods that use newer APIs which are not available in the current OS version. Lifecycles cannot access even other methods so you should make sure that your observer classes only access framework classes that are available in your min API level OR use lifecycle:compiler annotation processor.", e3);
        }
    }

    /* JADX INFO: renamed from: e */
    private void m31293e(Map map, MethodReference methodReference, Lifecycle.Event event, Class cls) {
        Lifecycle.Event event2 = (Lifecycle.Event) map.get(methodReference);
        if (event2 == null || event == event2) {
            if (event2 == null) {
                map.put(methodReference, event);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Method " + methodReference.f38113b.getName() + " in " + cls.getName() + " already declared with different @OnLifecycleEvent value: previous value " + event2 + ", new value " + event);
    }

    /* JADX INFO: renamed from: c */
    CallbackInfo m31294c(Class cls) {
        CallbackInfo callbackInfo = (CallbackInfo) this.f38108a.get(cls);
        return callbackInfo != null ? callbackInfo : m31291a(cls, null);
    }

    /* JADX INFO: renamed from: d */
    boolean m31295d(Class cls) {
        Boolean bool = (Boolean) this.f38109b.get(cls);
        if (bool != null) {
            return bool.booleanValue();
        }
        Method[] methodArrM31292b = m31292b(cls);
        for (Method method : methodArrM31292b) {
            if (((OnLifecycleEvent) method.getAnnotation(OnLifecycleEvent.class)) != null) {
                m31291a(cls, methodArrM31292b);
                return true;
            }
        }
        this.f38109b.put(cls, Boolean.FALSE);
        return false;
    }
}
