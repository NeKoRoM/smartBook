package androidx.core.provider;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import androidx.collection.LruCache;
import androidx.collection.SimpleArrayMap;
import androidx.core.graphics.TypefaceCompat;
import androidx.core.util.Consumer;
import java.util.ArrayList;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes11.dex */
class FontRequestWorker {

    /* JADX INFO: renamed from: a */
    static final LruCache f35725a = new LruCache(16);

    /* JADX INFO: renamed from: b */
    private static final ExecutorService f35726b = RequestExecutor.m27540a("fonts-androidx", 10, 10000);

    /* JADX INFO: renamed from: c */
    static final Object f35727c = new Object();

    /* JADX INFO: renamed from: d */
    static final SimpleArrayMap f35728d = new SimpleArrayMap();

    /* JADX INFO: loaded from: classes9.dex */
    static final class TypefaceResult {

        /* JADX INFO: renamed from: a */
        final Typeface f35739a;

        /* JADX INFO: renamed from: b */
        final int f35740b;

        TypefaceResult(int i3) {
            this.f35739a = null;
            this.f35740b = i3;
        }

        TypefaceResult(Typeface typeface) {
            this.f35739a = typeface;
            this.f35740b = 0;
        }

        /* JADX INFO: renamed from: a */
        boolean m27527a() {
            return this.f35740b == 0;
        }
    }

    /* JADX INFO: renamed from: a */
    private static String m27518a(FontRequest fontRequest, int i3) {
        return fontRequest.m27514d() + "-" + i3;
    }

    /* JADX INFO: renamed from: b */
    private static int m27519b(FontsContractCompat.FontFamilyResult fontFamilyResult) {
        int i3 = 1;
        if (fontFamilyResult.m27533c() != 0) {
            return fontFamilyResult.m27533c() != 1 ? -3 : -2;
        }
        FontsContractCompat.FontInfo[] fontInfoArrM27532b = fontFamilyResult.m27532b();
        if (fontInfoArrM27532b != null && fontInfoArrM27532b.length != 0) {
            i3 = 0;
            for (FontsContractCompat.FontInfo fontInfo : fontInfoArrM27532b) {
                int iM27535b = fontInfo.m27535b();
                if (iM27535b != 0) {
                    if (iM27535b < 0) {
                        return -3;
                    }
                    return iM27535b;
                }
            }
        }
        return i3;
    }

    /* JADX INFO: renamed from: c */
    static TypefaceResult m27520c(String str, Context context, FontRequest fontRequest, int i3) {
        LruCache lruCache = f35725a;
        Typeface typeface = (Typeface) lruCache.get(str);
        if (typeface != null) {
            return new TypefaceResult(typeface);
        }
        try {
            FontsContractCompat.FontFamilyResult fontFamilyResultM27506e = FontProvider.m27506e(context, fontRequest, null);
            int iM27519b = m27519b(fontFamilyResultM27506e);
            if (iM27519b != 0) {
                return new TypefaceResult(iM27519b);
            }
            Typeface typefaceM27123b = TypefaceCompat.m27123b(context, null, fontFamilyResultM27506e.m27532b(), i3);
            if (typefaceM27123b == null) {
                return new TypefaceResult(-3);
            }
            lruCache.put(str, typefaceM27123b);
            return new TypefaceResult(typefaceM27123b);
        } catch (PackageManager.NameNotFoundException unused) {
            return new TypefaceResult(-1);
        }
    }

    /* JADX INFO: renamed from: d */
    static Typeface m27521d(final Context context, final FontRequest fontRequest, final int i3, Executor executor, final CallbackWithHandler callbackWithHandler) {
        final String strM27518a = m27518a(fontRequest, i3);
        Typeface typeface = (Typeface) f35725a.get(strM27518a);
        if (typeface != null) {
            callbackWithHandler.m27491b(new TypefaceResult(typeface));
            return typeface;
        }
        Consumer<TypefaceResult> consumer = new Consumer<TypefaceResult>() { // from class: androidx.core.provider.FontRequestWorker.2
            @Override // androidx.core.util.Consumer
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void accept(TypefaceResult typefaceResult) {
                if (typefaceResult == null) {
                    typefaceResult = new TypefaceResult(-3);
                }
                callbackWithHandler.m27491b(typefaceResult);
            }
        };
        synchronized (f35727c) {
            try {
                SimpleArrayMap simpleArrayMap = f35728d;
                ArrayList arrayList = (ArrayList) simpleArrayMap.get(strM27518a);
                if (arrayList != null) {
                    arrayList.add(consumer);
                    return null;
                }
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(consumer);
                simpleArrayMap.put(strM27518a, arrayList2);
                Callable<TypefaceResult> callable = new Callable<TypefaceResult>() { // from class: androidx.core.provider.FontRequestWorker.3
                    @Override // java.util.concurrent.Callable
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public TypefaceResult call() {
                        try {
                            return FontRequestWorker.m27520c(strM27518a, context, fontRequest, i3);
                        } catch (Throwable unused) {
                            return new TypefaceResult(-3);
                        }
                    }
                };
                if (executor == null) {
                    executor = f35726b;
                }
                RequestExecutor.m27541b(executor, callable, new Consumer<TypefaceResult>() { // from class: androidx.core.provider.FontRequestWorker.4
                    @Override // androidx.core.util.Consumer
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public void accept(TypefaceResult typefaceResult) {
                        synchronized (FontRequestWorker.f35727c) {
                            try {
                                SimpleArrayMap simpleArrayMap2 = FontRequestWorker.f35728d;
                                ArrayList arrayList3 = (ArrayList) simpleArrayMap2.get(strM27518a);
                                if (arrayList3 == null) {
                                    return;
                                }
                                simpleArrayMap2.remove(strM27518a);
                                for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                                    ((Consumer) arrayList3.get(i4)).accept(typefaceResult);
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }
                });
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    static Typeface m27522e(final Context context, final FontRequest fontRequest, CallbackWithHandler callbackWithHandler, final int i3, int i4) {
        final String strM27518a = m27518a(fontRequest, i3);
        Typeface typeface = (Typeface) f35725a.get(strM27518a);
        if (typeface != null) {
            callbackWithHandler.m27491b(new TypefaceResult(typeface));
            return typeface;
        }
        if (i4 == -1) {
            TypefaceResult typefaceResultM27520c = m27520c(strM27518a, context, fontRequest, i3);
            callbackWithHandler.m27491b(typefaceResultM27520c);
            return typefaceResultM27520c.f35739a;
        }
        try {
            TypefaceResult typefaceResult = (TypefaceResult) RequestExecutor.m27542c(f35726b, new Callable<TypefaceResult>() { // from class: androidx.core.provider.FontRequestWorker.1
                @Override // java.util.concurrent.Callable
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public TypefaceResult call() {
                    return FontRequestWorker.m27520c(strM27518a, context, fontRequest, i3);
                }
            }, i4);
            callbackWithHandler.m27491b(typefaceResult);
            return typefaceResult.f35739a;
        } catch (InterruptedException unused) {
            callbackWithHandler.m27491b(new TypefaceResult(-3));
            return null;
        }
    }
}
