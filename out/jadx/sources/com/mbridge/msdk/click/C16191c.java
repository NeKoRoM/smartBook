package com.mbridge.msdk.click;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageInfo;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.view.ContextThemeWrapper;
import android.widget.Toast;
import com.google.android.gms.drive.DriveFile;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.activity.MBCommonActivity;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.p259f.C16416a;
import com.mbridge.msdk.foundation.same.report.C16465h;
import com.mbridge.msdk.foundation.tools.C16485ab;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.foundation.tools.C16523u;
import com.mbridge.msdk.mbbid.common.BidResponsedEx;
import com.mbridge.msdk.p229c.C16173b;
import com.mbridge.msdk.p229c.C16180g;
import com.mbridge.msdk.p229c.C16181h;
import com.mbridge.msdk.p244e.C16299b;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import okio.Segment;

/* JADX INFO: renamed from: com.mbridge.msdk.click.c */
/* JADX INFO: loaded from: classes6.dex */
public final class C16191c {

    /* JADX INFO: renamed from: a */
    static Handler f121977a = new Handler(Looper.getMainLooper()) { // from class: com.mbridge.msdk.click.c.1
        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            String str;
            String str2;
            String string;
            super.handleMessage(message);
            try {
                if (message.what == 1000) {
                    int i3 = message.arg1;
                    int i4 = message.arg2;
                    Bundle data = message.getData();
                    if (data != null) {
                        String string2 = data.getString("rid");
                        String string3 = data.getString("rid_n");
                        string = data.getString(BidResponsedEx.KEY_CID);
                        str = string2;
                        str2 = string3;
                    } else {
                        str = "";
                        str2 = str;
                        string = str2;
                    }
                    new C16465h(C16315c.m112030m().m111984c()).m112805a(i3, i4, str, str2, string);
                }
            } catch (Throwable th) {
                if (MBridgeConstans.DEBUG) {
                    th.printStackTrace();
                }
            }
        }
    };

    /* JADX INFO: renamed from: a */
    public static String m111601a(String str, String str2, String str3) {
        Map<String, C16173b.a> mapM111377s;
        try {
            if (TextUtils.isEmpty(str)) {
                return str;
            }
            String host = Uri.parse(str).getHost();
            C16180g c16180gM111490b = C16181h.m111482a().m111490b(C16315c.m112030m().m111997k());
            if (c16180gM111490b == null || (mapM111377s = c16180gM111490b.m111377s()) == null || TextUtils.isEmpty(host)) {
                return str;
            }
            Iterator<Map.Entry<String, C16173b.a>> it = mapM111377s.entrySet().iterator();
            while (it.hasNext()) {
                String key = it.next().getKey();
                if (!TextUtils.isEmpty(key) && host.contains(key)) {
                    C16173b.a aVar = mapM111377s.get(key);
                    return aVar != null ? m111602a(m111602a(m111602a(m111602a(str, aVar.m111393a(), String.valueOf(C16485ab.m112904h(C16315c.m112030m().m111984c()))), aVar.m111395b(), String.valueOf(C16485ab.m112908j(C16315c.m112030m().m111984c()))), aVar.m111396c(), str2), aVar.m111397d(), str3) : str;
                }
            }
            return str;
        } catch (Exception e3) {
            e3.printStackTrace();
            return str;
        }
    }

    /* JADX INFO: renamed from: a */
    private static String m111602a(String str, List<String> list, String str2) {
        if (list != null) {
            for (String str3 : list) {
                if (!TextUtils.isEmpty(str3)) {
                    str = str.replaceAll(str3, str2);
                }
            }
        }
        return str;
    }

    /* JADX INFO: renamed from: a */
    public static void m111603a(final Context context, int i3, final String str) {
        if (i3 == 0) {
            return;
        }
        try {
            C16416a.m112553b().execute(new Runnable() { // from class: com.mbridge.msdk.click.c.2
                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        Method method = C16523u.class.getMethod("mia", Context.class, String.class);
                        Context context2 = context;
                        if (context2 != null) {
                            method.invoke(null, context2, str);
                        } else {
                            C16489af.m112967b("CommonClickUtil", "Context is null");
                        }
                    } catch (Throwable th) {
                        C16489af.m112967b("CommonClickUtil", th.getMessage());
                    }
                }
            });
        } catch (Throwable th) {
            C16489af.m112967b("CommonClickUtil", th.getMessage());
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m111604a(Context context, String str) {
        try {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
            intent.addFlags(DriveFile.MODE_READ_ONLY);
            List<ResolveInfo> listQueryIntentActivities = context.getPackageManager().queryIntentActivities(intent, 0);
            boolean z2 = listQueryIntentActivities.size() > 0;
            if (!str.startsWith("market://")) {
                if (str.startsWith("https://play.google.com/")) {
                    m111604a(context, "market://details?id=" + str.replace("https://play.google.com/store/apps/details?id=", ""));
                    return;
                }
                return;
            }
            if (!z2) {
                m111609d(context, "https://play.google.com/store/apps/details?id=" + str.replace("market://details?id=", ""));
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
            } catch (Exception unused) {
                m111609d(context, "https://play.google.com/store/apps/details?id=" + str.replace("market://details?id=", ""));
            }
        } catch (Exception e3) {
            C16489af.m112968b("CommonClickUtil", "Exception", e3);
        }
    }

    /* JADX INFO: renamed from: a */
    private static boolean m111605a(Context context, Intent intent) {
        try {
            if (context instanceof Activity) {
                context.startActivity(intent);
                return true;
            }
            if (C16315c.m112030m().m111989e() != null) {
                Context contextM111989e = C16315c.m112030m().m111989e();
                if (!(contextM111989e instanceof Activity)) {
                    return false;
                }
                contextM111989e.startActivity(intent);
                return true;
            }
            return false;
        } catch (Throwable th) {
            C16489af.m112968b("CommonClickUtil", th.getMessage(), th);
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m111606a(CampaignEx campaignEx) {
        return true;
    }

    /* JADX INFO: renamed from: b */
    public static void m111607b(Context context, String str) {
        Intent launchIntentForPackage;
        List<ResolveInfo> listQueryIntentActivities;
        ResolveInfo next;
        try {
            if (TextUtils.isEmpty(str) || !m111608c(context, str) || (launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(str)) == null || (listQueryIntentActivities = context.getPackageManager().queryIntentActivities(launchIntentForPackage, 0)) == null || listQueryIntentActivities.size() <= 0 || (next = listQueryIntentActivities.iterator().next()) == null) {
                return;
            }
            ActivityInfo activityInfo = next.activityInfo;
            ComponentName componentName = new ComponentName(activityInfo.packageName, activityInfo.name);
            Intent intent = new Intent();
            intent.setComponent(componentName);
            intent.addFlags(DriveFile.MODE_READ_ONLY);
            context.startActivity(intent);
        } catch (Exception e3) {
            if (C16299b.m111872a()) {
                Toast.makeText(context, "The app connot start up", 0).show();
            }
            e3.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: c */
    public static boolean m111608c(Context context, String str) {
        if (str != null && !"".equals(str)) {
            try {
                PackageInfo packageInfo = context.getPackageManager().getPackageInfo(str, Segment.SIZE);
                if (packageInfo != null) {
                    return str.equals(packageInfo.packageName);
                }
            } catch (Exception unused) {
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public static void m111609d(Context context, String str) {
        if (str == null || context == null) {
            return;
        }
        try {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
            intent.addFlags(DriveFile.MODE_READ_ONLY);
            ResolveInfo resolveInfoResolveActivity = context.getPackageManager().resolveActivity(intent, 65536);
            if (resolveInfoResolveActivity != null) {
                ActivityInfo activityInfo = resolveInfoResolveActivity.activityInfo;
                intent.setClassName(activityInfo.packageName, activityInfo.name);
            }
            context.startActivity(intent);
        } catch (Exception e3) {
            e3.printStackTrace();
            try {
                Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(str));
                intent2.addFlags(DriveFile.MODE_READ_ONLY);
                context.startActivity(intent2);
            } catch (Exception e4) {
                e4.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public static boolean m111610e(Context context, String str) {
        Intent intent;
        try {
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            Uri uri = Uri.parse(str);
            if (uri.getScheme().equals("intent")) {
                intent = Intent.parseUri(str, 1);
            } else if (!uri.getScheme().equals("android-app") || Build.VERSION.SDK_INT < 22) {
                intent = new Intent("android.intent.action.VIEW", uri);
                intent.setData(uri);
            } else {
                intent = Intent.parseUri(str, 2);
            }
            if (intent == null) {
                return false;
            }
            intent.setComponent(null);
            intent.setSelector(null);
            if (m111605a(context, intent)) {
                return true;
            }
            intent.setFlags(DriveFile.MODE_READ_ONLY);
            context.startActivity(intent);
            return true;
        } catch (Throwable th) {
            C16489af.m112968b("CommonClickUtil", th.getMessage(), th);
            return false;
        }
    }

    /* JADX INFO: renamed from: f */
    public static void m111611f(Context context, String str) {
        if (context == null || str == null) {
            return;
        }
        try {
            int i3 = MBCommonActivity.f121682d;
            Intent intent = new Intent(context, (Class<?>) MBCommonActivity.class);
            intent.putExtra("url", str);
            if (!(context instanceof ContextThemeWrapper)) {
                intent.setFlags(DriveFile.MODE_READ_ONLY);
            }
            context.startActivity(intent);
        } catch (ClassNotFoundException e3) {
            C16489af.m112967b("CommonClickUtil", e3.getMessage());
        } catch (Throwable th) {
            C16489af.m112967b("CommonClickUtil", th.getMessage());
        }
    }
}
