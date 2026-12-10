package com.json.mediationsdk.server;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.util.Pair;
import com.json.C12918ad;
import com.json.C13439el;
import com.json.C13500g1;
import com.json.C13582i9;
import com.json.C13709lj;
import com.json.C13977r8;
import com.json.C14165v3;
import com.json.C14246xa;
import com.json.InterfaceC13358ce;
import com.json.mediationsdk.config.ConfigFile;
import com.json.mediationsdk.logger.IronLog;
import com.json.mediationsdk.metadata.C13781a;
import com.json.mediationsdk.utils.IronSourceAES;
import com.json.mediationsdk.utils.IronSourceUtils;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes6.dex */
public class ServerURL {
    private static final String AMPERSAND = "&";
    private static final String ANDROID = "android";
    private static final String APPLICATION_KEY = "applicationKey";
    private static final String APPLICATION_USER_ID = "applicationUserId";
    private static final String APPLICATION_VERSION = "appVer";
    private static final String AUID = "auid";
    private static String BASE_URL_PREFIX = "https://i-sdk.mediation.unity3d.com/sdk/v";
    private static final String BASE_URL_SUFFIX = "?request=";
    private static final String BROWSER_USER_AGENT = "browserUserAgent";
    private static final String BUNDLE_ID = "bundleId";
    private static final String CONNECTION_TYPE = "connType";
    private static final String COPPA = "coppa";
    private static final String DEVICE_LANG = "deviceLang";
    private static final String DEVICE_MAKE = "devMake";
    private static final String DEVICE_MODEL = "devModel";
    private static final String EQUAL = "=";
    private static final String FIRST_SESSION = "fs";
    private static final String GAID = "advId";
    private static final String GOOGLE_FAMILY_SUPPORT = "dff";
    private static final String IMPRESSION = "impression";
    private static final String ISO_COUNTRY_CODE = "icc";
    private static final String IS_DEMAND_ONLY = "isDemandOnly";
    private static final String MEDIATION_TYPE = "mt";
    private static final String MOBILE_CARRIER = "mCar";
    private static final String MOBILE_COUNTRY_CODE = "mcc";
    private static final String MOBILE_NETWORK_CODE = "mnc";
    private static final String OS_VERSION = "osVer";
    private static final String PLACEMENT = "placementId";
    private static final String PLATFORM_KEY = "platform";
    private static final String PLUGIN_FW_VERSION = "plugin_fw_v";
    private static final String PLUGIN_TYPE = "pluginType";
    private static final String PLUGIN_VERSION = "pluginVersion";
    private static final String REWARDED_VIDEO_MANUAL_MODE = "rvManual";
    private static final String SDK_VERSION = "sdkVersion";
    private static final String SERR = "serr";
    private static final String TEST_SUITE = "ts";
    private static final String TIME_ZONE_ID = "tz";
    private static final String TIME_ZONE_OFFSET = "tzOff";

