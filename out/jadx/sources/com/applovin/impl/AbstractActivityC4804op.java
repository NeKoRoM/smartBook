package com.applovin.impl;

import android.content.Context;
import android.os.Bundle;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.applovin.impl.sdk.C5018j;
import com.applovin.sdk.AppLovinSdkConfiguration;
import com.applovin.sdk.C5388R;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.applovin.impl.op */
/* JADX INFO: loaded from: classes14.dex */
public abstract class AbstractActivityC4804op extends AbstractActivityC4910re {

    /* JADX INFO: renamed from: a */
    private C5018j f57282a;

    /* JADX INFO: renamed from: b */
    private AbstractViewOnClickListenerC4284dc f57283b;

    /* JADX INFO: renamed from: com.applovin.impl.op$a */
    class a extends AbstractViewOnClickListenerC4284dc {
        a(Context context) {
            super(context);
        }

        @Override // com.applovin.impl.AbstractViewOnClickListenerC4284dc
        /* JADX INFO: renamed from: b */
        protected int mo46357b() {
            return d.values().length;
        }

        @Override // com.applovin.impl.AbstractViewOnClickListenerC4284dc
        /* JADX INFO: renamed from: c */
        protected List mo46358c(int i3) {
            return i3 == d.SETTINGS.ordinal() ? AbstractActivityC4804op.this.m50602c() : AbstractActivityC4804op.this.m50597a();
        }

        @Override // com.applovin.impl.AbstractViewOnClickListenerC4284dc
        /* JADX INFO: renamed from: d */
        protected int mo46359d(int i3) {
            return i3 == d.SETTINGS.ordinal() ? e.values().length : c.values().length;
        }

