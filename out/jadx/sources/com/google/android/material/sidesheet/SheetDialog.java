package com.google.android.material.sidesheet;

import android.content.res.TypedArray;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatDialog;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.google.android.material.R;
import com.google.android.material.motion.MaterialBackOrchestrator;
import com.google.android.material.sidesheet.SheetCallback;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;

/* JADX INFO: loaded from: classes9.dex */
abstract class SheetDialog<C extends SheetCallback> extends AppCompatDialog {

    /* JADX INFO: renamed from: k */
    private static final int f84421k = R.id.f81429e;

    /* JADX INFO: renamed from: l */
    private static final int f84422l = R.id.f81456r0;

    /* JADX INFO: renamed from: b */
    private Sheet f84423b;

    /* JADX INFO: renamed from: c */
    private FrameLayout f84424c;

    /* JADX INFO: renamed from: d */
    private FrameLayout f84425d;

    /* JADX INFO: renamed from: f */
    boolean f84426f;

    /* JADX INFO: renamed from: g */
    boolean f84427g;

    /* JADX INFO: renamed from: h */
    private boolean f84428h;

    /* JADX INFO: renamed from: i */
    private boolean f84429i;

    /* JADX INFO: renamed from: j */
    private MaterialBackOrchestrator f84430j;

    /* JADX INFO: renamed from: g */
    private void m77763g() {
        if (this.f84424c == null) {
            FrameLayout frameLayout = (FrameLayout) View.inflate(getContext(), mo77774l(), null);
            this.f84424c = frameLayout;
            FrameLayout frameLayout2 = (FrameLayout) frameLayout.findViewById(mo77773k());
            this.f84425d = frameLayout2;
            Sheet sheetMo77772i = mo77772i(frameLayout2);
            this.f84423b = sheetMo77772i;
            mo77770f(sheetMo77772i);
            this.f84430j = new MaterialBackOrchestrator(this.f84423b, this.f84425d);
        }
    }

    /* JADX INFO: renamed from: j */
    private FrameLayout m77764j() {
        if (this.f84424c == null) {
            m77763g();
        }
        return this.f84424c;
    }

