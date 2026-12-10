package com.json;

import android.content.Context;
import com.json.mediationsdk.logger.IronLog;
import com.json.sdk.utils.IronSourceStorageUtils;
import com.json.sdk.utils.Logger;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.pf */
/* JADX INFO: loaded from: classes7.dex */
public class C13910pf implements InterfaceC14127u2 {

    /* JADX INFO: renamed from: b */
    private static final String f102500b = "pf";

    /* JADX INFO: renamed from: c */
    private static C13910pf f102501c;

    /* JADX INFO: renamed from: a */
    private final Map<String, InterfaceC13552hg> f102502a = Collections.synchronizedMap(new HashMap());

    /* JADX INFO: renamed from: com.ironsource.pf$a */
    /* JADX INFO: loaded from: classes5.dex */
    class a implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C13873of f102503a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Context f102504b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ String f102505c;

        a(C13873of c13873of, Context context, String str) {
            this.f102503a = c13873of;
            this.f102504b = context;
            this.f102505c = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            C13910pf.this.f102502a.put(this.f102505c, new C13624jf(this.f102503a, this.f102504b));
        }
    }

    /* JADX INFO: renamed from: a */
    private C13551hf m97424a(JSONObject jSONObject) {
        try {
            JSONObject jSONObject2 = new JSONObject(jSONObject.getString(C14170v8.h.f104151O));
            String string = jSONObject2.get("height").toString();
            String string2 = jSONObject2.get("width").toString();
            return new C13551hf(Integer.parseInt(string2), Integer.parseInt(string), jSONObject2.get("label").toString());
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            return new C13551hf();
        }
    }

    /* JADX INFO: renamed from: a */
    public static synchronized C13910pf m97425a() {
        try {
            if (f102501c == null) {
                f102501c = new C13910pf();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f102501c;
    }

    /* JADX INFO: renamed from: b */
    private C13551hf m97427b(JSONObject jSONObject) {
        C13551hf c13551hf = new C13551hf();
        try {
            return m97424a(jSONObject);
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            IronLog.INTERNAL.error(e3.toString());
            return c13551hf;
        }
    }

    /* JADX INFO: renamed from: d */
    private boolean m97428d(JSONObject jSONObject) {
        return jSONObject.optBoolean(C14170v8.h.f104199s0);
    }

    @Override // com.json.InterfaceC14127u2
    @Nullable
    /* JADX INFO: renamed from: a */
    public InterfaceC13552hg mo97429a(String str) {
        if (str.isEmpty() || !this.f102502a.containsKey(str)) {
            return null;
        }
        return this.f102502a.get(str);
    }

    /* JADX INFO: renamed from: a */
    public void m97430a(InterfaceC13661kf interfaceC13661kf, JSONObject jSONObject, Context context, String str, String str2) throws Exception {
        String string = jSONObject.getString("adViewId");
        if (string.isEmpty()) {
            Logger.m98226i(f102500b, "loadWithUrl fail - adViewId is empty");
            throw new Exception("adViewId is empty");
        }
        C13551hf c13551hfM97427b = m97427b(jSONObject);
        if (this.f102502a.containsKey(string)) {
            Logger.m98226i(f102500b, "sendMessageToAd fail - collection already contain adViewId");
            throw new Exception("collection already contain adViewId");
        }
        C13873of c13873of = new C13873of(interfaceC13661kf, context, string, c13551hfM97427b);
        c13873of.m97260e(IronSourceStorageUtils.getNetworkStorageDir(context));
        c13873of.mo95168b(jSONObject, str, str2);
        if (m97428d(jSONObject)) {
            C14176ve.f104298a.m98660d(new a(c13873of, context, string));
        } else {
            this.f102502a.put(string, c13873of);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m97431a(JSONObject jSONObject, String str, String str2) throws Exception {
        String string = jSONObject.getString("adViewId");
        if (string.isEmpty()) {
            Logger.m98226i(f102500b, "removeAdView fail - adViewId is empty");
            throw new Exception("adViewId is empty");
        }
        if (!this.f102502a.containsKey(string)) {
            Logger.m98226i(f102500b, "removeAdView fail - collection does not contain adViewId");
            throw new Exception("collection does not contain adViewId");
        }
        InterfaceC13552hg interfaceC13552hg = this.f102502a.get(string);
        if (interfaceC13552hg != null) {
            interfaceC13552hg.mo95167a(jSONObject, str, str2);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m97432b(JSONObject jSONObject, String str, String str2) throws Exception {
        String string = jSONObject.getString("adViewId");
        if (string.isEmpty()) {
            Logger.m98226i(f102500b, "performWebViewAction fail - adViewId is empty");
            throw new Exception("adViewId is empty");
        }
        if (!this.f102502a.containsKey(string)) {
            Logger.m98226i(f102500b, "performWebViewAction fail - collection does not contain adViewId");
            throw new Exception("collection does not contain adViewId");
        }
        InterfaceC13552hg interfaceC13552hg = this.f102502a.get(string);
        String string2 = jSONObject.getString(C14170v8.h.f104205v0);
        if (interfaceC13552hg != null) {
            interfaceC13552hg.mo95166a(string2, str, str2);
        }
    }

    /* JADX INFO: renamed from: c */
    public String m97433c(JSONObject jSONObject) throws JSONException {
        if (jSONObject == null || !jSONObject.has("adViewId")) {
            return (jSONObject == null || !jSONObject.has("params")) ? "" : new JSONObject(jSONObject.getString("params")).getString("adViewId");
        }
        return jSONObject.getString("adViewId");
    }

    /* JADX INFO: renamed from: c */
    public void m97434c(JSONObject jSONObject, String str, String str2) throws Exception {
        String string = jSONObject.getString("adViewId");
        if (string.isEmpty()) {
            Logger.m98226i(f102500b, "removeAdView fail - adViewId is empty");
            throw new Exception("adViewId is empty");
        }
        if (!this.f102502a.containsKey(string)) {
            Logger.m98226i(f102500b, "removeAdView fail - collection does not contain adViewId");
            throw new Exception("collection does not contain adViewId");
        }
        InterfaceC13552hg interfaceC13552hg = this.f102502a.get(string);
        this.f102502a.remove(string);
        if (interfaceC13552hg != null) {
            interfaceC13552hg.mo95165a(str, str2);
        }
    }

    /* JADX INFO: renamed from: d */
    public void m97435d(JSONObject jSONObject, String str, String str2) throws Exception {
        String string = new JSONObject(jSONObject.getString("params")).getString("adViewId");
        if (string.isEmpty()) {
            Logger.m98226i(f102500b, "sendMessageToAd fail - adViewId is empty");
            throw new Exception("adViewId is empty");
        }
        if (!this.f102502a.containsKey(string)) {
            Logger.m98226i(f102500b, "sendMessageToAd fail - collection does not contain adViewId");
            throw new Exception("collection does not contain adViewId");
        }
        InterfaceC13552hg interfaceC13552hg = this.f102502a.get(string);
        if (interfaceC13552hg != null) {
            interfaceC13552hg.mo95169c(jSONObject, str, str2);
        }
    }
}
