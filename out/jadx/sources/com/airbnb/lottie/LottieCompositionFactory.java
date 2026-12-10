package com.airbnb.lottie;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.airbnb.lottie.model.LottieCompositionCache;
import com.airbnb.lottie.parser.LottieCompositionMoshiParser;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.airbnb.lottie.utils.Logger;
import com.airbnb.lottie.utils.Utils;
import com.unity3d.services.UnityAdsConstants;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import okio.BufferedSource;
import okio.Okio;

/* JADX INFO: loaded from: classes8.dex */
public class LottieCompositionFactory {

    /* JADX INFO: renamed from: a */
    private static final Map f50928a = new HashMap();

    /* JADX INFO: renamed from: b */
    private static final byte[] f50929b = {80, 75, 3, 4};

    /* JADX INFO: renamed from: A */
    private static boolean m43624A(Context context) {
        return (context.getResources().getConfiguration().uiMode & 48) == 32;
    }

    /* JADX INFO: renamed from: B */
    private static Boolean m43625B(BufferedSource bufferedSource) {
        try {
            BufferedSource bufferedSourcePeek = bufferedSource.peek();
            for (byte b3 : f50929b) {
                if (bufferedSourcePeek.readByte() != b3) {
                    return Boolean.FALSE;
                }
            }
            bufferedSourcePeek.close();
            return Boolean.TRUE;
        } catch (Exception e3) {
            Logger.m44308b("Failed to check zip file header", e3);
            return Boolean.FALSE;
        } catch (NoSuchMethodError unused) {
            return Boolean.FALSE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: C */
    public static /* synthetic */ void m43626C(String str, AtomicBoolean atomicBoolean, Throwable th) {
        f50928a.remove(str);
        atomicBoolean.set(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: D */
    public static /* synthetic */ LottieResult m43627D(LottieComposition lottieComposition) {
        return new LottieResult(lottieComposition);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: E */
    public static /* synthetic */ void m43628E(String str, AtomicBoolean atomicBoolean, LottieComposition lottieComposition) {
        f50928a.remove(str);
        atomicBoolean.set(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: H */
    public static /* synthetic */ LottieResult m43631H(WeakReference weakReference, Context context, int i3, String str) {
        Context context2 = (Context) weakReference.get();
        if (context2 != null) {
            context = context2;
        }
        return m43655v(context, i3, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: I */
    public static /* synthetic */ LottieResult m43632I(Context context, String str, String str2) {
        LottieResult lottieResultM44150c = C3826L.m43572d(context).m44150c(str, str2);
        if (str2 != null && lottieResultM44150c.m43773b() != null) {
            LottieCompositionCache.m43937b().m43939c(str2, (LottieComposition) lottieResultM44150c.m43773b());
        }
        return lottieResultM44150c;
    }

    /* JADX INFO: renamed from: J */
    private static String m43633J(Context context, int i3) {
        StringBuilder sb = new StringBuilder();
        sb.append("rawRes");
        sb.append(m43624A(context) ? "_night_" : "_day_");
        sb.append(i3);
        return sb.toString();
    }

    /* JADX INFO: renamed from: h */
    private static LottieTask m43641h(final String str, Callable callable) {
        final LottieComposition lottieCompositionM43938a = str == null ? null : LottieCompositionCache.m43937b().m43938a(str);
        if (lottieCompositionM43938a != null) {
            return new LottieTask(new Callable() { // from class: com.airbnb.lottie.h
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return LottieCompositionFactory.m43627D(lottieCompositionM43938a);
                }
            });
        }
        if (str != null) {
            Map map = f50928a;
            if (map.containsKey(str)) {
                return (LottieTask) map.get(str);
            }
        }
        LottieTask lottieTask = new LottieTask(callable);
        if (str != null) {
            final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            lottieTask.m43782d(new LottieListener() { // from class: com.airbnb.lottie.i
                @Override // com.airbnb.lottie.LottieListener
                public final void onResult(Object obj) {
                    LottieCompositionFactory.m43628E(str, atomicBoolean, (LottieComposition) obj);
                }
            });
            lottieTask.m43781c(new LottieListener() { // from class: com.airbnb.lottie.j
                @Override // com.airbnb.lottie.LottieListener
                public final void onResult(Object obj) {
                    LottieCompositionFactory.m43626C(str, atomicBoolean, (Throwable) obj);
                }
            });
            if (!atomicBoolean.get()) {
                f50928a.put(str, lottieTask);
            }
        }
        return lottieTask;
    }

    /* JADX INFO: renamed from: i */
    private static LottieImageAsset m43642i(LottieComposition lottieComposition, String str) {
        for (LottieImageAsset lottieImageAsset : lottieComposition.m43610j().values()) {
            if (lottieImageAsset.m43762b().equals(str)) {
                return lottieImageAsset;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: j */
    public static LottieTask m43643j(Context context, String str) {
        return m43644k(context, str, "asset_" + str);
    }

    /* JADX INFO: renamed from: k */
    public static LottieTask m43644k(Context context, final String str, final String str2) {
        final Context applicationContext = context.getApplicationContext();
        return m43641h(str2, new Callable() { // from class: com.airbnb.lottie.g
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return LottieCompositionFactory.m43646m(applicationContext, str, str2);
            }
        });
    }

    /* JADX INFO: renamed from: l */
    public static LottieResult m43645l(Context context, String str) {
        return m43646m(context, str, "asset_" + str);
    }

    /* JADX INFO: renamed from: m */
    public static LottieResult m43646m(Context context, String str, String str2) {
        try {
            if (!str.endsWith(".zip") && !str.endsWith(".lottie")) {
                return m43648o(context.getAssets().open(str), str2);
            }
            return m43658y(new ZipInputStream(context.getAssets().open(str)), str2);
        } catch (IOException e3) {
            return new LottieResult((Throwable) e3);
        }
    }

    /* JADX INFO: renamed from: n */
    public static LottieTask m43647n(final InputStream inputStream, final String str) {
        return m43641h(str, new Callable() { // from class: com.airbnb.lottie.f
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return LottieCompositionFactory.m43648o(inputStream, str);
            }
        });
    }

    /* JADX INFO: renamed from: o */
    public static LottieResult m43648o(InputStream inputStream, String str) {
        return m43649p(inputStream, str, true);
    }

    /* JADX INFO: renamed from: p */
    private static LottieResult m43649p(InputStream inputStream, String str, boolean z2) {
        try {
            return m43650q(JsonReader.m44240m(Okio.buffer(Okio.source(inputStream))), str);
        } finally {
            if (z2) {
                Utils.m44348c(inputStream);
            }
        }
    }

    /* JADX INFO: renamed from: q */
    public static LottieResult m43650q(JsonReader jsonReader, String str) {
        return m43651r(jsonReader, str, true);
    }

    /* JADX INFO: renamed from: r */
    private static LottieResult m43651r(JsonReader jsonReader, String str, boolean z2) {
        try {
            LottieComposition lottieCompositionM44217a = LottieCompositionMoshiParser.m44217a(jsonReader);
            if (str != null) {
                LottieCompositionCache.m43937b().m43939c(str, lottieCompositionM44217a);
            }
            return new LottieResult(lottieCompositionM44217a);
        } catch (Exception e3) {
            return new LottieResult((Throwable) e3);
        } finally {
            if (z2) {
                Utils.m44348c(jsonReader);
            }
        }
    }

    /* JADX INFO: renamed from: s */
    public static LottieTask m43652s(Context context, int i3) {
        return m43653t(context, i3, m43633J(context, i3));
    }

    /* JADX INFO: renamed from: t */
    public static LottieTask m43653t(Context context, final int i3, final String str) {
        final WeakReference weakReference = new WeakReference(context);
        final Context applicationContext = context.getApplicationContext();
        return m43641h(str, new Callable() { // from class: com.airbnb.lottie.k
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return LottieCompositionFactory.m43631H(weakReference, applicationContext, i3, str);
            }
        });
    }

    /* JADX INFO: renamed from: u */
    public static LottieResult m43654u(Context context, int i3) {
        return m43655v(context, i3, m43633J(context, i3));
    }

    /* JADX INFO: renamed from: v */
    public static LottieResult m43655v(Context context, int i3, String str) {
        try {
            BufferedSource bufferedSourceBuffer = Okio.buffer(Okio.source(context.getResources().openRawResource(i3)));
            return m43625B(bufferedSourceBuffer).booleanValue() ? m43658y(new ZipInputStream(bufferedSourceBuffer.inputStream()), str) : m43648o(bufferedSourceBuffer.inputStream(), str);
        } catch (Resources.NotFoundException e3) {
            return new LottieResult((Throwable) e3);
        }
    }

    /* JADX INFO: renamed from: w */
    public static LottieTask m43656w(Context context, String str) {
        return m43657x(context, str, "url_" + str);
    }

    /* JADX INFO: renamed from: x */
    public static LottieTask m43657x(final Context context, final String str, final String str2) {
        return m43641h(str2, new Callable() { // from class: com.airbnb.lottie.e
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return LottieCompositionFactory.m43632I(context, str, str2);
            }
        });
    }

    /* JADX INFO: renamed from: y */
    public static LottieResult m43658y(ZipInputStream zipInputStream, String str) {
        try {
            return m43659z(zipInputStream, str);
        } finally {
            Utils.m44348c(zipInputStream);
        }
    }

    /* JADX INFO: renamed from: z */
    private static LottieResult m43659z(ZipInputStream zipInputStream, String str) {
        HashMap map = new HashMap();
        try {
            ZipEntry nextEntry = zipInputStream.getNextEntry();
            LottieComposition lottieComposition = null;
            while (nextEntry != null) {
                String name = nextEntry.getName();
                if (name.contains("__MACOSX")) {
                    zipInputStream.closeEntry();
                } else if (nextEntry.getName().equalsIgnoreCase("manifest.json")) {
                    zipInputStream.closeEntry();
                } else if (nextEntry.getName().contains(".json")) {
                    lottieComposition = (LottieComposition) m43651r(JsonReader.m44240m(Okio.buffer(Okio.source(zipInputStream))), null, false).m43773b();
                } else if (name.contains(".png") || name.contains(".webp") || name.contains(".jpg") || name.contains(".jpeg")) {
                    String[] strArrSplit = name.split(UnityAdsConstants.DefaultUrls.AD_ASSET_PATH);
                    map.put(strArrSplit[strArrSplit.length - 1], BitmapFactory.decodeStream(zipInputStream));
                } else {
                    zipInputStream.closeEntry();
                }
                nextEntry = zipInputStream.getNextEntry();
            }
            if (lottieComposition == null) {
                return new LottieResult((Throwable) new IllegalArgumentException("Unable to parse composition"));
            }
            for (Map.Entry entry : map.entrySet()) {
                LottieImageAsset lottieImageAssetM43642i = m43642i(lottieComposition, (String) entry.getKey());
                if (lottieImageAssetM43642i != null) {
                    lottieImageAssetM43642i.m43766f(Utils.m44357l((Bitmap) entry.getValue(), lottieImageAssetM43642i.m43765e(), lottieImageAssetM43642i.m43763c()));
                }
            }
            for (Map.Entry entry2 : lottieComposition.m43610j().entrySet()) {
                if (((LottieImageAsset) entry2.getValue()).m43761a() == null) {
                    return new LottieResult((Throwable) new IllegalStateException("There is no image for " + ((LottieImageAsset) entry2.getValue()).m43762b()));
                }
            }
            if (str != null) {
                LottieCompositionCache.m43937b().m43939c(str, lottieComposition);
            }
            return new LottieResult(lottieComposition);
        } catch (IOException e3) {
            return new LottieResult((Throwable) e3);
        }
    }
}
