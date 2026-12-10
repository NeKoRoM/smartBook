package com.bykv.p040vk.openvk.preload.p054a.p056b;

import java.io.ObjectInputStream;
import java.io.ObjectStreamClass;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;

/* JADX INFO: renamed from: com.bykv.vk.openvk.preload.a.b.l */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC5543l {
    /* JADX INFO: renamed from: a */
    public static AbstractC5543l m55905a() {
        try {
            try {
                try {
                    Class<?> cls = Class.forName("sun.misc.Unsafe");
                    Field declaredField = cls.getDeclaredField("theUnsafe");
                    declaredField.setAccessible(true);
                    final Object obj = declaredField.get(null);
                    final Method method = cls.getMethod("allocateInstance", Class.class);
                    return new AbstractC5543l() { // from class: com.bykv.vk.openvk.preload.a.b.l.1
                        @Override // com.bykv.p040vk.openvk.preload.p054a.p056b.AbstractC5543l
                        /* JADX INFO: renamed from: a */
                        public final <T> T mo55907a(Class<T> cls2) throws Exception {
                            AbstractC5543l.m55906b(cls2);
                            return (T) method.invoke(obj, cls2);
                        }
                    };
                } catch (Exception unused) {
                    final Method declaredMethod = ObjectInputStream.class.getDeclaredMethod("newInstance", Class.class, Class.class);
                    declaredMethod.setAccessible(true);
                    return new AbstractC5543l() { // from class: com.bykv.vk.openvk.preload.a.b.l.3
                        @Override // com.bykv.p040vk.openvk.preload.p054a.p056b.AbstractC5543l
                        /* JADX INFO: renamed from: a */
                        public final <T> T mo55907a(Class<T> cls2) throws Exception {
                            AbstractC5543l.m55906b(cls2);
                            return (T) declaredMethod.invoke(null, cls2, Object.class);
                        }
                    };
                }
            } catch (Exception unused2) {
                Method declaredMethod2 = ObjectStreamClass.class.getDeclaredMethod("getConstructorId", Class.class);
                declaredMethod2.setAccessible(true);
                final int iIntValue = ((Integer) declaredMethod2.invoke(null, Object.class)).intValue();
                final Method declaredMethod3 = ObjectStreamClass.class.getDeclaredMethod("newInstance", Class.class, Integer.TYPE);
                declaredMethod3.setAccessible(true);
                return new AbstractC5543l() { // from class: com.bykv.vk.openvk.preload.a.b.l.2
                    @Override // com.bykv.p040vk.openvk.preload.p054a.p056b.AbstractC5543l
                    /* JADX INFO: renamed from: a */
                    public final <T> T mo55907a(Class<T> cls2) throws Exception {
                        AbstractC5543l.m55906b(cls2);
                        return (T) declaredMethod3.invoke(null, cls2, Integer.valueOf(iIntValue));
                    }
                };
            }
        } catch (Exception unused3) {
            return new AbstractC5543l() { // from class: com.bykv.vk.openvk.preload.a.b.l.4
                @Override // com.bykv.p040vk.openvk.preload.p054a.p056b.AbstractC5543l
                /* JADX INFO: renamed from: a */
                public final <T> T mo55907a(Class<T> cls2) {
                    throw new UnsupportedOperationException("Cannot allocate ".concat(String.valueOf(cls2)));
                }
            };
        }
    }

    /* JADX INFO: renamed from: b */
    static void m55906b(Class<?> cls) {
        int modifiers = cls.getModifiers();
        if (Modifier.isInterface(modifiers)) {
            throw new UnsupportedOperationException("Interface can't be instantiated! Interface name: " + cls.getName());
        }
        if (Modifier.isAbstract(modifiers)) {
            throw new UnsupportedOperationException("Abstract class can't be instantiated! Class name: " + cls.getName());
        }
    }

    /* JADX INFO: renamed from: a */
    public abstract <T> T mo55907a(Class<T> cls) throws Exception;
}
