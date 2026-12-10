package com.applovin.impl;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.DialogInterface;
import android.net.Uri;
import android.text.SpannableString;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.View;
import android.widget.TextView;
import com.applovin.impl.privacy.cmp.CmpServiceImpl;
import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.C5030n;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinCmpError;
import com.applovin.sdk.AppLovinSdkConfiguration;
import com.applovin.sdk.AppLovinSdkUtils;
import com.applovin.sdk.AppLovinWebViewActivity;
import com.applovin.sdk.C5388R;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: com.applovin.impl.m4 */
/* JADX INFO: loaded from: classes13.dex */
public class C4608m4 {

    /* JADX INFO: renamed from: a */
    private final C5018j f56220a;

    /* JADX INFO: renamed from: b */
    private final int f56221b;

    /* JADX INFO: renamed from: c */
    private List f56222c;

    /* JADX INFO: renamed from: d */
    private String f56223d;

    /* JADX INFO: renamed from: e */
    private C4461i4 f56224e;

    /* JADX INFO: renamed from: f */
    private C4424h4.b f56225f;

    /* JADX INFO: renamed from: g */
    private C4424h4.a f56226g;

    /* JADX INFO: renamed from: h */
    private C4461i4 f56227h;

    /* JADX INFO: renamed from: i */
    private Dialog f56228i;

    /* JADX INFO: renamed from: j */
    private final AbstractC4815p f56229j = new a();

    /* JADX INFO: renamed from: com.applovin.impl.m4$a */
    /* JADX INFO: loaded from: classes11.dex */
    class a extends AbstractC4815p {
        a() {
        }

        @Override // com.applovin.impl.AbstractC4815p, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            super.onActivityResumed(activity);
            if ((activity instanceof AppLovinWebViewActivity) || C4608m4.this.f56227h == null) {
                return;
            }
            if (C4608m4.this.f56228i != null) {
                C4608m4 c4608m4 = C4608m4.this;
                if (!AbstractC4895r.m50936a(c4608m4.m49627a(c4608m4.f56228i))) {
                    C4608m4.this.f56228i.dismiss();
                }
                C4608m4.this.f56228i = null;
            }
            C4461i4 c4461i4 = C4608m4.this.f56227h;
            C4608m4.this.f56227h = null;
            C4608m4 c4608m5 = C4608m4.this;
            c4608m5.m49638a(c4608m5.f56224e, c4461i4, activity);
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.m4$b */
    /* JADX INFO: loaded from: classes9.dex */
    class b implements DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C4534k4 f56231a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ C4461i4 f56232b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ Activity f56233c;

