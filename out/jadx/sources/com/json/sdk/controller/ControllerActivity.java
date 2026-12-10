package com.json.sdk.controller;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.json.C13439el;
import com.json.C13582i9;
import com.json.C13682l;
import com.json.C13726m;
import com.json.C13826n5;
import com.json.C13832nb;
import com.json.C13910pf;
import com.json.C13950qi;
import com.json.C14066sf;
import com.json.C14090t2;
import com.json.C14170v8;
import com.json.C14187vp;
import com.json.C14251xf;
import com.json.C14303yu;
import com.json.InterfaceC13358ce;
import com.json.InterfaceC13374cu;
import com.json.InterfaceC13669kn;
import com.json.mediationsdk.logger.IronLog;
import com.json.sdk.utils.Logger;
import com.json.sdk.utils.SDKUtils;

/* JADX INFO: loaded from: classes4.dex */
public class ControllerActivity extends Activity implements InterfaceC13669kn, InterfaceC13374cu {

    /* JADX INFO: renamed from: n */
    private static final String f102990n = "ControllerActivity";

    /* JADX INFO: renamed from: o */
    private static final int f102991o = 1;

    /* JADX INFO: renamed from: p */
    private static String f102992p = "removeWebViewContainerView | mContainer is null";

    /* JADX INFO: renamed from: q */
    private static String f102993q = "removeWebViewContainerView | view is null";

    /* JADX INFO: renamed from: a */
    private String f102994a;

    /* JADX INFO: renamed from: b */
    private C14057v f102995b;

    /* JADX INFO: renamed from: c */
    private RelativeLayout f102996c;

    /* JADX INFO: renamed from: d */
    private FrameLayout f102997d;

    /* JADX INFO: renamed from: e */
    private InterfaceC13358ce f102998e;

    /* JADX INFO: renamed from: g */
    private String f103000g;

    /* JADX INFO: renamed from: k */
    private C14090t2 f103004k;

    /* JADX INFO: renamed from: l */
    private boolean f103005l;

    /* JADX INFO: renamed from: m */
    private boolean f103006m;
    public int currentRequestedRotation = -1;

    /* JADX INFO: renamed from: f */
    private boolean f102999f = false;

    /* JADX INFO: renamed from: h */
    private Handler f103001h = new Handler();

    /* JADX INFO: renamed from: i */
    private final Runnable f103002i = new RunnableC14020a();

    /* JADX INFO: renamed from: j */
    final RelativeLayout.LayoutParams f103003j = new RelativeLayout.LayoutParams(-1, -1);

