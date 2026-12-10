package com.bytedance.adsdk.p085Sg;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Typeface;
import android.util.Base64;
import android.util.JsonReader;
import com.bytedance.adsdk.p085Sg.p088tN.C5755tN;
import com.bytedance.adsdk.p085Sg.p088tN.C5766wN;
import com.bytedance.adsdk.p085Sg.p091vc.C5770vc;
import com.bytedance.adsdk.p085Sg.p092wN.VOe;
import com.bytedance.component.sdk.annotation.RawRes;
import com.bytedance.component.sdk.annotation.WorkerThread;
import com.unity3d.services.UnityAdsConstants;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

/* JADX INFO: loaded from: classes9.dex */
public class qsH {
    private static final Map<String, C5678GA<DSW>> YFl = new HashMap();

    /* JADX INFO: renamed from: Sg */
    private static final Set<Object> f63159Sg = new HashSet();

    /* JADX INFO: renamed from: tN */
    private static final byte[] f63160tN = {80, 75, 3, 4};

    /* JADX INFO: renamed from: Sg */
    public static C5678GA<DSW> m56266Sg(Context context, String str) {
        return m56267Sg(context, str, "asset_".concat(String.valueOf(str)));
    }

    /* JADX INFO: renamed from: Sg */
    public static C5678GA<DSW> m56267Sg(Context context, final String str, final String str2) {
        final Context applicationContext = context.getApplicationContext();
        return YFl(str2, new Callable<YoT<DSW>>() { // from class: com.bytedance.adsdk.Sg.qsH.4
            @Override // java.util.concurrent.Callable
            /* JADX INFO: renamed from: YFl, reason: merged with bridge method [inline-methods] */
            public YoT<DSW> call() throws Exception {
                return qsH.m56274tN(applicationContext, str, str2);
            }
        });
    }

    @WorkerThread
    /* JADX INFO: renamed from: Sg */
    public static YoT<DSW> m56268Sg(Context context, @RawRes int i3) {
        return m56269Sg(context, i3, m56275tN(context, i3));
    }

    @WorkerThread
    /* JADX INFO: renamed from: Sg */
    public static YoT<DSW> m56269Sg(Context context, @RawRes int i3, String str) {
        try {
            return m56271Sg(context.getResources().openRawResource(i3), m56275tN(context, i3));
        } catch (Resources.NotFoundException e3) {
            return new YoT<>((Throwable) e3);
        }
    }

