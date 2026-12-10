package com.yandex.metrica.impl.p356ob;

import android.annotation.TargetApi;
import android.telephony.CellIdentityLte;
import android.telephony.CellInfo;
import android.telephony.CellInfoLte;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.hk */
/* JADX INFO: loaded from: classes8.dex */
@TargetApi(17)
public class C20705hk extends AbstractC20263Qj {

    /* JADX INFO: renamed from: c */
    private final InterfaceC20867nk<CellIdentityLte> f147568c;

    public C20705hk() {
        this(C20345U2.m131417a(28) ? new C20975rk() : new C20948qk());
    }

    @VisibleForTesting
    C20705hk(@NonNull InterfaceC20867nk<CellIdentityLte> interfaceC20867nk) {
        this.f147568c = interfaceC20867nk;
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20263Qj
    /* JADX INFO: renamed from: b */
    protected void mo131129b(@NonNull CellInfo cellInfo, @NonNull C20387Vj.a aVar) {
        CellInfoLte cellInfoLte = (CellInfoLte) cellInfo;
        CellIdentityLte cellIdentity = cellInfoLte.getCellIdentity();
        aVar.m131536a(4).m131541b(Integer.valueOf(cellIdentity.getCi())).m131543c(Integer.valueOf(cellIdentity.getTac())).m131551k(Integer.valueOf(cellIdentity.getPci())).m131552l(Integer.valueOf(cellInfoLte.getCellSignalStrength().getDbm())).m131549i(this.f147568c.mo132687b(cellIdentity)).m131550j(this.f147568c.mo132686a(cellIdentity));
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20263Qj
    /* JADX INFO: renamed from: c */
    protected void mo131130c(@NonNull CellInfo cellInfo, @NonNull C20387Vj.a aVar) {
        CellInfoLte cellInfoLte = (CellInfoLte) cellInfo;
        if (C20345U2.m131417a(24)) {
            aVar.m131537a(Integer.valueOf(C20597dk.m131983a(cellInfoLte.getCellIdentity())));
        }
        if (C20345U2.m131417a(26)) {
            aVar.m131546f(Integer.valueOf(C20624ek.m132040b(cellInfoLte.getCellSignalStrength())));
            aVar.m131548h(Integer.valueOf(C20624ek.m132041c(cellInfoLte.getCellSignalStrength())));
            aVar.m131545e(Integer.valueOf(C20624ek.m132039a(cellInfoLte.getCellSignalStrength())));
        }
        if (C20345U2.m131417a(28)) {
            aVar.m131544d(Integer.valueOf(C20651fk.m132129a(cellInfoLte.getCellIdentity())));
        }
        if (C20345U2.m131417a(29)) {
            aVar.m131547g(Integer.valueOf(C20678gk.m132189a(cellInfoLte.getCellSignalStrength())));
        }
    }
}
