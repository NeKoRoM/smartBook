package com.dynatrace.android.compose;

import androidx.compose.p005ui.state.ToggleableState;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes11.dex */
public class TriToggleableO2vRcR0ComposeCallback implements Function0, ToggleableDataProvider {

    /* JADX INFO: renamed from: b */
    private final Function0 f69009b;

    /* JADX INFO: renamed from: c */
    private final ToggleableState f69010c;

    @Override // com.dynatrace.android.compose.ToggleableDataProvider
    /* JADX INFO: renamed from: b */
    public String mo61539b() {
        return this.f69009b.getClass().getName();
    }

    @Override // com.dynatrace.android.compose.ToggleableDataProvider
    /* JADX INFO: renamed from: c */
    public ToggleableState mo61540c() {
        return this.f69010c;
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return this.f69009b.invoke();
    }
}
