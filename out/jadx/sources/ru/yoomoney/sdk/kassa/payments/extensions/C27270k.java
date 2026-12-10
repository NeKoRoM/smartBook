package ru.yoomoney.sdk.kassa.payments.extensions;

import android.content.Context;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.google.android.material.snackbar.Snackbar;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import ru.yoomoney.sdk.gui.widget.ConfirmCodeInputView;
import ru.yoomoney.sdk.kassa.payments.R;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.extensions.k */
/* JADX INFO: loaded from: classes13.dex */
@JvmName
public final class C27270k {
    /* JADX INFO: renamed from: a */
    public static final void m167008a(View view) {
        Intrinsics.m151744j(view, "<this>");
        Context context = view.getContext();
        InputMethodManager inputMethodManager = (InputMethodManager) (context != null ? context.getSystemService("input_method") : null);
        if (inputMethodManager == null || !inputMethodManager.isActive()) {
            return;
        }
        inputMethodManager.hideSoftInputFromWindow(view.getWindowToken(), 0);
    }

    /* JADX INFO: renamed from: b */
    public static final void m167009b(View view, String message, int i3, int i4) {
        Intrinsics.m151744j(view, "<this>");
        Intrinsics.m151744j(message, "message");
        Snackbar snackbarM78025l0 = Snackbar.m78025l0(view, message, -1);
        Intrinsics.m151743i(snackbarM78025l0, "make(this, message, Snackbar.LENGTH_SHORT)");
        snackbarM78025l0.m77988J().setElevation(view.getResources().getDimension(R.dimen.f191146e));
        ((TextView) snackbarM78025l0.m77988J().findViewById(com.google.android.material.R.id.f81438i0)).setTextColor(ContextCompat.getColor(snackbarM78025l0.m77984D(), i3));
        snackbarM78025l0.m77988J().setBackgroundColor(ContextCompat.getColor(snackbarM78025l0.m77988J().getContext(), i4));
        snackbarM78025l0.mo77999Z();
    }

    /* JADX INFO: renamed from: c */
    public static final void m167010c(View view, boolean z2) {
        Intrinsics.m151744j(view, "<this>");
        view.setVisibility(z2 ? 0 : 8);
    }

    /* JADX INFO: renamed from: d */
    public static final void m167011d(ConfirmCodeInputView confirmCodeInputView) {
        Intrinsics.m151744j(confirmCodeInputView, "<this>");
        Object systemService = confirmCodeInputView.getContext().getSystemService("input_method");
        Intrinsics.m151742h(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        ((InputMethodManager) systemService).showSoftInput(confirmCodeInputView, 1);
    }
}
