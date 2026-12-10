package com.json.mediationsdk;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.json.C13315b7;
import com.json.C13582i9;
import com.json.C13627ji;
import com.json.C13657kb;
import com.json.InterfaceC14169v7;
import com.json.environment.ContextProvider;
import com.json.environment.thread.IronSourceThreadManager;
import com.json.mediationsdk.logger.IronLog;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.kursx.smartbook.p211db.model.Word;
import java.util.Date;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.mediationsdk.l */
/* JADX INFO: loaded from: classes3.dex */
public class C13775l {

    /* JADX INFO: renamed from: a */
    public static final String f101742a = "BANNER";

    /* JADX INFO: renamed from: b */
    public static final String f101743b = "LARGE";

    /* JADX INFO: renamed from: c */
    public static final String f101744c = "RECTANGLE";

    /* JADX INFO: renamed from: d */
    public static final String f101745d = "LEADERBOARD";

    /* JADX INFO: renamed from: e */
    public static final String f101746e = "SMART";

    /* JADX INFO: renamed from: f */
    public static final String f101747f = "CUSTOM";

    /* JADX INFO: renamed from: g */
    public static final String f101748g = "MEDIUM_RECTANGLE";

    /* JADX INFO: renamed from: h */
    public static final String f101749h = "bannerAdSize";

    /* JADX INFO: renamed from: i */
    public static final int f101750i = 0;

    /* JADX INFO: renamed from: j */
    public static final int f101751j = 1;

    /* JADX INFO: renamed from: k */
    public static final int f101752k = 2;

    /* JADX INFO: renamed from: l */
    public static final int f101753l = 3;

    /* JADX INFO: renamed from: m */
    public static final int f101754m = 4;

    /* JADX INFO: renamed from: n */
    public static final int f101755n = 5;

    /* JADX INFO: renamed from: o */
    public static final int f101756o = 6;

    /* JADX INFO: renamed from: p */
    public static final int f101757p = -1;

    /* JADX INFO: renamed from: q */
    public static final String f101758q = "Adaptive=true";

    /* JADX INFO: renamed from: com.ironsource.mediationsdk.l$a */
    interface a {
        /* JADX INFO: renamed from: a */
        void m96482a(Map<String, Object> map, List<String> list, StringBuilder sb);
    }

    /* JADX INFO: renamed from: com.ironsource.mediationsdk.l$b */
    interface b {
        /* JADX INFO: renamed from: a */
        void mo96483a();

        /* JADX INFO: renamed from: a */
        void mo96484a(String str);
    }

    /* JADX INFO: renamed from: a */
    public static int m96462a(int i3) {
        int i4 = -1;
        for (AbstractAdapter abstractAdapter : C13747c.m96225b().m96234a().values()) {
            try {
                int adaptiveHeight = abstractAdapter.getAdaptiveHeight(i3);
                if (adaptiveHeight > i4) {
                    i4 = adaptiveHeight;
                }
            } catch (Throwable th) {
                C13582i9.m95343d().m95345a(th);
                IronLog.INTERNAL.error("exception while calling getAdaptiveHeight for adapter - " + abstractAdapter.getProviderName());
            }
        }
        return i4;
    }

    /* JADX INFO: renamed from: a */
    static long m96463a(long j3, long j4) {
        return j4 - (new Date().getTime() - j3);
    }

    /* JADX INFO: renamed from: a */
    public static ISBannerSize m96464a() {
        return new ISBannerSize(f101745d, 728, 90);
    }

    /* JADX INFO: renamed from: a */
    public static ISBannerSize m96465a(String str, int i3, int i4) {
        return new ISBannerSize(str, i3, i4);
    }

    /* JADX INFO: renamed from: a */
    public static String m96466a(ISBannerSize iSBannerSize) {
        return "Adaptive=true, size: " + iSBannerSize.containerParams.getWidth() + "x" + iSBannerSize.containerParams.getHeight() + "; fallback: " + iSBannerSize.getDescription() + ", size: " + iSBannerSize.getWidth() + "x" + iSBannerSize.getHeight() + Word.TAGS_SPLITTER;
    }