        b(C4534k4 c4534k4, C4461i4 c4461i4, Activity activity) {
            this.f56231a = c4534k4;
            this.f56232b = c4461i4;
            this.f56233c = activity;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i3) {
            C4608m4.this.f56227h = null;
            C4608m4.this.f56228i = null;
            C4461i4 c4461i4M49633a = C4608m4.this.m49633a(this.f56231a.m49216a());
            if (c4461i4M49633a == null) {
                C4608m4.this.m49648b("Destination state for TOS/PP alert is null");
                return;
            }
            C4608m4.this.m49638a(this.f56232b, c4461i4M49633a, this.f56233c);
            if (c4461i4M49633a.m48691c() != C4461i4.b.ALERT) {
                dialogInterface.dismiss();
            }
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.m4$c */
    class c extends ClickableSpan {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Uri f56235a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Activity f56236b;

        c(Uri uri, Activity activity) {
            this.f56235a = uri;
            this.f56236b = activity;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View view) {
            AbstractC5325yp.m54220a(this.f56235a, this.f56236b, C4608m4.this.f56220a);
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.m4$d */
    class d extends ClickableSpan {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Uri f56238a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Activity f56239b;

        d(Uri uri, Activity activity) {
            this.f56238a = uri;
            this.f56239b = activity;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View view) {
            AbstractC5325yp.m54220a(this.f56238a, this.f56239b, C4608m4.this.f56220a);
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.m4$e */
    /* JADX INFO: loaded from: classes2.dex */
    class e implements CmpServiceImpl.InterfaceC4847d {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C4461i4 f56241a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Activity f56242b;

        e(C4461i4 c4461i4, Activity activity) {
            this.f56241a = c4461i4;
            this.f56242b = activity;
        }

        @Override // com.applovin.impl.privacy.cmp.CmpServiceImpl.InterfaceC4847d
        /* JADX INFO: renamed from: a */
        public void mo49657a(AppLovinCmpError appLovinCmpError) {
            C4608m4.this.m49637a(this.f56241a, this.f56242b, Boolean.valueOf(appLovinCmpError == null));
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.m4$f */
    /* JADX INFO: loaded from: classes3.dex */
    class f implements CmpServiceImpl.InterfaceC4848e {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C4461i4 f56244a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Activity f56245b;

        f(C4461i4 c4461i4, Activity activity) {
            this.f56244a = c4461i4;
            this.f56245b = activity;
        }

        @Override // com.applovin.impl.privacy.cmp.CmpServiceImpl.InterfaceC4848e
        /* JADX INFO: renamed from: a */
        public void mo49658a(AppLovinCmpError appLovinCmpError) {
            if (appLovinCmpError == null && C4608m4.this.f56226g != null) {
                C4608m4.this.f56226g.m48441a(true);
            }
            C4608m4.this.m49645b(this.f56244a, this.f56245b);
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.m4$g */
    /* JADX INFO: loaded from: classes6.dex */
    class g implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C4461i4 f56247a;

        g(C4461i4 c4461i4) {
            this.f56247a = c4461i4;
        }

        @Override // java.lang.Runnable
        public void run() {
            C4608m4 c4608m4 = C4608m4.this;
            c4608m4.m49638a(c4608m4.f56224e, this.f56247a, C4608m4.this.f56220a.m52072m0());
        }
    }

    public C4608m4(C5018j c5018j) {
        this.f56220a = c5018j;
        this.f56221b = ((Integer) c5018j.m52027a(C5097sj.f59037q6)).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public Activity m49627a(Dialog dialog) {
        Context context = dialog.getContext();
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (!(context instanceof ContextWrapper)) {
            return null;
        }
        Context baseContext = ((ContextWrapper) context).getBaseContext();
        if (baseContext instanceof Activity) {
            return (Activity) baseContext;
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    private C4461i4 m49629a() {
        List<C4461i4> list = this.f56222c;
        if (list == null) {
            return null;
        }
        for (C4461i4 c4461i4 : list) {
            if (c4461i4.m48692d()) {
                return c4461i4;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public C4461i4 m49633a(String str) {
        List<C4461i4> list = this.f56222c;
        if (list == null) {
            return null;
        }
        for (C4461i4 c4461i4 : list) {
            if (str.equalsIgnoreCase(c4461i4.m48689b())) {
                return c4461i4;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m49634a(AlertDialog alertDialog, Activity activity, DialogInterface dialogInterface) {
        TextView textView = (TextView) alertDialog.findViewById(alertDialog.getContext().getResources().getIdentifier("android:id/alertTitle", null, null));
        textView.setLinkTextColor(textView.getCurrentTextColor());
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        textView.setMaxLines(this.f56221b);
        textView.setMinHeight(AppLovinSdkUtils.dpToPx(activity, 48));
    }

    /* JADX INFO: renamed from: a */
    private void m49635a(C4461i4 c4461i4) {
        AppLovinSdkUtils.runOnUiThreadDelayed(new g(c4461i4), TimeUnit.SECONDS.toMillis(1L));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m49636a(C4461i4 c4461i4, final Activity activity) {
        SpannableString spannableString;
        if (c4461i4 == null) {
            m49648b("Consent flow state is null");
            return;
        }
        this.f56220a.m52003I();
        if (C5030n.m52216a()) {
            this.f56220a.m52003I().m52227a("AppLovinSdk", "Transitioning to state: " + c4461i4);
        }
        if (c4461i4.m48691c() == C4461i4.b.ALERT) {
            if (AbstractC4895r.m50936a(activity)) {
                m49635a(c4461i4);
                return;
            }
            C4497j4 c4497j4 = (C4497j4) c4461i4;
            this.f56227h = c4497j4;
            AlertDialog.Builder builder = new AlertDialog.Builder(activity);
            builder.setCancelable(false);
            for (C4534k4 c4534k4 : c4497j4.m48925e()) {
                b bVar = new b(c4534k4, c4461i4, activity);
                if (c4534k4.m49218c() == C4534k4.a.POSITIVE) {
                    builder.setPositiveButton(c4534k4.m49219d(), bVar);
                } else if (c4534k4.m49218c() == C4534k4.a.NEGATIVE) {
                    builder.setNegativeButton(c4534k4.m49219d(), bVar);
                } else {
                    builder.setNeutralButton(c4534k4.m49219d(), bVar);
                }
            }
            String strM48927g = c4497j4.m48927g();
            if (StringUtils.isValidString(strM48927g)) {
                spannableString = new SpannableString(strM48927g);
                String strM51947a = C5018j.m51947a(C5388R.string.applovin_terms_of_service_text);
                String strM51947a2 = C5018j.m51947a(C5388R.string.applovin_privacy_policy_text);
                if (StringUtils.containsAtLeastOneSubstring(strM48927g, Arrays.asList(strM51947a, strM51947a2))) {
                    Uri uriM48435h = this.f56220a.m52087u().m48435h();
                    if (uriM48435h != null) {
                        StringUtils.addLinks(spannableString, Pattern.compile(strM51947a), new c(uriM48435h, activity), true);
                    }
                    StringUtils.addLinks(spannableString, Pattern.compile(strM51947a2), new d(this.f56220a.m52087u().m48434g(), activity), true);
                }
            } else {
                spannableString = null;
            }
            final AlertDialog alertDialogCreate = builder.setTitle(spannableString).setMessage(c4497j4.m48926f()).create();
            alertDialogCreate.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.applovin.impl.wz
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    this.f60170a.m49634a(alertDialogCreate, activity, dialogInterface);
                }
            });
            this.f56228i = alertDialogCreate;
            alertDialogCreate.show();
            return;
        }
        if (c4461i4.m48691c() == C4461i4.b.EVENT) {
            C4571l4 c4571l4 = (C4571l4) c4461i4;
            String strM49378f = c4571l4.m49378f();
            Map<String, String> mapM49377e = c4571l4.m49377e();
            if (mapM49377e == null) {
                mapM49377e = new HashMap<>(1);
            }
            mapM49377e.put("flow_type", "unified");
            this.f56220a.m52096z().trackEvent(strM49378f, mapM49377e);
            m49645b(c4571l4, activity);
            return;
        }
        if (c4461i4.m48691c() == C4461i4.b.HAS_USER_CONSENT) {
            m49654a(true);
            m49645b(c4461i4, activity);
            return;
        }
        if (c4461i4.m48691c() == C4461i4.b.CMP_LOAD) {
            if (AbstractC4895r.m50936a(activity)) {
                m49635a(c4461i4);
                return;
            } else {
                this.f56220a.m52077p().loadCmp(activity, new e(c4461i4, activity));
                return;
            }
        }
        if (c4461i4.m48691c() == C4461i4.b.CMP_SHOW) {
            if (AbstractC4895r.m50936a(activity)) {
                m49635a(c4461i4);
                return;
            } else {
                this.f56220a.m52096z().trackEvent("cf_start");
                this.f56220a.m52077p().showCmp(activity, new f(c4461i4, activity));
                return;
            }
        }
        if (c4461i4.m48691c() == C4461i4.b.DECISION) {
            C4461i4.a aVarM48687a = c4461i4.m48687a();
            if (aVarM48687a != C4461i4.a.IS_AL_GDPR) {
                m49648b("Invalid consent flow decision type: " + aVarM48687a);
                return;
            }
            AppLovinSdkConfiguration.ConsentFlowUserGeography consentFlowUserGeographyM48432e = this.f56220a.m52087u().m48432e();
            AppLovinSdkConfiguration.ConsentFlowUserGeography consentFlowUserGeography = AppLovinSdkConfiguration.ConsentFlowUserGeography.GDPR;
            m49637a(c4461i4, activity, Boolean.valueOf(this.f56220a.m52083s().getConsentFlowUserGeography() == consentFlowUserGeography || (consentFlowUserGeographyM48432e == consentFlowUserGeography && AbstractC5325yp.m54263c(this.f56220a))));
            return;
        }
        if (c4461i4.m48691c() != C4461i4.b.TERMS_FLOW) {
            if (c4461i4.m48691c() == C4461i4.b.REINIT) {
                m49656c();
                return;
            }
            m49648b("Invalid consent flow destination state: " + c4461i4);
            return;
        }
        List listM48197a = AbstractC4387g4.m48197a(this.f56220a);
        if (listM48197a == null || listM48197a.size() <= 0) {
            m49656c();
            return;
        }
        this.f56220a.m52096z().trackEvent("cf_start");
        this.f56222c = listM48197a;
        m49638a(c4461i4, m49629a(), activity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m49637a(C4461i4 c4461i4, Activity activity, Boolean bool) {
        m49638a(c4461i4, m49633a(c4461i4.m48688a(bool)), activity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m49638a(C4461i4 c4461i4, C4461i4 c4461i5, Activity activity) {
        this.f56224e = c4461i4;
        m49650c(c4461i5, activity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m49645b(C4461i4 c4461i4, Activity activity) {
        m49637a(c4461i4, activity, (Boolean) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m49648b(String str) {
        AbstractC4822p6.m50636a(str, new Object[0]);
        this.f56220a.m51997D().m49510a(C4540ka.f55751S, str, (Map) CollectionUtils.hashMap("details", "Last started states: " + this.f56223d + "\nLast successful state: " + this.f56224e));
        C4424h4.a aVar = this.f56226g;
        if (aVar != null) {
            aVar.m48440a(new C4350f4(C4350f4.f54377f, str));
        }
        m49656c();
    }

    /* JADX INFO: renamed from: c */
    private void m49650c(final C4461i4 c4461i4, final Activity activity) {
        AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.xz
            @Override // java.lang.Runnable
            public final void run() {
                this.f60542b.m49636a(c4461i4, activity);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public void m49653a(List list, Activity activity, C4424h4.b bVar) {
        if (this.f56222c == null) {
            this.f56222c = list;
            this.f56223d = String.valueOf(list);
            this.f56225f = bVar;
            this.f56226g = new C4424h4.a();
            C5018j.m51945a(activity).m50753a(this.f56229j);
            m49638a((C4461i4) null, m49629a(), activity);
            return;
        }
        this.f56220a.m52003I();
        if (C5030n.m52216a()) {
            this.f56220a.m52003I().m52227a("AppLovinSdk", "Unable to start states: " + list);
        }
        this.f56220a.m52003I();
        if (C5030n.m52216a()) {
            this.f56220a.m52003I().m52227a("AppLovinSdk", "Consent flow already in progress for states: " + this.f56222c);
        }
        bVar.mo48444a(new C4424h4.a(new C4350f4(C4350f4.f54376e, "Consent flow is already in progress.")));
    }

    /* JADX INFO: renamed from: a */
    public void m49654a(boolean z2) {
        AbstractC4123a4.m45765b(z2, C5018j.m51984m());
    }

    /* JADX INFO: renamed from: b */
    public boolean m49655b() {
        return this.f56222c != null;
    }

    /* JADX INFO: renamed from: c */
    public void m49656c() {
        C4424h4.a aVar;
        this.f56222c = null;
        this.f56224e = null;
        this.f56220a.m52054e().m50755b(this.f56229j);
        C4424h4.b bVar = this.f56225f;
        if (bVar != null && (aVar = this.f56226g) != null) {
            bVar.mo48444a(aVar);
        }
        this.f56225f = null;
        this.f56226g = null;
    }
}
