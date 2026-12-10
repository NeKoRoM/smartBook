package com.google.android.material.dialog;

import android.content.DialogInterface;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.Window;
import android.widget.ListAdapter;
import androidx.appcompat.app.AlertDialog;
import androidx.core.view.ViewCompat;
import com.google.android.material.R;
import com.google.android.material.shape.MaterialShapeDrawable;

/* JADX INFO: loaded from: classes4.dex */
public class MaterialAlertDialogBuilder extends AlertDialog.Builder {

    /* JADX INFO: renamed from: e */
    private static final int f83332e = R.attr.f81198a;

    /* JADX INFO: renamed from: f */
    private static final int f83333f = R.style.f81588d;

    /* JADX INFO: renamed from: g */
    private static final int f83334g = R.attr.f81180I;

    /* JADX INFO: renamed from: c */
    private Drawable f83335c;

    /* JADX INFO: renamed from: d */
    private final Rect f83336d;

    @Override // androidx.appcompat.app.AlertDialog.Builder
    public AlertDialog create() {
        AlertDialog alertDialogCreate = super.create();
        Window window = alertDialogCreate.getWindow();
        View decorView = window.getDecorView();
        Drawable drawable = this.f83335c;
        if (drawable instanceof MaterialShapeDrawable) {
            ((MaterialShapeDrawable) drawable).m77559Z(ViewCompat.m27963z(decorView));
        }
        window.setBackgroundDrawable(MaterialDialogs.m76541a(this.f83335c, this.f83336d));
        decorView.setOnTouchListener(new InsetDialogOnTouchListener(alertDialogCreate, this.f83336d));
        return alertDialogCreate;
    }

    @Override // androidx.appcompat.app.AlertDialog.Builder
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public MaterialAlertDialogBuilder mo583a(ListAdapter listAdapter, DialogInterface.OnClickListener onClickListener) {
        return (MaterialAlertDialogBuilder) super.mo583a(listAdapter, onClickListener);
    }

    @Override // androidx.appcompat.app.AlertDialog.Builder
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public MaterialAlertDialogBuilder mo584b(View view) {
        return (MaterialAlertDialogBuilder) super.mo584b(view);
    }

    @Override // androidx.appcompat.app.AlertDialog.Builder
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public MaterialAlertDialogBuilder mo585c(Drawable drawable) {
        return (MaterialAlertDialogBuilder) super.mo585c(drawable);
    }

    @Override // androidx.appcompat.app.AlertDialog.Builder
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public MaterialAlertDialogBuilder mo586d(CharSequence charSequence) {
        return (MaterialAlertDialogBuilder) super.mo586d(charSequence);
    }

    @Override // androidx.appcompat.app.AlertDialog.Builder
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public MaterialAlertDialogBuilder setNegativeButton(int i3, DialogInterface.OnClickListener onClickListener) {
        return (MaterialAlertDialogBuilder) super.setNegativeButton(i3, onClickListener);
    }

    @Override // androidx.appcompat.app.AlertDialog.Builder
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public MaterialAlertDialogBuilder mo587e(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
        return (MaterialAlertDialogBuilder) super.mo587e(charSequence, onClickListener);
    }

    @Override // androidx.appcompat.app.AlertDialog.Builder
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public MaterialAlertDialogBuilder mo588f(DialogInterface.OnCancelListener onCancelListener) {
        return (MaterialAlertDialogBuilder) super.mo588f(onCancelListener);
    }

    @Override // androidx.appcompat.app.AlertDialog.Builder
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public MaterialAlertDialogBuilder mo589g(DialogInterface.OnKeyListener onKeyListener) {
        return (MaterialAlertDialogBuilder) super.mo589g(onKeyListener);
    }

    @Override // androidx.appcompat.app.AlertDialog.Builder
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public MaterialAlertDialogBuilder setPositiveButton(int i3, DialogInterface.OnClickListener onClickListener) {
        return (MaterialAlertDialogBuilder) super.setPositiveButton(i3, onClickListener);
    }

    @Override // androidx.appcompat.app.AlertDialog.Builder
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public MaterialAlertDialogBuilder mo590h(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
        return (MaterialAlertDialogBuilder) super.mo590h(charSequence, onClickListener);
    }

    @Override // androidx.appcompat.app.AlertDialog.Builder
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public MaterialAlertDialogBuilder mo591i(ListAdapter listAdapter, int i3, DialogInterface.OnClickListener onClickListener) {
        return (MaterialAlertDialogBuilder) super.mo591i(listAdapter, i3, onClickListener);
    }

    @Override // androidx.appcompat.app.AlertDialog.Builder
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public MaterialAlertDialogBuilder setTitle(CharSequence charSequence) {
        return (MaterialAlertDialogBuilder) super.setTitle(charSequence);
    }

    @Override // androidx.appcompat.app.AlertDialog.Builder
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public MaterialAlertDialogBuilder setView(View view) {
        return (MaterialAlertDialogBuilder) super.setView(view);
    }
}
