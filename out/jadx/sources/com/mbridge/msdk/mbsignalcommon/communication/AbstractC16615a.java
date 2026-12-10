package com.mbridge.msdk.mbsignalcommon.communication;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import com.mbridge.msdk.click.C16191c;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.tools.C16485ab;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.mbsignalcommon.windvane.C16627a;
import com.mbridge.msdk.mbsignalcommon.windvane.C16633g;
import com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.mbridge.msdk.mbsignalcommon.communication.a */
/* JADX INFO: loaded from: classes10.dex */
public abstract class AbstractC16615a implements InterfaceC16619e {

    /* JADX INFO: renamed from: a */
    public static final String f124100a = "a";

    @Override // com.mbridge.msdk.mbsignalcommon.communication.InterfaceC16616b
    /* JADX INFO: renamed from: a */
    public void mo113391a(Object obj, String str) {
    }

    @Override // com.mbridge.msdk.mbsignalcommon.communication.InterfaceC16616b
    /* JADX INFO: renamed from: b */
    public void mo113393b(Object obj, String str) {
    }

    @Override // com.mbridge.msdk.mbsignalcommon.communication.InterfaceC16616b
    /* JADX INFO: renamed from: c */
    public void mo113394c(Object obj, String str) {
    }

    @Override // com.mbridge.msdk.mbsignalcommon.communication.InterfaceC16616b
    /* JADX INFO: renamed from: d */
    public void mo113395d(Object obj, String str) {
    }

    @Override // com.mbridge.msdk.mbsignalcommon.communication.InterfaceC16616b
    /* JADX INFO: renamed from: e */
    public void mo113396e(Object obj, String str) {
    }

    @Override // com.mbridge.msdk.mbsignalcommon.communication.InterfaceC16616b
    /* JADX INFO: renamed from: f */
    public void mo113506f(Object obj, String str) {
        try {
            if (obj instanceof C16627a) {
                C16633g.m113557a().m113558a(((C16627a) obj).f124143b);
            }
        } catch (Throwable th) {
            C16489af.m112968b(f124100a, "onSignalCommunication", th);
        }
    }

    @Override // com.mbridge.msdk.mbsignalcommon.communication.InterfaceC16616b
    /* JADX INFO: renamed from: g */
    public void mo113507g(Object obj, String str) {
    }

    @Override // com.mbridge.msdk.mbsignalcommon.communication.InterfaceC16616b
    /* JADX INFO: renamed from: h */
    public void mo113508h(Object obj, String str) {
    }

    @Override // com.mbridge.msdk.mbsignalcommon.communication.InterfaceC16616b
    /* JADX INFO: renamed from: i */
    public void mo113397i(Object obj, String str) {
    }

    @Override // com.mbridge.msdk.mbsignalcommon.communication.InterfaceC16616b
    /* JADX INFO: renamed from: j */
    public void mo113398j(Object obj, String str) {
    }

    @Override // com.mbridge.msdk.mbsignalcommon.communication.InterfaceC16616b
    /* JADX INFO: renamed from: k */
    public void mo113399k(Object obj, String str) {
    }

    @Override // com.mbridge.msdk.mbsignalcommon.communication.InterfaceC16616b
    /* JADX INFO: renamed from: l */
    public final void mo113509l(Object obj, String str) {
        if (TextUtils.isEmpty(str)) {
            C16618d.m113515a(obj, "params is null");
        } else {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            try {
                C16618d.m113516a(obj, new JSONObject(str));
            } catch (Throwable unused) {
            }
        }
    }

    @Override // com.mbridge.msdk.mbsignalcommon.communication.InterfaceC16616b
    /* JADX INFO: renamed from: m */
    public final void mo113510m(Object obj, String str) {
    }

    @Override // com.mbridge.msdk.mbsignalcommon.communication.InterfaceC16616b
    /* JADX INFO: renamed from: n */
    public final void mo113511n(Object obj, String str) {
        WindVaneWebView windVaneWebView;
        if (TextUtils.isEmpty(str)) {
            C16618d.m113515a(obj, "params is null");
            return;
        }
        Context contextM111984c = C16315c.m112030m().m111984c();
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (contextM111984c == null) {
            try {
                if ((obj instanceof C16627a) && (windVaneWebView = ((C16627a) obj).f124143b) != null) {
                    contextM111984c = windVaneWebView.getContext();
                }
            } catch (Exception unused) {
            }
        }
        if (contextM111984c == null) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            String strOptString = jSONObject.optString("url");
            int iOptInt = jSONObject.optInt("type");
            if (iOptInt == 1) {
                C16191c.m111609d(contextM111984c, strOptString);
            } else if (iOptInt == 2) {
                C16191c.m111611f(contextM111984c, strOptString);
            }
        } catch (Throwable unused2) {
        }
    }

    @Override // com.mbridge.msdk.mbsignalcommon.communication.InterfaceC16616b
    /* JADX INFO: renamed from: o */
    public final void mo113512o(Object obj, String str) {
        WindVaneWebView windVaneWebView;
        if (TextUtils.isEmpty(str)) {
            C16618d.m113515a(obj, "params is null");
            return;
        }
        Context contextM111984c = C16315c.m112030m().m111984c();
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (contextM111984c == null) {
            try {
                if ((obj instanceof C16627a) && (windVaneWebView = ((C16627a) obj).f124143b) != null) {
                    contextM111984c = windVaneWebView.getContext();
                }
            } catch (Exception unused) {
            }
        }
        if (contextM111984c == null) {
            C16633g.m113557a().m113560a(obj, C16618d.m113514a(1));
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("netstat", C16485ab.m112914m(contextM111984c));
            String string = jSONObject.toString();
            if (!TextUtils.isEmpty(string)) {
                string = Base64.encodeToString(string.getBytes(), 2);
            }
            C16633g.m113557a().m113560a(obj, string);
        } catch (Throwable unused2) {
            C16633g.m113557a().m113560a(obj, C16618d.m113514a(1));
        }
    }
}
