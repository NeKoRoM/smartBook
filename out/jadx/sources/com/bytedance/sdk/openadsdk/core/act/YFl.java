package com.bytedance.sdk.openadsdk.core.act;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.browser.customtabs.CustomTabsCallback;
import androidx.browser.customtabs.CustomTabsClient;
import androidx.browser.customtabs.CustomTabsSession;
import androidx.browser.customtabs.EngagementSignalsCallback;
import com.bytedance.sdk.component.utils.YoT;
import com.bytedance.sdk.openadsdk.core.pDU;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class YFl {
    private static volatile boolean AlY = false;

    /* JADX INFO: renamed from: Sg */
    private static int f66461Sg = -1;
    private static String YFl = null;

    /* JADX INFO: renamed from: tN */
    private static int f66462tN = -1;

    /* JADX INFO: renamed from: vc */
    private static ActServiceConnection f66463vc;

    /* JADX INFO: renamed from: wN */
    private static Boolean f66464wN;

    private YFl() {
    }

    /* JADX INFO: renamed from: Sg */
    public static int m59078Sg() {
        return f66461Sg;
    }

    /* JADX INFO: renamed from: Sg */
    public static int m59079Sg(Context context) {
        try {
            return !TextUtils.isEmpty(YFl(context)) ? 1 : 0;
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: Sg */
    public static void m59080Sg(int i3) {
        f66462tN = i3;
    }

    public static int YFl() {
        Boolean bool = f66464wN;
        return (bool != null && bool.booleanValue()) ? 1 : 0;
    }

    public static String YFl(final Context context) {
        String str = YFl;
        if (str != null) {
            return str;
        }
        try {
            PackageManager packageManager = context.getPackageManager();
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("http://www.example.com"));
            ResolveInfo resolveInfoResolveActivity = packageManager.resolveActivity(intent, 0);
            String str2 = resolveInfoResolveActivity != null ? resolveInfoResolveActivity.activityInfo.packageName : null;
            List<ResolveInfo> listQueryIntentActivities = packageManager.queryIntentActivities(intent, 0);
            ArrayList arrayList = new ArrayList();
            for (ResolveInfo resolveInfo : listQueryIntentActivities) {
                Intent intent2 = new Intent();
                intent2.setAction("android.support.customtabs.action.CustomTabsService");
                intent2.setPackage(resolveInfo.activityInfo.packageName);
                if (packageManager.resolveService(intent2, 0) != null) {
                    arrayList.add(resolveInfo.activityInfo.packageName);
                }
            }
            if (arrayList.isEmpty()) {
                YFl = null;
            } else if (TextUtils.isEmpty(str2) || YFl(context, intent) || !arrayList.contains(str2)) {
                YFl = (String) arrayList.get(0);
            } else {
                YFl = str2;
            }
            if (!TextUtils.isEmpty(YFl)) {
                synchronized (YFl.class) {
                    try {
                        if (!AlY) {
                            InterfaceC6676Sg interfaceC6676Sg = new InterfaceC6676Sg() { // from class: com.bytedance.sdk.openadsdk.core.act.YFl.1
                                @Override // com.bytedance.sdk.openadsdk.core.act.InterfaceC6676Sg
                                public void YFl() {
                                    ActServiceConnection unused = YFl.f66463vc = null;
                                }

                                @Override // com.bytedance.sdk.openadsdk.core.act.InterfaceC6676Sg
                                public void YFl(final CustomTabsClient customTabsClient) {
                                    pDU.m59522Sg().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.act.YFl.1.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            try {
                                                CustomTabsCallback customTabsCallback = new CustomTabsCallback();
                                                EngagementSignalsCallback engagementSignalsCallback = new EngagementSignalsCallback() { // from class: com.bytedance.sdk.openadsdk.core.act.YFl.1.1.1
                                                    @Override // androidx.browser.customtabs.EngagementSignalsCallback
                                                    public void onGreatestScrollPercentageIncreased(int i3, @NonNull Bundle bundle) {
                                                    }

                                                    @Override // androidx.browser.customtabs.EngagementSignalsCallback
                                                    public void onSessionEnded(boolean z2, @NonNull Bundle bundle) {
                                                    }

                                                    @Override // androidx.browser.customtabs.EngagementSignalsCallback
                                                    public void onVerticalScrollEvent(boolean z2, @NonNull Bundle bundle) {
                                                    }
                                                };
                                                CustomTabsSession customTabsSessionM2001e = customTabsClient.m2001e(customTabsCallback);
                                                boolean z2 = false;
                                                boolean zM2047h = customTabsSessionM2001e != null ? customTabsSessionM2001e.m2047h(Bundle.EMPTY) : false;
                                                if (zM2047h) {
                                                    int unused = YFl.f66461Sg = 1;
                                                    boolean zM2052m = customTabsSessionM2001e.m2052m(engagementSignalsCallback, Bundle.EMPTY);
                                                    if (zM2052m) {
                                                        int unused2 = YFl.f66462tN = 1;
                                                    }
                                                    z2 = zM2052m;
                                                } else {
                                                    int unused3 = YFl.f66461Sg = 0;
                                                }
                                                if (zM2047h && z2) {
                                                    Boolean unused4 = YFl.f66464wN = Boolean.TRUE;
                                                } else {
                                                    Boolean unused5 = YFl.f66464wN = Boolean.FALSE;
                                                }
                                            } catch (Throwable th) {
                                                YoT.YFl("CustomTabsHelper", th.getMessage());
                                            }
                                            ActServiceConnection actServiceConnection = YFl.f66463vc;
                                            if (!YFl.AlY || actServiceConnection == null) {
                                                return;
                                            }
                                            try {
                                                context.unbindService(actServiceConnection);
                                            } catch (Throwable unused6) {
                                            }
                                        }
                                    });
                                }
                            };
                            if (f66463vc == null) {
                                f66463vc = new ActServiceConnection(interfaceC6676Sg);
                            }
                            CustomTabsClient.m1996a(context, YFl, f66463vc);
                            AlY = true;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        } catch (Throwable th2) {
            YoT.YFl("CustomTabsHelper", th2.getMessage());
        }
        return YFl;
    }

    public static void YFl(int i3) {
        f66461Sg = i3;
    }

    private static boolean YFl(Context context, Intent intent) {
        try {
            List<ResolveInfo> listQueryIntentActivities = context.getPackageManager().queryIntentActivities(intent, 64);
            if (listQueryIntentActivities.size() == 0) {
                return false;
            }
            for (ResolveInfo resolveInfo : listQueryIntentActivities) {
                IntentFilter intentFilter = resolveInfo.filter;
                if (intentFilter != null && intentFilter.countDataAuthorities() != 0 && intentFilter.countDataPaths() != 0 && resolveInfo.activityInfo != null) {
                    return true;
                }
            }
        } catch (RuntimeException unused) {
            Log.e("CustomTabsHelper", "Runtime exception while getting specialized handlers");
        }
        return false;
    }

    /* JADX INFO: renamed from: tN */
    public static int m59081tN() {
        return f66462tN;
    }
}
