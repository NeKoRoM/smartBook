package androidx.appcompat.app;

import android.content.res.Resources;
import android.os.Build;
import android.util.Log;
import android.util.LongSparseArray;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import java.lang.reflect.Field;
import java.util.Map;

/* JADX INFO: loaded from: classes10.dex */
class ResourcesFlusher {

    /* JADX INFO: renamed from: a */
    private static Field f2393a;

    /* JADX INFO: renamed from: b */
    private static boolean f2394b;

    /* JADX INFO: renamed from: c */
    private static Class f2395c;

    /* JADX INFO: renamed from: d */
    private static boolean f2396d;

    /* JADX INFO: renamed from: e */
    private static Field f2397e;

    /* JADX INFO: renamed from: f */
    private static boolean f2398f;

    /* JADX INFO: renamed from: g */
    private static Field f2399g;

    /* JADX INFO: renamed from: h */
    private static boolean f2400h;

    @RequiresApi
    static class Api16Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static void m810a(LongSparseArray longSparseArray) {
            longSparseArray.clear();
        }
    }

    /* JADX INFO: renamed from: a */
    static void m805a(Resources resources) {
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 28) {
            return;
        }
        if (i3 >= 24) {
            m808d(resources);
        } else if (i3 >= 23) {
            m807c(resources);
        } else {
            m806b(resources);
        }
    }

    /* JADX INFO: renamed from: b */
    private static void m806b(Resources resources) {
        Map map;
        if (!f2394b) {
            try {
                Field declaredField = Resources.class.getDeclaredField("mDrawableCache");
                f2393a = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException e3) {
                Log.e("ResourcesFlusher", "Could not retrieve Resources#mDrawableCache field", e3);
            }
            f2394b = true;
        }
        Field field = f2393a;
        if (field != null) {
            try {
                map = (Map) field.get(resources);
            } catch (IllegalAccessException e4) {
                Log.e("ResourcesFlusher", "Could not retrieve value from Resources#mDrawableCache", e4);
                map = null;
            }
            if (map != null) {
                map.clear();
            }
        }
    }

    /* JADX INFO: renamed from: c */
    private static void m807c(Resources resources) {
        Object obj;
        if (!f2394b) {
            try {
                Field declaredField = Resources.class.getDeclaredField("mDrawableCache");
                f2393a = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException e3) {
                Log.e("ResourcesFlusher", "Could not retrieve Resources#mDrawableCache field", e3);
            }
            f2394b = true;
        }
        Field field = f2393a;
        if (field != null) {
            try {
                obj = field.get(resources);
            } catch (IllegalAccessException e4) {
                Log.e("ResourcesFlusher", "Could not retrieve value from Resources#mDrawableCache", e4);
                obj = null;
            }
        } else {
            obj = null;
        }
        if (obj == null) {
            return;
        }
        m809e(obj);
    }

    /* JADX INFO: renamed from: d */
    private static void m808d(Resources resources) {
        Object obj;
        if (!f2400h) {
            try {
                Field declaredField = Resources.class.getDeclaredField("mResourcesImpl");
                f2399g = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException e3) {
                Log.e("ResourcesFlusher", "Could not retrieve Resources#mResourcesImpl field", e3);
            }
            f2400h = true;
        }
        Field field = f2399g;
        if (field == null) {
            return;
        }
        Object obj2 = null;
        try {
            obj = field.get(resources);
        } catch (IllegalAccessException e4) {
            Log.e("ResourcesFlusher", "Could not retrieve value from Resources#mResourcesImpl", e4);
            obj = null;
        }
        if (obj == null) {
            return;
        }
        if (!f2394b) {
            try {
                Field declaredField2 = obj.getClass().getDeclaredField("mDrawableCache");
                f2393a = declaredField2;
                declaredField2.setAccessible(true);
            } catch (NoSuchFieldException e5) {
                Log.e("ResourcesFlusher", "Could not retrieve ResourcesImpl#mDrawableCache field", e5);
            }
            f2394b = true;
        }
        Field field2 = f2393a;
        if (field2 != null) {
            try {
                obj2 = field2.get(obj);
            } catch (IllegalAccessException e6) {
                Log.e("ResourcesFlusher", "Could not retrieve value from ResourcesImpl#mDrawableCache", e6);
            }
        }
        if (obj2 != null) {
            m809e(obj2);
        }
    }

    /* JADX INFO: renamed from: e */
    private static void m809e(Object obj) {
        LongSparseArray longSparseArray;
        if (!f2396d) {
            try {
                f2395c = Class.forName("android.content.res.ThemedResourceCache");
            } catch (ClassNotFoundException e3) {
                Log.e("ResourcesFlusher", "Could not find ThemedResourceCache class", e3);
            }
            f2396d = true;
        }
        Class cls = f2395c;
        if (cls == null) {
            return;
        }
        if (!f2398f) {
            try {
                Field declaredField = cls.getDeclaredField("mUnthemedEntries");
                f2397e = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException e4) {
                Log.e("ResourcesFlusher", "Could not retrieve ThemedResourceCache#mUnthemedEntries field", e4);
            }
            f2398f = true;
        }
        Field field = f2397e;
        if (field == null) {
            return;
        }
        try {
            longSparseArray = (LongSparseArray) field.get(obj);
        } catch (IllegalAccessException e5) {
            Log.e("ResourcesFlusher", "Could not retrieve value from ThemedResourceCache#mUnthemedEntries", e5);
            longSparseArray = null;
        }
        if (longSparseArray != null) {
            Api16Impl.m810a(longSparseArray);
        }
    }
}
