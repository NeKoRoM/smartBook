package com.google.android.material.sidesheet;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.google.android.material.R;

/* JADX INFO: loaded from: classes5.dex */
public class SideSheetDialog extends SheetDialog<SideSheetCallback> {

    /* JADX INFO: renamed from: m */
    private static final int f84466m = R.attr.f81225n0;

    /* JADX INFO: renamed from: n */
    private static final int f84467n = R.style.f81596l;

    @Override // com.google.android.material.sidesheet.SheetDialog, android.app.Dialog, android.content.DialogInterface
    public /* bridge */ /* synthetic */ void cancel() {
        super.cancel();
    }

    @Override // com.google.android.material.sidesheet.SheetDialog
    /* JADX INFO: renamed from: f */
    void mo77770f(Sheet sheet) {
        sheet.mo77758a(new SideSheetCallback() { // from class: com.google.android.material.sidesheet.SideSheetDialog.1
            @Override // com.google.android.material.sidesheet.SheetCallback
            /* JADX INFO: renamed from: a */
            public void mo77760a(View view, int i3) {
                if (i3 == 5) {
                    SideSheetDialog.this.cancel();
                }
            }

            @Override // com.google.android.material.sidesheet.SheetCallback
            /* JADX INFO: renamed from: b */
            public void mo77761b(View view, float f3) {
            }
        });
    }

    @Override // com.google.android.material.sidesheet.SheetDialog
    /* JADX INFO: renamed from: i */
    Sheet mo77772i(FrameLayout frameLayout) {
        return SideSheetBehavior.m77814f0(frameLayout);
    }

    @Override // com.google.android.material.sidesheet.SheetDialog
    /* JADX INFO: renamed from: k */
    int mo77773k() {
        return R.id.f81443l;
    }

    @Override // com.google.android.material.sidesheet.SheetDialog
    /* JADX INFO: renamed from: l */
    int mo77774l() {
        return R.layout.f81490m;
    }

    @Override // com.google.android.material.sidesheet.SheetDialog
    /* JADX INFO: renamed from: n */
    int mo77775n() {
        return 3;
    }

    @Override // com.google.android.material.sidesheet.SheetDialog, android.app.Dialog, android.view.Window.Callback
    public /* bridge */ /* synthetic */ void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // com.google.android.material.sidesheet.SheetDialog, android.app.Dialog, android.view.Window.Callback
    public /* bridge */ /* synthetic */ void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override // com.google.android.material.sidesheet.SheetDialog
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public SideSheetBehavior mo77771h() {
        Sheet sheetMo77771h = super.mo77771h();
        if (sheetMo77771h instanceof SideSheetBehavior) {
            return (SideSheetBehavior) sheetMo77771h;
        }
        throw new IllegalStateException("The view is not associated with SideSheetBehavior");
    }

    @Override // com.google.android.material.sidesheet.SheetDialog, android.app.Dialog
    public /* bridge */ /* synthetic */ void setCancelable(boolean z2) {
        super.setCancelable(z2);
    }

    @Override // com.google.android.material.sidesheet.SheetDialog, android.app.Dialog
    public /* bridge */ /* synthetic */ void setCanceledOnTouchOutside(boolean z2) {
        super.setCanceledOnTouchOutside(z2);
    }

    @Override // com.google.android.material.sidesheet.SheetDialog, androidx.appcompat.app.AppCompatDialog, androidx.view.ComponentDialog, android.app.Dialog
    public /* bridge */ /* synthetic */ void setContentView(int i3) {
        super.setContentView(i3);
    }

    @Override // com.google.android.material.sidesheet.SheetDialog, androidx.appcompat.app.AppCompatDialog, androidx.view.ComponentDialog, android.app.Dialog
    public /* bridge */ /* synthetic */ void setContentView(View view) {
        super.setContentView(view);
    }

    @Override // com.google.android.material.sidesheet.SheetDialog, androidx.appcompat.app.AppCompatDialog, androidx.view.ComponentDialog, android.app.Dialog
    public /* bridge */ /* synthetic */ void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        super.setContentView(view, layoutParams);
    }
}
