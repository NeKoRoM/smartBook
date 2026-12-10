package com.yandex.metrica.impl.p356ob;

import android.annotation.TargetApi;
import android.telephony.CellIdentityWcdma;
import android.telephony.CellInfo;
import android.telephony.CellInfoWcdma;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.DoNotInline;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ik */
/* JADX INFO: loaded from: classes8.dex */
@TargetApi(18)
@DoNotInline
public class C20732ik extends AbstractC20263Qj {

    /* JADX INFO: renamed from: c */
    @NonNull
    private final InterfaceC20867nk<CellIdentityWcdma> f147618c;

    public C20732ik() {
        this(C20345U2.m131417a(28) ? new C21029tk() : new C21002sk());
    }

    @VisibleForTesting
    C20732ik(@NonNull InterfaceC20867nk<CellIdentityWcdma> interfaceC20867nk) {
        this.f147618c = interfaceC20867nk;
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20263Qj
    /* JADX INFO: renamed from: b */
    protected void mo131129b(@NonNull CellInfo cellInfo, @NonNull C20387Vj.a aVar) {
        CellInfoWcdma cellInfoWcdma = (CellInfoWcdma) cellInfo;
        CellIdentityWcdma cellIdentity = cellInfoWcdma.getCellIdentity();
        aVar.m131536a(3).m131541b(Integer.valueOf(cellIdentity.getCid())).m131543c(Integer.valueOf(cellIdentity.getLac())).m131551k(Integer.valueOf(cellIdentity.getPsc())).m131552l(Integer.valueOf(cellInfoWcdma.getCellSignalStrength().getDbm())).m131549i(this.f147618c.mo132687b(cellIdentity)).m131550j(this.f147618c.mo132686a(cellIdentity));
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20263Qj
    /* JADX INFO: renamed from: c */
    protected void mo131130c(@NonNull CellInfo cellInfo, @NonNull C20387Vj.a aVar) {
        if (C20345U2.m131417a(24)) {
            aVar.m131537a(Integer.valueOf(C20597dk.m131984a(((CellInfoWcdma) cellInfo).getCellIdentity())));
        }
    }
}
