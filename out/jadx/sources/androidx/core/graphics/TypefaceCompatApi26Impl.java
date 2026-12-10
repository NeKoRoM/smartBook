package androidx.core.graphics;

import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.fonts.FontVariationAxis;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.core.content.res.FontResourcesParserCompat;
import androidx.core.provider.FontsContractCompat;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
@RequiresApi
@RestrictTo
public class TypefaceCompatApi26Impl extends TypefaceCompatApi21Impl {

    /* JADX INFO: renamed from: g */
    protected final Class f35512g;

    /* JADX INFO: renamed from: h */
    protected final Constructor f35513h;

    /* JADX INFO: renamed from: i */
    protected final Method f35514i;

    /* JADX INFO: renamed from: j */
    protected final Method f35515j;

    /* JADX INFO: renamed from: k */
    protected final Method f35516k;

    /* JADX INFO: renamed from: l */
    protected final Method f35517l;

    /* JADX INFO: renamed from: m */
    protected final Method f35518m;

    public TypefaceCompatApi26Impl() {
        Class clsM27155y;
        Constructor constructorM27156z;
        Method methodM27152v;
        Method methodM27153w;
        Method methodM27148A;
        Method methodM27151u;
        Method methodMo27154x;
        try {
            clsM27155y = m27155y();
            constructorM27156z = m27156z(clsM27155y);
            methodM27152v = m27152v(clsM27155y);
            methodM27153w = m27153w(clsM27155y);
            methodM27148A = m27148A(clsM27155y);
            methodM27151u = m27151u(clsM27155y);
            methodMo27154x = mo27154x(clsM27155y);
        } catch (ClassNotFoundException | NoSuchMethodException e3) {
            Log.e("TypefaceCompatApi26Impl", "Unable to collect necessary methods for class " + e3.getClass().getName(), e3);
            clsM27155y = null;
            constructorM27156z = null;
            methodM27152v = null;
            methodM27153w = null;
            methodM27148A = null;
            methodM27151u = null;
            methodMo27154x = null;
        }
        this.f35512g = clsM27155y;
        this.f35513h = constructorM27156z;
        this.f35514i = methodM27152v;
        this.f35515j = methodM27153w;
        this.f35516k = methodM27148A;
        this.f35517l = methodM27151u;
        this.f35518m = methodMo27154x;
    }

