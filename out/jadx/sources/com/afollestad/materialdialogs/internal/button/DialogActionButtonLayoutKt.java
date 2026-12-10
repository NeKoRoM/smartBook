package com.afollestad.materialdialogs.internal.button;

import com.afollestad.materialdialogs.utils.ViewsKt;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u0015\u0010\u0002\u001a\u00020\u0001*\u0004\u0018\u00010\u0000H\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m150671d2 = {"Lcom/afollestad/materialdialogs/internal/button/DialogActionButtonLayout;", "", "a", "(Lcom/afollestad/materialdialogs/internal/button/DialogActionButtonLayout;)Z", "core"}, m150672k = 2, m150673mv = {1, 4, 0})
public final class DialogActionButtonLayoutKt {
    /* JADX INFO: renamed from: a */
    public static final boolean m43458a(DialogActionButtonLayout dialogActionButtonLayout) {
        if (dialogActionButtonLayout == null) {
            return false;
        }
        return !(dialogActionButtonLayout.getVisibleButtons().length == 0) || ViewsKt.m43563e(dialogActionButtonLayout.getCheckBoxPrompt());
    }
}
