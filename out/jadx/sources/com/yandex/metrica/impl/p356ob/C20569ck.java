package com.yandex.metrica.impl.p356ob;

import android.annotation.TargetApi;
import android.telephony.CellIdentityGsm;
import android.telephony.CellInfo;
import android.telephony.CellInfoGsm;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ck */
/* JADX INFO: loaded from: classes8.dex */
@TargetApi(17)
public class C20569ck extends AbstractC20263Qj {

    /* JADX INFO: renamed from: c */
    @NonNull
    private final InterfaceC20867nk<CellIdentityGsm> f147151c;

    public C20569ck() {
        this(C20345U2.m131417a(28) ? new C20921pk() : new C20894ok());
    }

    @VisibleForTesting
    C20569ck(@NonNull InterfaceC20867nk<CellIdentityGsm> interfaceC20867nk) {
        this.f147151c = interfaceC20867nk;
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20263Qj
    /* JADX INFO: renamed from: b */
    protected void mo131129b(@NonNull CellInfo cellInfo, @NonNull C20387Vj.a aVar) {
        CellInfoGsm cellInfoGsm = (CellInfoGsm) cellInfo;
        CellIdentityGsm cellIdentity = cellInfoGsm.getCellIdentity();
        aVar.m131536a(1).m131541b(Integer.valueOf(cellIdentity.getCid())).m131543c(Integer.valueOf(cellIdentity.getLac())).m131552l(Integer.valueOf(cellInfoGsm.getCellSignalStrength().getDbm())).m131549i(this.f147151c.mo132687b(cellIdentity)).m131550j(this.f147151c.mo132686a(cellIdentity));
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20263Qj
    /* JADX INFO: renamed from: c */
    protected void mo131130c(@NonNull CellInfo cellInfo, @NonNull C20387Vj.a aVar) {
        CellInfoGsm cellInfoGsm = (CellInfoGsm) cellInfo;
        if (C20345U2.m131417a(24)) {
            aVar.m131537a(Integer.valueOf(cellInfoGsm.getCellIdentity().getArfcn()));
        }
    }
}
