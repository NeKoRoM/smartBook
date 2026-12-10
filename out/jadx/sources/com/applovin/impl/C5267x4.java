package com.applovin.impl;

import android.R;
import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.animation.AlphaAnimation;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import com.applovin.creative.MaxCreativeDebuggerActivity;
import com.applovin.creative.MaxCreativeDebuggerDisplayedAdActivity;
import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.C5030n;
import com.applovin.impl.sdk.p038ad.AbstractC4963b;
import com.applovin.impl.sdk.utils.BundleUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkUtils;
import com.applovin.sdk.C5388R;
import com.json.C14170v8;
import com.unity3d.ads.core.domain.AndroidInitializeBoldSDK;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.applovin.impl.x4 */
/* JADX INFO: loaded from: classes2.dex */
public class C5267x4 implements C4902r6.a {

    /* JADX INFO: renamed from: m */
    private static WeakReference f60214m;

    /* JADX INFO: renamed from: n */
    private static final AtomicBoolean f60215n = new AtomicBoolean();

    /* JADX INFO: renamed from: a */
    private final C5018j f60216a;

    /* JADX INFO: renamed from: b */
    private final Context f60217b;

    /* JADX INFO: renamed from: e */
    private final C5230w4 f60220e;

    /* JADX INFO: renamed from: g */
    private C4902r6 f60222g;

    /* JADX INFO: renamed from: h */
    private C4407go f60223h;

    /* JADX INFO: renamed from: i */
    private int f60224i;

    /* JADX INFO: renamed from: j */
    private boolean f60225j;

    /* JADX INFO: renamed from: k */
    private long f60226k;

    /* JADX INFO: renamed from: l */
    private boolean f60227l;

    /* JADX INFO: renamed from: c */
    private final List f60218c = new ArrayList(10);

    /* JADX INFO: renamed from: d */
    private final Object f60219d = new Object();

    /* JADX INFO: renamed from: f */
    private WeakReference f60221f = new WeakReference(null);

    /* JADX INFO: renamed from: com.applovin.impl.x4$a */
    /* JADX INFO: loaded from: classes8.dex */
    class a extends AbstractC4815p {
        a() {
        }

