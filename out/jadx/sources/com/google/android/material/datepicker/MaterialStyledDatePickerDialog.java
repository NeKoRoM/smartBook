package com.google.android.material.datepicker;

import android.app.DatePickerDialog;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import androidx.annotation.RestrictTo;
import com.google.android.material.R;
import com.google.android.material.dialog.InsetDialogOnTouchListener;

/* JADX INFO: loaded from: classes11.dex */
@RestrictTo
public class MaterialStyledDatePickerDialog extends DatePickerDialog {

    /* JADX INFO: renamed from: d */
    private static final int f83258d = R.style.f81589e;

    /* JADX INFO: renamed from: b */
    private final Drawable f83259b;

    /* JADX INFO: renamed from: c */
    private final Rect f83260c;

    @Override // android.app.AlertDialog, android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setBackgroundDrawable(this.f83259b);
        getWindow().getDecorView().setOnTouchListener(new InsetDialogOnTouchListener(this, this.f83260c));
    }
}
