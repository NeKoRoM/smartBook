package com.applovin.adview;

import android.R;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Process;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.webkit.WebView;
import android.window.OnBackInvokedCallback;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.applovin.impl.AbstractC4788o9;
import com.applovin.impl.AbstractC4895r;
import com.applovin.impl.AbstractC5325yp;
import com.applovin.impl.AbstractC5340z3;
import com.applovin.impl.C4577la;
import com.applovin.impl.C4932s;
import com.applovin.impl.C4944sb;
import com.applovin.impl.C5097sj;
import com.applovin.impl.C5124t9;
import com.applovin.impl.C5171uj;
import com.applovin.impl.C5264x1;
import com.applovin.impl.InterfaceC4939s6;
import com.applovin.impl.adview.activity.FullscreenAdService;
import com.applovin.impl.adview.activity.ServiceConnectionC4138a;
import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.C5030n;
import com.applovin.impl.sdk.p038ad.AbstractC4963b;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkSettings;
import com.json.C14170v8;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
public class AppLovinFullscreenActivity extends Activity implements InterfaceC4939s6 {

    @SuppressLint({"StaticFieldLeak"})
    public static C4944sb parentInterstitialWrapper;

    /* JADX INFO: renamed from: a */
    private C5018j f52455a;

    /* JADX INFO: renamed from: b */
    private AbstractC4788o9 f52456b;

    /* JADX INFO: renamed from: c */
    private final AtomicBoolean f52457c = new AtomicBoolean(true);

    /* JADX INFO: renamed from: d */
    private ServiceConnectionC4138a f52458d;

    /* JADX INFO: renamed from: f */
    private C4033b f52459f;

    /* JADX INFO: renamed from: g */
    private boolean f52460g;

    /* JADX INFO: renamed from: h */
    private C5264x1 f52461h;

    /* JADX INFO: renamed from: i */
    private long f52462i;

    /* JADX INFO: renamed from: com.applovin.adview.AppLovinFullscreenActivity$a */
    /* JADX INFO: loaded from: classes7.dex */
    class C4032a implements AbstractC4788o9.d {
        C4032a() {
        }

        @Override // com.applovin.impl.AbstractC4788o9.d
        /* JADX INFO: renamed from: a */
        public void mo45483a(AbstractC4788o9 abstractC4788o9) {
            AppLovinFullscreenActivity.this.f52456b = abstractC4788o9;
            abstractC4788o9.mo50435y();
        }

        @Override // com.applovin.impl.AbstractC4788o9.d
        /* JADX INFO: renamed from: a */
        public void mo45484a(String str, Throwable th) {
            C4944sb.m51468a(AppLovinFullscreenActivity.parentInterstitialWrapper.m51490f(), AppLovinFullscreenActivity.parentInterstitialWrapper.m51488c(), str, th, AppLovinFullscreenActivity.this);
        }
    }

    /* JADX INFO: renamed from: com.applovin.adview.AppLovinFullscreenActivity$b */
    /* JADX INFO: loaded from: classes6.dex */
    private static class C4033b implements OnBackInvokedCallback {

        /* JADX INFO: renamed from: a */
        private final Runnable f52464a;

        protected C4033b(Runnable runnable) {
            this.f52464a = runnable;
        }

        @Override // android.window.OnBackInvokedCallback
        public void onBackInvoked() {
            this.f52464a.run();
        }
    }

