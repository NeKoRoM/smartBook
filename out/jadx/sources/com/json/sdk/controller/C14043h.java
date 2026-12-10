package com.json.sdk.controller;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.json.C13439el;
import com.json.C13582i9;
import com.json.C13826n5;
import com.json.C14170v8;
import com.json.InterfaceC13358ce;
import com.json.InterfaceC13669kn;

/* JADX INFO: renamed from: com.ironsource.sdk.controller.h */
/* JADX INFO: loaded from: classes2.dex */
public class C14043h extends FrameLayout implements InterfaceC13669kn {

    /* JADX INFO: renamed from: a */
    private Context f103187a;

    /* JADX INFO: renamed from: b */
    private C14057v f103188b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC13358ce f103189c;

    /* JADX INFO: renamed from: com.ironsource.sdk.controller.h$a */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ViewGroup windowDecorViewGroup = C14043h.this.getWindowDecorViewGroup();
            if (windowDecorViewGroup != null) {
                windowDecorViewGroup.addView(C14043h.this);
            }
        }
    }

    /* JADX INFO: renamed from: com.ironsource.sdk.controller.h$b */
    /* JADX INFO: loaded from: classes10.dex */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ViewGroup windowDecorViewGroup = C14043h.this.getWindowDecorViewGroup();
            if (windowDecorViewGroup != null) {
                windowDecorViewGroup.removeView(C14043h.this);
            }
        }
    }

    public C14043h(Context context) {
        super(context);
        this.f103189c = C13439el.m94407N().mo94422f();
        this.f103187a = context;
        setClickable(true);
    }

    /* JADX INFO: renamed from: a */
    private void m97991a() {
        ((Activity) this.f103187a).runOnUiThread(new a());
    }

    /* JADX INFO: renamed from: a */
    private void m97992a(int i3, int i4) {
        try {
            Context context = this.f103187a;
            if (context != null) {
                int iMo93907E = this.f103189c.mo93907E(context);
                if (iMo93907E == 1) {
                    setPadding(0, i3, 0, i4);
                } else if (iMo93907E == 2) {
                    setPadding(0, i3, i4, 0);
                }
            }
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
        }
    }

    /* JADX INFO: renamed from: b */
    private void m97993b() {
        ((Activity) this.f103187a).runOnUiThread(new b());
    }

    private int getNavigationBarPadding() {
        Activity activity = (Activity) this.f103187a;
        try {
            Rect rect = new Rect();
            activity.getWindow().getDecorView().getDrawingRect(rect);
            Rect rect2 = new Rect();
            activity.getWindow().getDecorView().getWindowVisibleDisplayFrame(rect2);
            if (this.f103189c.mo93907E(activity) == 1) {
                int i3 = rect.bottom - rect2.bottom;
                if (i3 > 0) {
                    return i3;
                }
                return 0;
            }
            int i4 = rect.right - rect2.right;
            if (i4 > 0) {
                return i4;
            }
            return 0;
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            return 0;
        }
    }

    @SuppressLint({"DiscouragedApi", "InternalInsetResource"})
    private int getStatusBarHeight() {
        int identifier;
        try {
            Context context = this.f103187a;
            if (context != null && (identifier = context.getResources().getIdentifier("status_bar_height", "dimen", "android")) > 0) {
                return this.f103187a.getResources().getDimensionPixelSize(identifier);
            }
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
        }
        return 0;
    }

    private int getStatusBarPadding() {
        int statusBarHeight;
        if ((((Activity) this.f103187a).getWindow().getAttributes().flags & 1024) == 0 && (statusBarHeight = getStatusBarHeight()) > 0) {
            return statusBarHeight;
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ViewGroup getWindowDecorViewGroup() {
        Activity activity = (Activity) this.f103187a;
        if (activity != null) {
            return (ViewGroup) activity.getWindow().getDecorView();
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public void m97994a(C14057v c14057v) {
        this.f103188b = c14057v;
        c14057v.m98157a(this);
        this.f103188b.m98152E();
        this.f103187a = this.f103188b.m98185q();
        m97992a(getStatusBarPadding(), getNavigationBarPadding());
        m97991a();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f103188b.m98153F();
        this.f103188b.m98169a(true, C14170v8.h.f104162Z);
    }

    @Override // com.json.InterfaceC13669kn
    public boolean onBackButtonPressed() {
        return C13826n5.m97066a().m97067a((Activity) this.f103187a);
    }

    @Override // com.json.InterfaceC13669kn
    public void onCloseRequested() {
        m97993b();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f103188b.m98149B();
        this.f103188b.m98169a(false, C14170v8.h.f104162Z);
        C14057v c14057v = this.f103188b;
        if (c14057v != null) {
            c14057v.m98166a(C14057v.u.Gone);
            this.f103188b.m98150C();
            this.f103188b.m98151D();
        }
        removeAllViews();
    }

    @Override // com.json.InterfaceC13669kn
    public void onOrientationChanged(String str, int i3) {
    }
}
