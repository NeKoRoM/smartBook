package com.json;

import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import android.webkit.WebView;
import com.json.mediationsdk.logger.IronLog;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.mf */
/* JADX INFO: loaded from: classes7.dex */
public class C13799mf {

    /* JADX INFO: renamed from: a */
    private InterfaceC13661kf f102144a;

    /* JADX INFO: renamed from: c */
    private WebView f102146c;

    /* JADX INFO: renamed from: d */
    private String f102147d;

    /* JADX INFO: renamed from: e */
    private String f102148e = C13799mf.class.getSimpleName();

    /* JADX INFO: renamed from: f */
    private String[] f102149f = {"handleGetViewVisibility"};

    /* JADX INFO: renamed from: g */
    private final String[] f102150g = {C13588if.f100686h, C13588if.f100687i, C13588if.f100685g, "handleGetViewVisibility", C13588if.f100688j};

    /* JADX INFO: renamed from: b */
    private C13455eu f102145b = new C13455eu();

    /* JADX INFO: renamed from: com.ironsource.mf$a */
    /* JADX INFO: loaded from: classes.dex */
    class a implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f102151a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ String f102152b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ String f102153c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ JSONObject f102154d;

        a(String str, String str2, String str3, JSONObject jSONObject) {
            this.f102151a = str;
            this.f102152b = str2;
            this.f102153c = str3;
            this.f102154d = jSONObject;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (!C13799mf.this.m96937b(this.f102151a)) {
                    String str = "ISNAdViewLogic | handleMessageFromController | cannot handle command: " + this.f102151a;
                    Log.e(C13799mf.this.f102148e, str);
                    C13799mf.this.m96946a(this.f102152b, str);
                    return;
                }
                if (this.f102151a.equalsIgnoreCase("handleGetViewVisibility")) {
                    C13799mf.this.m96955e(this.f102153c);
                } else if (this.f102151a.equalsIgnoreCase(C13588if.f100688j) || this.f102151a.equalsIgnoreCase(C13588if.f100687i)) {
                    C13799mf.this.m96947a(this.f102154d.getString("params"), this.f102153c, this.f102152b);
                }
            } catch (Exception e3) {
                C13582i9.m95343d().m95345a(e3);
                IronLog.INTERNAL.error(e3.toString());
                String str2 = "ISNAdViewLogic | handleMessageFromController | Error while trying handle message: " + this.f102151a;
                Log.e(C13799mf.this.f102148e, str2);
                C13799mf.this.m96946a(this.f102152b, str2);
            }
        }
    }

    /* JADX INFO: renamed from: com.ironsource.mf$b */
    /* JADX INFO: loaded from: classes3.dex */
    class b implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f102156a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ String f102157b;

        b(String str, String str2) {
            this.f102156a = str;
            this.f102157b = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                C13799mf.this.f102146c.evaluateJavascript(this.f102156a, null);
            } catch (Throwable th) {
                C13582i9.m95343d().m95345a(th);
                Log.e(C13799mf.this.f102148e, "injectJavaScriptIntoWebView | Error while trying inject JS into external adUnit: " + this.f102157b + "Android API level: " + Build.VERSION.SDK_INT);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private String m96933a(String str) {
        return String.format(C13588if.f100699u, str);
    }

    /* JADX INFO: renamed from: a */
    private JSONObject m96934a(JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("id", jSONObject.getString("id"));
            jSONObject2.put("data", this.f102145b.m94501a());
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            Log.e(this.f102148e, "Error while trying execute method buildVisibilityMessageForAdUnit | params: " + jSONObject);
            IronLog.INTERNAL.error(e3.toString());
        }
        return jSONObject2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public boolean m96937b(String str) {
        for (String str2 : this.f102150g) {
            if (str2.equalsIgnoreCase(str)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    private void m96938d() {
        if (this.f102144a == null || this.f102145b == null) {
            return;
        }
        m96948a(C13588if.f100679a, m96942a());
    }

    /* JADX INFO: renamed from: d */
    private void m96939d(String str) {
        C14176ve.f104298a.m98660d(new b("javascript:try{" + str + "}catch(e){console.log(\"JS exception: \" + JSON.stringify(e));}", str));
    }

    /* JADX INFO: renamed from: h */
    private boolean m96940h(String str) {
        for (String str2 : this.f102149f) {
            if (str2.equalsIgnoreCase(str)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: i */
    private boolean m96941i(String str) {
        return str.equalsIgnoreCase(Build.VERSION.SDK_INT <= 22 ? C13588if.f100690l : C13588if.f100689k);
    }

    /* JADX INFO: renamed from: a */
    public JSONObject m96942a() {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(C13588if.f100697s, this.f102145b.m94501a());
            jSONObject.put(C13588if.f100694p, jSONObject2);
            jSONObject.put("adViewId", m96952c());
            return jSONObject;
        } catch (JSONException e3) {
            C13582i9.m95343d().m95345a(e3);
            IronLog.INTERNAL.error(e3.toString());
            return new JSONObject();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m96943a(WebView webView) {
        this.f102146c = webView;
    }

    /* JADX INFO: renamed from: a */
    public void m96944a(InterfaceC13661kf interfaceC13661kf) {
        this.f102144a = interfaceC13661kf;
    }

    /* JADX INFO: renamed from: a */
    public void m96945a(String str, int i3, boolean z2) {
        this.f102145b.m94502a(str, i3, z2);
        if (m96941i(str)) {
            m96938d();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m96946a(String str, String str2) {
        InterfaceC13661kf interfaceC13661kf = this.f102144a;
        if (interfaceC13661kf != null) {
            interfaceC13661kf.mo95703a(str, str2, this.f102147d);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m96947a(String str, String str2, String str3) throws JSONException {
        if (this.f102146c == null) {
            String str4 = "No external adUnit attached to ISNAdView while trying to send message: " + str;
            Log.e(this.f102148e, str4);
            this.f102144a.mo95703a(str3, str4, this.f102147d);
            return;
        }
        try {
            new JSONObject(str);
        } catch (JSONException e3) {
            C13582i9.m95343d().m95345a(e3);
            str = "\"" + str + "\"";
        }
        m96939d(m96933a(str));
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("adViewId", this.f102147d);
        m96948a(str2, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    public void m96948a(String str, JSONObject jSONObject) {
        InterfaceC13661kf interfaceC13661kf = this.f102144a;
        if (interfaceC13661kf != null) {
            interfaceC13661kf.mo95704a(str, jSONObject);
        }
    }

    /* JADX INFO: renamed from: a */
    void m96949a(String str, JSONObject jSONObject, String str2, String str3) {
        if (this.f102144a == null) {
            C14251xf.m98941a(C14187vp.f104363t, new C14066sf().m98233a(C13832nb.f102304y, "mDelegate is null").m98234a());
        } else {
            C14176ve.f104298a.m98660d(new a(str, str3, str2, jSONObject));
        }
    }

    /* JADX INFO: renamed from: a */
    public void m96950a(JSONObject jSONObject, String str, String str2) throws JSONException {
        m96947a(m96934a(jSONObject).toString(), str, str2);
    }

    /* JADX INFO: renamed from: b */
    public void m96951b() {
        this.f102144a = null;
        this.f102145b = null;
    }

    /* JADX INFO: renamed from: c */
    public String m96952c() {
        return this.f102147d;
    }

    /* JADX INFO: renamed from: c */
    public void m96953c(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            String strOptString = jSONObject.optString("method");
            if (TextUtils.isEmpty(strOptString) || !m96940h(strOptString)) {
                m96948a(jSONObject.optString(C13588if.f100700v, C13588if.f100681c), jSONObject);
            } else if (strOptString.equalsIgnoreCase("handleGetViewVisibility")) {
                m96950a(jSONObject, (String) null, (String) null);
            }
        } catch (JSONException e3) {
            C13582i9.m95343d().m95345a(e3);
            Log.e(this.f102148e, "ISNAdViewLogic | receiveMessageFromExternal | Error while trying handle message: " + str);
            IronLog.INTERNAL.error(e3.toString());
        }
    }

    /* JADX INFO: renamed from: e */
    public void m96954e() {
        if (this.f102144a == null || this.f102145b == null) {
            return;
        }
        m96948a(C13588if.f100680b, m96942a());
    }

    /* JADX INFO: renamed from: e */
    public void m96955e(String str) throws JSONException {
        JSONObject jSONObjectM94501a = this.f102145b.m94501a();
        jSONObjectM94501a.put("adViewId", this.f102147d);
        m96948a(str, jSONObjectM94501a);
    }

    /* JADX INFO: renamed from: f */
    public void m96956f(String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("adViewId", this.f102147d);
            m96948a(str, jSONObject);
        } catch (JSONException e3) {
            C13582i9.m95343d().m95345a(e3);
            IronLog.INTERNAL.error(e3.toString());
        }
    }

    /* JADX INFO: renamed from: g */
    public void m96957g(String str) {
        this.f102147d = str;
    }
}
