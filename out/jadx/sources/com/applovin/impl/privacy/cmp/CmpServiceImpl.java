package com.applovin.impl.privacy.cmp;

import android.app.Activity;
import android.os.Bundle;
import androidx.annotation.NonNull;
import com.applovin.impl.AbstractC5325yp;
import com.applovin.impl.C4607m3;
import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.C5030n;
import com.applovin.sdk.AppLovinCmpError;
import com.applovin.sdk.AppLovinCmpService;
import com.applovin.sdk.AppLovinSdkUtils;

/* JADX INFO: loaded from: classes4.dex */
public class CmpServiceImpl implements AppLovinCmpService, C4849a.d {

    /* JADX INFO: renamed from: a */
    private final C5018j f57420a;

    /* JADX INFO: renamed from: b */
    private final C4607m3 f57421b;

    /* JADX INFO: renamed from: c */
    private C4849a f57422c = m50730b();

    /* JADX INFO: renamed from: d */
    private InterfaceC4847d f57423d;

    /* JADX INFO: renamed from: e */
    private InterfaceC4848e f57424e;

    /* JADX INFO: renamed from: com.applovin.impl.privacy.cmp.CmpServiceImpl$a */
    /* JADX INFO: loaded from: classes11.dex */
    class C4844a implements InterfaceC4847d {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ AppLovinCmpService.OnCompletedListener f57425a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Activity f57426b;

        /* JADX INFO: renamed from: com.applovin.impl.privacy.cmp.CmpServiceImpl$a$a */
        /* JADX INFO: loaded from: classes8.dex */
        class a implements InterfaceC4848e {
            a() {
            }

            @Override // com.applovin.impl.privacy.cmp.CmpServiceImpl.InterfaceC4848e
            /* JADX INFO: renamed from: a */
            public void mo49658a(AppLovinCmpError appLovinCmpError) {
                C4844a.this.f57425a.onCompleted(appLovinCmpError);
            }
        }

        C4844a(AppLovinCmpService.OnCompletedListener onCompletedListener, Activity activity) {
            this.f57425a = onCompletedListener;
            this.f57426b = activity;
        }

