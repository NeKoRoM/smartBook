package com.afollestad.materialdialogs.callbacks;

import android.content.DialogInterface;
import com.afollestad.materialdialogs.MaterialDialog;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150669bv = {1, 0, 3}, m150670d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m150671d2 = {"<anonymous>", "", "it", "Landroid/content/DialogInterface;", "kotlin.jvm.PlatformType", "onDismiss"}, m150672k = 3, m150673mv = {1, 1, 16})
final class DialogCallbackExtKt$onDismiss$1 implements DialogInterface.OnDismissListener {

    /* JADX INFO: renamed from: b */
    final /* synthetic */ MaterialDialog f50655b;

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        DialogCallbackExtKt.m43433a(this.f50655b.getDismissListeners(), this.f50655b);
    }
}
