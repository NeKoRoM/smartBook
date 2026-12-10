package com.arkivanov.mvikotlin.core.utils.internal;

import android.util.Log;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m150671d2 = {"Lcom/arkivanov/mvikotlin/core/utils/internal/AndroidLogger;", "Lcom/arkivanov/mvikotlin/core/utils/internal/Logger;", "<init>", "()V", "", "text", "", "a", "(Ljava/lang/String;)V", "mvikotlin_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
final class AndroidLogger implements Logger {
    @Override // com.arkivanov.mvikotlin.core.utils.internal.Logger
    /* JADX INFO: renamed from: a */
    public void mo55264a(String text) {
        Intrinsics.m151744j(text, "text");
        Log.e("MVIKotlin", text);
    }
}
