package androidx.core.graphics;

import android.annotation.SuppressLint;
import android.graphics.Typeface;
import android.util.Log;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.collection.LongSparseArray;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes11.dex */
@RequiresApi
@SuppressLint({"SoonBlockedPrivateApi"})
@RestrictTo
final class WeightTypefaceApi26 {

    /* JADX INFO: renamed from: a */
    private static final Field f35531a;

    /* JADX INFO: renamed from: b */
    private static final Method f35532b;

    /* JADX INFO: renamed from: c */
    private static final Constructor f35533c;

    /* JADX INFO: renamed from: d */
    private static final LongSparseArray f35534d;

    /* JADX INFO: renamed from: e */
    private static final Object f35535e;

    static {
        Field declaredField;
        Constructor declaredConstructor;
        Method declaredMethod;
        try {
            declaredField = Typeface.class.getDeclaredField("native_instance");
            Class cls = Long.TYPE;
            declaredMethod = Typeface.class.getDeclaredMethod("nativeCreateFromTypefaceWithExactStyle", cls, Integer.TYPE, Boolean.TYPE);
            declaredMethod.setAccessible(true);
            declaredConstructor = Typeface.class.getDeclaredConstructor(cls);
            declaredConstructor.setAccessible(true);
        } catch (NoSuchFieldException | NoSuchMethodException e3) {
            Log.e("WeightTypeface", e3.getClass().getName(), e3);
            declaredField = null;
            declaredConstructor = null;
            declaredMethod = null;
        }
        f35531a = declaredField;
        f35532b = declaredMethod;
        f35533c = declaredConstructor;
        f35534d = new LongSparseArray(3);
        f35535e = new Object();
    }
}
