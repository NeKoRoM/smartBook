package com.p346my.target;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.view.Display;
import android.view.DisplayCutout;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import com.google.android.gms.drive.DriveFile;
import com.p346my.target.common.MyTargetActivity;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.my.target.u3 */
/* JADX INFO: loaded from: classes9.dex */
public abstract class AbstractC18055u3 implements InterfaceC17805g2, MyTargetActivity.ActivityEngine {

    /* JADX INFO: renamed from: a */
    public final InterfaceC17805g2.a f129256a;

    /* JADX INFO: renamed from: b */
    public boolean f129257b;

    /* JADX INFO: renamed from: c */
    public boolean f129258c;

    /* JADX INFO: renamed from: d */
    public WeakReference f129259d;

    /* JADX INFO: renamed from: e */
    public boolean f129260e;

    /* JADX INFO: renamed from: f */
    public InterfaceC17805g2.b f129261f;

    /* JADX INFO: renamed from: g */
    public Context f129262g;

    public AbstractC18055u3(InterfaceC17805g2.a aVar) {
        this.f129256a = aVar;
    }

    /* JADX INFO: renamed from: a */
    public static AbstractC18055u3 m118001a(AbstractC18005r3 abstractC18005r3, C17807g4 c17807g4, boolean z2, InterfaceC17805g2.a aVar) {
        if (abstractC18005r3 instanceof C17720b4) {
            return C17737c4.m116569a((C17720b4) abstractC18005r3, c17807g4, z2, aVar);
        }
        if (abstractC18005r3 instanceof C18087w3) {
            return C18103x3.m118202a((C18087w3) abstractC18005r3, c17807g4, aVar);
        }
        if (abstractC18005r3 instanceof C18119y3) {
            return C17698a4.m116415a((C18119y3) abstractC18005r3, aVar);
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public InterfaceC17805g2.b m118002a() {
        return this.f129261f;
    }

    @Override // com.p346my.target.InterfaceC17805g2
    /* JADX INFO: renamed from: a */
    public void mo116824a(Context context) {
        if (this.f129260e) {
            AbstractC17864ja.m117087a("InterstitialAdEngine: Unable to open Interstitial Ad twice, please dismiss currently showing ad first");
            return;
        }
        this.f129256a.onStartDisplaying();
        this.f129260e = true;
        MyTargetActivity.activityEngine = this;
        Intent intent = new Intent(context, (Class<?>) MyTargetActivity.class);
        if (!(context instanceof Activity)) {
            intent.addFlags(DriveFile.MODE_READ_ONLY);
        }
        context.startActivity(intent);
    }

    /* JADX INFO: renamed from: a */
    public void m118003a(Window window) {
        window.setFlags(1024, 1024);
    }

    /* JADX INFO: renamed from: a */
    public void m118004a(AbstractC17715b abstractC17715b, Context context) {
        C17779ea.m116730a(abstractC17715b.getStatHolder().m116690b("closedByUser"), context);
        dismiss();
    }

    /* JADX INFO: renamed from: a */
    public final void m118005a(AbstractC17715b abstractC17715b, C17721b5 c17721b5) {
        Context context = this.f129262g;
        if (context == null) {
            return;
        }
        C17779ea.m116730a(abstractC17715b.getStatHolder().m116690b("error"), context);
        if (c17721b5 == null) {
            return;
        }
        c17721b5.m116495b(context);
    }

    @Override // com.p346my.target.InterfaceC17805g2
    /* JADX INFO: renamed from: a */
    public void mo116825a(InterfaceC17805g2.b bVar) {
        this.f129261f = bVar;
    }

    @Override // com.p346my.target.InterfaceC17805g2
    /* JADX INFO: renamed from: b */
    public String mo116826b() {
        return "myTarget";
    }

    @Override // com.p346my.target.InterfaceC17805g2
    /* JADX INFO: renamed from: c */
    public float mo116827c() {
        return 0.0f;
    }

    /* JADX INFO: renamed from: d */
    public abstract boolean mo116420d();

    @Override // com.p346my.target.InterfaceC17805g2
    public void destroy() {
        dismiss();
    }

    @Override // com.p346my.target.InterfaceC17805g2
    public void dismiss() {
        this.f129260e = false;
        WeakReference weakReference = this.f129259d;
        MyTargetActivity myTargetActivity = weakReference == null ? null : (MyTargetActivity) weakReference.get();
        if (myTargetActivity != null) {
            myTargetActivity.finish();
        }
    }

    @Override // com.my.target.common.MyTargetActivity.ActivityEngine
    public void onActivityAttach(MyTargetActivity myTargetActivity) {
        DisplayCutout displayCutout;
        Window window = myTargetActivity.getWindow();
        if (window == null) {
            return;
        }
        window.clearFlags(67108864);
        window.addFlags(Integer.MIN_VALUE);
        window.setStatusBarColor(-16777216);
        View decorView = window.getDecorView();
        if (decorView == null) {
            m118003a(window);
            return;
        }
        decorView.setBackgroundColor(-16777216);
        int i3 = Build.VERSION.SDK_INT;
        if (i3 < 28) {
            displayCutout = null;
        } else if (i3 >= 29) {
            Display display = decorView.getDisplay();
            if (display == null) {
                m118003a(window);
                return;
            }
            displayCutout = display.getCutout();
        } else {
            WindowInsets rootWindowInsets = decorView.getRootWindowInsets();
            if (rootWindowInsets == null) {
                m118003a(window);
                return;
            }
            displayCutout = rootWindowInsets.getDisplayCutout();
        }
        if (displayCutout == null) {
            m118003a(window);
        }
    }

    @Override // com.my.target.common.MyTargetActivity.ActivityEngine
    public final boolean onActivityBackPressed() {
        return mo116420d();
    }

    public void onActivityCreate(MyTargetActivity myTargetActivity, Intent intent, FrameLayout frameLayout) {
        myTargetActivity.setTheme(R.style.Theme.NoTitleBar);
        this.f129262g = myTargetActivity.getApplicationContext();
        this.f129259d = new WeakReference(myTargetActivity);
        this.f129256a.onDisplay();
    }

    public void onActivityDestroy() {
        this.f129260e = false;
        this.f129259d = null;
        this.f129256a.onDismiss();
        this.f129262g = null;
    }

    @Override // com.my.target.common.MyTargetActivity.ActivityEngine
    public boolean onActivityOptionsItemSelected(MenuItem menuItem) {
        return false;
    }

    public void onActivityPause() {
        this.f129257b = false;
    }

    public void onActivityResume() {
        this.f129257b = true;
    }

    @Override // com.my.target.common.MyTargetActivity.ActivityEngine
    public void onActivityStart() {
    }

    public void onActivityStop() {
    }
}
