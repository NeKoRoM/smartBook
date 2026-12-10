package com.bytedance.sdk.component.utils;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Log;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: com.bytedance.sdk.component.utils.qO */
/* JADX INFO: loaded from: classes12.dex */
public final class C6133qO {
    private static String AlY;

    /* JADX INFO: renamed from: Sg */
    private static String f64634Sg;

    @SuppressLint({"StaticFieldLeak"})
    private static Context YFl;

    /* JADX INFO: renamed from: tN */
    private static Resources f64635tN;

    /* JADX INFO: renamed from: vc */
    private static boolean f64636vc;

    /* JADX INFO: renamed from: wN */
    private static boolean f64637wN;

    public static int AlY(Context context, String str) {
        try {
            return YFl(context, str, "drawable");
        } catch (Exception unused) {
            return 0;
        }
    }

    private static String AlY(Context context) {
        if (AlY == null) {
            AlY = context.getPackageName();
        }
        return AlY;
    }

    public static int DSW(Context context, String str) {
        return m57504Sg(context).getColor(qsH(context, str));
    }

    public static int NjR(Context context, String str) {
        return YFl(context, str, "anim");
    }

    /* JADX INFO: renamed from: Sg */
    public static int m57502Sg(Context context, String str) {
        return YFl(context, str, "string");
    }

    /* JADX INFO: renamed from: Sg */
    private static AssetManager m57503Sg(AssetManager assetManager, String str) {
        try {
            AssetManager assetManager2 = assetManager.getClass().getName().equals("android.content.res.BaiduAssetManager") ? (AssetManager) Class.forName("android.content.res.BaiduAssetManager").getConstructor(null).newInstance(null) : (AssetManager) AssetManager.class.newInstance();
            YFl(assetManager2, str);
            assetManager = assetManager2;
        } catch (Exception unused) {
            YFl(assetManager, str);
        }
        try {
            UZM.YFl(assetManager, "ensureStringBlocks", new Object[0]);
        } catch (Exception unused2) {
        }
        return assetManager;
    }

    /* JADX INFO: renamed from: Sg */
    public static Resources m57504Sg(Context context) {
        Resources resources = f64635tN;
        if (resources == null) {
            resources = null;
        }
        Context context2 = YFl;
        if (context2 != null) {
            resources = context2.getResources();
        }
        return resources == null ? context.getResources() : resources;
    }

    private static int YFl(Context context, String str, String str2) {
        int identifier = m57504Sg(context).getIdentifier(str, str2, AlY(context));
        if (identifier != 0) {
            return identifier;
        }
        if (f64637wN) {
            return context.getResources().getIdentifier(str, str2, AlY(context));
        }
        m57506tN(context);
        return m57504Sg(context).getIdentifier(str, str2, AlY(context));
    }

    public static String YFl(Context context, String str) {
        return m57504Sg(context).getString(m57502Sg(context, str));
    }

    public static void YFl(Context context) {
        YFl = context;
    }

    public static void YFl(String str) {
        AlY = str;
    }

    public static boolean YFl(AssetManager assetManager, String str) {
        Method methodYFl = UZM.YFl((Class<?>) AssetManager.class, "addAssetPath", (Class<?>[]) new Class[]{String.class});
        if (methodYFl == null) {
            methodYFl = UZM.YFl((Class<?>) AssetManager.class, "addAssetPath", (Class<?>[]) new Class[]{String.class});
        }
        if (methodYFl != null) {
            int i3 = 3;
            while (true) {
                int i4 = i3 - 1;
                if (i3 < 0) {
                    break;
                }
                try {
                    if (((Integer) methodYFl.invoke(assetManager, str)).intValue() != 0) {
                        return true;
                    }
                    i3 = i4;
                } catch (Exception unused) {
                }
            }
        }
        return false;
    }

    public static int qsH(Context context, String str) {
        return YFl(context, str, "color");
    }

    /* JADX INFO: renamed from: tN */
    public static Drawable m57505tN(Context context, String str) {
        try {
            return m57504Sg(context).getDrawable(AlY(context, str));
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: tN */
    public static synchronized void m57506tN(Context context) {
        try {
            if (TextUtils.isEmpty(f64634Sg)) {
                return;
            }
            Resources resources = context.getResources();
            f64635tN = new Resources(m57503Sg(resources.getAssets(), f64634Sg + "/apk/base-1.apk"), resources.getDisplayMetrics(), resources.getConfiguration());
            AlY = context.getPackageName();
            f64637wN = true;
        } catch (Throwable th) {
            Log.e("ResourceHelp", "makePluginResources failed", th);
        }
    }

    /* JADX INFO: renamed from: vc */
    public static int m57507vc(Context context, String str) {
        return YFl(context, str, TtmlNode.TAG_STYLE);
    }

    /* JADX INFO: renamed from: wN */
    public static int m57508wN(Context context, String str) {
        return YFl(context, str, "id");
    }
}
