package com.yandex.metrica.impl.p356ob;

import android.os.Bundle;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import com.yandex.metrica.MetricaService;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.y1 */
/* JADX INFO: loaded from: classes9.dex */
public interface InterfaceC21145y1 extends InterfaceC20195O1 {
    /* JADX INFO: renamed from: a */
    void mo130069a(int i3, Bundle bundle);

    /* JADX INFO: renamed from: a */
    void mo130073a(@NonNull Bundle bundle);

    /* JADX INFO: renamed from: a */
    void mo130074a(@NonNull MetricaService.InterfaceC19773e interfaceC19773e);

    @Deprecated
    /* JADX INFO: renamed from: a */
    void mo130076a(String str, int i3, String str2, Bundle bundle) throws RemoteException;

    /* JADX INFO: renamed from: b */
    void mo130079b(@NonNull Bundle bundle);

    void reportData(Bundle bundle);
}
