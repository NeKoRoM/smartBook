package com.dynatrace.android.compose;

import androidx.compose.p005ui.state.ToggleableState;
import androidx.compose.p005ui.state.ToggleableStateKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public class WrappingToggleableComposeCallback implements Function0, ToggleableDataProvider {

    /* JADX INFO: renamed from: b */
    private final Function0 f69011b;

    /* JADX INFO: renamed from: c */
    private final Function1 f69012c;

    /* JADX INFO: renamed from: d */
    private final boolean f69013d;

    @Override // com.dynatrace.android.compose.ToggleableDataProvider
    /* JADX INFO: renamed from: b */
    public String mo61539b() {
        return this.f69012c.getClass().getName();
    }

    @Override // com.dynatrace.android.compose.ToggleableDataProvider
    /* JADX INFO: renamed from: c */
    public ToggleableState mo61540c() {
        return ToggleableStateKt.m21933a(this.f69013d);
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return this.f69011b.invoke();
    }
}
