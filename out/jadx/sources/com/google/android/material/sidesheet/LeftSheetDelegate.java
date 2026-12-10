package com.google.android.material.sidesheet;

import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

/* JADX INFO: loaded from: classes12.dex */
final class LeftSheetDelegate extends SheetDelegate {

    /* JADX INFO: renamed from: a */
    final SideSheetBehavior f84419a;

    LeftSheetDelegate(SideSheetBehavior sideSheetBehavior) {
        this.f84419a = sideSheetBehavior;
    }

    @Override // com.google.android.material.sidesheet.SheetDelegate
    /* JADX INFO: renamed from: a */
    int mo77742a(ViewGroup.MarginLayoutParams marginLayoutParams) {
        return marginLayoutParams.leftMargin;
    }

    @Override // com.google.android.material.sidesheet.SheetDelegate
    /* JADX INFO: renamed from: b */
    float mo77743b(int i3) {
        float fMo77746e = mo77746e();
        return (i3 - fMo77746e) / (mo77745d() - fMo77746e);
    }

    @Override // com.google.android.material.sidesheet.SheetDelegate
    /* JADX INFO: renamed from: c */
    int mo77744c(ViewGroup.MarginLayoutParams marginLayoutParams) {
        return marginLayoutParams.leftMargin;
    }

    @Override // com.google.android.material.sidesheet.SheetDelegate
    /* JADX INFO: renamed from: d */
    int mo77745d() {
        return Math.max(0, this.f84419a.m77837q0() + this.f84419a.m77835o0());
    }

    @Override // com.google.android.material.sidesheet.SheetDelegate
    /* JADX INFO: renamed from: e */
    int mo77746e() {
        return (-this.f84419a.m77830h0()) - this.f84419a.m77835o0();
    }

    @Override // com.google.android.material.sidesheet.SheetDelegate
    /* JADX INFO: renamed from: f */
    int mo77747f() {
        return this.f84419a.m77835o0();
    }

    @Override // com.google.android.material.sidesheet.SheetDelegate
    /* JADX INFO: renamed from: g */
    int mo77748g() {
        return -this.f84419a.m77830h0();
    }

    @Override // com.google.android.material.sidesheet.SheetDelegate
    /* JADX INFO: renamed from: h */
    int mo77749h(View view) {
        return view.getRight() + this.f84419a.m77835o0();
    }

    @Override // com.google.android.material.sidesheet.SheetDelegate
    /* JADX INFO: renamed from: i */
    public int mo77750i(CoordinatorLayout coordinatorLayout) {
        return coordinatorLayout.getLeft();
    }

    @Override // com.google.android.material.sidesheet.SheetDelegate
    /* JADX INFO: renamed from: j */
    int mo77751j() {
        return 1;
    }

    @Override // com.google.android.material.sidesheet.SheetDelegate
    /* JADX INFO: renamed from: k */
    boolean mo77752k(float f3) {
        return f3 > 0.0f;
    }

    @Override // com.google.android.material.sidesheet.SheetDelegate
    /* JADX INFO: renamed from: l */
    boolean mo77753l(View view) {
        return view.getRight() < (mo77745d() - mo77746e()) / 2;
    }

    @Override // com.google.android.material.sidesheet.SheetDelegate
    /* JADX INFO: renamed from: m */
    boolean mo77754m(float f3, float f4) {
        return SheetUtils.m77776a(f3, f4) && Math.abs(f3) > ((float) this.f84419a.m77839s0());
    }

    @Override // com.google.android.material.sidesheet.SheetDelegate
    /* JADX INFO: renamed from: n */
    boolean mo77755n(View view, float f3) {
        return Math.abs(((float) view.getLeft()) + (f3 * this.f84419a.m77833m0())) > this.f84419a.m77834n0();
    }

    @Override // com.google.android.material.sidesheet.SheetDelegate
    /* JADX INFO: renamed from: o */
    void mo77756o(ViewGroup.MarginLayoutParams marginLayoutParams, int i3) {
        marginLayoutParams.leftMargin = i3;
    }

    @Override // com.google.android.material.sidesheet.SheetDelegate
    /* JADX INFO: renamed from: p */
    void mo77757p(ViewGroup.MarginLayoutParams marginLayoutParams, int i3, int i4) {
        if (i3 <= this.f84419a.m77838r0()) {
            marginLayoutParams.leftMargin = i4;
        }
    }
}
