package com.mbridge.msdk.foundation.tools;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.google.android.gms.drive.DriveFile;
import com.mbridge.msdk.activity.MBCommonActivity;
import com.mbridge.msdk.click.C16185a;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.p255b.C16401e;
import com.mbridge.msdk.foundation.same.p255b.EnumC16399c;
import com.mbridge.msdk.foundation.same.report.p270d.C16457d;
import com.mbridge.msdk.foundation.same.report.p270d.C16458e;
import com.mbridge.msdk.foundation.webview.BrowserView;
import com.mbridge.msdk.foundation.webview.C16536a;
import com.mbridge.msdk.out.BaseTrackingListener;
import com.mbridge.msdk.out.Campaign;
import com.mbridge.msdk.out.NativeListener;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.unity3d.services.UnityAdsConstants;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.mbridge.msdk.foundation.tools.aj */
/* JADX INFO: loaded from: classes6.dex */
public final class C16493aj extends C16515m {

    /* JADX INFO: renamed from: a */
    public static char[] f123541a = {'a', 'n', 'd', 'r', 'o', 'i', 'd', 'c', 'o', 'n', 't', 'e', 'n', 't', 'p', 'm', 'g', 'e', 't', 'C', 'o', 'n', 't', 'e', 'x', 't'};

    /* JADX INFO: renamed from: b */
    public static boolean f123542b = false;

    /* JADX INFO: renamed from: c */
    public static LinearLayout f123543c;

    /* JADX INFO: renamed from: com.mbridge.msdk.foundation.tools.aj$a */
    /* JADX INFO: loaded from: classes5.dex */
    public static class a {
        /* JADX INFO: renamed from: a */
        private static List<ResolveInfo> m113010a(Context context) {
            try {
                return context.getPackageManager().queryIntentActivities(m113013b(context), 0);
            } catch (Exception e3) {
                e3.printStackTrace();
                return null;
            }
        }

        /* JADX INFO: renamed from: a */
        public static boolean m113011a(Context context, String str, NativeListener.NativeTrackingListener nativeTrackingListener) {
            try {
                List<ResolveInfo> listM113010a = m113010a(context);
                if (listM113010a != null && listM113010a.size() > 0) {
                    if (!m113012a(str)) {
                        if (m113015c(str)) {
                            str = "market://" + str.substring(str.indexOf("details?id="));
                        } else {
                            str = null;
                        }
                    }
                    if (TextUtils.isEmpty(str)) {
                        return false;
                    }
                    Intent intentM113013b = m113013b(context);
                    intentM113013b.setData(Uri.parse(str));
                    intentM113013b.addFlags(DriveFile.MODE_READ_ONLY);
                    Iterator<ResolveInfo> it = listM113010a.iterator();
                    while (it.hasNext()) {
                        if (it.next().activityInfo.packageName.equals("com.android.vending")) {
                            intentM113013b.setPackage("com.android.vending");
                            break;
                        }
                    }
                    context.startActivity(intentM113013b);
                    C16493aj.m113006a(nativeTrackingListener);
                    return true;
                }
                return false;
            } catch (Throwable th) {
                C16489af.m112967b("SDKUtil", Log.getStackTraceString(th));
                return false;
            }
        }

        /* JADX INFO: renamed from: a */
        public static boolean m113012a(String str) {
            try {
                if (TextUtils.isEmpty(str)) {
                    return false;
                }
                return Uri.parse(str).getScheme().equals("market");
            } catch (Throwable th) {
                C16489af.m112967b("SDKUtil", Log.getStackTraceString(th));
                return false;
            }
        }

        /* JADX INFO: renamed from: b */
        private static Intent m113013b(Context context) {
            return new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=com.package.name"));
        }

        /* JADX INFO: renamed from: b */
        public static boolean m113014b(String str) {
            return m113012a(str) || m113015c(str);
        }

