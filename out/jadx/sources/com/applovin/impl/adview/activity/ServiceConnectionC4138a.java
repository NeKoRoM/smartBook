package com.applovin.impl.adview.activity;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.text.TextUtils;
import com.applovin.adview.AppLovinFullscreenActivity;
import com.applovin.impl.AbstractC4788o9;
import com.applovin.impl.C4420h0;
import com.applovin.impl.C4944sb;
import com.applovin.impl.C5174um;
import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.C5030n;
import com.applovin.impl.sdk.p038ad.AbstractC4963b;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdClickListener;
import com.applovin.sdk.AppLovinAdDisplayListener;
import com.applovin.sdk.AppLovinAdLoadListener;
import com.applovin.sdk.AppLovinAdVideoPlaybackListener;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.applovin.impl.adview.activity.a */
/* JADX INFO: loaded from: classes.dex */
public class ServiceConnectionC4138a implements ServiceConnection {

    /* JADX INFO: renamed from: a */
    private final C5018j f52974a;

    /* JADX INFO: renamed from: b */
    private final C5030n f52975b;

    /* JADX INFO: renamed from: c */
    private final WeakReference f52976c;

    /* JADX INFO: renamed from: d */
    private final AtomicBoolean f52977d = new AtomicBoolean();

    /* JADX INFO: renamed from: e */
    private Messenger f52978e;

    /* JADX INFO: renamed from: com.applovin.impl.adview.activity.a$a */
    /* JADX INFO: loaded from: classes11.dex */
    class a implements AppLovinAdLoadListener {

        /* JADX INFO: renamed from: com.applovin.impl.adview.activity.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: loaded from: classes13.dex */
        class C28230a implements AbstractC4788o9.d {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ AppLovinFullscreenActivity f52980a;

            /* JADX INFO: renamed from: b */
            final /* synthetic */ AppLovinAd f52981b;

            /* JADX INFO: renamed from: c */
            final /* synthetic */ b f52982c;

            C28230a(AppLovinFullscreenActivity appLovinFullscreenActivity, AppLovinAd appLovinAd, b bVar) {
                this.f52980a = appLovinFullscreenActivity;
                this.f52981b = appLovinAd;
                this.f52982c = bVar;
            }

            @Override // com.applovin.impl.AbstractC4788o9.d
            /* JADX INFO: renamed from: a */
            public void mo45483a(AbstractC4788o9 abstractC4788o9) {
                this.f52980a.setPresenter(abstractC4788o9);
                abstractC4788o9.mo50435y();
            }

            @Override // com.applovin.impl.AbstractC4788o9.d
            /* JADX INFO: renamed from: a */
            public void mo45484a(String str, Throwable th) {
                C4944sb.m51468a((AbstractC4963b) this.f52981b, this.f52982c, str, th, this.f52980a);
            }
        }

        a() {
        }

        @Override // com.applovin.sdk.AppLovinAdLoadListener
        public void adReceived(AppLovinAd appLovinAd) {
        }

