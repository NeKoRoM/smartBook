package com.google.android.material.textfield;

import android.content.Context;
import android.text.Editable;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.widget.EditText;
import androidx.core.view.accessibility.AccessibilityManagerCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.google.android.material.internal.CheckableImageButton;

/* JADX INFO: loaded from: classes10.dex */
abstract class EndIconDelegate {

    /* JADX INFO: renamed from: a */
    final TextInputLayout f84838a;

    /* JADX INFO: renamed from: b */
    final EndCompoundLayout f84839b;

    /* JADX INFO: renamed from: c */
    final Context f84840c;

    /* JADX INFO: renamed from: d */
    final CheckableImageButton f84841d;

    EndIconDelegate(EndCompoundLayout endCompoundLayout) {
        this.f84838a = endCompoundLayout.f84808b;
        this.f84839b = endCompoundLayout;
        this.f84840c = endCompoundLayout.getContext();
        this.f84841d = endCompoundLayout.m78311r();
    }

    /* JADX INFO: renamed from: a */
    void mo78188a(Editable editable) {
    }

    /* JADX INFO: renamed from: b */
    void mo78325b(CharSequence charSequence, int i3, int i4, int i5) {
    }

    /* JADX INFO: renamed from: c */
    int mo78189c() {
        return 0;
    }

    /* JADX INFO: renamed from: d */
    int mo78190d() {
        return 0;
    }

    /* JADX INFO: renamed from: e */
    View.OnFocusChangeListener mo78191e() {
        return null;
    }

    /* JADX INFO: renamed from: f */
    View.OnClickListener mo78192f() {
        return null;
    }

    /* JADX INFO: renamed from: g */
    View.OnFocusChangeListener mo78193g() {
        return null;
    }

    /* JADX INFO: renamed from: h */
    AccessibilityManagerCompat.TouchExplorationStateChangeListener mo78234h() {
        return null;
    }

    /* JADX INFO: renamed from: i */
    boolean mo78235i(int i3) {
        return true;
    }

    /* JADX INFO: renamed from: j */
    boolean mo78236j() {
        return false;
    }

    /* JADX INFO: renamed from: k */
    boolean mo78237k() {
        return false;
    }

    /* JADX INFO: renamed from: l */
    boolean mo78238l() {
        return false;
    }

    /* JADX INFO: renamed from: m */
    boolean mo78239m() {
        return false;
    }

    /* JADX INFO: renamed from: n */
    void mo78194n(EditText editText) {
    }

    /* JADX INFO: renamed from: o */
    void mo78240o(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
    }

    /* JADX INFO: renamed from: p */
    void mo78241p(View view, AccessibilityEvent accessibilityEvent) {
    }

    /* JADX INFO: renamed from: q */
    void mo78195q(boolean z2) {
    }

    /* JADX INFO: renamed from: r */
    final void m78326r() {
        this.f84839b.m78273L(false);
    }

    /* JADX INFO: renamed from: s */
    void mo78196s() {
    }

    /* JADX INFO: renamed from: t */
    boolean mo78242t() {
        return false;
    }

    /* JADX INFO: renamed from: u */
    void mo78197u() {
    }
}
