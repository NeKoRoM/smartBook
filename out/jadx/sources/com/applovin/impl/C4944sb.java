package com.applovin.impl;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Handler;
import android.os.StrictMode;
import android.text.TextUtils;
import android.view.ViewGroup;
import androidx.p504lifecycle.Lifecycle;
import com.applovin.adview.AppLovinFullscreenActivity;
import com.applovin.adview.AppLovinFullscreenAdViewObserver;
import com.applovin.adview.AppLovinInterstitialAdDialog;
import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.C5030n;
import com.applovin.impl.sdk.p038ad.AbstractC4963b;
import com.applovin.impl.sdk.p038ad.AppLovinAdImpl;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdClickListener;
import com.applovin.sdk.AppLovinAdDisplayListener;
import com.applovin.sdk.AppLovinAdLoadListener;
import com.applovin.sdk.AppLovinAdSize;
import com.applovin.sdk.AppLovinAdVideoPlaybackListener;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkUtils;
import com.google.android.gms.drive.DriveFile;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.applovin.impl.sb */
/* JADX INFO: loaded from: classes.dex */
public class C4944sb implements AppLovinInterstitialAdDialog {

    /* JADX INFO: renamed from: a */
    protected final C5018j f57977a;

    /* JADX INFO: renamed from: b */
    private final WeakReference f57978b;

    /* JADX INFO: renamed from: c */
    private final Map f57979c = Collections.synchronizedMap(new HashMap());

    /* JADX INFO: renamed from: d */
    private volatile AppLovinAdLoadListener f57980d;

    /* JADX INFO: renamed from: e */
    private volatile AppLovinAdDisplayListener f57981e;

    /* JADX INFO: renamed from: f */
    private volatile AppLovinAdVideoPlaybackListener f57982f;

    /* JADX INFO: renamed from: g */
    private volatile AppLovinAdClickListener f57983g;

    /* JADX INFO: renamed from: h */
    private volatile AbstractC4963b f57984h;

    /* JADX INFO: renamed from: com.applovin.impl.sb$a */
    class a implements AppLovinAdLoadListener {
        a() {
        }

        @Override // com.applovin.sdk.AppLovinAdLoadListener
        public void adReceived(AppLovinAd appLovinAd) {
        }

