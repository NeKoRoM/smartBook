package com.afollestad.materialdialogs.input;

import android.text.Editable;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import com.afollestad.materialdialogs.MaterialDialog;
import com.afollestad.materialdialogs.WhichButton;
import com.afollestad.materialdialogs.actions.DialogActionExtKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0013\u0010\u0006\u001a\u00020\u0003*\u00020\u0000H\u0000¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m150671d2 = {"Lcom/afollestad/materialdialogs/MaterialDialog;", "", "allowEmpty", "", "a", "(Lcom/afollestad/materialdialogs/MaterialDialog;Z)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/afollestad/materialdialogs/MaterialDialog;)V", "input"}, m150672k = 2, m150673mv = {1, 4, 0})
public final class InputUtilExtKt {
    /* JADX INFO: renamed from: a */
    public static final void m43452a(MaterialDialog invalidateInputMaxLength, boolean z2) {
        int counterMaxLength;
        Intrinsics.m151745k(invalidateInputMaxLength, "$this$invalidateInputMaxLength");
        Editable text = DialogInputExtKt.m43441a(invalidateInputMaxLength).getText();
        int length = text != null ? text.length() : 0;
        if ((z2 || length != 0) && (counterMaxLength = DialogInputExtKt.m43442b(invalidateInputMaxLength).getCounterMaxLength()) > 0) {
            DialogActionExtKt.m43432d(invalidateInputMaxLength, WhichButton.POSITIVE, length <= counterMaxLength);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m43453b(final MaterialDialog showKeyboardIfApplicable) {
        Intrinsics.m151745k(showKeyboardIfApplicable, "$this$showKeyboardIfApplicable");
        final EditText editTextM43441a = DialogInputExtKt.m43441a(showKeyboardIfApplicable);
        editTextM43441a.post(new Runnable() { // from class: com.afollestad.materialdialogs.input.InputUtilExtKt$showKeyboardIfApplicable$$inlined$postRun$1
            @Override // java.lang.Runnable
            public final void run() {
                EditText editText = (EditText) editTextM43441a;
                editText.requestFocus();
                Object systemService = showKeyboardIfApplicable.getWindowContext().getSystemService("input_method");
                if (systemService == null) {
                    throw new TypeCastException("null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
                }
                ((InputMethodManager) systemService).showSoftInput(editText, 1);
            }
        });
    }
}
