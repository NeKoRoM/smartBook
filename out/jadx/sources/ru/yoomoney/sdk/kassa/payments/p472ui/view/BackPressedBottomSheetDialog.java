package ru.yoomoney.sdk.kassa.payments.p472ui.view;

import android.content.Context;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\b\u0010\b\u001a\u00020\u000fH\u0016R\"\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0010"}, m150671d2 = {"Lru/yoomoney/sdk/kassa/payments/ui/view/BackPressedBottomSheetDialog;", "Lcom/google/android/material/bottomsheet/BottomSheetDialog;", "Lru/yoomoney/sdk/kassa/payments/ui/view/WithBackPressedListener;", "context", "Landroid/content/Context;", "theme", "", "(Landroid/content/Context;I)V", "onBackPressed", "Lkotlin/Function0;", "", "getOnBackPressed", "()Lkotlin/jvm/functions/Function0;", "setOnBackPressed", "(Lkotlin/jvm/functions/Function0;)V", "", "library_metricaRealRelease"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class BackPressedBottomSheetDialog extends BottomSheetDialog implements WithBackPressedListener {

    @Nullable
    private Function0<Boolean> onBackPressed;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BackPressedBottomSheetDialog(@NotNull Context context, int i3) {
        super(context, i3);
        Intrinsics.m151744j(context, "context");
    }

    @Override // ru.yoomoney.sdk.kassa.payments.p472ui.view.WithBackPressedListener
    @Nullable
    public Function0<Boolean> getOnBackPressed() {
        return this.onBackPressed;
    }

    @Override // androidx.view.ComponentDialog, android.app.Dialog
    public void onBackPressed() {
        Function0<Boolean> onBackPressed = getOnBackPressed();
        if (onBackPressed == null || !((Boolean) onBackPressed.invoke()).booleanValue()) {
            super.onBackPressed();
        }
    }

    @Override // ru.yoomoney.sdk.kassa.payments.p472ui.view.WithBackPressedListener
    public void setOnBackPressed(@Nullable Function0<Boolean> function0) {
        this.onBackPressed = function0;
    }
}
