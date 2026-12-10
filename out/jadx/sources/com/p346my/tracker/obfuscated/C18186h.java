package com.p346my.tracker.obfuscated;

import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.text.TextUtils;
import com.json.C14207w8;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.p346my.tracker.MyTracker;
import com.p346my.tracker.MyTrackerAttribution;
import java.net.URLDecoder;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.my.tracker.obfuscated.h */
/* JADX INFO: loaded from: classes11.dex */
public final class C18186h {

    /* JADX INFO: renamed from: a */
    final AtomicBoolean f129855a = new AtomicBoolean(false);

    /* JADX INFO: renamed from: b */
    final C18153a1 f129856b;

    /* JADX INFO: renamed from: c */
    final Context f129857c;

    C18186h(C18153a1 c18153a1, Context context) {
        this.f129856b = c18153a1;
        this.f129857c = context.getApplicationContext();
    }

    /* JADX INFO: renamed from: a */
    public static C18186h m118579a(C18153a1 c18153a1, Context context) {
        return new C18186h(c18153a1, context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m118580a(MyTracker.AttributionListener attributionListener, MyTrackerAttribution myTrackerAttribution) {
        try {
            attributionListener.onReceiveAttribution(myTrackerAttribution);
        } catch (Throwable unused) {
            C18276z0.m119118b("AttributionHandler error: exception at AttributionListener::onReceiveAttribution()");
        }
    }

    /* JADX INFO: renamed from: a */
    public void m118582a(String str) {
        String str2;
        if (TextUtils.isEmpty(str)) {
            str2 = "AttributionHandler: referrer is empty";
        } else {
            if (!m118584a()) {
                try {
                    String queryParameter = Uri.parse("https://my.com/?" + URLDecoder.decode(str, C16907C.UTF8_NAME)).getQueryParameter("mt_deeplink");
                    if (TextUtils.isEmpty(queryParameter)) {
                        C18276z0.m119114a("AttributionHandler: deeplink is empty");
                        return;
                    } else {
                        m118583a(new JSONObject().put("deeplink", queryParameter));
                        return;
                    }
                } catch (Throwable th) {
                    C18276z0.m119119b("AttributionHandler error: handling referrer failed with error: ", th);
                    return;
                }
            }
            str2 = "AttributionHandler: attribution has already been received";
        }
        C18276z0.m119114a(str2);
    }

    /* JADX INFO: renamed from: a */
    void m118583a(JSONObject jSONObject) {
        String strOptString = jSONObject.optString("deeplink");
        if (TextUtils.isEmpty(strOptString)) {
            C18276z0.m119114a("AttributionHandler: deeplink is empty");
            return;
        }
        if (!this.f129855a.compareAndSet(false, true)) {
            C18276z0.m119114a("AttributionHandler: attribution has already been received");
            return;
        }
        C18237r0 c18237r0M118877a = C18237r0.m118877a(this.f129857c);
        if (!TextUtils.isEmpty(c18237r0M118877a.m118898g())) {
            C18276z0.m119114a("AttributionHandler: attribution has already been received");
            return;
        }
        c18237r0M118877a.m118903i(jSONObject.toString());
        final MyTracker.AttributionListener attributionListenerM118462d = this.f129856b.m118462d();
        if (attributionListenerM118462d == null) {
            return;
        }
        Handler handlerM118458c = this.f129856b.m118458c();
        if (handlerM118458c == null) {
            handlerM118458c = C18181g.f129834a;
        }
        final MyTrackerAttribution myTrackerAttributionNewAttribution = MyTrackerAttribution.newAttribution(strOptString);
        try {
            handlerM118458c.post(new Runnable() { // from class: com.my.tracker.obfuscated.w1
                @Override // java.lang.Runnable
                public final void run() {
                    C18186h.m118580a(attributionListenerM118462d, myTrackerAttributionNewAttribution);
                }
            });
        } catch (Throwable th) {
            C18276z0.m119119b("AttributionHandler error: exception occurred while post runnable", th);
        }
    }

    /* JADX INFO: renamed from: a */
    boolean m118584a() {
        if (this.f129855a.get()) {
            return true;
        }
        return !TextUtils.isEmpty(C18237r0.m118877a(this.f129857c).m118898g());
    }

    /* JADX INFO: renamed from: b */
    public void m118585b(String str) {
        if (m118584a()) {
            C18276z0.m119114a("AttributionHandler: attribution has already been received");
            return;
        }
        try {
            JSONObject jSONObjectOptJSONObject = new JSONObject(str).optJSONObject(C14207w8.ATTRIBUTION);
            if (jSONObjectOptJSONObject == null) {
                C18276z0.m119114a("AttributionHandler: empty attribution object has been returned");
                return;
            }
            if (!jSONObjectOptJSONObject.has("error")) {
                m118583a(jSONObjectOptJSONObject);
                return;
            }
            C18276z0.m119114a("AttributionHandler: attribution response returned error " + jSONObjectOptJSONObject.optInt("error"));
        } catch (Throwable th) {
            C18276z0.m119119b("AttributionHandler error: handling server attribution failed with error: ", th);
        }
    }
}
