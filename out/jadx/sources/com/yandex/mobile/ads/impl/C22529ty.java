package com.yandex.mobile.ads.impl;

import android.app.Dialog;
import android.content.DialogInterface;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ty */
/* JADX INFO: loaded from: classes3.dex */
public final class C22529ty implements InterfaceC22140np {

    /* JADX INFO: renamed from: a */
    @Nullable
    private Dialog f159024a;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m141252a(C22529ty this$0, DialogInterface dialogInterface) {
        Intrinsics.m151744j(this$0, "this$0");
        Dialog dialog = this$0.f159024a;
        if (dialog != null) {
            dialog.setOnDismissListener(null);
        }
        this$0.f159024a = null;
    }

    /* JADX INFO: renamed from: a */
    public final void m141254a(@NotNull Dialog dialog) {
        Intrinsics.m151744j(dialog, "dialog");
        this.f159024a = dialog;
        dialog.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.yandex.mobile.ads.impl.wt2
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                C22529ty.m141252a(this.f160650b, dialogInterface);
            }
        });
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22140np
    /* JADX INFO: renamed from: f */
    public final void mo135197f() {
        Dialog dialog = this.f159024a;
        if (dialog != null) {
            C22592uy.m141798a(dialog);
        }
    }
}
