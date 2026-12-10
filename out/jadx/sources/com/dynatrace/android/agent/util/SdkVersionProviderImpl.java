package com.dynatrace.android.agent.util;

import android.os.Build;

/* JADX INFO: loaded from: classes5.dex */
public class SdkVersionProviderImpl implements SdkVersionProvider {
    @Override // com.dynatrace.android.agent.util.SdkVersionProvider
    /* JADX INFO: renamed from: a */
    public int mo61491a() {
        return Build.VERSION.SDK_INT;
    }
}