        @Override // com.applovin.sdk.AppLovinAdLoadListener
        public void failedToReceiveAd(int i3) {
            ServiceConnectionC4138a.this.m45960a();
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.adview.activity.a$b */
    /* JADX INFO: loaded from: classes5.dex */
    private class b implements AppLovinAdDisplayListener, AppLovinAdClickListener, AppLovinAdVideoPlaybackListener {
        private b() {
        }

        /* synthetic */ b(ServiceConnectionC4138a serviceConnectionC4138a, a aVar) {
            this();
        }

        /* JADX INFO: renamed from: a */
        private void m45967a(Bundle bundle, FullscreenAdService.EnumC4137c enumC4137c) {
            Message messageObtain = Message.obtain((Handler) null, enumC4137c.m45958b());
            if (bundle != null) {
                messageObtain.setData(bundle);
            }
            try {
                ServiceConnectionC4138a.this.f52978e.send(messageObtain);
            } catch (RemoteException e3) {
                C5030n unused = ServiceConnectionC4138a.this.f52975b;
                if (C5030n.m52216a()) {
                    ServiceConnectionC4138a.this.f52975b.m52228a("AppLovinFullscreenActivity", "Failed to forward callback (" + enumC4137c.m45958b() + ")", e3);
                }
            }
        }

        /* JADX INFO: renamed from: a */
        private void m45968a(FullscreenAdService.EnumC4137c enumC4137c) {
            m45967a(null, enumC4137c);
        }

        @Override // com.applovin.sdk.AppLovinAdClickListener
        public void adClicked(AppLovinAd appLovinAd) {
            m45968a(FullscreenAdService.EnumC4137c.AD_CLICKED);
        }

        @Override // com.applovin.sdk.AppLovinAdDisplayListener
        public void adDisplayed(AppLovinAd appLovinAd) {
            m45968a(FullscreenAdService.EnumC4137c.AD_DISPLAYED);
        }

        @Override // com.applovin.sdk.AppLovinAdDisplayListener
        public void adHidden(AppLovinAd appLovinAd) {
            m45968a(FullscreenAdService.EnumC4137c.AD_HIDDEN);
        }

        @Override // com.applovin.sdk.AppLovinAdVideoPlaybackListener
        public void videoPlaybackBegan(AppLovinAd appLovinAd) {
            m45968a(FullscreenAdService.EnumC4137c.AD_VIDEO_STARTED);
        }

        @Override // com.applovin.sdk.AppLovinAdVideoPlaybackListener
        public void videoPlaybackEnded(AppLovinAd appLovinAd, double d3, boolean z2) {
            Bundle bundle = new Bundle();
            bundle.putDouble("percent_viewed", d3);
            bundle.putBoolean("fully_watched", z2);
            m45967a(bundle, FullscreenAdService.EnumC4137c.AD_VIDEO_ENDED);
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.adview.activity.a$c */
    /* JADX INFO: loaded from: classes12.dex */
    private static class c extends Handler {

        /* JADX INFO: renamed from: a */
        private final WeakReference f52985a;

        private c(ServiceConnectionC4138a serviceConnectionC4138a) {
            this.f52985a = new WeakReference(serviceConnectionC4138a);
        }

        /* synthetic */ c(ServiceConnectionC4138a serviceConnectionC4138a, a aVar) {
            this(serviceConnectionC4138a);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            ServiceConnectionC4138a serviceConnectionC4138a;
            if (message.what != FullscreenAdService.EnumC4137c.AD.m45958b() || (serviceConnectionC4138a = (ServiceConnectionC4138a) this.f52985a.get()) == null) {
                super.handleMessage(message);
            } else {
                serviceConnectionC4138a.m45962a(message.getData().getString(FullscreenAdService.DATA_KEY_RAW_FULL_AD_RESPONSE));
            }
        }
    }

    public ServiceConnectionC4138a(AppLovinFullscreenActivity appLovinFullscreenActivity, C5018j c5018j) {
        this.f52974a = c5018j;
        this.f52975b = c5018j.m52003I();
        this.f52976c = new WeakReference(appLovinFullscreenActivity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m45960a() {
        AppLovinFullscreenActivity appLovinFullscreenActivity = (AppLovinFullscreenActivity) this.f52976c.get();
        if (appLovinFullscreenActivity != null) {
            if (C5030n.m52216a()) {
                this.f52975b.m52227a("AppLovinFullscreenActivity", "Dismissing...");
            }
            appLovinFullscreenActivity.dismiss();
        } else if (C5030n.m52216a()) {
            this.f52975b.m52230b("AppLovinFullscreenActivity", "Unable to dismiss parent Activity");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m45962a(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            String string = JsonUtils.getString(jSONObject, "zone_id", "");
            if (!TextUtils.isEmpty(string)) {
                this.f52974a.m52066i0().m52697a(new C5174um(jSONObject, C4420h0.m48366a(string), true, new a(), this.f52974a));
                return;
            }
            throw new IllegalStateException("No zone identifier found in ad response: " + jSONObject);
        } catch (JSONException e3) {
            if (C5030n.m52216a()) {
                this.f52975b.m52228a("AppLovinFullscreenActivity", "Unable to process ad: " + str, e3);
            }
            m45960a();
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        if (this.f52977d.compareAndSet(false, true)) {
            if (C5030n.m52216a()) {
                this.f52975b.m52227a("AppLovinFullscreenActivity", "Fullscreen ad service connected to " + componentName);
            }
            this.f52978e = new Messenger(iBinder);
            Message messageObtain = Message.obtain((Handler) null, FullscreenAdService.EnumC4137c.AD.m45958b());
            messageObtain.replyTo = new Messenger(new c(this, null));
            try {
                if (C5030n.m52216a()) {
                    this.f52975b.m52227a("AppLovinFullscreenActivity", "Requesting ad from FullscreenAdService...");
                }
                this.f52978e.send(messageObtain);
            } catch (RemoteException e3) {
                if (C5030n.m52216a()) {
                    this.f52975b.m52228a("AppLovinFullscreenActivity", "Failed to send ad request message to FullscreenAdService", e3);
                }
                m45960a();
            }
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        if (this.f52977d.compareAndSet(true, false) && C5030n.m52216a()) {
            this.f52975b.m52227a("AppLovinFullscreenActivity", "FullscreenAdService disconnected from " + componentName);
        }
    }
}