        @Override // com.applovin.sdk.AppLovinAdLoadListener
        public void failedToReceiveAd(int i3) {
            C4944sb.this.m51474b(i3);
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.sb$b */
    /* JADX INFO: loaded from: classes12.dex */
    class b implements AbstractC4788o9.d {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Context f57986a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ AppLovinFullscreenAdViewObserver f57987b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ ViewGroup f57988c;

        b(Context context, AppLovinFullscreenAdViewObserver appLovinFullscreenAdViewObserver, ViewGroup viewGroup) {
            this.f57986a = context;
            this.f57987b = appLovinFullscreenAdViewObserver;
            this.f57988c = viewGroup;
        }

        @Override // com.applovin.impl.AbstractC4788o9.d
        /* JADX INFO: renamed from: a */
        public void mo45483a(AbstractC4788o9 abstractC4788o9) {
            if (AbstractC4895r.m50936a((Activity) this.f57986a)) {
                C5030n.m52223h("InterstitialAdDialogWrapper", "Failed to show interstitial: attempting to show ad when parent activity is finishing");
                C4944sb.m51468a(C4944sb.this.f57984h, C4944sb.this.f57981e, "Failed to show interstitial: attempting to show ad when parent activity is finishing", null, null);
                return;
            }
            this.f57987b.setPresenter(abstractC4788o9);
            try {
                abstractC4788o9.mo50406a(this.f57988c);
            } catch (Throwable th) {
                String str = "Failed to show interstitial: presenter threw exception " + th;
                C5030n.m52223h("InterstitialAdDialogWrapper", str);
                C4944sb.m51468a(C4944sb.this.f57984h, C4944sb.this.f57981e, str, null, null);
            }
        }

        @Override // com.applovin.impl.AbstractC4788o9.d
        /* JADX INFO: renamed from: a */
        public void mo45484a(String str, Throwable th) {
            C4944sb.m51468a(C4944sb.this.f57984h, C4944sb.this.f57981e, str, th, null);
        }
    }

    public C4944sb(AppLovinSdk appLovinSdk, Context context) {
        if (appLovinSdk == null) {
            throw new IllegalArgumentException("No sdk specified");
        }
        if (context == null) {
            throw new IllegalArgumentException("No context specified");
        }
        this.f57977a = appLovinSdk.m54599a();
        this.f57978b = new WeakReference(context);
    }

    /* JADX INFO: renamed from: a */
    private String m51456a(AppLovinAd appLovinAd, AppLovinAd appLovinAd2, Context context) {
        if (context == null) {
            C5030n.m52223h("InterstitialAdDialogWrapper", "Failed to show interstitial: stale activity reference provided");
            return "Failed to show interstitial: stale activity reference provided";
        }
        if (appLovinAd == null) {
            C5030n.m52223h("InterstitialAdDialogWrapper", "Unable to retrieve the loaded ad: " + appLovinAd2);
            return "Unable to retrieve the loaded ad";
        }
        if (!((AppLovinAdImpl) appLovinAd).hasShown() || !((Boolean) this.f57977a.m52027a(C5097sj.f58809M1)).booleanValue()) {
            return null;
        }
        C5030n.m52223h("InterstitialAdDialogWrapper", "Attempting to show ad again: " + appLovinAd);
        return "Attempting to show ad again";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m51457a(int i3) {
        if (this.f57980d != null) {
            this.f57980d.failedToReceiveAd(i3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m51458a(Context context) {
        this.f57977a.m52003I();
        if (C5030n.m52216a()) {
            this.f57977a.m52003I().m52227a("InterstitialAdDialogWrapper", "Presenting ad in a fullscreen activity");
        }
        m51475b(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m51459a(final Context context, long j3) {
        new Handler(context.getMainLooper()).postDelayed(new Runnable() { // from class: com.applovin.impl.o50
            @Override // java.lang.Runnable
            public final void run() {
                this.f57086b.m51458a(context);
            }
        }, j3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m51460a(final Context context, final ViewGroup viewGroup, final AppLovinFullscreenAdViewObserver appLovinFullscreenAdViewObserver, long j3) {
        new Handler(context.getMainLooper()).postDelayed(new Runnable() { // from class: com.applovin.impl.l50
            @Override // java.lang.Runnable
            public final void run() {
                this.f55961b.m51461a(viewGroup, context, appLovinFullscreenAdViewObserver);
            }
        }, j3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m51461a(ViewGroup viewGroup, Context context, AppLovinFullscreenAdViewObserver appLovinFullscreenAdViewObserver) {
        this.f57977a.m52003I();
        if (C5030n.m52216a()) {
            this.f57977a.m52003I().m52227a("InterstitialAdDialogWrapper", "Presenting ad in a containerView(" + viewGroup + ")");
        }
        viewGroup.setBackgroundColor(-16777216);
        AbstractC4788o9.m50386a(this.f57984h, this.f57983g, this.f57981e, this.f57982f, this.f57979c, this.f57977a, (Activity) context, new b(context, appLovinFullscreenAdViewObserver, viewGroup));
    }

    /* JADX INFO: renamed from: a */
    private void m51465a(AbstractC4963b abstractC4963b, final Context context) {
        m51485i();
        this.f57977a.m52056f().m51608a(abstractC4963b);
        this.f57984h = abstractC4963b;
        final long jM51483g = m51483g();
        this.f57977a.m52003I();
        if (C5030n.m52216a()) {
            this.f57977a.m52003I().m52227a("InterstitialAdDialogWrapper", "Presenting ad with delay " + jM51483g + "ms...");
        }
        if (((Boolean) this.f57977a.m52027a(C5097sj.f58892Y0)).booleanValue()) {
            this.f57977a.m52059g().m51860a(this.f57984h);
        }
        m51466a(abstractC4963b, context, new Runnable() { // from class: com.applovin.impl.m50
            @Override // java.lang.Runnable
            public final void run() {
                this.f56260b.m51459a(context, jM51483g);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    private void m51466a(AbstractC4963b abstractC4963b, Context context, final Runnable runnable) {
        if (!TextUtils.isEmpty(abstractC4963b.m51704I()) || !abstractC4963b.m51757e1() || AbstractC4313e4.m47463a(context) || !(context instanceof Activity)) {
            runnable.run();
            return;
        }
        AlertDialog alertDialogCreate = new AlertDialog.Builder(context).setTitle(abstractC4963b.m51714P()).setMessage(abstractC4963b.m51712O()).setPositiveButton(abstractC4963b.m51711N(), (DialogInterface.OnClickListener) null).create();
        alertDialogCreate.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.applovin.impl.j50
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                runnable.run();
            }
        });
        alertDialogCreate.show();
    }

    /* JADX INFO: renamed from: a */
    private void m51467a(AbstractC4963b abstractC4963b, final ViewGroup viewGroup, final AppLovinFullscreenAdViewObserver appLovinFullscreenAdViewObserver, final Context context) {
        m51485i();
        this.f57977a.m52056f().m51608a(abstractC4963b);
        this.f57984h = abstractC4963b;
        final long jM51483g = m51483g();
        this.f57977a.m52003I();
        if (C5030n.m52216a()) {
            this.f57977a.m52003I().m52227a("InterstitialAdDialogWrapper", "Presenting ad with delay " + jM51483g + "ms...");
        }
        if (((Boolean) this.f57977a.m52027a(C5097sj.f58892Y0)).booleanValue()) {
            this.f57977a.m52059g().m51860a(this.f57984h);
        }
        m51466a(abstractC4963b, context, new Runnable() { // from class: com.applovin.impl.i50
            @Override // java.lang.Runnable
            public final void run() {
                this.f55107b.m51460a(context, viewGroup, appLovinFullscreenAdViewObserver, jM51483g);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public static void m51468a(AbstractC4963b abstractC4963b, AppLovinAdDisplayListener appLovinAdDisplayListener, String str, Throwable th, AppLovinFullscreenActivity appLovinFullscreenActivity) {
        C5030n.m52220c("InterstitialAdDialogWrapper", str, th);
        if (appLovinAdDisplayListener instanceof InterfaceC4827pb) {
            AbstractC4358fc.m47858a(appLovinAdDisplayListener, str);
        } else {
            AbstractC4358fc.m47888b(appLovinAdDisplayListener, abstractC4963b);
        }
        if (appLovinFullscreenActivity != null) {
            appLovinFullscreenActivity.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m51469a(AppLovinAd appLovinAd) {
        if (this.f57980d != null) {
            this.f57980d.adReceived(appLovinAd);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m51470a(AppLovinAd appLovinAd, String str) {
        if (this.f57981e != null) {
            if (this.f57981e instanceof InterfaceC4827pb) {
                ((InterfaceC4827pb) this.f57981e).onAdDisplayFailed(str);
            } else {
                this.f57981e.adHidden(appLovinAd);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m51471a(AppLovinAdLoadListener appLovinAdLoadListener) {
        this.f57977a.m52067j().loadNextAd(AppLovinAdSize.INTERSTITIAL, appLovinAdLoadListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m51474b(final int i3) {
        AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.n50
            @Override // java.lang.Runnable
            public final void run() {
                this.f56868b.m51457a(i3);
            }
        });
    }

    /* JADX INFO: renamed from: b */
    private void m51475b(Context context) {
        Intent intent = new Intent(context, (Class<?>) AppLovinFullscreenActivity.class);
        intent.putExtra("com.applovin.interstitial.sdk_key", this.f57977a.m52043a0());
        AppLovinFullscreenActivity.parentInterstitialWrapper = this;
        if (this.f57977a.m52054e().m50752a() == null && ((Boolean) this.f57977a.m52027a(C5097sj.f58731B2)).booleanValue()) {
            intent.addFlags(8388608);
        }
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
        if (context instanceof Activity) {
            context.startActivity(intent);
            ((Activity) context).overridePendingTransition(0, 0);
        } else {
            intent.addFlags(DriveFile.MODE_READ_ONLY);
            context.startActivity(intent);
        }
        StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m51476b(final AppLovinAd appLovinAd) {
        AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.k50
            @Override // java.lang.Runnable
            public final void run() {
                this.f55720b.m51469a(appLovinAd);
            }
        });
    }

    /* JADX INFO: renamed from: e */
    private Context m51480e() {
        return (Context) this.f57978b.get();
    }

    /* JADX INFO: renamed from: g */
    private long m51483g() {
        String str = this.f57977a.m52058f0().getExtraParameters().get("fullscreen_ad_display_delay_enabled");
        if (str == null || Boolean.parseBoolean(str)) {
            return Math.max(0L, ((Long) this.f57977a.m52027a(C5097sj.f58922c2)).longValue());
        }
        return 0L;
    }

    /* JADX INFO: renamed from: i */
    private void m51485i() {
        if (this.f57977a.m52054e().m50752a() == null) {
            this.f57977a.m51996C().m46810c(C4207ba.f53315r);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m51486a() {
        this.f57983g = null;
        this.f57980d = null;
        this.f57982f = null;
        this.f57981e = null;
    }

    /* JADX INFO: renamed from: b */
    public AppLovinAdClickListener m51487b() {
        return this.f57983g;
    }

    /* JADX INFO: renamed from: c */
    public AppLovinAdDisplayListener m51488c() {
        return this.f57981e;
    }

    /* JADX INFO: renamed from: d */
    public AppLovinAdVideoPlaybackListener m51489d() {
        return this.f57982f;
    }

    /* JADX INFO: renamed from: f */
    public AbstractC4963b m51490f() {
        return this.f57984h;
    }

    /* JADX INFO: renamed from: h */
    public Map m51491h() {
        return this.f57979c;
    }

    @Override // com.applovin.adview.AppLovinInterstitialAdDialog
    public void setAdClickListener(AppLovinAdClickListener appLovinAdClickListener) {
        this.f57983g = appLovinAdClickListener;
    }

    @Override // com.applovin.adview.AppLovinInterstitialAdDialog
    public void setAdDisplayListener(AppLovinAdDisplayListener appLovinAdDisplayListener) {
        this.f57981e = appLovinAdDisplayListener;
    }

    @Override // com.applovin.adview.AppLovinInterstitialAdDialog
    public void setAdLoadListener(AppLovinAdLoadListener appLovinAdLoadListener) {
        this.f57980d = appLovinAdLoadListener;
    }

    @Override // com.applovin.adview.AppLovinInterstitialAdDialog
    public void setAdVideoPlaybackListener(AppLovinAdVideoPlaybackListener appLovinAdVideoPlaybackListener) {
        this.f57982f = appLovinAdVideoPlaybackListener;
    }

    @Override // com.applovin.adview.AppLovinInterstitialAdDialog
    public void setExtraInfo(String str, Object obj) {
        if (str == null) {
            throw new IllegalArgumentException("No key specified");
        }
        this.f57979c.put(str, obj);
    }

    @Override // com.applovin.adview.AppLovinInterstitialAdDialog
    public void show() {
        m51471a(new a());
    }

    @Override // com.applovin.adview.AppLovinInterstitialAdDialog
    public void showAndRender(AppLovinAd appLovinAd) {
        AppLovinAd appLovinAdM54203a = AbstractC5325yp.m54203a(appLovinAd, this.f57977a);
        Context contextM51480e = m51480e();
        String strM51456a = m51456a(appLovinAdM54203a, appLovinAd, contextM51480e);
        if (StringUtils.isValidString(strM51456a)) {
            m51470a(appLovinAd, strM51456a);
        } else {
            m51465a((AbstractC4963b) appLovinAdM54203a, contextM51480e);
        }
    }

    @Override // com.applovin.adview.AppLovinInterstitialAdDialog
    public void showAndRender(AppLovinAd appLovinAd, ViewGroup viewGroup, Lifecycle lifecycle) {
        if (viewGroup == null || lifecycle == null) {
            C5030n.m52223h("InterstitialAdDialogWrapper", "Failed to show interstitial: attempting to show ad with null container view or lifecycle object");
            m51470a(appLovinAd, "Failed to show interstitial: attempting to show ad with null container view or lifecycle object");
            return;
        }
        AppLovinAd appLovinAdM54203a = AbstractC5325yp.m54203a(appLovinAd, this.f57977a);
        Context contextM51480e = m51480e();
        String strM51456a = m51456a(appLovinAdM54203a, appLovinAd, contextM51480e);
        if (StringUtils.isValidString(strM51456a)) {
            m51470a(appLovinAd, strM51456a);
            return;
        }
        AppLovinFullscreenAdViewObserver appLovinFullscreenAdViewObserver = new AppLovinFullscreenAdViewObserver(lifecycle, this, this.f57977a);
        lifecycle.mo31327a(appLovinFullscreenAdViewObserver);
        m51467a((AbstractC4963b) appLovinAdM54203a, viewGroup, appLovinFullscreenAdViewObserver, contextM51480e);
    }

    public String toString() {
        return "AppLovinInterstitialAdDialog{}";
    }
}
