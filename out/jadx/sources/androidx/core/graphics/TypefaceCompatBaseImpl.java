package androidx.core.graphics;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.CancellationSignal;
import android.util.Log;
import androidx.annotation.RestrictTo;
import androidx.core.content.res.FontResourcesParserCompat;
import androidx.core.provider.FontsContractCompat;
import com.json.mediationsdk.logger.IronSourceError;
import com.unity3d.ads.gatewayclient.CommonGatewayClient;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Field;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes2.dex */
@RestrictTo
class TypefaceCompatBaseImpl {

    /* JADX INFO: renamed from: a */
    private ConcurrentHashMap f35519a = new ConcurrentHashMap();

    /* JADX INFO: renamed from: androidx.core.graphics.TypefaceCompatBaseImpl$3 */
    /* JADX INFO: loaded from: classes14.dex */
    class C19663 implements StyleExtractor<FontResourcesParserCompat.FontFileResourceEntry> {
        @Override // androidx.core.graphics.TypefaceCompatBaseImpl.StyleExtractor
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public int mo27166a(FontResourcesParserCompat.FontFileResourceEntry fontFileResourceEntry) {
            return fontFileResourceEntry.m26995e();
        }

        @Override // androidx.core.graphics.TypefaceCompatBaseImpl.StyleExtractor
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public boolean mo27167b(FontResourcesParserCompat.FontFileResourceEntry fontFileResourceEntry) {
            return fontFileResourceEntry.m26996f();
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    private interface StyleExtractor<T> {
        /* JADX INFO: renamed from: a */
        int mo27166a(Object obj);

        /* JADX INFO: renamed from: b */
        boolean mo27167b(Object obj);
    }

    TypefaceCompatBaseImpl() {
    }

    /* JADX INFO: renamed from: a */
    private void m27161a(Typeface typeface, FontResourcesParserCompat.FontFamilyFilesResourceEntry fontFamilyFilesResourceEntry) {
        long jM27165j = m27165j(typeface);
        if (jM27165j != 0) {
            this.f35519a.put(Long.valueOf(jM27165j), fontFamilyFilesResourceEntry);
        }
    }

    /* JADX INFO: renamed from: f */
    private FontResourcesParserCompat.FontFileResourceEntry m27162f(FontResourcesParserCompat.FontFamilyFilesResourceEntry fontFamilyFilesResourceEntry, int i3) {
        return (FontResourcesParserCompat.FontFileResourceEntry) m27163g(fontFamilyFilesResourceEntry.m26990a(), i3, new StyleExtractor<FontResourcesParserCompat.FontFileResourceEntry>() { // from class: androidx.core.graphics.TypefaceCompatBaseImpl.2
            @Override // androidx.core.graphics.TypefaceCompatBaseImpl.StyleExtractor
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public int mo27166a(FontResourcesParserCompat.FontFileResourceEntry fontFileResourceEntry) {
                return fontFileResourceEntry.m26995e();
            }

            @Override // androidx.core.graphics.TypefaceCompatBaseImpl.StyleExtractor
            /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
            public boolean mo27167b(FontResourcesParserCompat.FontFileResourceEntry fontFileResourceEntry) {
                return fontFileResourceEntry.m26996f();
            }
        });
    }

    /* JADX INFO: renamed from: g */
    private static Object m27163g(Object[] objArr, int i3, StyleExtractor styleExtractor) {
        return m27164h(objArr, (i3 & 1) == 0 ? CommonGatewayClient.CODE_400 : IronSourceError.ERROR_NT_LOAD_AFTER_INIT_FAILED, (i3 & 2) != 0, styleExtractor);
    }

    /* JADX INFO: renamed from: h */
    private static Object m27164h(Object[] objArr, int i3, boolean z2, StyleExtractor styleExtractor) {
        Object obj = null;
        int i4 = Integer.MAX_VALUE;
        for (Object obj2 : objArr) {
            int iAbs = (Math.abs(styleExtractor.mo27166a(obj2) - i3) * 2) + (styleExtractor.mo27167b(obj2) == z2 ? 0 : 1);
            if (obj == null || i4 > iAbs) {
                obj = obj2;
                i4 = iAbs;
            }
        }
        return obj;
    }

    /* JADX INFO: renamed from: j */
    private static long m27165j(Typeface typeface) {
        if (typeface == null) {
            return 0L;
        }
        try {
            Field declaredField = Typeface.class.getDeclaredField("native_instance");
            declaredField.setAccessible(true);
            return ((Number) declaredField.get(typeface)).longValue();
        } catch (IllegalAccessException e3) {
            Log.e("TypefaceCompatBaseImpl", "Could not retrieve font from family.", e3);
            return 0L;
        } catch (NoSuchFieldException e4) {
            Log.e("TypefaceCompatBaseImpl", "Could not retrieve font from family.", e4);
            return 0L;
        }
    }

    /* JADX INFO: renamed from: b */
    public Typeface mo27136b(Context context, FontResourcesParserCompat.FontFamilyFilesResourceEntry fontFamilyFilesResourceEntry, Resources resources, int i3) {
        FontResourcesParserCompat.FontFileResourceEntry fontFileResourceEntryM27162f = m27162f(fontFamilyFilesResourceEntry, i3);
        if (fontFileResourceEntryM27162f == null) {
            return null;
        }
        Typeface typefaceM27125d = TypefaceCompat.m27125d(context, resources, fontFileResourceEntryM27162f.m26992b(), fontFileResourceEntryM27162f.m26991a(), 0, i3);
        m27161a(typefaceM27125d, fontFamilyFilesResourceEntry);
        return typefaceM27125d;
    }

    /* JADX INFO: renamed from: c */
    public Typeface mo27137c(Context context, CancellationSignal cancellationSignal, FontsContractCompat.FontInfo[] fontInfoArr, int i3) throws Throwable {
        InputStream inputStreamOpenInputStream;
        InputStream inputStream = null;
        if (fontInfoArr.length < 1) {
            return null;
        }
        try {
            inputStreamOpenInputStream = context.getContentResolver().openInputStream(mo27160i(fontInfoArr, i3).m27537d());
            try {
                Typeface typefaceMo27159d = mo27159d(context, inputStreamOpenInputStream);
                TypefaceCompatUtil.m27174a(inputStreamOpenInputStream);
                return typefaceMo27159d;
            } catch (IOException unused) {
                TypefaceCompatUtil.m27174a(inputStreamOpenInputStream);
                return null;
            } catch (Throwable th) {
                th = th;
                inputStream = inputStreamOpenInputStream;
                TypefaceCompatUtil.m27174a(inputStream);
                throw th;
            }
        } catch (IOException unused2) {
            inputStreamOpenInputStream = null;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX INFO: renamed from: d */
    protected Typeface mo27159d(Context context, InputStream inputStream) {
        File fileM27178e = TypefaceCompatUtil.m27178e(context);
        if (fileM27178e == null) {
            return null;
        }
        try {
            if (TypefaceCompatUtil.m27177d(fileM27178e, inputStream)) {
                return Typeface.createFromFile(fileM27178e.getPath());
            }
            return null;
        } catch (RuntimeException unused) {
            return null;
        } finally {
            fileM27178e.delete();
        }
    }

    /* JADX INFO: renamed from: e */
    public Typeface mo27149e(Context context, Resources resources, int i3, String str, int i4) {
        File fileM27178e = TypefaceCompatUtil.m27178e(context);
        if (fileM27178e == null) {
            return null;
        }
        try {
            if (TypefaceCompatUtil.m27176c(fileM27178e, resources, i3)) {
                return Typeface.createFromFile(fileM27178e.getPath());
            }
            return null;
        } catch (RuntimeException unused) {
            return null;
        } finally {
            fileM27178e.delete();
        }
    }

    /* JADX INFO: renamed from: i */
    protected FontsContractCompat.FontInfo mo27160i(FontsContractCompat.FontInfo[] fontInfoArr, int i3) {
        return (FontsContractCompat.FontInfo) m27163g(fontInfoArr, i3, new StyleExtractor<FontsContractCompat.FontInfo>() { // from class: androidx.core.graphics.TypefaceCompatBaseImpl.1
            @Override // androidx.core.graphics.TypefaceCompatBaseImpl.StyleExtractor
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public int mo27166a(FontsContractCompat.FontInfo fontInfo) {
                return fontInfo.m27538e();
            }

            @Override // androidx.core.graphics.TypefaceCompatBaseImpl.StyleExtractor
            /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
            public boolean mo27167b(FontsContractCompat.FontInfo fontInfo) {
                return fontInfo.m27539f();
            }
        });
    }
}
