package com.json.sdk;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import com.json.C13582i9;
import com.json.C13802mi;
import com.json.C13906pb;
import com.json.C13950qi;
import com.json.C13984rf;
import com.json.C14251xf;
import com.json.C14288yf;
import com.json.C14328zi;
import com.json.InterfaceC13485fn;
import com.json.InterfaceC14217wi;
import com.json.sdk.controller.C14038e;
import com.json.sdk.utils.Logger;
import com.json.sdk.utils.SDKUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class IronSourceNetwork {

    /* JADX INFO: renamed from: a */
    static final String f102986a = "IronSourceNetwork";

    /* JADX INFO: renamed from: b */
    private static InterfaceC14217wi f102987b;

    /* JADX INFO: renamed from: c */
    private static List<InterfaceC13485fn> f102988c = new ArrayList();

    /* JADX INFO: renamed from: d */
    private static C14328zi f102989d;

    /* JADX INFO: renamed from: a */
    private static synchronized void m97848a() throws Exception {
        if (f102987b == null) {
            throw new NullPointerException("Call initSDK first");
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m97849a(Context context, JSONObject jSONObject, String str, String str2, Map<String, String> map) throws Exception {
        if (jSONObject != null) {
            C13906pb c13906pbM99063a = C14288yf.m99063a(jSONObject);
            if (c13906pbM99063a.m97399a()) {
                C14251xf.m98939a(c13906pbM99063a, C14288yf.m99065a(context, str, str2, map));
            }
        }
    }

    public static synchronized void addInitListener(InterfaceC13485fn interfaceC13485fn) {
        C14328zi c14328zi = f102989d;
        if (c14328zi == null) {
            f102988c.add(interfaceC13485fn);
        } else if (c14328zi.m99145b()) {
            interfaceC13485fn.onSuccess();
        } else {
            interfaceC13485fn.onFail(f102989d.getError());
        }
    }

    public static synchronized void destroyAd(C13802mi c13802mi) throws Exception {
        m97848a();
        f102987b.mo97628b(c13802mi);
    }

    public static synchronized C14038e getControllerManager() {
        return f102987b.mo97616a();
    }

    public static String getVersion() {
        return SDKUtils.getSDKVersion();
    }

    public static synchronized void initSDK(Context context, String str, String str2, Map<String, String> map) {
        if (TextUtils.isEmpty(str)) {
            Logger.m98224e(f102986a, "applicationKey is NULL");
            return;
        }
        if (f102987b == null) {
            SDKUtils.setInitSDKParams(map);
            try {
                m97849a(context, SDKUtils.getNetworkConfiguration().optJSONObject("events"), str2, str, map);
            } catch (Exception e3) {
                C13582i9.m95343d().m95345a(e3);
                Logger.m98224e(f102986a, "Failed to init event tracker: " + e3.getMessage());
            }
            f102987b = C13950qi.m97604a(context, str, str2);
        }
    }

    public static synchronized boolean isAdAvailableForInstance(C13802mi c13802mi) {
        InterfaceC14217wi interfaceC14217wi = f102987b;
        if (interfaceC14217wi == null) {
            return false;
        }
        return interfaceC14217wi.mo97625a(c13802mi);
    }

    public static synchronized void loadAd(C13802mi c13802mi, Map<String, String> map) throws Exception {
    }

    public static synchronized void loadAdView(Activity activity, C13802mi c13802mi, Map<String, String> map) throws Exception {
    }

    public static void onPause(Activity activity) {
        InterfaceC14217wi interfaceC14217wi = f102987b;
        if (interfaceC14217wi == null) {
            return;
        }
        interfaceC14217wi.onPause(activity);
    }

    public static void onResume(Activity activity) {
        InterfaceC14217wi interfaceC14217wi = f102987b;
        if (interfaceC14217wi == null) {
            return;
        }
        interfaceC14217wi.onResume(activity);
    }

    public static synchronized void release(Activity activity) {
        InterfaceC14217wi interfaceC14217wi = f102987b;
        if (interfaceC14217wi == null) {
            return;
        }
        interfaceC14217wi.mo97617a(activity);
    }

    public static synchronized void showAd(Activity activity, C13802mi c13802mi, Map<String, String> map) throws Exception {
    }

    public static synchronized void updateInitFailed(C13984rf c13984rf) {
        try {
            f102989d = new C14328zi(c13984rf);
            Iterator<InterfaceC13485fn> it = f102988c.iterator();
            while (it.hasNext()) {
                it.next().onFail(c13984rf);
            }
            f102988c.clear();
        } catch (Throwable th) {
            throw th;
        }
    }

    public static synchronized void updateInitSucceeded() {
        try {
            f102989d = new C14328zi();
            Iterator<InterfaceC13485fn> it = f102988c.iterator();
            while (it.hasNext()) {
                it.next().onSuccess();
            }
            f102988c.clear();
        } catch (Throwable th) {
            throw th;
        }
    }
}
