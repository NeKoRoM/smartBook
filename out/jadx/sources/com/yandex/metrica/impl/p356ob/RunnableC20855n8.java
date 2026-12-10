package com.yandex.metrica.impl.p356ob;

import androidx.annotation.RequiresApi;
import com.yandex.metrica.impl.p355ac.CrashpadServiceHelper;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.n8 */
/* JADX INFO: loaded from: classes6.dex */
@RequiresApi
public class RunnableC20855n8 implements Runnable {
    @Override // java.lang.Runnable
    public void run() {
        CrashpadServiceHelper.deleteCompletedReports();
    }
}
