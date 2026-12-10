package com.mbridge.msdk.video.signal.p338a;

import android.util.Base64;
import android.webkit.WebView;
import androidx.core.app.NotificationCompat;
import com.json.C14170v8;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.tools.C16494ak;
import com.mbridge.msdk.mbsignalcommon.windvane.C16633g;
import com.mbridge.msdk.video.module.MBridgeVideoView;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.mbridge.msdk.video.signal.a.n */
/* JADX INFO: loaded from: classes9.dex */
public final class C17400n extends C17392f {

    /* JADX INFO: renamed from: a */
    private WebView f126728a;

    public C17400n(WebView webView) {
        this.f126728a = webView;
    }

    /* JADX INFO: renamed from: a */
    private String m115596a(int i3, int i4) {
        if (i4 != 0) {
            try {
                return C16494ak.m113016a(Double.valueOf(i3 / i4)) + "";
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        return i4 + "";
    }

    @Override // com.mbridge.msdk.video.signal.p338a.C17392f, com.mbridge.msdk.video.signal.InterfaceC17504g
    /* JADX INFO: renamed from: a */
    public final void mo115559a(int i3) {
        super.mo115559a(i3);
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("status", i3);
            C16633g.m113557a().m113559a(this.f126728a, "onVideoStatusNotify", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }

    @Override // com.mbridge.msdk.video.signal.p338a.C17392f, com.mbridge.msdk.video.signal.InterfaceC17504g
    /* JADX INFO: renamed from: a */
    public final void mo115560a(int i3, int i4, int i5, int i6) {
        super.mo115560a(i3, i4, i5, i6);
        try {
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            String str = C14170v8.h.f104129C;
            if (i3 != 2 ? i4 != 2 : i4 == 1) {
                str = C14170v8.h.f104131D;
            }
            jSONObject2.put("orientation", str);
            jSONObject2.put(CommonUrlParts.SCREEN_WIDTH, i5);
            jSONObject2.put(CommonUrlParts.SCREEN_HEIGHT, i6);
            jSONObject.put("data", jSONObject2);
            C16633g.m113557a().m113559a(this.f126728a, "showDataInfo", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
        } catch (Exception e3) {
            if (MBridgeConstans.DEBUG) {
                e3.printStackTrace();
            }
        }
    }

    @Override // com.mbridge.msdk.video.signal.p338a.C17392f, com.mbridge.msdk.video.signal.InterfaceC17504g
    /* JADX INFO: renamed from: a */
    public final void mo115561a(int i3, String str) {
        super.mo115561a(i3, str);
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", i3);
            jSONObject.put("pt", str);
            C16633g.m113557a().m113559a(this.f126728a, "onJSClick", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }

    @Override // com.mbridge.msdk.video.signal.p338a.C17392f, com.mbridge.msdk.video.signal.InterfaceC17504g
    /* JADX INFO: renamed from: a */
    public final void mo115562a(MBridgeVideoView.C17364b c17364b) {
        super.mo115562a(c17364b);
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(NotificationCompat.CATEGORY_PROGRESS, m115596a(c17364b.f126603a, c17364b.f126604b));
            jSONObject.put("time", String.valueOf(c17364b.f126603a));
            jSONObject.put(IronSourceConstants.EVENTS_DURATION, String.valueOf(c17364b.f126604b));
            C16633g.m113557a().m113559a(this.f126728a, "onVideoProgressNotify", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }

    @Override // com.mbridge.msdk.video.signal.p338a.C17392f, com.mbridge.msdk.video.signal.InterfaceC17504g
    /* JADX INFO: renamed from: a */
    public final void mo115563a(Object obj) {
        super.mo115563a(obj);
        C16633g.m113557a().m113559a(this.f126728a, "webviewshow", (obj == null || !(obj instanceof String)) ? "" : Base64.encodeToString(obj.toString().getBytes(), 2));
    }
}
