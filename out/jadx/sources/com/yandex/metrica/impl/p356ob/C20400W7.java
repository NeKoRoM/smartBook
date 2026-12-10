package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.yandex.metrica.impl.p355ac.NativeCrashesHelper;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.W7 */
/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public class C20400W7 implements InterfaceC20300S7 {
    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20300S7
    @NonNull
    /* JADX INFO: renamed from: a */
    public String mo131281a() {
        return "YandexMetricaNativeCrashes";
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20300S7
    /* JADX INFO: renamed from: a */
    public void mo131282a(@Nullable String str) {
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20300S7
    @WorkerThread
    /* JADX INFO: renamed from: a */
    public void mo131283a(@NonNull String str, @NonNull String str2, @Nullable String str3) {
        NativeCrashesHelper.setUpNativeUncaughtExceptionHandler(str2);
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20300S7
    /* JADX INFO: renamed from: a */
    public void mo131284a(boolean z2) {
        NativeCrashesHelper.logsEnabled(z2);
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20300S7
    /* JADX INFO: renamed from: b */
    public void mo131285b() {
        NativeCrashesHelper.cancelSetUpNativeUncaughtExceptionHandler();
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20300S7
    @NonNull
    /* JADX INFO: renamed from: c */
    public String mo131286c() {
        return "YandexMetricaNativeModule";
    }
}
