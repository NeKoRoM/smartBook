package com.applovin.impl.privacy.cmp;

import android.app.Activity;
import android.os.Bundle;
import com.applovin.impl.AbstractC5325yp;
import com.applovin.impl.C4607m3;
import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.C5030n;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinCmpError;
import com.applovin.sdk.AppLovinSdkConfiguration;
import com.google.android.ump.ConsentDebugSettings;
import com.google.android.ump.ConsentForm;
import com.google.android.ump.ConsentInformation;
import com.google.android.ump.ConsentRequestParameters;
import com.google.android.ump.FormError;
import com.google.android.ump.UserMessagingPlatform;

/* JADX INFO: renamed from: com.applovin.impl.privacy.cmp.a */
/* JADX INFO: loaded from: classes7.dex */
public class C4849a {

    /* JADX INFO: renamed from: a */
    private final C5018j f57433a;

    /* JADX INFO: renamed from: b */
    private final C5030n f57434b;

    /* JADX INFO: renamed from: c */
    private ConsentForm f57435c;

    /* JADX INFO: renamed from: com.applovin.impl.privacy.cmp.a$a */
    /* JADX INFO: loaded from: classes.dex */
    class a implements ConsentInformation.OnConsentInfoUpdateSuccessListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Activity f57436a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ d f57437b;

        /* JADX INFO: renamed from: com.applovin.impl.privacy.cmp.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: loaded from: classes10.dex */
        class C28239a implements UserMessagingPlatform.OnConsentFormLoadSuccessListener {
            C28239a() {
            }

            @Override // com.google.android.ump.UserMessagingPlatform.OnConsentFormLoadSuccessListener
            public void onConsentFormLoadSuccess(ConsentForm consentForm) {
                C4849a.this.m50738a("Successfully loaded consent form");
                C4849a.this.f57435c = consentForm;
                a.this.f57437b.onFlowLoaded(null);
            }
        }

        /* JADX INFO: renamed from: com.applovin.impl.privacy.cmp.a$a$b */
        /* JADX INFO: loaded from: classes8.dex */
        class b implements UserMessagingPlatform.OnConsentFormLoadFailureListener {
            b() {
            }

            @Override // com.google.android.ump.UserMessagingPlatform.OnConsentFormLoadFailureListener
            public void onConsentFormLoadFailure(FormError formError) {
                C4849a.this.m50740b("Failed to load with error: " + formError.getMessage());
                a aVar = a.this;
                aVar.f57437b.onFlowLoadFailed(C4849a.this.m50735a(formError, "Consent form load failed"));
            }
        }

        a(Activity activity, d dVar) {
            this.f57436a = activity;
            this.f57437b = dVar;
        }

