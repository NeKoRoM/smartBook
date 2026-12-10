package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import io.appmetrica.analytics.networktasks.internal.BaseRequestConfig;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.R5 */
/* JADX INFO: loaded from: classes13.dex */
public class C23746R5 extends BaseRequestConfig {

    /* JADX INFO: renamed from: a */
    public String f163773a;

    /* JADX INFO: renamed from: b */
    public String f163774b;

    /* JADX INFO: renamed from: c */
    public C24139gl f163775c;

    @NonNull
    /* JADX INFO: renamed from: a */
    public final String m144500a() {
        return this.f163773a;
    }

    /* JADX INFO: renamed from: b */
    public final String m144501b() {
        return this.f163774b;
    }

    @Override // io.appmetrica.analytics.networktasks.internal.BaseRequestConfig
    public String toString() {
        return "CoreRequestConfig{mAppDebuggable='" + this.f163773a + "', mAppSystem='" + this.f163774b + "', startupState=" + this.f163775c + '}';
    }
}