        @Override // com.applovin.impl.privacy.cmp.CmpServiceImpl.InterfaceC4847d
        /* JADX INFO: renamed from: a */
        public void mo49657a(AppLovinCmpError appLovinCmpError) {
            if (appLovinCmpError != null) {
                this.f57425a.onCompleted(appLovinCmpError);
            } else {
                CmpServiceImpl.this.showCmp(this.f57426b, new a());
            }
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.privacy.cmp.CmpServiceImpl$b */
    /* JADX INFO: loaded from: classes12.dex */
    class RunnableC4845b implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Activity f57429a;

        RunnableC4845b(Activity activity) {
            this.f57429a = activity;
        }

        @Override // java.lang.Runnable
        public void run() {
            CmpServiceImpl.this.f57422c.m50742a(this.f57429a, CmpServiceImpl.this.f57421b, CmpServiceImpl.this);
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.privacy.cmp.CmpServiceImpl$c */
    /* JADX INFO: loaded from: classes3.dex */
    class RunnableC4846c implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Activity f57431a;

        RunnableC4846c(Activity activity) {
            this.f57431a = activity;
        }

        @Override // java.lang.Runnable
        public void run() {
            CmpServiceImpl.this.f57422c.m50744b(this.f57431a, CmpServiceImpl.this.f57421b, CmpServiceImpl.this);
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.privacy.cmp.CmpServiceImpl$d */
    /* JADX INFO: loaded from: classes2.dex */
    public interface InterfaceC4847d {
        /* JADX INFO: renamed from: a */
        void mo49657a(AppLovinCmpError appLovinCmpError);
    }

    /* JADX INFO: renamed from: com.applovin.impl.privacy.cmp.CmpServiceImpl$e */
    /* JADX INFO: loaded from: classes6.dex */
    public interface InterfaceC4848e {
        /* JADX INFO: renamed from: a */
        void mo49658a(AppLovinCmpError appLovinCmpError);
    }

    public CmpServiceImpl(C5018j c5018j) {
        this.f57420a = c5018j;
        this.f57421b = new C4607m3(c5018j.m52087u().m48432e());
    }

    /* JADX INFO: renamed from: a */
    private void m50728a() {
        C4849a c4849a = this.f57422c;
        if (c4849a == null) {
            return;
        }
        c4849a.m50741a();
    }

    /* JADX INFO: renamed from: a */
    private void m50729a(AppLovinCmpError appLovinCmpError) {
        InterfaceC4847d interfaceC4847d = this.f57423d;
        if (interfaceC4847d == null) {
            return;
        }
        interfaceC4847d.mo49657a(appLovinCmpError);
        this.f57423d = null;
    }

    /* JADX INFO: renamed from: b */
    private C4849a m50730b() {
        if (AbstractC5325yp.m54238a("com.google.android.ump.ConsentForm")) {
            return new C4849a(this.f57420a);
        }
        if (!this.f57420a.m52087u().m48437j()) {
            return null;
        }
        C5030n.m52223h("AppLovinSdk", "Could not load Google UMP. Please add the Google User Messaging Platform SDK into your application. Instructions can be found here: https://developers.applovin.com/en/android/overview/terms-and-privacy-policy-flow#enabling-google-ump");
        return null;
    }

    /* JADX INFO: renamed from: b */
    private void m50732b(AppLovinCmpError appLovinCmpError) {
        InterfaceC4848e interfaceC4848e = this.f57424e;
        if (interfaceC4848e == null) {
            return;
        }
        interfaceC4848e.mo49658a(appLovinCmpError);
        this.f57424e = null;
    }

    /* JADX INFO: renamed from: c */
    private void m50733c() {
        if (hasSupportedCmp()) {
            this.f57422c.m50745c();
        }
    }

    @Override // com.applovin.sdk.AppLovinCmpService
    public boolean hasSupportedCmp() {
        return this.f57422c != null;
    }

    public void loadCmp(Activity activity, InterfaceC4847d interfaceC4847d) {
        if (!hasSupportedCmp()) {
            interfaceC4847d.mo49657a(new CmpErrorImpl(AppLovinCmpError.Code.INTEGRATION_ERROR, "A supported CMP is not integrated"));
            return;
        }
        this.f57423d = interfaceC4847d;
        RunnableC4845b runnableC4845b = new RunnableC4845b(activity);
        if (this.f57422c.m50746d()) {
            AppLovinSdkUtils.runOnUiThread(runnableC4845b);
        } else {
            runnableC4845b.run();
        }
    }

    @Override // com.applovin.impl.privacy.cmp.C4849a.d
    public void onFlowHidden(Bundle bundle) {
        m50732b((AppLovinCmpError) null);
        m50728a();
    }

    @Override // com.applovin.impl.privacy.cmp.C4849a.d
    public void onFlowLoadFailed(CmpErrorImpl cmpErrorImpl) {
        m50729a(cmpErrorImpl);
        m50728a();
    }

    @Override // com.applovin.impl.privacy.cmp.C4849a.d
    public void onFlowLoaded(Bundle bundle) {
        m50729a((AppLovinCmpError) null);
    }

    @Override // com.applovin.impl.privacy.cmp.C4849a.d
    public void onFlowShowFailed(CmpErrorImpl cmpErrorImpl) {
        m50732b(cmpErrorImpl);
        m50728a();
    }

    public void showCmp(Activity activity, InterfaceC4848e interfaceC4848e) {
        RunnableC4846c runnableC4846c = new RunnableC4846c(activity);
        this.f57424e = interfaceC4848e;
        if (this.f57422c.m50747e()) {
            AppLovinSdkUtils.runOnUiThread(runnableC4846c);
        } else {
            runnableC4846c.run();
        }
    }

    @Override // com.applovin.sdk.AppLovinCmpService
    public void showCmpForExistingUser(@NonNull Activity activity, @NonNull AppLovinCmpService.OnCompletedListener onCompletedListener) {
        this.f57420a.m52003I();
        if (C5030n.m52216a()) {
            this.f57420a.m52003I().m52227a("AppLovinCmpService", "showCmpForExistingUser(activity=" + activity + ", completedListener=" + onCompletedListener + ")");
        }
        if (!hasSupportedCmp()) {
            onCompletedListener.onCompleted(new CmpErrorImpl(AppLovinCmpError.Code.INTEGRATION_ERROR, "A supported CMP is not integrated"));
        } else {
            m50733c();
            loadCmp(activity, new C4844a(onCompletedListener, activity));
        }
    }

    @NonNull
    public String toString() {
        return "[CmpService]";
    }
}
