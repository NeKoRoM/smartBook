package androidx.core.graphics;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.Build;
import android.os.CancellationSignal;
import android.os.Handler;
import androidx.annotation.RestrictTo;
import androidx.collection.LruCache;
import androidx.core.content.res.FontResourcesParserCompat;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.provider.FontsContractCompat;

/* JADX INFO: loaded from: classes5.dex */
public class TypefaceCompat {

    /* JADX INFO: renamed from: a */
    private static final TypefaceCompatBaseImpl f35500a;

    /* JADX INFO: renamed from: b */
    private static final LruCache f35501b;

    /* JADX INFO: loaded from: classes14.dex */
    @RestrictTo
    public static class ResourcesCallbackAdapter extends FontsContractCompat.FontRequestCallback {

        /* JADX INFO: renamed from: a */
        private ResourcesCompat.FontCallback f35502a;

        public ResourcesCallbackAdapter(ResourcesCompat.FontCallback fontCallback) {
            this.f35502a = fontCallback;
        }

        @Override // androidx.core.provider.FontsContractCompat.FontRequestCallback
        /* JADX INFO: renamed from: a */
        public void mo27129a(int i3) {
            ResourcesCompat.FontCallback fontCallback = this.f35502a;
            if (fontCallback != null) {
                fontCallback.m27031f(i3);
            }
        }

        @Override // androidx.core.provider.FontsContractCompat.FontRequestCallback
        /* JADX INFO: renamed from: b */
        public void mo27130b(Typeface typeface) {
            ResourcesCompat.FontCallback fontCallback = this.f35502a;
            if (fontCallback != null) {
                fontCallback.m27032g(typeface);
            }
        }
    }

    static {
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 29) {
            f35500a = new TypefaceCompatApi29Impl();
        } else if (i3 >= 28) {
            f35500a = new TypefaceCompatApi28Impl();
        } else if (i3 >= 26) {
            f35500a = new TypefaceCompatApi26Impl();
        } else if (i3 < 24 || !TypefaceCompatApi24Impl.m27140m()) {
            f35500a = new TypefaceCompatApi21Impl();
        } else {
            f35500a = new TypefaceCompatApi24Impl();
        }
        f35501b = new LruCache(16);
    }

    /* JADX INFO: renamed from: a */
    public static Typeface m27122a(Context context, Typeface typeface, int i3) {
        if (context != null) {
            return Typeface.create(typeface, i3);
        }
        throw new IllegalArgumentException("Context cannot be null");
    }

    /* JADX INFO: renamed from: b */
    public static Typeface m27123b(Context context, CancellationSignal cancellationSignal, FontsContractCompat.FontInfo[] fontInfoArr, int i3) {
        return f35500a.mo27137c(context, cancellationSignal, fontInfoArr, i3);
    }

    /* JADX INFO: renamed from: c */
    public static Typeface m27124c(Context context, FontResourcesParserCompat.FamilyResourceEntry familyResourceEntry, Resources resources, int i3, String str, int i4, int i5, ResourcesCompat.FontCallback fontCallback, Handler handler, boolean z2) {
        Typeface typefaceMo27136b;
        if (familyResourceEntry instanceof FontResourcesParserCompat.ProviderResourceEntry) {
            FontResourcesParserCompat.ProviderResourceEntry providerResourceEntry = (FontResourcesParserCompat.ProviderResourceEntry) familyResourceEntry;
            Typeface typefaceM27128g = m27128g(providerResourceEntry.m26999c());
            if (typefaceM27128g != null) {
                if (fontCallback != null) {
                    fontCallback.m27034d(typefaceM27128g, handler);
                }
                return typefaceM27128g;
            }
            typefaceMo27136b = FontsContractCompat.m27530c(context, providerResourceEntry.m26998b(), i5, !z2 ? fontCallback != null : providerResourceEntry.m26997a() != 0, z2 ? providerResourceEntry.m27000d() : -1, ResourcesCompat.FontCallback.m27030e(handler), new ResourcesCallbackAdapter(fontCallback));
        } else {
            typefaceMo27136b = f35500a.mo27136b(context, (FontResourcesParserCompat.FontFamilyFilesResourceEntry) familyResourceEntry, resources, i5);
            if (fontCallback != null) {
                if (typefaceMo27136b != null) {
                    fontCallback.m27034d(typefaceMo27136b, handler);
                } else {
                    fontCallback.m27033c(-3, handler);
                }
            }
        }
        if (typefaceMo27136b != null) {
            f35501b.put(m27126e(resources, i3, str, i4, i5), typefaceMo27136b);
        }
        return typefaceMo27136b;
    }

    /* JADX INFO: renamed from: d */
    public static Typeface m27125d(Context context, Resources resources, int i3, String str, int i4, int i5) {
        Typeface typefaceMo27149e = f35500a.mo27149e(context, resources, i3, str, i5);
        if (typefaceMo27149e != null) {
            f35501b.put(m27126e(resources, i3, str, i4, i5), typefaceMo27149e);
        }
        return typefaceMo27149e;
    }

    /* JADX INFO: renamed from: e */
    private static String m27126e(Resources resources, int i3, String str, int i4, int i5) {
        return resources.getResourcePackageName(i3) + '-' + str + '-' + i4 + '-' + i3 + '-' + i5;
    }

    /* JADX INFO: renamed from: f */
    public static Typeface m27127f(Resources resources, int i3, String str, int i4, int i5) {
        return (Typeface) f35501b.get(m27126e(resources, i3, str, i4, i5));
    }

    /* JADX INFO: renamed from: g */
    private static Typeface m27128g(String str) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        Typeface typefaceCreate = Typeface.create(str, 0);
        Typeface typefaceCreate2 = Typeface.create(Typeface.DEFAULT, 0);
        if (typefaceCreate == null || typefaceCreate.equals(typefaceCreate2)) {
            return null;
        }
        return typefaceCreate;
    }
}