    /* JADX INFO: renamed from: com.ironsource.sdk.controller.ControllerActivity$a */
    class RunnableC14020a implements Runnable {
        RunnableC14020a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ControllerActivity.this.getWindow().getDecorView().setSystemUiVisibility(SDKUtils.getActivityUIFlags(ControllerActivity.this.f102999f));
        }
    }

    /* JADX INFO: renamed from: com.ironsource.sdk.controller.ControllerActivity$b */
    /* JADX INFO: loaded from: classes12.dex */
    class ViewOnSystemUiVisibilityChangeListenerC14021b implements View.OnSystemUiVisibilityChangeListener {
        ViewOnSystemUiVisibilityChangeListenerC14021b() {
        }

        @Override // android.view.View.OnSystemUiVisibilityChangeListener
        public void onSystemUiVisibilityChange(int i3) {
            if ((i3 & 4098) == 0) {
                ControllerActivity.this.f103001h.removeCallbacks(ControllerActivity.this.f103002i);
                ControllerActivity.this.f103001h.postDelayed(ControllerActivity.this.f103002i, 500L);
            }
        }
    }

    /* JADX INFO: renamed from: com.ironsource.sdk.controller.ControllerActivity$c */
    /* JADX INFO: loaded from: classes5.dex */
    class RunnableC14022c implements Runnable {
        RunnableC14022c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ControllerActivity.this.getWindow().addFlags(128);
        }
    }

    /* JADX INFO: renamed from: com.ironsource.sdk.controller.ControllerActivity$d */
    /* JADX INFO: loaded from: classes13.dex */
    class RunnableC14023d implements Runnable {
        RunnableC14023d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ControllerActivity.this.getWindow().clearFlags(128);
        }
    }

    /* JADX INFO: renamed from: a */
    private View m97850a(ViewGroup viewGroup) {
        return m97860d() ? viewGroup.findViewById(1) : C13910pf.m97425a().mo97429a(this.f102994a).getPresentingView();
    }

    /* JADX INFO: renamed from: a */
    private FrameLayout m97851a(String str) {
        return !m97857b(str) ? this.f102995b.m98187s() : C14303yu.m99091a(getApplicationContext(), C13910pf.m97425a().mo97429a(str).getPresentingView());
    }

    /* JADX INFO: renamed from: a */
    private void m97852a() {
        runOnUiThread(new RunnableC14023d());
    }

    @SuppressLint({"SourceLockedOrientationActivity"})
    /* JADX INFO: renamed from: a */
    private void m97853a(String str, int i3) {
        int i4;
        if (str != null) {
            if (C14170v8.h.f104129C.equalsIgnoreCase(str)) {
                m97863g();
                return;
            }
            if (C14170v8.h.f104131D.equalsIgnoreCase(str)) {
                m97864h();
                return;
            }
            if (C14170v8.h.f104137G.equalsIgnoreCase(str)) {
                if (!this.f102998e.mo93904B(this)) {
                    return;
                } else {
                    i4 = 1;
                }
            } else if (getRequestedOrientation() != -1) {
                return;
            } else {
                i4 = 4;
            }
            setRequestedOrientation(i4);
        }
    }

    /* JADX INFO: renamed from: b */
    private void m97856b() {
        String str = f102990n;
        Logger.m98226i(str, "clearWebviewController");
        C14057v c14057v = this.f102995b;
        if (c14057v == null) {
            Logger.m98226i(str, "clearWebviewController, null");
            return;
        }
        c14057v.m98166a(C14057v.u.Gone);
        this.f102995b.m98150C();
        this.f102995b.m98151D();
        this.f102995b.m98179g(this.f103000g, "onDestroy");
    }

    /* JADX INFO: renamed from: b */
    private boolean m97857b(String str) {
        return (TextUtils.isEmpty(str) || str.equals(Integer.toString(1))) ? false : true;
    }

    /* JADX INFO: renamed from: c */
    private void m97859c() {
        Intent intent = getIntent();
        m97853a(intent.getStringExtra(C14170v8.h.f104125A), intent.getIntExtra(C14170v8.h.f104127B, 0));
    }

    /* JADX INFO: renamed from: d */
    private boolean m97860d() {
        return this.f102994a == null;
    }

    /* JADX INFO: renamed from: e */
    private void m97861e() {
        runOnUiThread(new RunnableC14022c());
    }

    /* JADX INFO: renamed from: f */
    private void m97862f() {
        ViewGroup viewGroup;
        try {
            if (this.f102996c == null) {
                throw new Exception(f102992p);
            }
            ViewGroup viewGroup2 = (ViewGroup) this.f102997d.getParent();
            View viewM97850a = m97850a(viewGroup2);
            if (viewM97850a == null) {
                throw new Exception(f102993q);
            }
            if (isFinishing() && (viewGroup = (ViewGroup) viewM97850a.getParent()) != null) {
                viewGroup.removeView(viewM97850a);
            }
            viewGroup2.removeView(this.f102997d);
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            C14251xf.m98941a(C14187vp.f104362s, new C14066sf().m98233a(C13832nb.f102259A, e3.getMessage()).m98234a());
            Logger.m98226i(f102990n, "removeWebViewContainerView fail " + e3.getMessage());
        }
    }

    /* JADX INFO: renamed from: g */
    private void m97863g() {
        String str;
        String str2;
        int iMo93911I = this.f102998e.mo93911I(this);
        String str3 = f102990n;
        Logger.m98226i(str3, "setInitiateLandscapeOrientation");
        if (iMo93911I != 0) {
            if (iMo93911I == 2) {
                str2 = "ROTATION_180";
            } else if (iMo93911I == 3) {
                str2 = "ROTATION_270 Right Landscape";
            } else {
                if (iMo93911I != 1) {
                    Logger.m98226i(str3, "No Rotation");
                    return;
                }
                str = "ROTATION_90 Left Landscape";
            }
            Logger.m98226i(str3, str2);
            setRequestedOrientation(8);
            return;
        }
        str = "ROTATION_0";
        Logger.m98226i(str3, str);
        setRequestedOrientation(0);
    }

    @SuppressLint({"SourceLockedOrientationActivity"})
    /* JADX INFO: renamed from: h */
    private void m97864h() {
        String str;
        int iMo93911I = this.f102998e.mo93911I(this);
        String str2 = f102990n;
        Logger.m98226i(str2, "setInitiatePortraitOrientation");
        if (iMo93911I == 0) {
            str = "ROTATION_0";
        } else if (iMo93911I == 2) {
            Logger.m98226i(str2, "ROTATION_180");
            setRequestedOrientation(9);
            return;
        } else if (iMo93911I == 1) {
            str = "ROTATION_270 Right Landscape";
        } else {
            if (iMo93911I != 3) {
                Logger.m98226i(str2, "No Rotation");
                return;
            }
            str = "ROTATION_90 Left Landscape";
        }
        Logger.m98226i(str2, str);
        setRequestedOrientation(1);
    }

    @Override // com.json.InterfaceC13669kn
    public boolean onBackButtonPressed() {
        onBackPressed();
        return true;
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        Logger.m98226i(f102990n, "onBackPressed");
        if (C13826n5.m97066a().m97067a(this)) {
            return;
        }
        super.onBackPressed();
    }

    @Override // com.json.InterfaceC13669kn
    public void onCloseRequested() {
        finish();
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f102998e = C13439el.m94407N().mo94422f();
        try {
            new C13726m(this).mo95272a();
            new C13682l(this).mo95272a();
            C14057v c14057v = (C14057v) C13950qi.m97601a((Context) this).mo97616a().m97966j();
            this.f102995b = c14057v;
            c14057v.m98187s().setId(1);
            this.f102995b.m98157a((InterfaceC13669kn) this);
            this.f102995b.m98156a((InterfaceC13374cu) this);
            Intent intent = getIntent();
            this.f103000g = intent.getStringExtra(C14170v8.h.f104186m);
            this.f102999f = intent.getBooleanExtra(C14170v8.h.f104204v, false);
            this.f102994a = intent.getStringExtra("adViewId");
            this.f103005l = false;
            this.f103006m = intent.getBooleanExtra(C14170v8.h.f104213z0, false);
            if (this.f102999f) {
                getWindow().getDecorView().setOnSystemUiVisibilityChangeListener(new ViewOnSystemUiVisibilityChangeListenerC14021b());
                runOnUiThread(this.f103002i);
            }
            RelativeLayout relativeLayout = new RelativeLayout(this);
            this.f102996c = relativeLayout;
            setContentView(relativeLayout, this.f103003j);
            this.f102997d = m97851a(this.f102994a);
            if (this.f102996c.findViewById(1) == null && this.f102997d.getParent() != null) {
                finish();
            }
            m97859c();
            this.f102996c.addView(this.f102997d, this.f103003j);
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            IronLog.INTERNAL.error(e3.toString());
            finish();
        }
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        String str = f102990n;
        Logger.m98226i(str, "onDestroy");
        m97862f();
        if (this.f103005l) {
            return;
        }
        Logger.m98226i(str, "onDestroy | destroyedFromBackground");
        m97856b();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i3, KeyEvent keyEvent) {
        if (i3 == 4 && this.f102995b.m98193y()) {
            this.f102995b.m98192x();
            return true;
        }
        if (this.f102999f && (i3 == 25 || i3 == 24)) {
            this.f103001h.removeCallbacks(this.f103002i);
            this.f103001h.postDelayed(this.f103002i, 500L);
        }
        return super.onKeyDown(i3, keyEvent);
    }

    @Override // com.json.InterfaceC13669kn
    public void onOrientationChanged(String str, int i3) {
        m97853a(str, i3);
    }

    @Override // android.app.Activity
    protected void onPause() {
        super.onPause();
        Logger.m98226i(f102990n, "onPause, isFinishing=" + isFinishing());
        C14055t.m98028a(this);
        C14057v c14057v = this.f102995b;
        if (c14057v != null) {
            c14057v.mo97942a((Context) this);
            if (!this.f103006m) {
                this.f102995b.m98149B();
            }
            this.f102995b.m98169a(false, C14170v8.h.f104162Z);
            this.f102995b.m98179g(this.f103000g, C14170v8.h.f104201t0);
        }
        if (isFinishing()) {
            this.f103005l = true;
            m97856b();
        }
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        Logger.m98226i(f102990n, C14170v8.h.f104203u0);
        C14057v c14057v = this.f102995b;
        if (c14057v != null) {
            c14057v.mo97958b(this);
            if (!this.f103006m) {
                this.f102995b.m98153F();
            }
            this.f102995b.m98169a(true, C14170v8.h.f104162Z);
            this.f102995b.m98179g(this.f103000g, C14170v8.h.f104203u0);
        }
        C14055t.m98030b(this);
    }

    @Override // android.app.Activity
    protected void onStart() {
        super.onStart();
        Logger.m98226i(f102990n, "onStart");
        C14057v c14057v = this.f102995b;
        if (c14057v != null) {
            c14057v.m98179g(this.f103000g, "onStart");
        }
    }

    @Override // android.app.Activity
    protected void onStop() {
        super.onStop();
        Logger.m98226i(f102990n, "onStop");
        C14057v c14057v = this.f102995b;
        if (c14057v != null) {
            c14057v.m98179g(this.f103000g, "onStop");
        }
    }

    @Override // android.app.Activity
    protected void onUserLeaveHint() {
        super.onUserLeaveHint();
        Logger.m98226i(f102990n, "onUserLeaveHint");
        C14057v c14057v = this.f102995b;
        if (c14057v != null) {
            c14057v.m98179g(this.f103000g, "onUserLeaveHint");
        }
    }

    @Override // com.json.InterfaceC13374cu
    public void onVideoEnded() {
        toggleKeepScreen(false);
    }

    @Override // com.json.InterfaceC13374cu
    public void onVideoPaused() {
        toggleKeepScreen(false);
    }

    @Override // com.json.InterfaceC13374cu
    public void onVideoResumed() {
        toggleKeepScreen(true);
    }

    @Override // com.json.InterfaceC13374cu
    public void onVideoStarted() {
        toggleKeepScreen(true);
    }

    @Override // com.json.InterfaceC13374cu
    public void onVideoStopped() {
        toggleKeepScreen(false);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z2) {
        super.onWindowFocusChanged(z2);
        if (this.f102999f && z2) {
            runOnUiThread(this.f103002i);
        }
    }

    @Override // android.app.Activity
    public void setRequestedOrientation(int i3) {
        if (this.currentRequestedRotation != i3) {
            Logger.m98226i(f102990n, "Rotation: Req = " + i3 + " Curr = " + this.currentRequestedRotation);
            this.currentRequestedRotation = i3;
            super.setRequestedOrientation(i3);
        }
    }

    public void toggleKeepScreen(boolean z2) {
        if (z2) {
            m97861e();
        } else {
            m97852a();
        }
    }
}
