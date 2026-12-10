package com.google.android.material.textfield;

import android.text.method.PasswordTransformationMethod;
import android.view.View;
import android.widget.EditText;
import com.google.android.material.R;

/* JADX INFO: loaded from: classes12.dex */
class PasswordToggleEndIconDelegate extends EndIconDelegate {

    /* JADX INFO: renamed from: e */
    private int f84888e;

    /* JADX INFO: renamed from: f */
    private EditText f84889f;

    /* JADX INFO: renamed from: g */
    private final View.OnClickListener f84890g;

    PasswordToggleEndIconDelegate(EndCompoundLayout endCompoundLayout, int i3) {
        super(endCompoundLayout);
        this.f84888e = R.drawable.design_password_eye;
        this.f84890g = new View.OnClickListener() { // from class: com.google.android.material.textfield.m
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f85002b.m78402y(view);
            }
        };
        if (i3 != 0) {
            this.f84888e = i3;
        }
    }

    /* JADX INFO: renamed from: w */
    private boolean m78400w() {
        EditText editText = this.f84889f;
        return editText != null && (editText.getTransformationMethod() instanceof PasswordTransformationMethod);
    }

    /* JADX INFO: renamed from: x */
    private static boolean m78401x(EditText editText) {
        return editText != null && (editText.getInputType() == 16 || editText.getInputType() == 128 || editText.getInputType() == 144 || editText.getInputType() == 224);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: y */
    public /* synthetic */ void m78402y(View view) {
        EditText editText = this.f84889f;
        if (editText == null) {
            return;
        }
        int selectionEnd = editText.getSelectionEnd();
        if (m78400w()) {
            this.f84889f.setTransformationMethod(null);
        } else {
            this.f84889f.setTransformationMethod(PasswordTransformationMethod.getInstance());
        }
        if (selectionEnd >= 0) {
            this.f84889f.setSelection(selectionEnd);
        }
        m78326r();
    }

    @Override // com.google.android.material.textfield.EndIconDelegate
    /* JADX INFO: renamed from: b */
    void mo78325b(CharSequence charSequence, int i3, int i4, int i5) {
        m78326r();
    }

    @Override // com.google.android.material.textfield.EndIconDelegate
    /* JADX INFO: renamed from: c */
    int mo78189c() {
        return R.string.f81538d0;
    }

    @Override // com.google.android.material.textfield.EndIconDelegate
    /* JADX INFO: renamed from: d */
    int mo78190d() {
        return this.f84888e;
    }

    @Override // com.google.android.material.textfield.EndIconDelegate
    /* JADX INFO: renamed from: f */
    View.OnClickListener mo78192f() {
        return this.f84890g;
    }

    @Override // com.google.android.material.textfield.EndIconDelegate
    /* JADX INFO: renamed from: l */
    boolean mo78238l() {
        return true;
    }

    @Override // com.google.android.material.textfield.EndIconDelegate
    /* JADX INFO: renamed from: m */
    boolean mo78239m() {
        return !m78400w();
    }

    @Override // com.google.android.material.textfield.EndIconDelegate
    /* JADX INFO: renamed from: n */
    void mo78194n(EditText editText) {
        this.f84889f = editText;
        m78326r();
    }

    @Override // com.google.android.material.textfield.EndIconDelegate
    /* JADX INFO: renamed from: s */
    void mo78196s() {
        if (m78401x(this.f84889f)) {
            this.f84889f.setTransformationMethod(PasswordTransformationMethod.getInstance());
        }
    }

    @Override // com.google.android.material.textfield.EndIconDelegate
    /* JADX INFO: renamed from: u */
    void mo78197u() {
        EditText editText = this.f84889f;
        if (editText != null) {
            editText.setTransformationMethod(PasswordTransformationMethod.getInstance());
        }
    }
}
