package com.applovin.impl;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;
import android.os.Bundle;
import android.webkit.URLUtil;
import com.applovin.communicator.AppLovinCommunicator;
import com.applovin.communicator.AppLovinCommunicatorMessage;
import com.applovin.communicator.AppLovinCommunicatorPublisher;
import com.applovin.communicator.AppLovinCommunicatorSubscriber;
import com.applovin.impl.privacy.consentFlow.TermsAndPrivacyPolicyFlowSettingsImpl;
import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.C5030n;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinSdkConfiguration;
import com.applovin.sdk.AppLovinSdkUtils;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.applovin.impl.h4 */
/* JADX INFO: loaded from: classes4.dex */
public class C4424h4 implements AppLovinCommunicatorSubscriber, AppLovinCommunicatorPublisher {

    /* JADX INFO: renamed from: a */
    private final C5018j f54867a;

    /* JADX INFO: renamed from: b */
    private final C4608m4 f54868b;

    /* JADX INFO: renamed from: c */
    private List f54869c;

    /* JADX INFO: renamed from: com.applovin.impl.h4$a */
    /* JADX INFO: loaded from: classes5.dex */
    public static class a {

        /* JADX INFO: renamed from: a */
        private boolean f54870a;

        /* JADX INFO: renamed from: b */
        private C4350f4 f54871b;

        public a() {
        }

        public a(C4350f4 c4350f4) {
            this.f54871b = c4350f4;
        }

        /* JADX INFO: renamed from: a */
        public C4350f4 m48439a() {
            return this.f54871b;
        }

        /* JADX INFO: renamed from: a */
        public void m48440a(C4350f4 c4350f4) {
            this.f54871b = c4350f4;
        }

        /* JADX INFO: renamed from: a */
        public void m48441a(boolean z2) {
            this.f54870a = z2;
        }

        /* JADX INFO: renamed from: a */
        protected boolean m48442a(Object obj) {
            return obj instanceof a;
        }

        /* JADX INFO: renamed from: b */
        public boolean m48443b() {
            return this.f54870a;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (!aVar.m48442a((Object) this) || m48443b() != aVar.m48443b()) {
                return false;
            }
            C4350f4 c4350f4M48439a = m48439a();
            C4350f4 c4350f4M48439a2 = aVar.m48439a();
            return c4350f4M48439a != null ? c4350f4M48439a.equals(c4350f4M48439a2) : c4350f4M48439a2 == null;
        }

        public int hashCode() {
            int i3 = m48443b() ? 79 : 97;
            C4350f4 c4350f4M48439a = m48439a();
            return ((i3 + 59) * 59) + (c4350f4M48439a == null ? 43 : c4350f4M48439a.hashCode());
        }

        public String toString() {
            return "ConsentFlowManager.FlowCompletionStatus(cmpPromptShown=" + m48443b() + ", error=" + m48439a() + ")";
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.h4$b */
    /* JADX INFO: loaded from: classes13.dex */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo48444a(a aVar);
    }

    public C4424h4(C5018j c5018j) {
        this.f54867a = c5018j;
        this.f54868b = new C4608m4(c5018j);
    }

    /* JADX INFO: renamed from: a */
    public static TermsAndPrivacyPolicyFlowSettingsImpl m48412a(Context context) {
        if (context == null) {
            C5030n.m52223h("AppLovinSdk", "Failed to get default Terms and Privacy Policy flow settings.");
            return new TermsAndPrivacyPolicyFlowSettingsImpl(false, AppLovinSdkConfiguration.ConsentFlowUserGeography.UNKNOWN, null, null);
        }
        String strM54204a = AbstractC5325yp.m54204a(context.getResources().getIdentifier("applovin_settings", "raw", context.getPackageName()), context, (C5018j) null);
        JSONObject jSONObject = JsonUtils.getJSONObject(StringUtils.isValidString(strM54204a) ? JsonUtils.jsonObjectFromJsonString(strM54204a, new JSONObject()) : new JSONObject(), "consent_flow_settings", new JSONObject());
        Boolean bool = JsonUtils.getBoolean(jSONObject, "consent_flow_enabled", Boolean.FALSE);
        String string = JsonUtils.getString(jSONObject, "consent_flow_debug_user_geography", "");
        String string2 = JsonUtils.getString(jSONObject, "consent_flow_terms_of_service", null);
        Uri uri = URLUtil.isValidUrl(string2) ? Uri.parse(string2) : null;
        String string3 = JsonUtils.getString(jSONObject, "consent_flow_privacy_policy", null);
        return new TermsAndPrivacyPolicyFlowSettingsImpl(bool.booleanValue(), m48413a(string), URLUtil.isValidUrl(string3) ? Uri.parse(string3) : null, uri);
    }

