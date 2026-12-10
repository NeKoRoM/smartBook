package com.bykv.p040vk.openvk.preload.p054a.p056b.p059b;

import com.bykv.p040vk.openvk.preload.p054a.C5558l;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;

/* JADX INFO: renamed from: com.bykv.vk.openvk.preload.a.b.b.c */
/* JADX INFO: loaded from: classes.dex */
final class C5533c extends AbstractC5532b {

    /* JADX INFO: renamed from: a */
    private static Class f62468a;

    /* JADX INFO: renamed from: b */
    private final Object f62469b = m55868b();

    /* JADX INFO: renamed from: c */
    private final Field f62470c = m55870c();

    C5533c() {
    }

    /* JADX INFO: renamed from: b */
    private static Object m55868b() {
        try {
            Class<?> cls = Class.forName("sun.misc.Unsafe");
            f62468a = cls;
            Field declaredField = cls.getDeclaredField("theUnsafe");
            declaredField.setAccessible(true);
            return declaredField.get(null);
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    private boolean m55869b(AccessibleObject accessibleObject) {
        if (this.f62469b != null && this.f62470c != null) {
            try {
                Long l2 = (Long) f62468a.getMethod("objectFieldOffset", Field.class).invoke(this.f62469b, this.f62470c);
                l2.longValue();
                f62468a.getMethod("putBoolean", Object.class, Long.TYPE, Boolean.TYPE).invoke(this.f62469b, accessibleObject, l2, Boolean.TRUE);
                return true;
            } catch (Exception unused) {
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    private static Field m55870c() {
        try {
            return AccessibleObject.class.getDeclaredField("override");
        } catch (NoSuchFieldException unused) {
            return null;
        }
    }

    @Override // com.bykv.p040vk.openvk.preload.p054a.p056b.p059b.AbstractC5532b
    /* JADX INFO: renamed from: a */
    public final void mo55866a(AccessibleObject accessibleObject) {
        if (m55869b(accessibleObject)) {
            return;
        }
        try {
            accessibleObject.setAccessible(true);
        } catch (SecurityException e3) {
            throw new C5558l("Gson couldn't modify fields for " + accessibleObject + "\nand sun.misc.Unsafe not found.\nEither write a custom type adapter, or make fields accessible, or include sun.misc.Unsafe.", e3);
        }
    }
}
