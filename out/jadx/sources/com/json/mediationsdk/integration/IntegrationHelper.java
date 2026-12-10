package com.json.mediationsdk.integration;

import android.content.Context;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import android.util.Log;
import com.applovin.sdk.AppLovinMediationProvider;
import com.json.C13582i9;
import com.json.environment.StringUtils;
import com.json.mediationsdk.C13784p;
import com.json.mediationsdk.IntegrationData;
import com.json.mediationsdk.utils.IronSourceUtils;

/* JADX INFO: loaded from: classes13.dex */
public class IntegrationHelper {

    /* JADX INFO: renamed from: a */
    private static final String f101735a = "IntegrationHelper";

    /* JADX INFO: renamed from: b */
    private static final String f101736b = "4.1";

    /* JADX INFO: renamed from: c */
    private static final String f101737c = "4.3";

    /* JADX INFO: renamed from: com.ironsource.mediationsdk.integration.IntegrationHelper$a */
    /* JADX INFO: loaded from: classes11.dex */
    class C13772a extends Thread {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Context f101738a;

        C13772a(Context context) {
            this.f101738a = context;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                Log.w(IntegrationHelper.f101735a, "--------------- Google Play Services --------------");
                if (this.f101738a.getPackageManager().getApplicationInfo(this.f101738a.getPackageName(), 128).metaData.containsKey("com.google.android.gms.version")) {
                    Log.i(IntegrationHelper.f101735a, "Google Play Services - VERIFIED");
                    String strMo96631b = C13784p.m96581m().mo96631b(this.f101738a);
                    if (!TextUtils.isEmpty(strMo96631b)) {
                        Log.i(IntegrationHelper.f101735a, "GAID is: " + strMo96631b + " (use this for test devices)");
                    }
                } else {
                    Log.e(IntegrationHelper.f101735a, "Google Play Services - MISSING");
                }
            } catch (Exception e3) {
                C13582i9.m95343d().m95345a(e3);
                Log.e(IntegrationHelper.f101735a, "Google Play Services - MISSING");
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private static IntegrationData m96444a(Context context, String str) {
        String str2;
        try {
            IntegrationData integrationData = (IntegrationData) Class.forName(str).getMethod("getIntegrationData", Context.class).invoke(null, context);
            Log.i(f101735a, "Adapter " + integrationData.version + " - VERIFIED");
            return integrationData;
        } catch (ClassNotFoundException e3) {
            C13582i9.m95343d().m95345a(e3);
            str2 = "Adapter - MISSING";
            Log.e(f101735a, str2);
            return null;
        } catch (Exception e4) {
            C13582i9.m95343d().m95345a(e4);
            str2 = "Adapter version - NOT VERIFIED";
            Log.e(f101735a, str2);
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m96445a(Context context) {
        new C13772a(context).start();
    }

    /* JADX INFO: renamed from: a */
    private static void m96446a(String str) {
        try {
            Log.i(f101735a, "SDK Version - " + ((String) Class.forName(str).getMethod("getAdapterSDKVersion", null).invoke(null, null)));
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            Log.w("validateSDKVersion", "Unable to get SDK version");
        }
    }

    /* JADX INFO: renamed from: a */
    private static boolean m96447a(IntegrationData integrationData) {
        if (integrationData.version.startsWith(f101736b) || integrationData.version.startsWith(f101737c)) {
            Log.i(f101735a, "Adapter - VERIFIED");
            return true;
        }
        Log.e(f101735a, integrationData.name + " adapter " + integrationData.version + " is incompatible with SDK version " + IronSourceUtils.getSDKVersion() + ", please update your adapter to version " + f101736b + ".*");
        return false;
    }

    /* JADX INFO: renamed from: b */
    private static void m96448b(Context context) {
        Log.i(f101735a, "*** Permissions ***");
        PackageManager packageManager = context.getPackageManager();
        if (packageManager.checkPermission("android.permission.INTERNET", context.getPackageName()) == 0) {
            Log.i(f101735a, "android.permission.INTERNET - VERIFIED");
        } else {
            Log.e(f101735a, "android.permission.INTERNET - MISSING");
        }
        if (packageManager.checkPermission("android.permission.ACCESS_NETWORK_STATE", context.getPackageName()) == 0) {
            Log.i(f101735a, "android.permission.ACCESS_NETWORK_STATE - VERIFIED");
        } else {
            Log.e(f101735a, "android.permission.ACCESS_NETWORK_STATE - MISSING");
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x003e  */
    /* JADX INFO: renamed from: b */
    private static boolean m96449b(Context context, String str) {
        byte b3;
        String str2;
        try {
            String lowerCase = StringUtils.toLowerCase(str);
            int iHashCode = lowerCase.hashCode();
            if (iHashCode != -805296079) {
                if (iHashCode != 92668925) {
                    if (iHashCode == 497130182 && lowerCase.equals("facebook")) {
                        b3 = 0;
                    } else {
                        b3 = -1;
                    }
                } else if (lowerCase.equals(AppLovinMediationProvider.ADMOB)) {
                    b3 = 1;
                } else {
                    b3 = -1;
                }
            } else if (lowerCase.equals("vungle")) {
                b3 = 2;
            } else {
                b3 = -1;
            }
            if (b3 == 0) {
                str2 = "--------------- Meta --------------";
            } else if (b3 == 1) {
                str2 = "--------------- Google (AdMob and Ad Manager) --------------";
            } else if (b3 != 2) {
                str2 = "--------------- " + str + " --------------";
            } else {
                str2 = "--------------- Liftoff Monetization --------------";
            }
            Log.i(f101735a, str2);
            String str3 = "com.ironsource.adapters." + StringUtils.toLowerCase(str) + "." + str + "Adapter";
            IntegrationData integrationDataM96444a = m96444a(context, str3);
            if (integrationDataM96444a == null) {
                return false;
            }
            if (!str.equalsIgnoreCase("IronSource") && !m96447a(integrationDataM96444a)) {
                return false;
            }
            m96446a(str3);
            return true;
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            Log.e(f101735a, "isAdapterValid " + str, e3);
            return false;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:30:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:9:0x0067  */
    public static void validateIntegration(Context context) {
        String str;
        Log.i(f101735a, "Verifying Integration:");
        m96448b(context);
        String[] strArr = {"AppLovin", "APS", "BidMachine", "Bigo", "Chartboost", "Fyber", "AdMob", "HyprMX", "InMobi", "IronSource", "Vungle", "Maio", "Facebook", "Mintegral", "MobileFuse", "Moloco", "MyTarget", "Ogury", "Pangle", "Smaato", "SuperAwesome", "UnityAds", "Verve", "Yandex"};
        for (int i3 = 0; i3 < 24; i3++) {
            String str2 = strArr[i3];
            if (m96449b(context, str2)) {
                String lowerCase = StringUtils.toLowerCase(str2);
                lowerCase.hashCode();
                switch (lowerCase) {
                    case "vungle":
                        str = ">>>> Liftoff Monetization - VERIFIED";
                        break;
                    case "admob":
                        str = ">>>> Google (AdMob and Ad Manager) - VERIFIED";
                        break;
                    case "facebook":
                        str = ">>>> Meta - VERIFIED";
                        break;
                    default:
                        str = ">>>> " + str2 + " - VERIFIED";
                        break;
                }
            } else {
                String lowerCase2 = StringUtils.toLowerCase(str2);
                lowerCase2.hashCode();
                switch (lowerCase2) {
                    case "vungle":
                        str = ">>>> Liftoff Monetization - NOT VERIFIED";
                        break;
                    case "admob":
                        str = ">>>> Google (AdMob and Ad Manager) - NOT VERIFIED";
                        break;
                    case "facebook":
                        str = ">>>> Meta - NOT VERIFIED";
                        break;
                    default:
                        Log.e(f101735a, ">>>> " + str2 + " - NOT VERIFIED");
                        continue;
                        break;
                }
            }
            Log.i(f101735a, str);
        }
        m96445a(context);
    }
}