        /* JADX INFO: renamed from: c */
        private static boolean m113015c(String str) {
            Uri uri;
            try {
                if (TextUtils.isEmpty(str) || (uri = Uri.parse(str)) == null || TextUtils.isEmpty(uri.getHost())) {
                    return false;
                }
                return uri.getHost().equals("play.google.com") || uri.getHost().equals("market.android.com");
            } catch (Throwable th) {
                C16489af.m112967b("SDKUtil", Log.getStackTraceString(th));
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m113000a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        File fileM112506b = C16401e.m112506b(EnumC16399c.MBRIDGE_700_IMG);
        String str2 = "";
        if (!TextUtils.isEmpty(str)) {
            if (str.lastIndexOf(UnityAdsConstants.DefaultUrls.AD_ASSET_PATH) == -1) {
                str2 = str.hashCode() + "";
            } else {
                str2 = (str.hashCode() + str.substring(str.lastIndexOf(UnityAdsConstants.DefaultUrls.AD_ASSET_PATH) + 1).hashCode()) + "";
            }
        }
        return new File(fileM112506b, str2).getAbsolutePath();
    }

    /* JADX INFO: renamed from: a */
    public static void m113001a(Context context, String str, CampaignEx campaignEx, C16185a c16185a, BaseTrackingListener baseTrackingListener, List<String> list) {
        C16458e c16458e = new C16458e();
        c16458e.m112758a("type", 9);
        try {
            BrowserView browserView = new BrowserView(C16315c.m112030m().m111984c(), campaignEx);
            browserView.setLayoutParams(new LinearLayout.LayoutParams(C16485ab.m112908j(context), C16485ab.m112904h(context)));
            browserView.setListener(new C16536a(context, campaignEx, c16185a, browserView, baseTrackingListener));
            browserView.loadUrl(str);
            c16458e.m112758a("result", "1");
        } catch (Exception e3) {
            C16489af.m112967b("SDKUtil", e3.getMessage());
            c16458e.m112758a("result", "2");
        }
        if (list != null) {
            c16458e.m112758a("click_path", list.toString());
        }
        C16457d.m112733a().m112742a("2000150", campaignEx, c16458e);
    }

    /* JADX INFO: renamed from: a */
    public static void m113002a(Context context, String str, CampaignEx campaignEx, NativeListener.NativeTrackingListener nativeTrackingListener, List<String> list) {
        if (context == null) {
            return;
        }
        C16458e c16458e = new C16458e();
        if (list != null) {
            list.add("web_view");
        }
        if (f123542b) {
            m113004a(context, str, nativeTrackingListener, campaignEx, list);
            return;
        }
        try {
            int i3 = MBCommonActivity.f121682d;
            Intent intent = new Intent(context, (Class<?>) MBCommonActivity.class);
            if (TextUtils.isEmpty(str)) {
                return;
            }
            if (a.m113012a(str)) {
                str = "https://play.google.com/store/apps/details?id=" + str.replace("market://details?id=", "");
            }
            intent.putExtra("url", str);
            C16489af.m112969c("url", "webview url = " + str);
            intent.setFlags(DriveFile.MODE_READ_ONLY);
            intent.putExtra("mvcommon", campaignEx);
            context.startActivity(intent);
            c16458e.m112758a("result", 1);
        } catch (Exception unused) {
            c16458e.m112758a("result", 2);
            m113004a(context, str, nativeTrackingListener, campaignEx, list);
        }
        c16458e.m112758a("type", 9);
        if (list != null) {
            c16458e.m112758a("click_path", list.toString());
        }
        C16457d.m112733a().m112742a("2000150", campaignEx, c16458e);
    }

    /* JADX INFO: renamed from: a */
    public static void m113003a(Context context, String str, BaseTrackingListener baseTrackingListener) {
        m113004a(context, str, baseTrackingListener, (CampaignEx) null, new ArrayList());
    }

    /* JADX INFO: renamed from: a */
    public static void m113004a(Context context, String str, BaseTrackingListener baseTrackingListener, CampaignEx campaignEx, List<String> list) {
        if (str == null || context == null) {
            return;
        }
        if (list != null) {
            list.add("browser");
        }
        C16458e c16458e = new C16458e();
        try {
            if (a.m113012a(str)) {
                str = "https://play.google.com/store/apps/details?id=" + str.replace("market://details?id=", "");
            }
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
            intent.setComponent(null);
            intent.setSelector(null);
            intent.addFlags(DriveFile.MODE_READ_ONLY);
            ResolveInfo resolveInfoResolveActivity = context.getPackageManager().resolveActivity(intent, 65536);
            if (resolveInfoResolveActivity != null) {
                ActivityInfo activityInfo = resolveInfoResolveActivity.activityInfo;
                intent.setClassName(activityInfo.packageName, activityInfo.name);
            }
            context.startActivity(intent);
            m113006a(baseTrackingListener);
            c16458e.m112758a("result", 1);
        } catch (Exception e3) {
            e3.printStackTrace();
            try {
                Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(str));
                intent2.addFlags(268468224);
                context.startActivity(intent2);
                m113006a(baseTrackingListener);
                c16458e.m112758a("result", 1);
            } catch (Exception e4) {
                e4.printStackTrace();
                c16458e.m112758a("result", 2);
            }
        }
        try {
            c16458e.m112758a("type", 5);
            if (list != null) {
                c16458e.m112758a("click_path", list.toString());
            }
            C16457d.m112733a().m112742a("2000150", campaignEx, c16458e);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m113005a(Context context, String str, NativeListener.NativeTrackingListener nativeTrackingListener) {
        try {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
            intent.addFlags(DriveFile.MODE_READ_ONLY);
            List<ResolveInfo> listQueryIntentActivities = context.getPackageManager().queryIntentActivities(intent, 0);
            boolean z2 = listQueryIntentActivities.size() > 0;
            if (!str.startsWith("market://")) {
                if (str.startsWith("https://play.google.com/")) {
                    m113005a(context, "market://details?id=" + str.replace("https://play.google.com/store/apps/details?id=", ""), nativeTrackingListener);
                    return;
                }
                return;
            }
            if (!z2) {
                m113003a(context, "https://play.google.com/store/apps/details?id=" + str.replace("market://details?id=", ""), (BaseTrackingListener) nativeTrackingListener);
                return;
            }
            Iterator<ResolveInfo> it = listQueryIntentActivities.iterator();
            while (it.hasNext()) {
                if (it.next().activityInfo.packageName.equals("com.android.vending")) {
                    intent.setClassName("com.android.vending", "com.android.vending.AssetBrowserActivity");
                    break;
                }
            }
            try {
                context.startActivity(intent);
                m113006a(nativeTrackingListener);
            } catch (Exception unused) {
                m113003a(context, "https://play.google.com/store/apps/details?id=" + str.replace("market://details?id=", ""), (BaseTrackingListener) nativeTrackingListener);
            }
        } catch (Exception e3) {
            C16489af.m112967b("SDKUtil", e3.getMessage());
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m113006a(BaseTrackingListener baseTrackingListener) {
        if (baseTrackingListener instanceof NativeListener.TrackingExListener) {
            ((NativeListener.TrackingExListener) baseTrackingListener).onLeaveApp();
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m113007a(Campaign campaign, ViewGroup viewGroup) {
        if (campaign != null) {
            CampaignEx campaignEx = (CampaignEx) campaign;
            if (campaignEx.getLinkType() == 8 && campaignEx.getAabEntity() != null && campaignEx.getAabEntity().getHlp() == 1) {
                if (viewGroup == null) {
                    C16489af.m112971d("SDKUtil", "hide linkType==8 loading view failed. viewGroup is null");
                    return;
                }
                try {
                    LinearLayout linearLayout = f123543c;
                    if (linearLayout == null) {
                        return;
                    }
                    viewGroup.removeView(linearLayout);
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m113008a(Campaign campaign, ViewGroup viewGroup, int i3, int i4) {
        if (campaign != null) {
            CampaignEx campaignEx = (CampaignEx) campaign;
            if (campaignEx.getLinkType() == 8 && campaignEx.getAabEntity() != null && campaignEx.getAabEntity().getHlp() == 1) {
                if (viewGroup == null) {
                    C16489af.m112971d("SDKUtil", "show linkType==8 loading view failed. viewGroup is null");
                    return;
                }
                try {
                    if (f123543c == null) {
                        Context contextM111984c = C16315c.m112030m().m111984c();
                        if (contextM111984c instanceof Activity) {
                            f123543c = (LinearLayout) LayoutInflater.from(contextM111984c.getApplicationContext()).inflate(C16526x.m113181a(contextM111984c.getApplicationContext(), "mbridge_cm_loading_layout", TtmlNode.TAG_LAYOUT), (ViewGroup) null);
                        } else {
                            f123543c = (LinearLayout) LayoutInflater.from(contextM111984c).inflate(C16526x.m113181a(contextM111984c, "mbridge_cm_loading_layout", TtmlNode.TAG_LAYOUT), (ViewGroup) null);
                        }
                    }
                    int iMin = Math.min(viewGroup.getWidth(), viewGroup.getHeight());
                    int iMin2 = Math.min(Math.max(iMin / 4, 70), iMin);
                    if (viewGroup instanceof FrameLayout) {
                        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iMin2, iMin2);
                        layoutParams.gravity = 17;
                        C16503at.m113117a(f123543c);
                        viewGroup.addView(f123543c, layoutParams);
                        return;
                    }
                    RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(iMin2, iMin2);
                    if (i4 == 0 && i3 == 0) {
                        layoutParams2.addRule(13);
                    } else {
                        layoutParams2.leftMargin = i4;
                        layoutParams2.topMargin = i3;
                    }
                    C16503at.m113117a(f123543c);
                    viewGroup.addView(f123543c, layoutParams2);
                } catch (Exception e3) {
                    e3.printStackTrace();
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m113009b(Campaign campaign, ViewGroup viewGroup) {
        m113008a(campaign, viewGroup, 0, 0);
    }
}