    /* JADX INFO: renamed from: m */
    private FrameLayout m77765m() {
        if (this.f84425d == null) {
            m77763g();
        }
        return this.f84425d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public /* synthetic */ void m77766o(View view) {
        if (this.f84427g && isShowing() && shouldWindowCloseOnTouchOutside()) {
            cancel();
        }
    }

    /* JADX INFO: renamed from: p */
    private void m77767p() {
        FrameLayout frameLayout;
        Window window = getWindow();
        if (window == null || (frameLayout = this.f84425d) == null || !(frameLayout.getLayoutParams() instanceof CoordinatorLayout.LayoutParams)) {
            return;
        }
        window.setWindowAnimations(GravityCompat.m27752b(((CoordinatorLayout.LayoutParams) this.f84425d.getLayoutParams()).f34926c, ViewCompat.m27870F(this.f84425d)) == 3 ? R.style.f81585a : R.style.f81586b);
    }

    /* JADX INFO: renamed from: q */
    private void m77768q() {
        MaterialBackOrchestrator materialBackOrchestrator = this.f84430j;
        if (materialBackOrchestrator == null) {
            return;
        }
        if (this.f84427g) {
            materialBackOrchestrator.m77080c();
        } else {
            materialBackOrchestrator.m77082f();
        }
    }

    /* JADX INFO: renamed from: r */
    private View m77769r(int i3, View view, ViewGroup.LayoutParams layoutParams) {
        m77763g();
        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) m77764j().findViewById(f84421k);
        if (i3 != 0 && view == null) {
            view = getLayoutInflater().inflate(i3, (ViewGroup) coordinatorLayout, false);
        }
        FrameLayout frameLayoutM77765m = m77765m();
        frameLayoutM77765m.removeAllViews();
        if (layoutParams == null) {
            frameLayoutM77765m.addView(view);
        } else {
            frameLayoutM77765m.addView(view, layoutParams);
        }
        coordinatorLayout.findViewById(f84422l).setOnClickListener(new View.OnClickListener() { // from class: com.google.android.material.sidesheet.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f84469b.m77766o(view2);
            }
        });
        ViewCompat.m27958w0(m77765m(), new AccessibilityDelegateCompat() { // from class: com.google.android.material.sidesheet.SheetDialog.1
            @Override // androidx.core.view.AccessibilityDelegateCompat
            /* JADX INFO: renamed from: g */
            public void mo20895g(View view2, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
                super.mo20895g(view2, accessibilityNodeInfoCompat);
                if (!SheetDialog.this.f84427g) {
                    accessibilityNodeInfoCompat.m28394v0(false);
                } else {
                    accessibilityNodeInfoCompat.m28356a(ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES);
                    accessibilityNodeInfoCompat.m28394v0(true);
                }
            }

            @Override // androidx.core.view.AccessibilityDelegateCompat
            /* JADX INFO: renamed from: j */
            public boolean mo27694j(View view2, int i4, Bundle bundle) {
                if (i4 == 1048576) {
                    SheetDialog sheetDialog = SheetDialog.this;
                    if (sheetDialog.f84427g) {
                        sheetDialog.cancel();
                        return true;
                    }
                }
                return super.mo27694j(view2, i4, bundle);
            }
        });
        return this.f84424c;
    }

    private boolean shouldWindowCloseOnTouchOutside() {
        if (!this.f84429i) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(new int[]{android.R.attr.windowCloseOnTouchOutside});
            this.f84428h = typedArrayObtainStyledAttributes.getBoolean(0, true);
            typedArrayObtainStyledAttributes.recycle();
            this.f84429i = true;
        }
        return this.f84428h;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void cancel() {
        Sheet sheetMo77771h = mo77771h();
        if (!this.f84426f || sheetMo77771h.getState() == 5) {
            super.cancel();
        } else {
            sheetMo77771h.mo77759f(5);
        }
    }

    /* JADX INFO: renamed from: f */
    abstract void mo77770f(Sheet sheet);

    /* JADX INFO: renamed from: h */
    Sheet mo77771h() {
        if (this.f84423b == null) {
            m77763g();
        }
        return this.f84423b;
    }

    /* JADX INFO: renamed from: i */
    abstract Sheet mo77772i(FrameLayout frameLayout);

    /* JADX INFO: renamed from: k */
    abstract int mo77773k();

    /* JADX INFO: renamed from: l */
    abstract int mo77774l();

    /* JADX INFO: renamed from: n */
    abstract int mo77775n();

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        m77767p();
        m77768q();
    }

    @Override // androidx.appcompat.app.AppCompatDialog, androidx.view.ComponentDialog, android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        if (window != null) {
            int i3 = Build.VERSION.SDK_INT;
            window.setStatusBarColor(0);
            window.addFlags(Integer.MIN_VALUE);
            if (i3 < 23) {
                window.addFlags(67108864);
            }
            window.setLayout(-1, -1);
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        MaterialBackOrchestrator materialBackOrchestrator = this.f84430j;
        if (materialBackOrchestrator != null) {
            materialBackOrchestrator.m77082f();
        }
    }

    @Override // androidx.view.ComponentDialog, android.app.Dialog
    protected void onStart() {
        super.onStart();
        Sheet sheet = this.f84423b;
        if (sheet == null || sheet.getState() != 5) {
            return;
        }
        this.f84423b.mo77759f(mo77775n());
    }

    @Override // android.app.Dialog
    public void setCancelable(boolean z2) {
        super.setCancelable(z2);
        if (this.f84427g != z2) {
            this.f84427g = z2;
        }
        if (getWindow() != null) {
            m77768q();
        }
    }

    @Override // android.app.Dialog
    public void setCanceledOnTouchOutside(boolean z2) {
        super.setCanceledOnTouchOutside(z2);
        if (z2 && !this.f84427g) {
            this.f84427g = true;
        }
        this.f84428h = z2;
        this.f84429i = true;
    }

    @Override // androidx.appcompat.app.AppCompatDialog, androidx.view.ComponentDialog, android.app.Dialog
    public void setContentView(int i3) {
        super.setContentView(m77769r(i3, null, null));
    }

    @Override // androidx.appcompat.app.AppCompatDialog, androidx.view.ComponentDialog, android.app.Dialog
    public void setContentView(View view) {
        super.setContentView(m77769r(0, view, null));
    }

    @Override // androidx.appcompat.app.AppCompatDialog, androidx.view.ComponentDialog, android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        super.setContentView(m77769r(0, view, layoutParams));
    }
}
