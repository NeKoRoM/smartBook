package com.applovin.impl;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.p038ad.AbstractC4963b;
import com.applovin.sdk.AppLovinSdkUtils;

/* JADX INFO: renamed from: com.applovin.impl.jb */
/* JADX INFO: loaded from: classes4.dex */
public class C4504jb {

    /* JADX INFO: renamed from: a */
    private final C5018j f55455a;

    /* JADX INFO: renamed from: b */
    private final Activity f55456b;

    /* JADX INFO: renamed from: c */
    private AlertDialog f55457c;

    /* JADX INFO: renamed from: d */
    private a f55458d;

    /* JADX INFO: renamed from: com.applovin.impl.jb$a */
    /* JADX INFO: loaded from: classes2.dex */
    public interface a {
        /* JADX INFO: renamed from: b */
        void mo48982b();

        /* JADX INFO: renamed from: c */
        void mo48983c();
    }

    public C4504jb(Activity activity, C5018j c5018j) {
        this.f55455a = c5018j;
        this.f55456b = activity;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m48965a(DialogInterface dialogInterface, int i3) {
        this.f55458d.mo48983c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m48967a(AbstractC4963b abstractC4963b, final Runnable runnable) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this.f55456b);
        builder.setTitle(abstractC4963b.m51749c0());
        String strM51740a0 = abstractC4963b.m51740a0();
        if (AppLovinSdkUtils.isValidString(strM51740a0)) {
            builder.setMessage(strM51740a0);
        }
        builder.setPositiveButton(abstractC4963b.m51745b0(), new DialogInterface.OnClickListener() { // from class: com.applovin.impl.uy
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i3) {
                C4504jb.m48968a(runnable, dialogInterface, i3);
            }
        });
        builder.setCancelable(false);
        this.f55457c = builder.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m48968a(Runnable runnable, DialogInterface dialogInterface, int i3) {
        if (runnable != null) {
            runnable.run();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public /* synthetic */ void m48969b(DialogInterface dialogInterface, int i3) {
        this.f55458d.mo48982b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public /* synthetic */ void m48971c() {
        AlertDialog alertDialog = this.f55457c;
        if (alertDialog != null) {
            alertDialog.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public /* synthetic */ void m48973d() {
        this.f55457c = new AlertDialog.Builder(this.f55456b).setTitle((CharSequence) this.f55455a.m52027a(C5097sj.f58960h1)).setMessage((CharSequence) this.f55455a.m52027a(C5097sj.f58968i1)).setCancelable(false).setPositiveButton((CharSequence) this.f55455a.m52027a(C5097sj.f58984k1), new DialogInterface.OnClickListener() { // from class: com.applovin.impl.xy
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i3) {
                this.f60541b.m48965a(dialogInterface, i3);
            }
        }).setNegativeButton((CharSequence) this.f55455a.m52027a(C5097sj.f58976j1), new DialogInterface.OnClickListener() { // from class: com.applovin.impl.yy
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i3) {
                this.f60737b.m48969b(dialogInterface, i3);
            }
        }).show();
    }

    /* JADX INFO: renamed from: a */
    public void m48977a() {
        this.f55456b.runOnUiThread(new Runnable() { // from class: com.applovin.impl.vy
            @Override // java.lang.Runnable
            public final void run() {
                this.f59926b.m48971c();
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public void m48978a(a aVar) {
        this.f55458d = aVar;
    }

    /* JADX INFO: renamed from: b */
    public void m48979b(final AbstractC4963b abstractC4963b, final Runnable runnable) {
        this.f55456b.runOnUiThread(new Runnable() { // from class: com.applovin.impl.wy
            @Override // java.lang.Runnable
            public final void run() {
                this.f60167b.m48967a(abstractC4963b, runnable);
            }
        });
    }

    /* JADX INFO: renamed from: b */
    public boolean m48980b() {
        AlertDialog alertDialog = this.f55457c;
        if (alertDialog != null) {
            return alertDialog.isShowing();
        }
        return false;
    }

    /* JADX INFO: renamed from: e */
    public void m48981e() {
        this.f55456b.runOnUiThread(new Runnable() { // from class: com.applovin.impl.ty
            @Override // java.lang.Runnable
            public final void run() {
                this.f59312b.m48973d();
            }
        });
    }
}
