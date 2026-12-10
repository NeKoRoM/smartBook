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

/* JADX INFO: loaded from: classes10.dex */
@RequiresApi
@SuppressLint({"SoonBlockedPrivateApi"})
@RestrictTo
final class WeightTypefaceApi21 {

    /* JADX INFO: renamed from: a */
    private static final Field f35525a;

    /* JADX INFO: renamed from: b */
    private static final Method f35526b;

    /* JADX INFO: renamed from: c */
    private static final Method f35527c;

    /* JADX INFO: renamed from: d */
    private static final Constructor f35528d;

    /* JADX INFO: renamed from: e */
    private static final LongSparseArray f35529e;

    /* JADX INFO: renamed from: f */
    private static final Object f35530f;

    static {
        Field declaredField;
        Method declaredMethod;
        Constructor declaredConstructor;
        Method declaredMethod2;
        try {
            declaredField = Typeface.class.getDeclaredField("native_instance");
            Class cls = Long.TYPE;
            Class cls2 = Integer.TYPE;
            declaredMethod2 = Typeface.class.getDeclaredMethod("nativeCreateFromTypeface", cls, cls2);
            declaredMethod2.setAccessible(true);
            declaredMethod = Typeface.class.getDeclaredMethod("nativeCreateWeightAlias", cls, cls2);
            declaredMethod.setAccessible(true);
            declaredConstructor = Typeface.class.getDeclaredConstructor(cls);
            declaredConstructor.setAccessible(true);
        } catch (NoSuchFieldException | NoSuchMethodException e3) {
            Log.e("WeightTypeface", e3.getClass().getName(), e3);
            declaredField = null;
            declaredMethod = null;
            declaredConstructor = null;
            declaredMethod2 = null;
        }
        f35525a = declaredField;
        f35526b = declaredMethod2;
        f35527c = declaredMethod;
        f35528d = declaredConstructor;
        f35529e = new LongSparseArray(3);
        f35530f = new Object();
    }
}
