package com.p346my.target;

import android.R;
import android.content.Context;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import com.google.android.gms.games.GamesStatusCodes;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.my.target.n6 */
/* JADX INFO: loaded from: classes10.dex */
public final class C17928n6 implements DialogC17870k.a, C17769e0.a {

    /* JADX INFO: renamed from: a */
    public final C17911m6 f128606a;

    /* JADX INFO: renamed from: b */
    public C17727bb f128607b;

    /* JADX INFO: renamed from: c */
    public WeakReference f128608c;

    /* JADX INFO: renamed from: d */
    public WeakReference f128609d;

    /* JADX INFO: renamed from: e */
    public a f128610e;

    /* JADX INFO: renamed from: f */
    public C18009r7 f128611f;

    /* JADX INFO: renamed from: g */
    public C17769e0 f128612g;

    /* JADX INFO: renamed from: h */
    public boolean f128613h;

    /* JADX INFO: renamed from: i */
    public boolean f128614i;

    /* JADX INFO: renamed from: com.my.target.n6$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo117413a(C17911m6 c17911m6, String str, Context context);
    }

    public C17928n6(C17911m6 c17911m6) {
        this.f128606a = c17911m6;
    }

    /* JADX INFO: renamed from: a */
    public static C17928n6 m117406a(C17911m6 c17911m6) {
        return new C17928n6(c17911m6);
    }

    /* JADX INFO: renamed from: a */
    public void m117407a(Context context) {
        DialogC17870k dialogC17870kM117096a = DialogC17870k.m117096a(this, context);
        this.f128608c = new WeakReference(dialogC17870kM117096a);
        try {
            dialogC17870kM117096a.show();
        } catch (Throwable th) {
            th.printStackTrace();
            AbstractC17864ja.m117088b("Unable to start video dialog! Check myTarget MediaAdView, maybe it was created with non-Activity context");
            mo116815q();
        }
    }

    @Override // com.p346my.target.C17769e0.a
    /* JADX INFO: renamed from: a */
    public void mo116703a(WebView webView) {
        C18009r7 c18009r7 = this.f128611f;
        if (c18009r7 == null) {
            return;
        }
        c18009r7.m117759a(webView, new C18009r7.b[0]);
        this.f128611f.m117764c();
    }

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ void m117408a(ProgressBar progressBar) {
        m117409a(this.f128612g, progressBar);
    }

    /* JADX INFO: renamed from: a */
    public final void m117409a(C17769e0 c17769e0, ProgressBar progressBar) {
        this.f128611f = C18009r7.m117750a(this.f128606a, 1, null, c17769e0.getContext());
        this.f128609d = new WeakReference(c17769e0);
        progressBar.setVisibility(8);
        c17769e0.setVisibility(0);
        C17727bb c17727bb = this.f128607b;
        if (c17727bb != null) {
            c17727bb.m116537d();
        }
        C17727bb c17727bbM116526b = C17727bb.m116526b(this.f128606a.getViewability(), this.f128606a.getStatHolder());
        this.f128607b = c17727bbM116526b;
        if (this.f128614i) {
            c17727bbM116526b.m116535b(c17769e0);
        }
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void m117412b(DialogC17870k dialogC17870k) {
        if (dialogC17870k.isShowing()) {
            dialogC17870k.dismiss();
        }
    }

    @Override // com.p346my.target.DialogC17870k.a
    /* JADX INFO: renamed from: a */
    public void mo116811a(final DialogC17870k dialogC17870k, FrameLayout frameLayout) {
        C18132z0 c18132z0 = new C18132z0(frameLayout.getContext());
        c18132z0.setOnCloseListener(new C18132z0.a() { // from class: com.my.target.cd
            @Override // com.p346my.target.C18132z0.a
            /* JADX INFO: renamed from: c */
            public final void mo116539c() {
                this.f127969a.m117412b(dialogC17870k);
            }
        });
        frameLayout.addView(c18132z0, -1, -1);
        C17769e0 c17769e0 = new C17769e0(frameLayout.getContext());
        this.f128612g = c17769e0;
        c17769e0.setVisibility(8);
        this.f128612g.setBannerWebViewListener(this);
        c18132z0.addView(this.f128612g, new FrameLayout.LayoutParams(-1, -1));
        this.f128612g.setData(this.f128606a.getSource());
        final ProgressBar progressBar = new ProgressBar(frameLayout.getContext(), null, R.attr.progressBarStyle);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        frameLayout.addView(progressBar, layoutParams);
        frameLayout.postDelayed(new Runnable() { // from class: com.my.target.dd
            @Override // java.lang.Runnable
            public final void run() {
                this.f128008b.m117408a(progressBar);
            }
        }, 555L);
    }

    /* JADX INFO: renamed from: a */
    public void m117411a(a aVar) {
        this.f128610e = aVar;
    }

    @Override // com.p346my.target.C17769e0.a
    /* JADX INFO: renamed from: a */
    public void mo116704a(String str) {
        AbstractC17864ja.m117087a("NativeAdContentController: Content JS error - " + str);
    }

    @Override // com.p346my.target.C17769e0.a
    /* JADX INFO: renamed from: b */
    public void mo116705b() {
    }

    @Override // com.p346my.target.C17769e0.a
    /* JADX INFO: renamed from: b */
    public void mo116706b(String str) {
        DialogC17870k dialogC17870k;
        WeakReference weakReference = this.f128608c;
        if (weakReference == null || (dialogC17870k = (DialogC17870k) weakReference.get()) == null) {
            return;
        }
        a aVar = this.f128610e;
        if (aVar != null) {
            aVar.mo117413a(this.f128606a, str, dialogC17870k.getContext());
        }
        this.f128613h = true;
        m117412b(dialogC17870k);
    }

    @Override // com.p346my.target.DialogC17870k.a
    /* JADX INFO: renamed from: b */
    public void mo116813b(boolean z2) {
        C17769e0 c17769e0;
        if (z2 == this.f128614i) {
            return;
        }
        this.f128614i = z2;
        C17727bb c17727bb = this.f128607b;
        if (c17727bb == null) {
            return;
        }
        if (!z2) {
            c17727bb.m116537d();
            return;
        }
        WeakReference weakReference = this.f128609d;
        if (weakReference == null || (c17769e0 = (C17769e0) weakReference.get()) == null) {
            return;
        }
        this.f128607b.m116535b(c17769e0);
    }

    @Override // com.p346my.target.DialogC17870k.a
    /* JADX INFO: renamed from: q */
    public void mo116815q() {
        WeakReference weakReference = this.f128608c;
        if (weakReference != null) {
            DialogC17870k dialogC17870k = (DialogC17870k) weakReference.get();
            if (!this.f128613h) {
                C17779ea.m116730a(this.f128606a.getStatHolder().m116690b("closedByUser"), dialogC17870k.getContext());
            }
            this.f128608c.clear();
            this.f128608c = null;
        }
        C17727bb c17727bb = this.f128607b;
        if (c17727bb != null) {
            c17727bb.m116537d();
            this.f128607b = null;
        }
        WeakReference weakReference2 = this.f128609d;
        if (weakReference2 != null) {
            weakReference2.clear();
            this.f128609d = null;
        }
        C18009r7 c18009r7 = this.f128611f;
        if (c18009r7 != null) {
            c18009r7.m117754a();
        }
        C17769e0 c17769e0 = this.f128612g;
        if (c17769e0 != null) {
            c17769e0.m116895a(this.f128611f != null ? GamesStatusCodes.STATUS_REAL_TIME_CONNECTION_FAILED : 0);
        }
    }
}