    @WorkerThread
    /* JADX INFO: renamed from: Sg */
    private static YoT<DSW> m56270Sg(Context context, ZipInputStream zipInputStream, String str) {
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        try {
            ZipEntry nextEntry = zipInputStream.getNextEntry();
            DSW dswYFl = null;
            while (nextEntry != null) {
                String name = nextEntry.getName();
                if (name.contains("__MACOSX")) {
                    zipInputStream.closeEntry();
                } else if (nextEntry.getName().equalsIgnoreCase("manifest.json")) {
                    zipInputStream.closeEntry();
                } else if (nextEntry.getName().endsWith(".json")) {
                    dswYFl = YFl(new JsonReader(new InputStreamReader(zipInputStream)), (String) null, false).YFl();
                } else if (name.endsWith(".png") || name.endsWith(".webp") || name.endsWith(".jpg") || name.endsWith(".jpeg")) {
                    if (name.contains("../")) {
                        zipInputStream.closeEntry();
                        nextEntry = zipInputStream.getNextEntry();
                    } else {
                        String[] strArrSplit = name.split(UnityAdsConstants.DefaultUrls.AD_ASSET_PATH);
                        map.put(strArrSplit[strArrSplit.length - 1], BitmapFactory.decodeStream(zipInputStream));
                    }
                } else if (!name.endsWith(".ttf") && !name.endsWith(".otf")) {
                    zipInputStream.closeEntry();
                } else if (name.contains("../")) {
                    zipInputStream.closeEntry();
                    nextEntry = zipInputStream.getNextEntry();
                } else {
                    String[] strArrSplit2 = name.split(UnityAdsConstants.DefaultUrls.AD_ASSET_PATH);
                    String str2 = strArrSplit2[strArrSplit2.length - 1];
                    String str3 = str2.split("\\.")[0];
                    File file = new File(context.getCacheDir(), str2);
                    new FileOutputStream(file);
                    try {
                        FileOutputStream fileOutputStream = new FileOutputStream(file);
                        try {
                            byte[] bArr = new byte[4096];
                            while (true) {
                                int i3 = zipInputStream.read(bArr);
                                if (i3 == -1) {
                                    break;
                                }
                                fileOutputStream.write(bArr, 0, i3);
                            }
                            fileOutputStream.flush();
                            fileOutputStream.close();
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                try {
                                    fileOutputStream.close();
                                } catch (Throwable th3) {
                                    th.addSuppressed(th3);
                                }
                                throw th2;
                            }
                        }
                    } catch (Throwable unused) {
                    }
                    Typeface typefaceCreateFromFile = Typeface.createFromFile(file);
                    if (!file.delete()) {
                        file.getAbsolutePath();
                    }
                    map2.put(str3, typefaceCreateFromFile);
                }
                nextEntry = zipInputStream.getNextEntry();
            }
            if (dswYFl == null) {
                return new YoT<>((Throwable) new IllegalArgumentException("Unable to parse composition"));
            }
            for (Map.Entry entry : map.entrySet()) {
                C5725nc c5725ncYFl = YFl(dswYFl, (String) entry.getKey());
                if (c5725ncYFl != null) {
                    c5725ncYFl.YFl(C5770vc.YFl((Bitmap) entry.getValue(), c5725ncYFl.YFl(), c5725ncYFl.m56258Sg()));
                }
            }
            for (Map.Entry entry2 : map2.entrySet()) {
                boolean z2 = false;
                for (C5755tN c5755tN : dswYFl.m56142EH().values()) {
                    if (c5755tN.YFl().equals(entry2.getKey())) {
                        c5755tN.YFl((Typeface) entry2.getValue());
                        z2 = true;
                    }
                }
                if (!z2) {
                }
            }
            if (map.isEmpty()) {
                Iterator<Map.Entry<String, C5725nc>> it = dswYFl.rkt().entrySet().iterator();
                while (it.hasNext()) {
                    C5725nc value = it.next().getValue();
                    if (value == null) {
                        return null;
                    }
                    String strQsH = value.qsH();
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inScaled = true;
                    options.inDensity = 160;
                    if (strQsH.startsWith("data:") && strQsH.indexOf("base64,") > 0) {
                        try {
                            byte[] bArrDecode = Base64.decode(strQsH.substring(strQsH.indexOf(44) + 1), 0);
                            value.YFl(BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length, options));
                        } catch (IllegalArgumentException unused2) {
                            return null;
                        }
                    }
                }
            }
            for (Map.Entry<String, C5725nc> entry3 : dswYFl.rkt().entrySet()) {
                if (entry3.getValue().m56259nc() == null) {
                    return new YoT<>((Throwable) new IllegalStateException("There is no image for " + entry3.getValue().qsH()));
                }
            }
            if (str != null) {
                C5766wN.YFl().YFl(str, dswYFl);
            }
            return new YoT<>(dswYFl);
        } catch (IOException e3) {
            return new YoT<>((Throwable) e3);
        }
    }

    @WorkerThread
    /* JADX INFO: renamed from: Sg */
    public static YoT<DSW> m56271Sg(InputStream inputStream, String str) {
        return YFl(inputStream, str, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Sg */
    public static void m56272Sg(boolean z2) {
        ArrayList arrayList = new ArrayList(f63159Sg);
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            arrayList.get(i3);
        }
    }

    public static C5678GA<DSW> YFl(Context context, @RawRes int i3) {
        return YFl(context, i3, m56275tN(context, i3));
    }

    public static C5678GA<DSW> YFl(Context context, @RawRes final int i3, final String str) {
        final WeakReference weakReference = new WeakReference(context);
        final Context applicationContext = context.getApplicationContext();
        return YFl(str, new Callable<YoT<DSW>>() { // from class: com.bytedance.adsdk.Sg.qsH.5
            @Override // java.util.concurrent.Callable
            /* JADX INFO: renamed from: YFl, reason: merged with bridge method [inline-methods] */
            public YoT<DSW> call() throws Exception {
                Context context2 = (Context) weakReference.get();
                if (context2 == null) {
                    context2 = applicationContext;
                }
                return qsH.m56269Sg(context2, i3, str);
            }
        });
    }

    public static C5678GA<DSW> YFl(Context context, String str) {
        return YFl(context, str, "url_".concat(String.valueOf(str)));
    }

    public static C5678GA<DSW> YFl(final Context context, final String str, final String str2) {
        return YFl(str2, new Callable<YoT<DSW>>() { // from class: com.bytedance.adsdk.Sg.qsH.1
            @Override // java.util.concurrent.Callable
            /* JADX INFO: renamed from: YFl, reason: merged with bridge method [inline-methods] */
            public YoT<DSW> call() throws Exception {
                YoT<DSW> yoTYFl = C5772wN.YFl(context).YFl(context, str, str2);
                if (str2 != null && yoTYFl.YFl() != null) {
                    C5766wN.YFl().YFl(str2, yoTYFl.YFl());
                }
                return yoTYFl;
            }
        });
    }

    public static C5678GA<DSW> YFl(final InputStream inputStream, final String str) {
        return YFl(str, new Callable<YoT<DSW>>() { // from class: com.bytedance.adsdk.Sg.qsH.6
            @Override // java.util.concurrent.Callable
            /* JADX INFO: renamed from: YFl, reason: merged with bridge method [inline-methods] */
            public YoT<DSW> call() throws Exception {
                return qsH.m56271Sg(inputStream, str);
            }
        });
    }

    private static C5678GA<DSW> YFl(final String str, Callable<YoT<DSW>> callable) {
        final DSW dswYFl = str == null ? null : C5766wN.YFl().YFl(str);
        if (dswYFl != null) {
            return new C5678GA<>(new Callable<YoT<DSW>>() { // from class: com.bytedance.adsdk.Sg.qsH.7
                @Override // java.util.concurrent.Callable
                /* JADX INFO: renamed from: YFl, reason: merged with bridge method [inline-methods] */
                public YoT<DSW> call() throws Exception {
                    return new YoT<>(dswYFl);
                }
            });
        }
        if (str != null) {
            Map<String, C5678GA<DSW>> map = YFl;
            if (map.containsKey(str)) {
                return map.get(str);
            }
        }
        C5678GA<DSW> c5678ga = new C5678GA<>(callable);
        if (str != null) {
            final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            c5678ga.YFl(new InterfaceC5723eT<DSW>() { // from class: com.bytedance.adsdk.Sg.qsH.2
                @Override // com.bytedance.adsdk.p085Sg.InterfaceC5723eT
                public void YFl(DSW dsw) {
                    qsH.YFl.remove(str);
                    atomicBoolean.set(true);
                    if (qsH.YFl.size() == 0) {
                        qsH.m56272Sg(true);
                    }
                }
            });
            c5678ga.m56165tN(new InterfaceC5723eT<Throwable>() { // from class: com.bytedance.adsdk.Sg.qsH.3
                @Override // com.bytedance.adsdk.p085Sg.InterfaceC5723eT
                public void YFl(Throwable th) {
                    qsH.YFl.remove(str);
                    atomicBoolean.set(true);
                    if (qsH.YFl.size() == 0) {
                        qsH.m56272Sg(true);
                    }
                }
            });
            if (!atomicBoolean.get()) {
                Map<String, C5678GA<DSW>> map2 = YFl;
                map2.put(str, c5678ga);
                if (map2.size() == 1) {
                    m56272Sg(false);
                }
            }
        }
        return c5678ga;
    }

    @WorkerThread
    public static YoT<DSW> YFl(Context context, ZipInputStream zipInputStream, String str) {
        try {
            return m56270Sg(context, zipInputStream, str);
        } finally {
            C5770vc.YFl(zipInputStream);
        }
    }

    @WorkerThread
    public static YoT<DSW> YFl(JsonReader jsonReader, String str) {
        return YFl(jsonReader, str, true);
    }

    private static YoT<DSW> YFl(JsonReader jsonReader, String str, boolean z2) {
        try {
            DSW dswYFl = VOe.YFl(jsonReader);
            C5766wN.YFl().YFl(str, dswYFl);
            return new YoT<>(dswYFl);
        } catch (Exception e3) {
            return new YoT<>((Throwable) e3);
        } finally {
            if (z2) {
                YFl(jsonReader);
            }
        }
    }

    @WorkerThread
    private static YoT<DSW> YFl(InputStream inputStream, String str, boolean z2) {
        try {
            return YFl(new JsonReader(new InputStreamReader(inputStream)), str);
        } finally {
            if (z2) {
                C5770vc.YFl(inputStream);
            }
        }
    }

    private static C5725nc YFl(DSW dsw, String str) {
        for (C5725nc c5725nc : dsw.rkt().values()) {
            if (c5725nc.qsH().equals(str)) {
                return c5725nc;
            }
        }
        return null;
    }

    public static void YFl(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException e3) {
                throw e3;
            } catch (Exception unused) {
            }
        }
    }

    private static boolean YFl(Context context) {
        return (context.getResources().getConfiguration().uiMode & 48) == 32;
    }

    @WorkerThread
    /* JADX INFO: renamed from: tN */
    public static YoT<DSW> m56273tN(Context context, String str) {
        return m56274tN(context, str, "asset_".concat(String.valueOf(str)));
    }

    @WorkerThread
    /* JADX INFO: renamed from: tN */
    public static YoT<DSW> m56274tN(Context context, String str, String str2) {
        try {
            if (!str.endsWith(".zip") && !str.endsWith(".lottie")) {
                return m56271Sg(context.getAssets().open(str), str2);
            }
            return YFl(context, new ZipInputStream(context.getAssets().open(str)), str2);
        } catch (IOException e3) {
            return new YoT<>((Throwable) e3);
        }
    }

    /* JADX INFO: renamed from: tN */
    private static String m56275tN(Context context, @RawRes int i3) {
        StringBuilder sb = new StringBuilder("rawRes");
        sb.append(YFl(context) ? "_night_" : "_day_");
        sb.append(i3);
        return sb.toString();
    }
}
