package com.google.android.material.sidesheet;

import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

/* JADX INFO: loaded from: classes6.dex */
final class RightSheetDelegate extends SheetDelegate {

    /* JADX INFO: renamed from: a */
    final SideSheetBehavior f84420a;

    RightSheetDelegate(SideSheetBehavior sideSheetBehavior) {
        this.f84420a = sideSheetBehavior;
    }

    @Override // com.google.android.material.sidesheet.SheetDelegate
    /* JADX INFO: renamed from: a */
    int mo77742a(ViewGroup.MarginLayoutParams marginLayoutParams) {
        return marginLayoutParams.rightMargin;
    }

    @Override // com.google.android.material.sidesheet.SheetDelegate
    /* JADX INFO: renamed from: b */
    float mo77743b(int i3) {
        float fMo77746e = mo77746e();
        return (fMo77746e - i3) / (fMo77746e - mo77745d());
    }

    @Override // com.google.android.material.sidesheet.SheetDelegate
    /* JADX INFO: renamed from: c */
    int mo77744c(ViewGroup.MarginLayoutParams marginLayoutParams) {
        return marginLayoutParams.rightMargin;
    }

    @Override // com.google.android.material.sidesheet.SheetDelegate
    /* JADX INFO: renamed from: d */
    int mo77745d() {
        return Math.max(0, (mo77746e() - this.f84420a.m77830h0()) - this.f84420a.m77835o0());
    }

    @Override // com.google.android.material.sidesheet.SheetDelegate
    /* JADX INFO: renamed from: e */
    int mo77746e() {
        return this.f84420a.m77838r0();
    }

    @Override // com.google.android.material.sidesheet.SheetDelegate
    /* JADX INFO: renamed from: f */
    int mo77747f() {
        return this.f84420a.m77838r0();
    }

    @Override // com.google.android.material.sidesheet.SheetDelegate
    /* JADX INFO: renamed from: g */
    int mo77748g() {
        return mo77745d();
    }

    @Override // com.google.android.material.sidesheet.SheetDelegate
    /* JADX INFO: renamed from: h */
    int mo77749h(View view) {
        return view.getLeft() - this.f84420a.m77835o0();
    }

    @Override // com.google.android.material.sidesheet.SheetDelegate
    /* JADX INFO: renamed from: i */
    public int mo77750i(CoordinatorLayout coordinatorLayout) {
        return coordinatorLayout.getRight();
    }

    @Override // com.google.android.material.sidesheet.SheetDelegate
    /* JADX INFO: renamed from: j */
    int mo77751j() {
        return 0;
    }

    @Override // com.google.android.material.sidesheet.SheetDelegate
    /* JADX INFO: renamed from: k */
    boolean mo77752k(float f3) {
        return f3 < 0.0f;
    }

    @Override // com.google.android.material.sidesheet.SheetDelegate
    /* JADX INFO: renamed from: l */
    boolean mo77753l(View view) {
        return view.getLeft() > (mo77746e() + mo77745d()) / 2;
    }

    @Override // com.google.android.material.sidesheet.SheetDelegate
    /* JADX INFO: renamed from: m */
    boolean mo77754m(float f3, float f4) {
        return SheetUtils.m77776a(f3, f4) && Math.abs(f3) > ((float) this.f84420a.m77839s0());
    }

    @Override // com.google.android.material.sidesheet.SheetDelegate
    /* JADX INFO: renamed from: n */
    boolean mo77755n(View view, float f3) {
        return Math.abs(((float) view.getRight()) + (f3 * this.f84420a.m77833m0())) > this.f84420a.m77834n0();
    }

    @Override // com.google.android.material.sidesheet.SheetDelegate
    /* JADX INFO: renamed from: o */
    void mo77756o(ViewGroup.MarginLayoutParams marginLayoutParams, int i3) {
        marginLayoutParams.rightMargin = i3;
    }

    @Override // com.google.android.material.sidesheet.SheetDelegate
    /* JADX INFO: renamed from: p */
    void mo77757p(ViewGroup.MarginLayoutParams marginLayoutParams, int i3, int i4) {
        int iM77838r0 = this.f84420a.m77838r0();
        if (i3 <= iM77838r0) {
            marginLayoutParams.rightMargin = iM77838r0 - i3;
        }
    }
}
