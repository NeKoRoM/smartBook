package androidx.core.graphics;

import android.graphics.Typeface;
import android.util.Log;
import androidx.annotation.RestrictTo;
import androidx.collection.LongSparseArray;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes10.dex */
@RestrictTo
final class WeightTypefaceApi14 {

    /* JADX INFO: renamed from: a */
    private static final Field f35522a;

    /* JADX INFO: renamed from: b */
    private static final LongSparseArray f35523b;

    /* JADX INFO: renamed from: c */
    private static final Object f35524c;

    static {
        Field declaredField;
        try {
            declaredField = Typeface.class.getDeclaredField("native_instance");
            declaredField.setAccessible(true);
        } catch (Exception e3) {
            Log.e("WeightTypeface", e3.getClass().getName(), e3);
            declaredField = null;
        }
        f35522a = declaredField;
        f35523b = new LongSparseArray(3);
        f35524c = new Object();
    }
}