        @Override // com.applovin.impl.AbstractC4815p, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            if (activity instanceof MaxCreativeDebuggerActivity) {
                C5030n.m52222g("AppLovinSdk", "Started Creative Debugger");
                if (!C5267x4.this.m53696h() || C5267x4.f60214m.get() != activity) {
                    MaxCreativeDebuggerActivity maxCreativeDebuggerActivity = (MaxCreativeDebuggerActivity) activity;
                    WeakReference unused = C5267x4.f60214m = new WeakReference(maxCreativeDebuggerActivity);
                    maxCreativeDebuggerActivity.m53114a(C5267x4.this.f60220e, C5267x4.this.f60216a.m52054e());
                }
                C5267x4.f60215n.set(false);
            }
        }

        @Override // com.applovin.impl.AbstractC4815p, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            if (activity instanceof MaxCreativeDebuggerActivity) {
                C5030n.m52222g("AppLovinSdk", "Creative Debugger destroyed");
                WeakReference unused = C5267x4.f60214m = null;
            }
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.x4$b */
    /* JADX INFO: loaded from: classes3.dex */
    class b implements AbstractC4895r.b {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Object f60229a;

        b(Object obj) {
            this.f60229a = obj;
        }

        @Override // com.applovin.impl.AbstractC4895r.b
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void mo49144a(MaxCreativeDebuggerDisplayedAdActivity maxCreativeDebuggerDisplayedAdActivity) {
            maxCreativeDebuggerDisplayedAdActivity.m52572a(new C5195v6(this.f60229a, C5267x4.this.f60216a.m51995B().m52203b()), C5267x4.this.f60216a);
            C5267x4.f60215n.set(false);
        }
    }

    public C5267x4(C5018j c5018j) {
        this.f60216a = c5018j;
        Context contextM51984m = C5018j.m51984m();
        this.f60217b = contextM51984m;
        this.f60220e = new C5230w4(contextM51984m);
    }

    /* JADX INFO: renamed from: a */
    private Bundle m53673a(Object obj) {
        this.f60216a.m52003I();
        if (C5030n.m52216a()) {
            this.f60216a.m52003I().m52227a("CreativeDebuggerService", "Retrieving Ad Review info for ad: " + obj);
        }
        String strM54209a = AbstractC5325yp.m54209a(obj);
        Bundle bundleM53076a = this.f60216a.m52065i().m53076a(strM54209a);
        this.f60216a.m52003I();
        if (C5030n.m52216a()) {
            this.f60216a.m52003I().m52227a("CreativeDebuggerService", "Serve id: " + strM54209a);
        }
        this.f60216a.m52003I();
        if (C5030n.m52216a()) {
            this.f60216a.m52003I().m52227a("CreativeDebuggerService", "Public data: " + bundleM53076a);
        }
        if (bundleM53076a == null) {
            return null;
        }
        for (String str : bundleM53076a.keySet()) {
            Object obj2 = bundleM53076a.get(str);
            bundleM53076a.remove(str);
            BundleUtils.put(StringUtils.toHumanReadableString(str), obj2, bundleM53076a);
        }
        return bundleM53076a;
    }

    /* JADX INFO: renamed from: a */
    private View m53674a(final FrameLayout frameLayout, Activity activity) {
        View view;
        int iDpToPx = AppLovinSdkUtils.dpToPx(activity, 40);
        int i3 = iDpToPx / 10;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iDpToPx, iDpToPx, 8388629);
        layoutParams.setMargins(i3, i3, i3, i3);
        try {
            ImageButton imageButton = new ImageButton(activity);
            imageButton.setImageDrawable(activity.getResources().getDrawable(C5388R.drawable.applovin_ic_white_small));
            imageButton.setScaleType(ImageView.ScaleType.FIT_CENTER);
            imageButton.setPadding(i3, i3, i3, i3 * 2);
            view = imageButton;
        } catch (Throwable unused) {
            Button button = new Button(activity);
            button.setText("ⓘ");
            button.setTextColor(-1);
            button.setAllCaps(false);
            button.setTextSize(2, 20.0f);
            button.setPadding(0, 0, 0, 0);
            view = button;
        }
        view.setLayoutParams(layoutParams);
        view.setBackground(m53692f());
        if (this.f60225j) {
            view.setOnTouchListener(new View.OnTouchListener() { // from class: com.applovin.impl.d90
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view2, MotionEvent motionEvent) {
                    return this.f53935b.m53680a(frameLayout, view2, motionEvent);
                }
            });
        } else {
            view.setOnClickListener(new View.OnClickListener() { // from class: com.applovin.impl.e90
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    this.f54190b.m53676a(view2);
                }
            });
        }
        if (AbstractC5340z3.m54352f()) {
            view.setElevation(AppLovinSdkUtils.dpToPx(activity, 5));
        }
        return view;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m53676a(View view) {
        m53708n();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m53677a(View view, FrameLayout frameLayout) {
        if (view.getParent() != null || this.f60221f.get() == null) {
            return;
        }
        frameLayout.addView(view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m53678a(View view, FrameLayout frameLayout, ViewTreeObserver viewTreeObserver, ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
        if (this.f60226k <= 0 || !this.f60225j) {
            m53683b(view, frameLayout);
        } else {
            view.setVisibility(4);
        }
        if (viewTreeObserver.isAlive()) {
            viewTreeObserver.removeOnGlobalLayoutListener(onGlobalLayoutListener);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ boolean m53680a(FrameLayout frameLayout, View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.f60226k = SystemClock.elapsedRealtime();
            AppLovinSdkUtils.runOnUiThreadDelayed(new Runnable() { // from class: com.applovin.impl.z80
                @Override // java.lang.Runnable
                public final void run() {
                    this.f60870b.m53697i();
                }
            }, TimeUnit.SECONDS.toMillis(10L));
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            if (view.getVisibility() == 0) {
                this.f60226k = 0L;
                m53708n();
            } else {
                m53683b(view, frameLayout);
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    private void m53683b(View view, FrameLayout frameLayout) {
        if (this.f60225j) {
            view.setOnTouchListener(null);
            this.f60226k = 0L;
        }
        frameLayout.removeView(view);
        this.f60221f = new WeakReference(null);
    }

    /* JADX INFO: renamed from: c */
    private boolean m53686c(Object obj) {
        MaxAdFormat format;
        if (obj instanceof AbstractC4963b) {
            format = ((AbstractC4963b) obj).getAdZone().m48377d();
        } else {
            format = obj instanceof AbstractC4360fe ? ((AbstractC4360fe) obj).getFormat() : null;
        }
        return format != null && format.isFullscreenAd();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public void m53689e() {
        if (m53705g() && this.f60221f.get() == null && !m53696h()) {
            Activity activityM50754b = this.f60216a.m52054e().m50754b();
            if (activityM50754b == null) {
                this.f60216a.m52003I();
                if (C5030n.m52216a()) {
                    this.f60216a.m52003I().m52230b("AppLovinSdk", "Failed to display Creative Debugger button");
                    return;
                }
                return;
            }
            View viewFindViewById = activityM50754b.findViewById(R.id.content);
            if (viewFindViewById instanceof FrameLayout) {
                final FrameLayout frameLayout = (FrameLayout) viewFindViewById;
                final View viewM53674a = m53674a(frameLayout, activityM50754b);
                frameLayout.addView(viewM53674a);
                AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
                alphaAnimation.setDuration(150L);
                viewM53674a.startAnimation(alphaAnimation);
                final ViewTreeObserver viewTreeObserver = viewFindViewById.getViewTreeObserver();
                final ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.applovin.impl.b90
                    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                    public final void onGlobalLayout() {
                        this.f53296b.m53677a(viewM53674a, frameLayout);
                    }
                };
                viewTreeObserver.addOnGlobalLayoutListener(onGlobalLayoutListener);
                AppLovinSdkUtils.runOnUiThreadDelayed(new Runnable() { // from class: com.applovin.impl.c90
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f53564b.m53678a(viewM53674a, frameLayout, viewTreeObserver, onGlobalLayoutListener);
                    }
                }, TimeUnit.SECONDS.toMillis(5L));
                this.f60221f = new WeakReference(viewM53674a);
            }
        }
    }

    /* JADX INFO: renamed from: e */
    private void m53691e(Object obj) {
        C5030n.m52222g("AppLovinSdk", "Starting Creative Debugger for current fullscreen ad...");
        AbstractC4895r.m50934a(this.f60217b, MaxCreativeDebuggerDisplayedAdActivity.class, this.f60216a.m52054e(), new b(obj));
    }

    /* JADX INFO: renamed from: f */
    private Drawable m53692f() {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        gradientDrawable.setColor(Color.rgb(5, 131, 170));
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setShape(1);
        gradientDrawable2.setColor(Color.rgb(2, 98, 127));
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{R.attr.state_pressed}, gradientDrawable2);
        stateListDrawable.addState(new int[0], gradientDrawable);
        return stateListDrawable;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public boolean m53696h() {
        WeakReference weakReference = f60214m;
        return (weakReference == null || weakReference.get() == null) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public /* synthetic */ void m53697i() {
        long seconds = TimeUnit.MILLISECONDS.toSeconds(SystemClock.elapsedRealtime() - this.f60226k);
        if (this.f60226k == 0 || seconds < 10) {
            return;
        }
        this.f60216a.m51997D().m49509a(C4540ka.f55763d, "showingMediationDebuggerFromHoldingCreativeDebuggerButton");
        this.f60216a.m52019T0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public /* synthetic */ void m53699j() {
        this.f60224i = 0;
    }

    /* JADX INFO: renamed from: m */
    private void m53700m() {
        this.f60216a.m52054e().m50753a(new a());
    }

    /* JADX INFO: renamed from: a */
    public String m53701a(C5195v6 c5195v6) {
        Object objM53117a = c5195v6.m53117a();
        C4828pc c4828pc = new C4828pc();
        c4828pc.m50670b("Ad Info:\n");
        if (objM53117a instanceof AbstractC4963b) {
            AbstractC4963b abstractC4963b = (AbstractC4963b) objM53117a;
            c4828pc.m50667a(AndroidInitializeBoldSDK.MSG_NETWORK, "APPLOVIN").m50664a(abstractC4963b).m50669b(abstractC4963b);
        } else if (objM53117a instanceof AbstractC4360fe) {
            c4828pc.m50663a((AbstractC4360fe) objM53117a);
        }
        c4828pc.m50665a(this.f60216a);
        c4828pc.m50667a("Epoch Timestamp (ms)", Long.valueOf(c5195v6.m53118b()));
        c4828pc.m50666a("\nDebug Info:\n").m50667a("Platform", "fireos".equals(this.f60216a.m52092x().m52155w()) ? "Fire OS" : C14170v8.f103965d).m50667a("AppLovin SDK Version", AppLovinSdk.VERSION).m50667a("Plugin Version", this.f60216a.m52027a(C5097sj.f58797K3)).m50667a("App Package Name", this.f60217b.getPackageName()).m50667a("Device", String.format("%s %s (%s)", Build.BRAND, Build.MODEL, Build.DEVICE)).m50667a("OS Version", Build.VERSION.RELEASE).m50667a("AppLovin Random Token", this.f60216a.m52026Z()).m50667a("Ad Review Version", C5188v.m53074b()).m50661a(m53673a(objM53117a)).m50667a("User ID", this.f60216a.m52076o0().m53605c() != null ? this.f60216a.m52076o0().m53605c() : "None").m50667a("MD", this.f60216a.m52027a(C5097sj.f59070v));
        return c4828pc.toString();
    }

    @Override // com.applovin.impl.C4902r6.a
    /* JADX INFO: renamed from: a */
    public void mo51185a() {
        int i3 = this.f60224i;
        if (i3 % 2 == 1) {
            this.f60224i = i3 + 1;
        }
        if (this.f60224i / 2 == 2) {
            AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.a90
                @Override // java.lang.Runnable
                public final void run() {
                    this.f52878b.m53689e();
                }
            });
            this.f60224i = 0;
            this.f60223h.m48325a();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m53702a(C5195v6 c5195v6, Context context, boolean z2) {
        Object objM53117a = c5195v6.m53117a();
        String strM53701a = m53701a(c5195v6);
        C4828pc c4828pc = new C4828pc();
        if (z2) {
            c4828pc.m50670b("Please describe the issue you had with this ad:\n\n\n\n");
        }
        c4828pc.m50670b(strM53701a);
        String strM53703b = this.f60216a.m52089v().m53703b(objM53117a);
        if (strM53703b != null) {
            c4828pc.m50666a("\nBid Response:\n");
            c4828pc.m50666a(strM53703b);
        }
        Intent intentCreateChooser = Intent.createChooser(new Intent("android.intent.action.SEND").setType("text/plain").putExtra("android.intent.extra.SUBJECT", objM53117a instanceof AbstractC4963b ? "AppLovin Ad Report" : "MAX Ad Report").putExtra("android.intent.extra.TEXT", c4828pc.toString()).setPackage(null), "Share Ad Report");
        if (!z2) {
            context.startActivity(intentCreateChooser);
            return;
        }
        try {
            context.startActivity(new Intent("android.intent.action.SENDTO", Uri.parse("mailto:")).putExtra("android.intent.extra.SUBJECT", objM53117a instanceof AbstractC4963b ? "AppLovin Ad Report" : "MAX Ad Report").putExtra("android.intent.extra.TEXT", c4828pc.toString()).setPackage("com.google.android.gm"));
        } catch (ActivityNotFoundException unused) {
            context.startActivity(intentCreateChooser);
        }
    }

    /* JADX INFO: renamed from: b */
    public String m53703b(Object obj) {
        JSONObject jSONObjectM53288a;
        if (obj instanceof AbstractC4963b) {
            return ((AbstractC4963b) obj).getOriginalFullResponse().toString();
        }
        if (!(obj instanceof AbstractC4360fe)) {
            return null;
        }
        String strM47969D = ((AbstractC4360fe) obj).m47969D();
        return (!AbstractC5351ze.m54466b(obj) || (jSONObjectM53288a = new C5225w(strM47969D, this.f60216a).m53288a()) == null) ? strM47969D : jSONObjectM53288a.toString();
    }

    @Override // com.applovin.impl.C4902r6.a
    /* JADX INFO: renamed from: b */
    public void mo51186b() {
        if (this.f60224i == 0) {
            this.f60223h = C4407go.m48314a(TimeUnit.SECONDS.toMillis(3L), this.f60216a, new Runnable() { // from class: com.applovin.impl.f90
                @Override // java.lang.Runnable
                public final void run() {
                    this.f54390b.m53699j();
                }
            });
        }
        int i3 = this.f60224i;
        if (i3 % 2 == 0) {
            this.f60224i = i3 + 1;
        }
    }

    /* JADX INFO: renamed from: d */
    public void m53704d(Object obj) {
        if (m53705g() && obj != null) {
            if (!AbstractC5351ze.m54463a(obj) || m53686c(obj)) {
                if (AbstractC5351ze.m54466b(obj) && m53686c(obj)) {
                    return;
                }
                synchronized (this.f60219d) {
                    try {
                        this.f60218c.add(0, new C5195v6(obj, System.currentTimeMillis()));
                        if (this.f60218c.size() > 10) {
                            List list = this.f60218c;
                            list.remove(list.size() - 1);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public boolean m53705g() {
        return ((Boolean) this.f60216a.m52027a(C5097sj.f59040r1)).booleanValue() && this.f60216a.m52058f0().isCreativeDebuggerEnabled();
    }

    /* JADX INFO: renamed from: k */
    public void m53706k() {
        C4902r6 c4902r6 = this.f60222g;
        if (c4902r6 != null) {
            c4902r6.m51184b();
        }
    }

    /* JADX INFO: renamed from: l */
    public void m53707l() {
        if (m53705g()) {
            this.f60225j = ((Boolean) this.f60216a.m52027a(C5097sj.f59048s1)).booleanValue();
            if (this.f60222g == null) {
                this.f60222g = new C4902r6(this.f60216a, this);
            }
            this.f60222g.m51183a();
        }
    }

    /* JADX INFO: renamed from: n */
    public void m53708n() {
        ArrayList arrayList;
        if (m53696h() || !f60215n.compareAndSet(false, true)) {
            C5030n.m52223h("AppLovinSdk", "Creative Debugger is already showing");
            return;
        }
        Object objM52199a = this.f60216a.m51995B().m52199a();
        if (objM52199a != null) {
            m53691e(objM52199a);
            return;
        }
        synchronized (this.f60219d) {
            arrayList = new ArrayList(this.f60218c);
        }
        this.f60220e.m53334a(arrayList, this.f60216a);
        if (!this.f60227l) {
            m53700m();
            this.f60227l = true;
        }
        C5030n.m52222g("AppLovinSdk", "Starting Creative Debugger...");
        AbstractC4895r.m50933a(this.f60217b, MaxCreativeDebuggerActivity.class);
    }
}
