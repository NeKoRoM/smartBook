package androidx.core.graphics;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import android.util.Log;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.core.content.res.FontResourcesParserCompat;
import androidx.core.provider.FontsContractCompat;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes13.dex */
@RequiresApi
@RestrictTo
class TypefaceCompatApi21Impl extends TypefaceCompatBaseImpl {

    /* JADX INFO: renamed from: b */
    private static Class f35503b;

    /* JADX INFO: renamed from: c */
    private static Constructor f35504c;

    /* JADX INFO: renamed from: d */
    private static Method f35505d;

    /* JADX INFO: renamed from: e */
    private static Method f35506e;

    /* JADX INFO: renamed from: f */
    private static boolean f35507f;

    TypefaceCompatApi21Impl() {
    }

    /* JADX INFO: renamed from: k */
    private static boolean m27131k(Object obj, String str, int i3, boolean z2) throws NoSuchMethodException {
        m27134n();
        try {
            return ((Boolean) f35505d.invoke(obj, str, Integer.valueOf(i3), Boolean.valueOf(z2))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException e3) {
            throw new RuntimeException(e3);
        }
    }

    /* JADX INFO: renamed from: l */
    private static Typeface m27132l(Object obj) throws NoSuchMethodException {
        m27134n();
        try {
            Object objNewInstance = Array.newInstance((Class<?>) f35503b, 1);
            Array.set(objNewInstance, 0, obj);
            return (Typeface) f35506e.invoke(null, objNewInstance);
        } catch (IllegalAccessException | InvocationTargetException e3) {
            throw new RuntimeException(e3);
        }
    }

    /* JADX INFO: renamed from: m */
    private File m27133m(ParcelFileDescriptor parcelFileDescriptor) {
        try {
            String str = Os.readlink("/proc/self/fd/" + parcelFileDescriptor.getFd());
            if (OsConstants.S_ISREG(Os.stat(str).st_mode)) {
                return new File(str);
            }
        } catch (ErrnoException unused) {
        }
        return null;
    }

    /* JADX INFO: renamed from: n */
    private static void m27134n() throws NoSuchMethodException {
        Method method;
        Class<?> cls;
        Method method2;
        if (f35507f) {
            return;
        }
        f35507f = true;
        Constructor<?> constructor = null;
        try {
            cls = Class.forName("android.graphics.FontFamily");
            Constructor<?> constructor2 = cls.getConstructor(null);
            method2 = cls.getMethod("addFontWeightStyle", String.class, Integer.TYPE, Boolean.TYPE);
            method = Typeface.class.getMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass());
            constructor = constructor2;
        } catch (ClassNotFoundException | NoSuchMethodException e3) {
            Log.e("TypefaceCompatApi21Impl", e3.getClass().getName(), e3);
            method = null;
            cls = null;
            method2 = null;
        }
        f35504c = constructor;
        f35503b = cls;
        f35505d = method2;
        f35506e = method;
    }

    /* JADX INFO: renamed from: o */
    private static Object m27135o() throws NoSuchMethodException {
        m27134n();
        try {
            return f35504c.newInstance(null);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException e3) {
            throw new RuntimeException(e3);
        }
    }

    @Override // androidx.core.graphics.TypefaceCompatBaseImpl
    /* JADX INFO: renamed from: b */
    public Typeface mo27136b(Context context, FontResourcesParserCompat.FontFamilyFilesResourceEntry fontFamilyFilesResourceEntry, Resources resources, int i3) throws NoSuchMethodException {
        Object objM27135o = m27135o();
        for (FontResourcesParserCompat.FontFileResourceEntry fontFileResourceEntry : fontFamilyFilesResourceEntry.m26990a()) {
            File fileM27178e = TypefaceCompatUtil.m27178e(context);
            if (fileM27178e == null) {
                return null;
            }
            try {
                if (!TypefaceCompatUtil.m27176c(fileM27178e, resources, fontFileResourceEntry.m26992b())) {
                    return null;
                }
                if (!m27131k(objM27135o, fileM27178e.getPath(), fontFileResourceEntry.m26995e(), fontFileResourceEntry.m26996f())) {
                    return null;
                }
                fileM27178e.delete();
            } catch (RuntimeException unused) {
                return null;
            } finally {
                fileM27178e.delete();
            }
        }
        return m27132l(objM27135o);
    }

    @Override // androidx.core.graphics.TypefaceCompatBaseImpl
    /* JADX INFO: renamed from: c */
    public Typeface mo27137c(Context context, CancellationSignal cancellationSignal, FontsContractCompat.FontInfo[] fontInfoArr, int i3) {
        if (fontInfoArr.length < 1) {
            return null;
        }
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
                File fileM27133m = m27133m(parcelFileDescriptorOpenFileDescriptor);
                if (fileM27133m != null && fileM27133m.canRead()) {
                    Typeface typefaceCreateFromFile = Typeface.createFromFile(fileM27133m);
                    parcelFileDescriptorOpenFileDescriptor.close();
                    return typefaceCreateFromFile;
                }
                FileInputStream fileInputStream = new FileInputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
                try {
                    Typeface typefaceMo27159d = super.mo27159d(context, fileInputStream);
                    fileInputStream.close();
                    parcelFileDescriptorOpenFileDescriptor.close();
                    return typefaceMo27159d;
                } catch (Throwable th) {
                    try {
                        fileInputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                try {
                    parcelFileDescriptorOpenFileDescriptor.close();
                } catch (Throwable th4) {
                    th3.addSuppressed(th4);
                }
                throw th3;
            }
        } catch (IOException unused) {
            return null;
        }
    }
}