    /* JADX INFO: renamed from: a */
    private static AppLovinSdkConfiguration.ConsentFlowUserGeography m48413a(String str) {
        if ("gdpr".equalsIgnoreCase(str)) {
            return AppLovinSdkConfiguration.ConsentFlowUserGeography.GDPR;
        }
        return "other".equalsIgnoreCase(str) ? AppLovinSdkConfiguration.ConsentFlowUserGeography.OTHER : AppLovinSdkConfiguration.ConsentFlowUserGeography.UNKNOWN;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m48414a(Activity activity) {
        final Uri uriM48428b = m48428b();
        new AlertDialog.Builder(activity).setTitle("Missing Privacy Policy URL").setMessage("You cannot use the AppLovin SDK's consent flow without defining a Privacy Policy URL").setNeutralButton("Go To Documentation", new DialogInterface.OnClickListener() { // from class: com.applovin.impl.wx
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i3) {
                this.f60165b.m48417a(uriM48428b, dialogInterface, i3);
            }
        }).setNegativeButton("DISMISS", new DialogInterface.OnClickListener() { // from class: com.applovin.impl.xx
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i3) {
                C4424h4.m48421b(uriM48428b, dialogInterface, i3);
            }
        }).create().show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m48415a(Activity activity, final b bVar) {
        this.f54867a.m52003I();
        if (C5030n.m52216a()) {
            this.f54867a.m52003I().m52227a("ConsentFlowManager", "Starting consent flow with states: " + this.f54869c);
        }
        if (!this.f54867a.m52082r0()) {
            this.f54867a.m52047b(C5171uj.f59660o, Boolean.TRUE);
        }
        this.f54868b.m49653a(this.f54869c, activity, new b() { // from class: com.applovin.impl.ux
            @Override // com.applovin.impl.C4424h4.b
            /* JADX INFO: renamed from: a */
            public final void mo48444a(C4424h4.a aVar) {
                this.f59773a.m48419a(bVar, aVar);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    private void m48416a(final Activity activity, Runnable runnable) {
        if (m48431d().getPrivacyPolicyUri() != null) {
            runnable.run();
        } else {
            AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.sx
                @Override // java.lang.Runnable
                public final void run() {
                    this.f59133b.m48414a(activity);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m48417a(Uri uri, DialogInterface dialogInterface, int i3) {
        AbstractC5140tp.m52723a(uri, C5018j.m51984m(), this.f54867a);
        throw new IllegalStateException("You cannot use the AppLovin SDK's consent flow without defining a Privacy Policy URL Please refer to " + uri.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m48418a(a aVar) {
        AppLovinCommunicator.getInstance(C5018j.m51984m()).getMessagingService().publish(new AppLovinCommunicatorMessage(new Bundle(), "sdk_consent_flow_finished", this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m48419a(b bVar, a aVar) {
        if (aVar.f54871b == null) {
            this.f54867a.m52047b(C5171uj.f59660o, Boolean.FALSE);
            this.f54869c = null;
        } else if (aVar.f54871b.m47774a() != C4350f4.f54376e) {
            this.f54869c = null;
        }
        bVar.mo48444a(aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m48421b(Uri uri, DialogInterface dialogInterface, int i3) {
        throw new IllegalStateException("You cannot use the AppLovin SDK's consent flow without defining a Privacy Policy URL Please refer to " + uri.toString());
    }

    /* JADX INFO: renamed from: a */
    public void m48427a() {
        if (m48437j()) {
            this.f54867a.m52003I();
            if (C5030n.m52216a()) {
                this.f54867a.m52003I().m52227a("AppLovinSdk", "Generating Consent Flow...");
            }
            this.f54869c = AbstractC4387g4.m48199c(this.f54867a);
        }
        if (AbstractC5325yp.m54282i(C5018j.m51984m())) {
            AppLovinCommunicator.getInstance(C5018j.m51984m()).subscribe(this, "start_sdk_consent_flow");
        }
    }

    /* JADX INFO: renamed from: b */
    public Uri m48428b() {
        return Uri.parse((String) this.f54867a.m52027a(this.f54867a.m52097z0() ? C5097sj.f59029p6 : C5097sj.f59021o6));
    }

    /* JADX INFO: renamed from: b */
    public void m48429b(final Activity activity, final b bVar) {
        if (!m48437j()) {
            bVar.mo48444a(new a(new C4350f4(C4350f4.f54375d, "Failed to start consent flow. Please make sure that the consent flow is enabled.")));
        } else if (!CollectionUtils.isEmpty(this.f54869c)) {
            m48416a(activity, new Runnable() { // from class: com.applovin.impl.vx
                @Override // java.lang.Runnable
                public final void run() {
                    this.f59923b.m48415a(activity, bVar);
                }
            });
        } else {
            this.f54867a.m52047b(C5171uj.f59660o, Boolean.FALSE);
            bVar.mo48444a(new a(new C4350f4(C4350f4.f54374c, "User may not be eligible for flow.")));
        }
    }

    /* JADX INFO: renamed from: c */
    public JSONObject m48430c() {
        TermsAndPrivacyPolicyFlowSettingsImpl termsAndPrivacyPolicyFlowSettingsImplM48431d = m48431d();
        Uri privacyPolicyUri = termsAndPrivacyPolicyFlowSettingsImplM48431d.getPrivacyPolicyUri();
        Uri termsOfServiceUri = termsAndPrivacyPolicyFlowSettingsImplM48431d.getTermsOfServiceUri();
        JSONObject jSONObject = new JSONObject();
        JsonUtils.putString(jSONObject, "enabled", String.valueOf(m48437j()));
        JsonUtils.putString(jSONObject, "privacy_policy_url", privacyPolicyUri != null ? privacyPolicyUri.toString() : "");
        JsonUtils.putString(jSONObject, "terms_of_service_url", termsOfServiceUri != null ? termsOfServiceUri.toString() : "");
        return jSONObject;
    }

    /* JADX INFO: renamed from: d */
    public TermsAndPrivacyPolicyFlowSettingsImpl m48431d() {
        return (TermsAndPrivacyPolicyFlowSettingsImpl) this.f54867a.m52058f0().getTermsAndPrivacyPolicyFlowSettings();
    }

    /* JADX INFO: renamed from: e */
    public AppLovinSdkConfiguration.ConsentFlowUserGeography m48432e() {
        return m48431d().getDebugUserGeography();
    }

    /* JADX INFO: renamed from: f */
    public String m48433f() {
        m48431d();
        Object objM48434g = m48434g();
        Object objM48435h = m48435h();
        StringBuilder sb = new StringBuilder();
        sb.append("\nConsent Flow Enabled - ");
        sb.append(m48437j());
        sb.append("\nPrivacy Policy - ");
        if (objM48434g == null) {
            objM48434g = "undefined";
        }
        sb.append(objM48434g);
        sb.append("\nTerms of Service - ");
        if (objM48435h == null) {
            objM48435h = "undefined";
        }
        sb.append(objM48435h);
        return sb.toString();
    }

    /* JADX INFO: renamed from: g */
    public Uri m48434g() {
        return m48431d().getPrivacyPolicyUri();
    }

    @Override // com.applovin.communicator.AppLovinCommunicatorEntity
    public String getCommunicatorId() {
        return "consent_flow_manager";
    }

    /* JADX INFO: renamed from: h */
    public Uri m48435h() {
        return m48431d().getTermsOfServiceUri();
    }

    /* JADX INFO: renamed from: i */
    public boolean m48436i() {
        C5018j c5018j = C5018j.f58287u0;
        if (!c5018j.m52095y0()) {
            return false;
        }
        C4424h4 c4424h4M52087u = c5018j.m52087u();
        List list = c4424h4M52087u.f54869c;
        return c4424h4M52087u.f54868b.m49655b() || (list != null && list.size() > 0);
    }

    /* JADX INFO: renamed from: j */
    public boolean m48437j() {
        Map<String, String> extraParameters = this.f54867a.m52058f0().getExtraParameters();
        return extraParameters.containsKey("consent_flow_enabled") ? Boolean.parseBoolean(extraParameters.get("consent_flow_enabled")) : m48431d().isEnabled();
    }

    @Override // com.applovin.communicator.AppLovinCommunicatorSubscriber
    public void onMessageReceived(AppLovinCommunicatorMessage appLovinCommunicatorMessage) {
        if (m48435h() == null || !appLovinCommunicatorMessage.getMessageData().getBoolean("include_tos")) {
            this.f54869c = AbstractC4746n4.m50208a(this.f54867a);
        } else {
            this.f54869c = AbstractC4746n4.m50209b(this.f54867a);
        }
        if (this.f54869c.size() == 0) {
            AbstractC5325yp.m54229a("No Consent Flow Available", (String) null, this.f54867a.m52072m0());
        } else {
            m48429b(this.f54867a.m52072m0(), new b() { // from class: com.applovin.impl.tx
                @Override // com.applovin.impl.C4424h4.b
                /* JADX INFO: renamed from: a */
                public final void mo48444a(C4424h4.a aVar) {
                    this.f59311a.m48418a(aVar);
                }
            });
        }
    }
}