    /* JADX INFO: renamed from: a */
    private void m45477a() {
        C4944sb c4944sb;
        C5018j c5018j = this.f52455a;
        if (c5018j == null || !((Boolean) c5018j.m52027a(C5097sj.f58953g2)).booleanValue() || (c4944sb = parentInterstitialWrapper) == null || c4944sb.m51490f() == null) {
            return;
        }
        AbstractC4963b abstractC4963bM51490f = parentInterstitialWrapper.m51490f();
        List listM51761g = abstractC4963bM51490f.m51761g();
        if (CollectionUtils.isEmpty(listM51761g)) {
            return;
        }
        C4932s c4932s = (C4932s) listM51761g.get(0);
        JSONObject jSONObject = new JSONObject();
        JsonUtils.putStringIfValid(jSONObject, "app_killed_postback_url", c4932s.m51327c());
        JsonUtils.putStringIfValid(jSONObject, "app_killed_postback_backup_url", c4932s.m51325a());
        this.f52455a.m52064h0().m53209b(C5171uj.f59646O, jSONObject.toString());
        this.f52455a.m52064h0().m53209b(C5171uj.f59644M, Long.valueOf(System.currentTimeMillis()));
        this.f52455a.m52064h0().m53209b(C5171uj.f59647P, CollectionUtils.toJsonString(C4577la.m49483a(abstractC4963bM51490f), JsonUtils.EMPTY_JSON));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m45479a(Long l2) {
        this.f52462i += l2.longValue();
        this.f52455a.m52064h0().m53209b(C5171uj.f59645N, Long.valueOf(this.f52462i));
    }

    /* JADX INFO: renamed from: b */
    private void m45480b() {
        C5018j c5018j = this.f52455a;
        if (c5018j == null || !((Boolean) c5018j.m52027a(C5097sj.f58961h2)).booleanValue()) {
            return;
        }
        final Long l2 = (Long) this.f52455a.m52027a(C5097sj.f58969i2);
        this.f52461h = C5264x1.m53664a(l2.longValue(), true, this.f52455a, new Runnable() { // from class: com.applovin.adview.b
            @Override // java.lang.Runnable
            public final void run() {
                this.f52471b.m45479a(l2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public void m45482c() {
        AbstractC4788o9 abstractC4788o9 = this.f52456b;
        if (abstractC4788o9 != null) {
            abstractC4788o9.m50429s();
        }
        if (AbstractC5325yp.m54272e(getApplicationContext())) {
            super.onBackPressed();
        }
    }

    @Override // com.applovin.impl.InterfaceC4939s6
    public void dismiss() {
        if (AbstractC5340z3.m54358l() && this.f52459f != null) {
            getOnBackInvokedDispatcher().unregisterOnBackInvokedCallback(this.f52459f);
            this.f52459f = null;
        }
        AbstractC4788o9 abstractC4788o9 = this.f52456b;
        if (abstractC4788o9 != null) {
            abstractC4788o9.mo50417f();
        } else {
            finish();
        }
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        m45482c();
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(@NonNull Configuration configuration) {
        super.onConfigurationChanged(configuration);
        AbstractC4788o9 abstractC4788o9 = this.f52456b;
        if (abstractC4788o9 != null) {
            abstractC4788o9.m50405a(configuration);
        }
    }

    @Override // android.app.Activity
    protected void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        if (bundle != null && parentInterstitialWrapper == null) {
            C5030n.m52225j("AppLovinFullscreenActivity", "Dismissing ad. Activity was destroyed while in background.");
            dismiss();
            return;
        }
        try {
            requestWindowFeature(1);
        } catch (Throwable th) {
            C5030n.m52220c("AppLovinFullscreenActivity", "Failed to request window feature", th);
        }
        getWindow().setFlags(1024, 1024);
        getWindow().addFlags(16777216);
        getWindow().addFlags(128);
        View viewFindViewById = findViewById(R.id.content);
        viewFindViewById.setBackgroundColor(-16777216);
        String stringExtra = getIntent().getStringExtra("com.applovin.interstitial.sdk_key");
        if (TextUtils.isEmpty(stringExtra)) {
            C4944sb c4944sb = parentInterstitialWrapper;
            if (c4944sb != null && c4944sb.m51490f() != null) {
                C4944sb.m51468a(parentInterstitialWrapper.m51490f(), parentInterstitialWrapper.m51488c(), "Empty SDK key", null, this);
            }
            finish();
            return;
        }
        C5018j c5018jM54599a = AppLovinSdk.getInstance(stringExtra, new AppLovinSdkSettings(this), this).m54599a();
        this.f52455a = c5018jM54599a;
        this.f52460g = ((Boolean) c5018jM54599a.m52027a(C5097sj.f59105z2)).booleanValue();
        viewFindViewById.setFitsSystemWindows(true);
        AbstractC4895r.m50935a(this.f52460g, this);
        if (AbstractC5340z3.m54358l() && ((Boolean) this.f52455a.m52027a(C5097sj.f58841Q5)).booleanValue()) {
            this.f52459f = new C4033b(new Runnable() { // from class: com.applovin.adview.a
                @Override // java.lang.Runnable
                public final void run() {
                    this.f52470b.m45482c();
                }
            });
            getOnBackInvokedDispatcher().registerOnBackInvokedCallback(0, this.f52459f);
        }
        m45477a();
        m45480b();
        C4944sb c4944sb2 = parentInterstitialWrapper;
        if (c4944sb2 != null) {
            AbstractC4788o9.m50386a(c4944sb2.m51490f(), parentInterstitialWrapper.m51487b(), parentInterstitialWrapper.m51488c(), parentInterstitialWrapper.m51489d(), parentInterstitialWrapper.m51491h(), this.f52455a, this, new C4032a());
            return;
        }
        Intent intent = new Intent(this, (Class<?>) FullscreenAdService.class);
        ServiceConnectionC4138a serviceConnectionC4138a = new ServiceConnectionC4138a(this, this.f52455a);
        this.f52458d = serviceConnectionC4138a;
        bindService(intent, serviceConnectionC4138a, 1);
        if (AbstractC5340z3.m54356j()) {
            String str = this.f52455a.m52058f0().getExtraParameters().get("disable_set_data_dir_suffix");
            if (StringUtils.isValidString(str) && Boolean.parseBoolean(str)) {
                return;
            }
            try {
                WebView.setDataDirectorySuffix(String.valueOf(Process.myPid()));
            } catch (Throwable unused) {
            }
        }
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        C5018j c5018j = this.f52455a;
        if (c5018j != null && ((Boolean) c5018j.m52027a(C5097sj.f58953g2)).booleanValue()) {
            this.f52455a.m52064h0().m53208b(C5171uj.f59644M);
            this.f52455a.m52064h0().m53208b(C5171uj.f59646O);
            this.f52455a.m52064h0().m53208b(C5171uj.f59647P);
        }
        if (this.f52461h != null) {
            this.f52455a.m52064h0().m53208b(C5171uj.f59645N);
            this.f52461h.m53667a();
            this.f52461h = null;
        }
        ServiceConnectionC4138a serviceConnectionC4138a = this.f52458d;
        if (serviceConnectionC4138a != null) {
            try {
                unbindService(serviceConnectionC4138a);
            } catch (Throwable unused) {
            }
        }
        AbstractC4788o9 abstractC4788o9 = this.f52456b;
        if (abstractC4788o9 != null) {
            if (!abstractC4788o9.m50421j()) {
                this.f52456b.mo50417f();
            }
            this.f52456b.mo50430t();
        }
        parentInterstitialWrapper = null;
        super.onDestroy();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i3, KeyEvent keyEvent) {
        AbstractC4788o9 abstractC4788o9 = this.f52456b;
        if (abstractC4788o9 != null) {
            abstractC4788o9.m50402a(i3, keyEvent);
        }
        return super.onKeyDown(i3, keyEvent);
    }

    @Override // android.app.Activity
    protected void onPause() {
        super.onPause();
        AbstractC4788o9 abstractC4788o9 = this.f52456b;
        if (abstractC4788o9 != null) {
            abstractC4788o9.mo50431u();
        }
    }

    @Override // android.app.Activity
    protected void onResume() {
        AbstractC4788o9 abstractC4788o9;
        try {
            super.onResume();
            if (this.f52457c.get() || (abstractC4788o9 = this.f52456b) == null) {
                return;
            }
            abstractC4788o9.mo50432v();
        } catch (IllegalArgumentException e3) {
            this.f52455a.m52003I();
            if (C5030n.m52216a()) {
                this.f52455a.m52003I().m52228a("AppLovinFullscreenActivity", "Error was encountered in onResume().", e3);
            }
            this.f52455a.m51997D().m49517a("AppLovinFullscreenActivity", C14170v8.h.f104203u0, e3);
            dismiss();
        }
    }

    @Override // android.app.Activity
    protected void onStop() {
        super.onStop();
        AbstractC4788o9 abstractC4788o9 = this.f52456b;
        if (abstractC4788o9 != null) {
            abstractC4788o9.m50433w();
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z2) {
        if (this.f52456b != null) {
            if (!this.f52457c.getAndSet(false) || (this.f52456b instanceof C5124t9)) {
                this.f52456b.mo50414b(z2);
            }
            if (z2) {
                AbstractC4895r.m50935a(this.f52460g, this);
            }
        }
        super.onWindowFocusChanged(z2);
    }

    public void setPresenter(@Nullable AbstractC4788o9 abstractC4788o9) {
        this.f52456b = abstractC4788o9;
    }
}