    public static String buildInitURL(Context context, String str, String str2, String str3, String str4, boolean z2, List<Pair<String, String>> list, boolean z3) throws UnsupportedEncodingException {
        String str5;
        List<String> list2;
        InterfaceC13358ce interfaceC13358ceMo94422f = C13439el.m94407N().mo94422f();
        ArrayList arrayList = new ArrayList();
        arrayList.add(new Pair("platform", "android"));
        arrayList.add(new Pair("applicationKey", str));
        if (!TextUtils.isEmpty(str2)) {
            arrayList.add(new Pair("applicationUserId", str2));
        }
        arrayList.add(new Pair("sdkVersion", IronSourceUtils.getSDKVersion()));
        if (z2) {
            arrayList.add(new Pair(REWARDED_VIDEO_MANUAL_MODE, "1"));
        }
        if (!IronSourceUtils.isEncryptedResponse()) {
            arrayList.add(new Pair(SERR, "0"));
        }
        if (!TextUtils.isEmpty(ConfigFile.getConfigFile().getPluginType())) {
            arrayList.add(new Pair(PLUGIN_TYPE, ConfigFile.getConfigFile().getPluginType()));
        }
        if (!TextUtils.isEmpty(ConfigFile.getConfigFile().getPluginVersion())) {
            arrayList.add(new Pair(PLUGIN_VERSION, ConfigFile.getConfigFile().getPluginVersion()));
        }
        if (!TextUtils.isEmpty(ConfigFile.getConfigFile().getPluginFrameworkVersion())) {
            arrayList.add(new Pair(PLUGIN_FW_VERSION, ConfigFile.getConfigFile().getPluginFrameworkVersion()));
        }
        if (!TextUtils.isEmpty(str3)) {
            arrayList.add(new Pair(GAID, str3));
        }
        if (!TextUtils.isEmpty(str4)) {
            arrayList.add(new Pair("mt", str4));
        }
        String strM98619b = C14165v3.m98619b(context, context.getPackageName());
        if (!TextUtils.isEmpty(strM98619b)) {
            arrayList.add(new Pair(APPLICATION_VERSION, strM98619b));
        }
        arrayList.add(new Pair(OS_VERSION, Build.VERSION.SDK_INT + ""));
        arrayList.add(new Pair(DEVICE_MAKE, Build.MANUFACTURER));
        arrayList.add(new Pair(DEVICE_MODEL, Build.MODEL));
        arrayList.add(new Pair("fs", (IronSourceUtils.getFirstSession(context) ? 1 : 0) + ""));
        ConcurrentHashMap<String, List<String>> concurrentHashMapM95909c = C13709lj.m95904b().m95909c();
        if (concurrentHashMapM95909c.containsKey(C13781a.f101791b)) {
            arrayList.add(new Pair(COPPA, concurrentHashMapM95909c.get(C13781a.f101791b).get(0)));
        }
        if (concurrentHashMapM95909c.containsKey(C13781a.f101795f)) {
            String str6 = concurrentHashMapM95909c.get(C13781a.f101795f).get(0);
            if (!TextUtils.isEmpty(str6) && str6.equalsIgnoreCase(C13781a.f101799j)) {
                arrayList.add(new Pair("ts", "1"));
            }
        }
        if (concurrentHashMapM95909c.containsKey(C13781a.f101793d)) {
            String str7 = concurrentHashMapM95909c.get(C13781a.f101793d).get(0);
            if (!TextUtils.isEmpty(str7) && str7.equalsIgnoreCase(C13781a.f101796g)) {
                arrayList.add(new Pair(GOOGLE_FAMILY_SUPPORT, "1"));
            }
        }
        if (concurrentHashMapM95909c.containsKey(C13781a.f101794e) && (list2 = concurrentHashMapM95909c.get(C13781a.f101794e)) != null) {
            arrayList.add(new Pair(C13781a.f101794e, list2.get(0)));
        }
        String connectionType = IronSourceUtils.getConnectionType(context);
        if (!TextUtils.isEmpty(connectionType)) {
            arrayList.add(new Pair(CONNECTION_TYPE, connectionType));
        }
        if (list != null) {
            arrayList.addAll(list);
        }
        String strMo93952s = interfaceC13358ceMo94422f.mo93952s();
        if (strMo93952s.length() != 0) {
            arrayList.add(new Pair(BROWSER_USER_AGENT, strMo93952s));
        }
        try {
            str5 = interfaceC13358ceMo94422f.mo93919b(context) + "-" + interfaceC13358ceMo94422f.mo93908F(context);
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            IronLog.INTERNAL.error(e3.toString());
            str5 = null;
        }
        if (str5 != null && str5.length() != 0) {
            arrayList.add(new Pair(DEVICE_LANG, str5));
        }
        arrayList.add(new Pair("bundleId", context.getPackageName()));
        arrayList.add(new Pair("mcc", "" + C13977r8.m97692b(context)));
        arrayList.add(new Pair("mnc", "" + C13977r8.m97693c(context)));
        String strMo93943n = interfaceC13358ceMo94422f.mo93943n(context);
        if (!TextUtils.isEmpty(strMo93943n)) {
            arrayList.add(new Pair("icc", strMo93943n));
        }
        String strMo93935j = interfaceC13358ceMo94422f.mo93935j(context);
        if (!TextUtils.isEmpty(strMo93935j)) {
            arrayList.add(new Pair(MOBILE_CARRIER, strMo93935j));
        }
        String strMo93918b = interfaceC13358ceMo94422f.mo93918b();
        if (!TextUtils.isEmpty(strMo93918b)) {
            arrayList.add(new Pair("tz", strMo93918b));
        }
        arrayList.add(new Pair(TIME_ZONE_OFFSET, "" + interfaceC13358ceMo94422f.mo93946p()));
        String strMo93953s = interfaceC13358ceMo94422f.mo93953s(context);
        if (!TextUtils.isEmpty(strMo93953s)) {
            arrayList.add(new Pair("auid", strMo93953s));
        }
        if (z3) {
            arrayList.add(new Pair("isDemandOnly", "1"));
        }
        arrayList.add(new Pair(C12918ad.f95433Y, String.valueOf(C13500g1.m94767a())));
        return getBaseUrl(IronSourceUtils.getSDKVersion()) + URLEncoder.encode(IronSourceAES.encode(C14246xa.m98926b().m98928c(), createURLParams(arrayList)), C16907C.UTF8_NAME);
    }

    private static String createURLParams(List<Pair<String, String>> list) throws UnsupportedEncodingException {
        String str = "";
        for (Pair<String, String> pair : list) {
            if (str.length() > 0) {
                str = str + "&";
            }
            str = str + ((String) pair.first) + "=" + URLEncoder.encode((String) pair.second, C16907C.UTF8_NAME);
        }
        return str;
    }

    private static String getBaseUrl(String str) {
        return BASE_URL_PREFIX + str + BASE_URL_SUFFIX;
    }

    public static String getRequestURL(String str, boolean z2, int i3) throws UnsupportedEncodingException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new Pair("impression", Boolean.toString(z2)));
        arrayList.add(new Pair("placementId", Integer.toString(i3)));
        return str + "&" + createURLParams(arrayList);
    }

    private static void setBaseUrlPrefix(String str) {
        BASE_URL_PREFIX = str;
    }
}
