package com.bytedance.sdk.openadsdk.utils;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import androidx.browser.customtabs.CustomTabColorSchemeParams;
import androidx.browser.customtabs.CustomTabsIntent;
import androidx.browser.customtabs.CustomTabsSession;
import com.bytedance.sdk.component.utils.C6122EH;
import com.bytedance.sdk.openadsdk.AlY.C6247tN;
import com.bytedance.sdk.openadsdk.Wwa.YFl.YFl.C6290tN;
import com.bytedance.sdk.openadsdk.activity.TTBaseActivity;
import com.bytedance.sdk.openadsdk.core.C6594EH;
import com.bytedance.sdk.openadsdk.core.C6707lG;
import com.bytedance.sdk.openadsdk.core.act.AdActAction;
import com.bytedance.sdk.openadsdk.core.act.C6678tN;
import com.bytedance.sdk.openadsdk.pDU.YFl.C6894Sg;
import com.google.android.gms.drive.DriveFile;
import java.util.HashMap;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.utils.qO */
/* JADX INFO: loaded from: classes14.dex */
public class C6983qO {
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Sg */
    public static C6894Sg m60188Sg(String str, int i3, com.bytedance.sdk.openadsdk.core.model.Wwa wwa) {
        C6894Sg c6894Sg = new C6894Sg();
        c6894Sg.YFl(str);
        c6894Sg.YFl(wwa);
        c6894Sg.m59853Sg(Sco.YFl(wwa));
        c6894Sg.YFl(i3);
        c6894Sg.YFl(false);
        c6894Sg.m59852Sg(wwa.mo59320ko());
        return c6894Sg;
    }