        @Override // com.google.android.ump.ConsentInformation.OnConsentInfoUpdateSuccessListener
        public void onConsentInfoUpdateSuccess() {
            ConsentInformation consentInformation = UserMessagingPlatform.getConsentInformation(this.f57436a);
            boolean zIsConsentFormAvailable = consentInformation.isConsentFormAvailable();
            int consentStatus = consentInformation.getConsentStatus();
            C4849a.this.m50738a("Loaded parameters consentStatus: " + consentStatus + ", consentFormAvailable: " + zIsConsentFormAvailable);
            if (!zIsConsentFormAvailable) {
                C4849a.this.m50740b("Failed to load form.");
                this.f57437b.onFlowLoadFailed(new CmpErrorImpl(AppLovinCmpError.Code.FORM_UNAVAILABLE, "Consent form unavailable"));
                return;
            }
            if (consentStatus == 2) {
                C4849a.this.m50738a("Successfully requested consent info");
                C4849a.this.m50738a("Loading consent form...");
                UserMessagingPlatform.loadConsentForm(this.f57436a, new C28239a(), new b());
                return;
            }
            C4849a.this.m50740b("Failed to load with consent status: " + consentStatus);
            this.f57437b.onFlowLoadFailed(new CmpErrorImpl(AppLovinCmpError.Code.FORM_NOT_REQUIRED, "Consent form not required for consent status: " + consentStatus));
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.privacy.cmp.a$b */
    /* JADX INFO: loaded from: classes6.dex */
    class b implements ConsentInformation.OnConsentInfoUpdateFailureListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ d f57441a;

        b(d dVar) {
            this.f57441a = dVar;
        }

        @Override // com.google.android.ump.ConsentInformation.OnConsentInfoUpdateFailureListener
        public void onConsentInfoUpdateFailure(FormError formError) {
            C4849a.this.m50740b("Failed to request consent info with error: " + formError.getMessage());
            this.f57441a.onFlowLoadFailed(C4849a.this.m50735a(formError, "Consent info update failed"));
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.privacy.cmp.a$c */
    /* JADX INFO: loaded from: classes11.dex */
    class c implements ConsentForm.OnConsentFormDismissedListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ d f57443a;

        c(d dVar) {
            this.f57443a = dVar;
        }

        @Override // com.google.android.ump.ConsentForm.OnConsentFormDismissedListener
        public void onConsentFormDismissed(FormError formError) {
            if (formError == null) {
                C4849a.this.m50738a("Consent form finished showing");
                this.f57443a.onFlowHidden(null);
                return;
            }
            C4849a.this.m50740b("Failed to show with error: " + formError.getMessage());
            this.f57443a.onFlowShowFailed(C4849a.this.m50735a(formError, "Consent form show failed"));
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.privacy.cmp.a$d */
    /* JADX INFO: loaded from: classes6.dex */
    public interface d {
        void onFlowHidden(Bundle bundle);

        void onFlowLoadFailed(CmpErrorImpl cmpErrorImpl);

        void onFlowLoaded(Bundle bundle);

        void onFlowShowFailed(CmpErrorImpl cmpErrorImpl);
    }

    public C4849a(C5018j c5018j) {
        this.f57433a = c5018j;
        this.f57434b = c5018j.m52003I();
        ConsentInformation consentInformation = UserMessagingPlatform.getConsentInformation(C5018j.m51984m());
        m50738a("Initializing with SDK Version: " + m50743b() + ", consentStatus: " + consentInformation.getConsentStatus() + ", consentFormAvailable: " + consentInformation.isConsentFormAvailable());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:12:0x0016  */
    /* JADX INFO: renamed from: a */
    public CmpErrorImpl m50735a(FormError formError, String str) {
        AppLovinCmpError.Code code = AppLovinCmpError.Code.UNSPECIFIED;
        int errorCode = formError.getErrorCode();
        if (errorCode == 1 || errorCode == 2) {
            code = AppLovinCmpError.Code.FORM_UNAVAILABLE;
        } else if (errorCode == 3) {
            code = AppLovinCmpError.Code.INTEGRATION_ERROR;
        } else if (errorCode == 4) {
            code = AppLovinCmpError.Code.FORM_UNAVAILABLE;
        }
        return new CmpErrorImpl(code, str, formError.getErrorCode(), formError.getMessage());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m50738a(String str) {
        if (C5030n.m52216a()) {
            this.f57434b.m52227a("GoogleCmpAdapter", str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m50740b(String str) {
        if (C5030n.m52216a()) {
            this.f57434b.m52230b("GoogleCmpAdapter", str);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m50741a() {
        if (this.f57435c != null) {
            this.f57435c = null;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m50742a(Activity activity, C4607m3 c4607m3, d dVar) {
        ConsentRequestParameters.Builder builder = new ConsentRequestParameters.Builder();
        if (AbstractC5325yp.m54263c(this.f57433a) && c4607m3.m49625a() == AppLovinSdkConfiguration.ConsentFlowUserGeography.GDPR) {
            builder.setConsentDebugSettings(new ConsentDebugSettings.Builder(activity).setForceTesting(true).setDebugGeography(1).addTestDeviceHashedId(StringUtils.emptyIfNull(this.f57433a.m52058f0().getExtraParameters().get("google_test_device_hashed_id"))).build());
        }
        UserMessagingPlatform.getConsentInformation(activity).requestConsentInfoUpdate(activity, builder.build(), new a(activity, dVar), new b(dVar));
    }

    /* JADX INFO: renamed from: b */
    public String m50743b() {
        return null;
    }

    /* JADX INFO: renamed from: b */
    public void m50744b(Activity activity, C4607m3 c4607m3, d dVar) {
        if (this.f57435c == null) {
            m50740b("Failed to show - not ready yet");
            dVar.onFlowShowFailed(new CmpErrorImpl(AppLovinCmpError.Code.FORM_UNAVAILABLE, "Consent form not ready"));
        } else {
            m50738a("Showing consent form...");
            this.f57435c.show(activity, new c(dVar));
        }
    }

    /* JADX INFO: renamed from: c */
    public void m50745c() {
        m50738a("Resetting consent information");
        UserMessagingPlatform.getConsentInformation(C5018j.m51984m()).reset();
    }

    /* JADX INFO: renamed from: d */
    public boolean m50746d() {
        return true;
    }

    /* JADX INFO: renamed from: e */
    public boolean m50747e() {
        return true;
    }
}