        @Override // com.applovin.impl.AbstractViewOnClickListenerC4284dc
        /* JADX INFO: renamed from: e */
        protected C4245cc mo46360e(int i3) {
            return i3 == d.SETTINGS.ordinal() ? new C4365fj("SETTINGS") : new C4365fj("GDPR APPLICABILITY");
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.op$b */
    /* JADX INFO: loaded from: classes4.dex */
    class b implements AbstractViewOnClickListenerC4284dc.a {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C5018j f57285a;

        b(C5018j c5018j) {
            this.f57285a = c5018j;
        }

        @Override // com.applovin.impl.AbstractViewOnClickListenerC4284dc.a
        /* JADX INFO: renamed from: a */
        public void mo47284a(C4541kb c4541kb, C4245cc c4245cc) {
            if (c4541kb.m49243b() == d.SETTINGS.ordinal()) {
                if (c4541kb.m49242a() == e.PRIVACY_POLICY_URL.ordinal()) {
                    if (this.f57285a.m52087u().m48434g() != null) {
                        AbstractC5140tp.m52723a(this.f57285a.m52087u().m48434g(), C5018j.m51984m(), this.f57285a);
                        return;
                    } else {
                        AbstractC5325yp.m54229a("Missing Privacy Policy URL", "You cannot use the AppLovin SDK's consent flow without defining a Privacy Policy URL", AbstractActivityC4804op.this);
                        return;
                    }
                }
                if (c4541kb.m49242a() != e.TERMS_OF_SERVICE_URL.ordinal() || this.f57285a.m52087u().m48435h() == null) {
                    return;
                }
                AbstractC5140tp.m52723a(this.f57285a.m52087u().m48435h(), C5018j.m51984m(), this.f57285a);
            }
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.op$c */
    /* JADX INFO: loaded from: classes.dex */
    private enum c {
        DESCRIPTION,
        CONSENT_FLOW_GEOGRAPHY,
        DEBUG_USER_GEOGRAPHY
    }

    /* JADX INFO: renamed from: com.applovin.impl.op$d */
    /* JADX INFO: loaded from: classes12.dex */
    private enum d {
        SETTINGS,
        GDPR_APPLICABILITY
    }

    /* JADX INFO: renamed from: com.applovin.impl.op$e */
    /* JADX INFO: loaded from: classes4.dex */
    private enum e {
        PRIVACY_POLICY_URL,
        TERMS_OF_SERVICE_URL
    }

    /* JADX INFO: renamed from: a */
    private C4245cc m50596a(AppLovinSdkConfiguration.ConsentFlowUserGeography consentFlowUserGeography, boolean z2) {
        String str;
        C4245cc.b bVarM46839d = C4245cc.m46813a().m46839d("Consent Flow Geography");
        if (consentFlowUserGeography == AppLovinSdkConfiguration.ConsentFlowUserGeography.GDPR) {
            str = "GDPR";
        } else {
            str = consentFlowUserGeography == AppLovinSdkConfiguration.ConsentFlowUserGeography.OTHER ? "Other" : "Unknown";
        }
        return bVarM46839d.m46837c(str).m46835b(z2).m46831a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public List m50597a() {
        ArrayList arrayList = new ArrayList(c.values().length);
        AppLovinSdkConfiguration.ConsentFlowUserGeography consentFlowUserGeography = this.f57282a.m52083s().getConsentFlowUserGeography();
        AppLovinSdkConfiguration.ConsentFlowUserGeography consentFlowUserGeographyM48432e = this.f57282a.m52087u().m48432e();
        boolean z2 = AbstractC5325yp.m54263c(this.f57282a) && consentFlowUserGeographyM48432e != AppLovinSdkConfiguration.ConsentFlowUserGeography.UNKNOWN;
        arrayList.add(C4245cc.m46813a().m46839d("AppLovin determines whether the user is located in a GDPR region. If the user is in a GDPR region, the MAX SDK presents Google UMP.\n\nYou can test the flow on debug mode by overriding the region check by setting the debug user geography.").m46831a());
        arrayList.add(m50596a(consentFlowUserGeography, !z2));
        arrayList.add(m50600b(consentFlowUserGeographyM48432e, z2));
        return arrayList;
    }

    /* JADX INFO: renamed from: b */
    private C4245cc m50599b() {
        boolean z2 = this.f57282a.m52087u().m48434g() != null;
        return C4245cc.m46813a().m46839d("Privacy Policy URL").m46826a(z2 ? C5388R.drawable.applovin_ic_check_mark_bordered : C5388R.drawable.applovin_ic_x_mark).m46832b(AbstractC5118t3.m52562a(z2 ? C5388R.color.applovin_sdk_checkmarkColor : C5388R.color.applovin_sdk_xmarkColor, this)).m46830a(true).m46831a();
    }

    /* JADX INFO: renamed from: b */
    private C4245cc m50600b(AppLovinSdkConfiguration.ConsentFlowUserGeography consentFlowUserGeography, boolean z2) {
        String str;
        C4245cc.b bVarM46839d = C4245cc.m46813a().m46839d("Debug User Geography");
        if (consentFlowUserGeography == AppLovinSdkConfiguration.ConsentFlowUserGeography.GDPR) {
            str = "GDPR";
        } else {
            str = consentFlowUserGeography == AppLovinSdkConfiguration.ConsentFlowUserGeography.OTHER ? "Other" : "None";
        }
        return bVarM46839d.m46837c(str).m46835b(z2).m46831a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public List m50602c() {
        ArrayList arrayList = new ArrayList(e.values().length);
        arrayList.add(m50599b());
        arrayList.add(m50603d());
        return arrayList;
    }

    /* JADX INFO: renamed from: d */
    private C4245cc m50603d() {
        C4245cc.b bVarM46839d = C4245cc.m46813a().m46839d("Terms of Service URL");
        if (this.f57282a.m52087u().m48435h() != null) {
            bVarM46839d.m46826a(C5388R.drawable.applovin_ic_check_mark_bordered);
            bVarM46839d.m46832b(AbstractC5118t3.m52562a(C5388R.color.applovin_sdk_checkmarkColor, this));
            bVarM46839d.m46830a(true);
        } else {
            bVarM46839d.m46837c("None");
            bVarM46839d.m46830a(false);
        }
        return bVarM46839d.m46831a();
    }

    @Override // com.applovin.impl.AbstractActivityC4910re
    protected C5018j getSdk() {
        return this.f57282a;
    }

    public void initialize(C5018j c5018j) {
        this.f57282a = c5018j;
        a aVar = new a(this);
        this.f57283b = aVar;
        aVar.m47281a(new b(c5018j));
        this.f57283b.notifyDataSetChanged();
    }

    @Override // com.applovin.impl.AbstractActivityC4910re, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C5388R.layout.mediation_debugger_list_view);
        setTitle("MAX Terms and Privacy Policy Flow");
        ((ListView) findViewById(C5388R.id.listView)).setAdapter((ListAdapter) this.f57283b);
    }

    @Override // com.applovin.impl.AbstractActivityC4910re, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        AbstractViewOnClickListenerC4284dc abstractViewOnClickListenerC4284dc = this.f57283b;
        if (abstractViewOnClickListenerC4284dc != null) {
            abstractViewOnClickListenerC4284dc.m47281a((AbstractViewOnClickListenerC4284dc.a) null);
        }
    }
}