    /* JADX INFO: renamed from: Sg */
    public static boolean m60189Sg(Context context, String str, com.bytedance.sdk.openadsdk.core.model.Wwa wwa, String str2) {
        if (!(context instanceof Activity)) {
            Activity activityM60139Sg = C6594EH.YFl().m58670wN().m60139Sg();
            if (activityM60139Sg != null && YFl(activityM60139Sg)) {
                context = activityM60139Sg;
            }
        } else if (!YFl((Activity) context)) {
            context = null;
        }
        if (context == null) {
            context = C6707lG.YFl();
        }
        Context context2 = context;
        if (context2 == null || !YFl(str)) {
            return false;
        }
        Uri uri = Uri.parse(str);
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(uri);
        HashMap map = new HashMap();
        map.put("deeplink_url", str);
        map.put("jsb_deeplink", 1);
        if (C6290tN.YFl()) {
            return C6290tN.YFl(context2, str, wwa, Sco.m60103Sg(wwa), map, true);
        }
        if (!Sco.qsH(context2)) {
            try {
                if (!(context2 instanceof Activity)) {
                    intent.addFlags(DriveFile.MODE_READ_ONLY);
                }
                C6247tN.YFl(wwa, str2, "open_url_app", map);
                context2.startActivity(intent);
                com.bytedance.sdk.openadsdk.AlY.YoT.YFl().YFl(map).YFl(wwa, str2);
                return true;
            } catch (Exception unused) {
                return false;
            }
        }
        if (Sco.YFl(context2, intent)) {
            C6247tN.YFl(wwa, str2, "open_url_app", map);
            try {
                if (!(context2 instanceof Activity)) {
                    intent.addFlags(DriveFile.MODE_READ_ONLY);
                }
                context2.startActivity(intent);
                com.bytedance.sdk.openadsdk.AlY.YoT.YFl().YFl(map).YFl(wwa, str2);
                return true;
            } catch (Throwable unused2) {
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Sg */
    public static boolean m60190Sg(Context context, String str, com.bytedance.sdk.openadsdk.core.model.Wwa wwa, String str2, String str3) {
        Intent intent = new Intent("android.intent.action.VIEW");
        try {
            intent.setData(Uri.parse(str));
            if (!(context instanceof Activity)) {
                intent.addFlags(DriveFile.MODE_READ_ONLY);
            }
            try {
                context.startActivity(intent);
                C6894Sg c6894SgM60188Sg = m60188Sg(str2, 100, wwa);
                c6894SgM60188Sg.YFl(true);
                c6894SgM60188Sg.m59852Sg(2);
                C6247tN.YFl(c6894SgM60188Sg);
                return true;
            } catch (Throwable th) {
                String message = th.getMessage();
                C6894Sg c6894SgM60188Sg2 = m60188Sg(str2, 7, wwa);
                c6894SgM60188Sg2.m59856tN(message);
                c6894SgM60188Sg2.m59852Sg(2);
                C6247tN.YFl(c6894SgM60188Sg2);
                return false;
            }
        } catch (Throwable th2) {
            String message2 = th2.getMessage();
            C6894Sg c6894SgM60188Sg3 = m60188Sg(str2, 6, wwa);
            c6894SgM60188Sg3.m59856tN(message2);
            c6894SgM60188Sg3.m59852Sg(2);
            C6247tN.YFl(c6894SgM60188Sg3);
            return false;
        }
    }

    public static boolean YFl(Activity activity) {
        return (activity == null || activity.isDestroyed() || activity.isFinishing()) ? false : true;
    }

    public static boolean YFl(Context context, final String str, final com.bytedance.sdk.openadsdk.core.model.Wwa wwa, final String str2) {
        if (!(context instanceof Activity)) {
            Activity activityM60139Sg = C6594EH.YFl().m58670wN().m60139Sg();
            if (activityM60139Sg != null && YFl(activityM60139Sg)) {
                context = activityM60139Sg;
            }
        } else if (!YFl((Activity) context)) {
            context = null;
        }
        if (context == null) {
            context = C6707lG.YFl();
        }
        if (context == null) {
            return false;
        }
        final String strYFl = Sco.YFl(wwa);
        if (!C6122EH.YFl(str)) {
            C6247tN.YFl(m60188Sg(str2, 5, wwa));
            return false;
        }
        final String strM59376Sg = com.bytedance.sdk.openadsdk.core.model.Wwa.m59376Sg(context, wwa);
        if (TextUtils.isEmpty(strM59376Sg)) {
            return m60190Sg(context, str, wwa, str2, strYFl);
        }
        try {
            final CustomTabsIntent.Builder builder = new CustomTabsIntent.Builder();
            builder.m2021m(false);
            builder.m2018j(2);
            if (context instanceof Activity) {
                builder.m2014d(new CustomTabColorSchemeParams.Builder().m1995b(((Activity) context).getWindow().getNavigationBarColor()).m1994a());
            }
            final Context context2 = context;
            new AdActAction(context, wwa, str2, str).YFl(new AdActAction.BindCustomTabsServiceCallback() { // from class: com.bytedance.sdk.openadsdk.utils.qO.1
                @Override // com.bytedance.sdk.openadsdk.core.act.AdActAction.BindCustomTabsServiceCallback
                public void onBindFail(int i3, String str3) {
                    C6894Sg c6894SgM60188Sg = C6983qO.m60188Sg(str2, i3, wwa);
                    c6894SgM60188Sg.m59856tN(str3);
                    C6247tN.YFl(c6894SgM60188Sg);
                    C6983qO.m60190Sg(context2, str, wwa, str2, strYFl);
                }

                @Override // com.bytedance.sdk.openadsdk.core.act.AdActAction.BindCustomTabsServiceCallback
                public void onBindSuccess(CustomTabsSession customTabsSession) {
                    if (customTabsSession != null) {
                        try {
                            builder.m2017g(customTabsSession);
                        } catch (Throwable th) {
                            String message = th.getMessage();
                            com.bytedance.sdk.component.utils.YoT.YFl("OpenUtils", message);
                            C6894Sg c6894SgM60188Sg = C6983qO.m60188Sg(str2, 13, wwa);
                            c6894SgM60188Sg.m59856tN(message);
                            C6247tN.YFl(c6894SgM60188Sg);
                            C6983qO.m60190Sg(context2, str, wwa, str2, strYFl);
                            return;
                        }
                    }
                    CustomTabsIntent customTabsIntentM2012a = builder.m2012a();
                    if (!(context2 instanceof Activity)) {
                        customTabsIntentM2012a.f3736a.addFlags(DriveFile.MODE_READ_ONLY);
                    }
                    C6678tN.YFl(context2, strM59376Sg, customTabsIntentM2012a, Uri.parse(str));
                    Context context3 = context2;
                    if (context3 instanceof TTBaseActivity) {
                        ((TTBaseActivity) context3).m58111Sg(true);
                    }
                    C6894Sg c6894SgM60188Sg2 = C6983qO.m60188Sg(str2, 100, wwa);
                    c6894SgM60188Sg2.YFl(true);
                    c6894SgM60188Sg2.m59852Sg(8);
                    C6247tN.YFl(c6894SgM60188Sg2);
                }
            });
            return true;
        } catch (Throwable th) {
            String message = th.getMessage();
            com.bytedance.sdk.component.utils.YoT.YFl("OpenUtils", message);
            C6894Sg c6894SgM60188Sg = m60188Sg(str2, 12, wwa);
            c6894SgM60188Sg.m59856tN(message);
            C6247tN.YFl(c6894SgM60188Sg);
            return m60190Sg(context, str, wwa, str2, strYFl);
        }
    }

    public static boolean YFl(String str) {
        return !TextUtils.isEmpty(str);
    }
}
