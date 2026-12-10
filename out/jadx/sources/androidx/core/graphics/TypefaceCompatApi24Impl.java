package androidx.core.graphics;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.CancellationSignal;
import android.util.Log;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.collection.SimpleArrayMap;
import androidx.core.content.res.FontResourcesParserCompat;
import androidx.core.provider.FontsContractCompat;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@RequiresApi
@RestrictTo
class TypefaceCompatApi24Impl extends TypefaceCompatBaseImpl {

    /* JADX INFO: renamed from: b */
    private static final Class f35508b;

    /* JADX INFO: renamed from: c */
    private static final Constructor f35509c;

    /* JADX INFO: renamed from: d */
    private static final Method f35510d;

    /* JADX INFO: renamed from: e */
    private static final Method f35511e;

    static {
        Method method;
        Class<?> cls;
        Method method2;
        Constructor<?> constructor = null;
        try {
            cls = Class.forName("android.graphics.FontFamily");
            Constructor<?> constructor2 = cls.getConstructor(null);
            Class<?> cls2 = Integer.TYPE;
            method2 = cls.getMethod("addFontWeightStyle", ByteBuffer.class, cls2, List.class, cls2, Boolean.TYPE);
            method = Typeface.class.getMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass());
            constructor = constructor2;
        } catch (ClassNotFoundException | NoSuchMethodException e3) {
            Log.e("TypefaceCompatApi24Impl", e3.getClass().getName(), e3);
            method = null;
            cls = null;
            method2 = null;
        }
        f35509c = constructor;
        f35508b = cls;
        f35510d = method2;
        f35511e = method;
    }

    TypefaceCompatApi24Impl() {
    }

    /* JADX INFO: renamed from: k */
    private static boolean m27138k(Object obj, ByteBuffer byteBuffer, int i3, int i4, boolean z2) {
        try {
            return ((Boolean) f35510d.invoke(obj, byteBuffer, Integer.valueOf(i3), null, Integer.valueOf(i4), Boolean.valueOf(z2))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: l */
    private static Typeface m27139l(Object obj) {
        try {
            Object objNewInstance = Array.newInstance((Class<?>) f35508b, 1);
            Array.set(objNewInstance, 0, obj);
            return (Typeface) f35511e.invoke(null, objNewInstance);
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: m */
    public static boolean m27140m() {
        Method method = f35510d;
        if (method == null) {
            Log.w("TypefaceCompatApi24Impl", "Unable to collect necessary private methods.Fallback to legacy implementation.");
        }
        return method != null;
    }

    /* JADX INFO: renamed from: n */
    private static Object m27141n() {
        try {
            return f35509c.newInstance(null);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            return null;
        }
    }

    @Override // androidx.core.graphics.TypefaceCompatBaseImpl
    /* JADX INFO: renamed from: b */
    public Typeface mo27136b(Context context, FontResourcesParserCompat.FontFamilyFilesResourceEntry fontFamilyFilesResourceEntry, Resources resources, int i3) {
        Object objM27141n = m27141n();
        if (objM27141n == null) {
            return null;
        }
        for (FontResourcesParserCompat.FontFileResourceEntry fontFileResourceEntry : fontFamilyFilesResourceEntry.m26990a()) {
            ByteBuffer byteBufferM27175b = TypefaceCompatUtil.m27175b(context, resources, fontFileResourceEntry.m26992b());
            if (byteBufferM27175b == null || !m27138k(objM27141n, byteBufferM27175b, fontFileResourceEntry.m26993c(), fontFileResourceEntry.m26995e(), fontFileResourceEntry.m26996f())) {
                return null;
            }
        }
        return m27139l(objM27141n);
    }

    @Override // androidx.core.graphics.TypefaceCompatBaseImpl
    /* JADX INFO: renamed from: c */
    public Typeface mo27137c(Context context, CancellationSignal cancellationSignal, FontsContractCompat.FontInfo[] fontInfoArr, int i3) {
        Object objM27141n = m27141n();
        if (objM27141n == null) {
            return null;
        }
        SimpleArrayMap simpleArrayMap = new SimpleArrayMap();
        for (FontsContractCompat.FontInfo fontInfo : fontInfoArr) {
            Uri uriM27537d = fontInfo.m27537d();
            ByteBuffer byteBufferM27179f = (ByteBuffer) simpleArrayMap.get(uriM27537d);
            if (byteBufferM27179f == null) {
                byteBufferM27179f = TypefaceCompatUtil.m27179f(context, cancellationSignal, uriM27537d);
                simpleArrayMap.put(uriM27537d, byteBufferM27179f);
            }
            if (byteBufferM27179f == null || !m27138k(objM27141n, byteBufferM27179f, fontInfo.m27536c(), fontInfo.m27538e(), fontInfo.m27539f())) {
                return null;
            }
        }
        Typeface typefaceM27139l = m27139l(objM27141n);
        if (typefaceM27139l == null) {
            return null;
        }
        return Typeface.create(typefaceM27139l, i3);
    }
}