    /* JADX INFO: renamed from: a */
    private static void m96467a(int i3, int i4) {
        try {
            JSONObject jSONObject = new JSONObject();
            if (i4 == -1) {
                jSONObject.put("errorCode", 2);
                jSONObject.put("reason", "No networks found supporting adaptive banners");
            } else {
                jSONObject.put(IronSourceConstants.EVENTS_EXT1, "w:" + i3 + ",h:" + i4);
            }
            C13627ji.m95518i().mo94818a(new C13657kb(IronSourceConstants.BN_GET_MAXIMAL_ADAPTIVE_HEIGHT, jSONObject));
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            IronLog.INTERNAL.error(e3.toString());
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m96468a(IronSourceBannerLayout ironSourceBannerLayout) {
        if (ironSourceBannerLayout != null) {
            ironSourceBannerLayout.m96172a();
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m96469a(IronSourceBannerLayout ironSourceBannerLayout, View view, Context context, ISBannerSize iSBannerSize) {
        int iDpToPixels = AdapterUtils.dpToPixels(context, iSBannerSize.containerParams.getWidth());
        int iDpToPixels2 = AdapterUtils.dpToPixels(context, iSBannerSize.containerParams.getHeight());
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(iDpToPixels, iDpToPixels2);
        RelativeLayout relativeLayout = new RelativeLayout(context);
        relativeLayout.setLayoutParams(layoutParams);
        relativeLayout.setGravity(17);
        relativeLayout.addView(view, 0);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) ironSourceBannerLayout.getLayoutParams();
        if (layoutParams2 == null) {
            layoutParams2 = new FrameLayout.LayoutParams(iDpToPixels, iDpToPixels2);
        }
        layoutParams2.height = iDpToPixels2;
        layoutParams2.width = iDpToPixels;
        layoutParams2.gravity = 17;
        ironSourceBannerLayout.setLayoutParams(layoutParams2);
        IronLog.INTERNAL.verbose("containerParams height - " + iSBannerSize.containerParams.getHeight() + " width - " + iSBannerSize.containerParams.getWidth());
        ironSourceBannerLayout.addView(relativeLayout, 0, layoutParams2);
    }

    /* JADX INFO: renamed from: a */
    public static void m96470a(IronSourceBannerLayout ironSourceBannerLayout, View view, FrameLayout.LayoutParams layoutParams) {
        m96471a(ironSourceBannerLayout, view, layoutParams, (InterfaceC14169v7) null);
    }

    /* JADX INFO: renamed from: a */
    public static void m96471a(final IronSourceBannerLayout ironSourceBannerLayout, final View view, final FrameLayout.LayoutParams layoutParams, final InterfaceC14169v7 interfaceC14169v7) {
        if (ironSourceBannerLayout == null || view == null || layoutParams == null) {
            return;
        }
        final Context applicationContext = ContextProvider.getInstance().getApplicationContext();
        final ISBannerSize size = ironSourceBannerLayout.getSize();
        IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new Runnable() { // from class: com.ironsource.mediationsdk.a0
            @Override // java.lang.Runnable
            public final void run() {
                C13775l.m96472a(ironSourceBannerLayout, view, size, applicationContext, layoutParams, interfaceC14169v7);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m96472a(IronSourceBannerLayout ironSourceBannerLayout, View view, ISBannerSize iSBannerSize, Context context, FrameLayout.LayoutParams layoutParams, InterfaceC14169v7 interfaceC14169v7) {
        try {
            ironSourceBannerLayout.removeAllViews();
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(view);
            }
            if (iSBannerSize != null) {
                if (iSBannerSize.isAdaptive()) {
                    m96469a(ironSourceBannerLayout, view, context, iSBannerSize);
                } else {
                    ironSourceBannerLayout.addView(view, 0, layoutParams);
                }
            }
            if (interfaceC14169v7 != null) {
                interfaceC14169v7.mo96890a();
            }
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            IronLog.INTERNAL.error("Error while binding a banner - " + Log.getStackTraceString(e3));
        }
    }

    /* JADX INFO: renamed from: a */
    static void m96473a(IronSourceBannerLayout ironSourceBannerLayout, C13315b7 c13315b7, b bVar) {
        String str;
        if (m96481c(ironSourceBannerLayout)) {
            str = null;
        } else {
            str = String.format("can't load banner - %s", ironSourceBannerLayout == null ? "banner is null" : "banner is destroyed");
        }
        if (c13315b7 == null || TextUtils.isEmpty(c13315b7.getPlacementName())) {
            str = String.format("can't load banner - %s", c13315b7 == null ? "placement is null" : "placement name is empty");
        }
        if (TextUtils.isEmpty(str)) {
            bVar.mo96483a();
        } else {
            IronLog.INTERNAL.error(str);
            bVar.mo96484a(str);
        }
    }

    /* JADX INFO: renamed from: a */
    static void m96474a(IronSourceBannerLayout ironSourceBannerLayout, b bVar) {
        if (ironSourceBannerLayout == null || ironSourceBannerLayout.isDestroyed()) {
            bVar.mo96484a(String.format("can't destroy banner - %s", ironSourceBannerLayout == null ? "banner is null" : "banner is destroyed"));
        } else {
            bVar.mo96483a();
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0054  */
    /* JADX WARN: Code duplicated, block: B:46:0x00af A[Catch: Exception -> 0x001f, TryCatch #0 {Exception -> 0x001f, blocks: (B:4:0x0004, B:5:0x0011, B:37:0x0065, B:44:0x00a9, B:46:0x00af, B:48:0x00b9, B:49:0x00d5, B:38:0x008e, B:43:0x00a6, B:39:0x0093, B:40:0x0098, B:41:0x009d, B:42:0x00a2, B:7:0x0015, B:12:0x0022, B:15:0x002c, B:18:0x0036, B:21:0x0040, B:24:0x004a), top: B:53:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x00b9 A[Catch: Exception -> 0x001f, TryCatch #0 {Exception -> 0x001f, blocks: (B:4:0x0004, B:5:0x0011, B:37:0x0065, B:44:0x00a9, B:46:0x00af, B:48:0x00b9, B:49:0x00d5, B:38:0x008e, B:43:0x00a6, B:39:0x0093, B:40:0x0098, B:41:0x009d, B:42:0x00a2, B:7:0x0015, B:12:0x0022, B:15:0x002c, B:18:0x0036, B:21:0x0040, B:24:0x004a), top: B:53:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:56:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Instruction removed from duplicated block: B:48:0x00b9, please report this as an issue */
    /* JADX INFO: renamed from: a */
    public static void m96475a(Map<String, Object> map, ISBannerSize iSBannerSize) {
        byte b3;
        int i3;
        String strM96466a;
        if (iSBannerSize != null) {
            try {
                String description = iSBannerSize.getDescription();
                switch (description.hashCode()) {
                    case -387072689:
                        if (!description.equals(f101744c)) {
                            b3 = -1;
                        } else {
                            b3 = 2;
                        }
                        break;
                    case 72205083:
                        if (!description.equals(f101743b)) {
                            b3 = -1;
                        } else {
                            b3 = 1;
                        }
                        break;
                    case 79011241:
                        if (!description.equals(f101746e)) {
                            b3 = -1;
                        } else {
                            b3 = 4;
                        }
                        break;
                    case 446888797:
                        if (!description.equals(f101745d)) {
                            b3 = -1;
                        } else {
                            b3 = 3;
                        }
                        break;
                    case 1951953708:
                        if (!description.equals(f101742a)) {
                            b3 = -1;
                        } else {
                            b3 = 0;
                        }
                        break;
                    case 1999208305:
                        if (!description.equals(f101747f)) {
                            b3 = -1;
                        } else {
                            b3 = 5;
                        }
                        break;
                    default:
                        b3 = -1;
                        break;
                }
                if (b3 == 0) {
                    i3 = 1;
                } else if (b3 == 1) {
                    i3 = 2;
                } else if (b3 == 2) {
                    i3 = 3;
                } else {
                    if (b3 != 3) {
                        if (b3 == 4) {
                            i3 = 5;
                        } else if (b3 == 5) {
                            map.put(f101749h, 6);
                            map.put("custom_banner_size", iSBannerSize.getWidth() + "x" + iSBannerSize.getHeight());
                        }
                        if (iSBannerSize.isAdaptive()) {
                            strM96466a = m96466a(iSBannerSize);
                            if (map.containsKey(IronSourceConstants.EVENTS_EXT1)) {
                                strM96466a = map.get(IronSourceConstants.EVENTS_EXT1) + " , " + m96466a(iSBannerSize);
                            }
                            map.put(IronSourceConstants.EVENTS_EXT1, strM96466a);
                        }
                    }
                    i3 = 4;
                }
                map.put(f101749h, i3);
                if (iSBannerSize.isAdaptive()) {
                    strM96466a = m96466a(iSBannerSize);
                    if (map.containsKey(IronSourceConstants.EVENTS_EXT1)) {
                        strM96466a = map.get(IronSourceConstants.EVENTS_EXT1) + " , " + m96466a(iSBannerSize);
                    }
                    map.put(IronSourceConstants.EVENTS_EXT1, strM96466a);
                }
            } catch (Exception e3) {
                C13582i9.m95343d().m95345a(e3);
                IronLog.INTERNAL.error(Log.getStackTraceString(e3));
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m96476a(ISContainerParams iSContainerParams, int i3, int i4) {
        if (iSContainerParams == null || iSContainerParams.getWidth() <= 0 || iSContainerParams.getHeight() <= 0) {
            IronLog.API.warning("Container size is invalid: Default banner size will be used.");
            return false;
        }
        if (iSContainerParams.getWidth() >= i3 && iSContainerParams.getHeight() >= i4) {
            return true;
        }
        IronLog.API.warning("Container size too small: Banner may not display correctly.");
        return true;
    }

    /* JADX INFO: renamed from: b */
    public static int m96477b(int i3) {
        int iM96462a;
        if (C13784p.m96581m().m96595O()) {
            iM96462a = m96462a(i3);
        } else {
            IronLog.API.error("The mediation must be successfully initiated before calling this API");
            iM96462a = -1;
        }
        m96467a(i3, iM96462a);
        IronLog.API.verbose("maximal height - " + iM96462a + " for width - " + i3);
        return iM96462a;
    }

    /* JADX INFO: renamed from: b */
    public static ISBannerSize m96478b() {
        if (AdapterUtils.isLargeScreen(ContextProvider.getInstance().getApplicationContext())) {
            m96465a(f101746e, 728, 90);
        }
        return m96465a(f101746e, 320, 50);
    }

    /* JADX INFO: renamed from: b */
    public static void m96479b(IronSourceBannerLayout ironSourceBannerLayout) {
        ISBannerSize size;
        if (ironSourceBannerLayout == null || (size = ironSourceBannerLayout.getSize()) == null || !size.isSmart()) {
            return;
        }
        ISBannerSize iSBannerSizeM96478b = m96478b();
        iSBannerSizeM96478b.setContainerParams(size.containerParams);
        iSBannerSizeM96478b.setAdaptive(size.isAdaptive());
        ironSourceBannerLayout.setBannerSize(iSBannerSizeM96478b);
    }

    /* JADX INFO: renamed from: c */
    static boolean m96481c(IronSourceBannerLayout ironSourceBannerLayout) {
        return (ironSourceBannerLayout == null || ironSourceBannerLayout.isDestroyed()) ? false : true;
    }
}
