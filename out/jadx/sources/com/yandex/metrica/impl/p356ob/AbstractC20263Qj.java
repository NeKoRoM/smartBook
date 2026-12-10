package com.yandex.metrica.impl.p356ob;

import android.annotation.TargetApi;
import android.telephony.CellInfo;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.json.C14170v8;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Qj */
/* JADX INFO: loaded from: classes2.dex */
@TargetApi(17)
public abstract class AbstractC20263Qj implements InterfaceC20493a0 {

    /* JADX INFO: renamed from: a */
    private final String f146034a = C14170v8.i.f104246d + getClass().getName() + C14170v8.i.f104248e;

    /* JADX INFO: renamed from: b */
    @Nullable
    private volatile C21000si f146035b;

    /* JADX INFO: renamed from: b */
    private boolean m131126b(@NonNull CellInfo cellInfo) {
        C21000si c21000si = this.f146035b;
        if (c21000si == null || !c21000si.f148686u) {
            return false;
        }
        return !c21000si.f148687v || cellInfo.isRegistered();
    }

    /* JADX INFO: renamed from: a */
    public void mo131127a(@NonNull CellInfo cellInfo, @NonNull C20387Vj.a aVar) {
        mo131129b(cellInfo, aVar);
        if (m131126b(cellInfo)) {
            mo131130c(cellInfo, aVar);
        }
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20493a0
    /* JADX INFO: renamed from: a */
    public void mo131128a(@NonNull C21000si c21000si) {
        this.f146035b = c21000si;
    }

    /* JADX INFO: renamed from: b */
    protected abstract void mo131129b(@NonNull CellInfo cellInfo, @NonNull C20387Vj.a aVar);

    /* JADX INFO: renamed from: c */
    protected abstract void mo131130c(@NonNull CellInfo cellInfo, @NonNull C20387Vj.a aVar);
}