    /* JADX INFO: renamed from: o */
    private Object m27142o() {
        try {
            return this.f35513h.newInstance(null);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: p */
    private void m27143p(Object obj) {
        try {
            this.f35517l.invoke(obj, null);
        } catch (IllegalAccessException | InvocationTargetException unused) {
        }
    }

    /* JADX INFO: renamed from: q */
    private boolean m27144q(Context context, Object obj, String str, int i3, int i4, int i5, FontVariationAxis[] fontVariationAxisArr) {
        try {
            return ((Boolean) this.f35514i.invoke(obj, context.getAssets(), str, 0, Boolean.FALSE, Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5), fontVariationAxisArr)).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: r */
    private boolean m27145r(Object obj, ByteBuffer byteBuffer, int i3, int i4, int i5) {
        try {
            return ((Boolean) this.f35515j.invoke(obj, byteBuffer, Integer.valueOf(i3), null, Integer.valueOf(i4), Integer.valueOf(i5))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: s */
    private boolean m27146s(Object obj) {
        try {
            return ((Boolean) this.f35516k.invoke(obj, null)).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: t */
    private boolean m27147t() {
        if (this.f35514i == null) {
            Log.w("TypefaceCompatApi26Impl", "Unable to collect necessary private methods. Fallback to legacy implementation.");
        }
        return this.f35514i != null;
    }

    /* JADX INFO: renamed from: A */
    protected Method m27148A(Class cls) {
        return cls.getMethod("freeze", null);
    }

    @Override // androidx.core.graphics.TypefaceCompatApi21Impl, androidx.core.graphics.TypefaceCompatBaseImpl
    /* JADX INFO: renamed from: b */
    public Typeface mo27136b(Context context, FontResourcesParserCompat.FontFamilyFilesResourceEntry fontFamilyFilesResourceEntry, Resources resources, int i3) {
        if (!m27147t()) {
            return super.mo27136b(context, fontFamilyFilesResourceEntry, resources, i3);
        }
        Object objM27142o = m27142o();
        if (objM27142o == null) {
            return null;
        }
        for (FontResourcesParserCompat.FontFileResourceEntry fontFileResourceEntry : fontFamilyFilesResourceEntry.m26990a()) {
            if (!m27144q(context, objM27142o, fontFileResourceEntry.m26991a(), fontFileResourceEntry.m26993c(), fontFileResourceEntry.m26995e(), fontFileResourceEntry.m26996f() ? 1 : 0, FontVariationAxis.fromFontVariationSettings(fontFileResourceEntry.m26994d()))) {
                m27143p(objM27142o);
                return null;
            }
        }
        if (m27146s(objM27142o)) {
            return mo27150l(objM27142o);
        }
        return null;
    }

    @Override // androidx.core.graphics.TypefaceCompatApi21Impl, androidx.core.graphics.TypefaceCompatBaseImpl
    /* JADX INFO: renamed from: c */
    public Typeface mo27137c(Context context, CancellationSignal cancellationSignal, FontsContractCompat.FontInfo[] fontInfoArr, int i3) {
        Typeface typefaceMo27150l;
        if (fontInfoArr.length < 1) {
            return null;
        }
        if (!m27147t()) {
            FontsContractCompat.FontInfo fontInfoMo27160i = mo27160i(fontInfoArr, i3);
            try {
                ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(fontInfoMo27160i.m27537d(), "r", cancellationSignal);
                if (parcelFileDescriptorOpenFileDescriptor == null) {
                    if (parcelFileDescriptorOpenFileDescriptor != null) {
                        parcelFileDescriptorOpenFileDescriptor.close();
                    }
                    return null;
                }
                try {
                    Typeface typefaceBuild = new Typeface.Builder(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor()).setWeight(fontInfoMo27160i.m27538e()).setItalic(fontInfoMo27160i.m27539f()).build();
                    parcelFileDescriptorOpenFileDescriptor.close();
                    return typefaceBuild;
                } catch (Throwable th) {
                    try {
                        parcelFileDescriptorOpenFileDescriptor.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (IOException unused) {
                return null;
            }
        }
        Map mapM27181h = TypefaceCompatUtil.m27181h(context, fontInfoArr, cancellationSignal);
        Object objM27142o = m27142o();
        if (objM27142o == null) {
            return null;
        }
        boolean z2 = false;
        for (FontsContractCompat.FontInfo fontInfo : fontInfoArr) {
            ByteBuffer byteBuffer = (ByteBuffer) mapM27181h.get(fontInfo.m27537d());
            if (byteBuffer != null) {
                if (!m27145r(objM27142o, byteBuffer, fontInfo.m27536c(), fontInfo.m27538e(), fontInfo.m27539f() ? 1 : 0)) {
                    m27143p(objM27142o);
                    return null;
                }
                z2 = true;
            }
        }
        if (!z2) {
            m27143p(objM27142o);
            return null;
        }
        if (m27146s(objM27142o) && (typefaceMo27150l = mo27150l(objM27142o)) != null) {
            return Typeface.create(typefaceMo27150l, i3);
        }
        return null;
    }

    @Override // androidx.core.graphics.TypefaceCompatBaseImpl
    /* JADX INFO: renamed from: e */
    public Typeface mo27149e(Context context, Resources resources, int i3, String str, int i4) {
        if (!m27147t()) {
            return super.mo27149e(context, resources, i3, str, i4);
        }
        Object objM27142o = m27142o();
        if (objM27142o == null) {
            return null;
        }
        if (!m27144q(context, objM27142o, str, 0, -1, -1, null)) {
            m27143p(objM27142o);
            return null;
        }
        if (m27146s(objM27142o)) {
            return mo27150l(objM27142o);
        }
        return null;
    }

    /* JADX INFO: renamed from: l */
    protected Typeface mo27150l(Object obj) {
        try {
            Object objNewInstance = Array.newInstance((Class<?>) this.f35512g, 1);
            Array.set(objNewInstance, 0, obj);
            return (Typeface) this.f35518m.invoke(null, objNewInstance, -1, -1);
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: u */
    protected Method m27151u(Class cls) {
        return cls.getMethod("abortCreation", null);
    }

    /* JADX INFO: renamed from: v */
    protected Method m27152v(Class cls) {
        Class<?> cls2 = Integer.TYPE;
        return cls.getMethod("addFontFromAssetManager", AssetManager.class, String.class, cls2, Boolean.TYPE, cls2, cls2, cls2, FontVariationAxis[].class);
    }

    /* JADX INFO: renamed from: w */
    protected Method m27153w(Class cls) {
        Class<?> cls2 = Integer.TYPE;
        return cls.getMethod("addFontFromBuffer", ByteBuffer.class, cls2, FontVariationAxis[].class, cls2, cls2);
    }

    /* JADX INFO: renamed from: x */
    protected Method mo27154x(Class cls) throws NoSuchMethodException {
        Class cls2 = Integer.TYPE;
        Method declaredMethod = Typeface.class.getDeclaredMethod("createFromFamiliesWithDefault", Array.newInstance((Class<?>) cls, 1).getClass(), cls2, cls2);
        declaredMethod.setAccessible(true);
        return declaredMethod;
    }

    /* JADX INFO: renamed from: y */
    protected Class m27155y() {
        return Class.forName("android.graphics.FontFamily");
    }

    /* JADX INFO: renamed from: z */
    protected Constructor m27156z(Class cls) {
        return cls.getConstructor(null);
    }
}
