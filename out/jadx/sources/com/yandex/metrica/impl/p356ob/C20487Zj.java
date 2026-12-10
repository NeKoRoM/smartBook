package com.yandex.metrica.impl.p356ob;

import android.annotation.TargetApi;
import android.telephony.CellInfo;
import android.telephony.CellInfoCdma;
import android.telephony.CellInfoGsm;
import android.telephony.CellInfoLte;
import android.telephony.CellInfoWcdma;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Zj */
/* JADX INFO: loaded from: classes7.dex */
@TargetApi(17)
public class C20487Zj implements InterfaceC20493a0 {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final C20786kk f146955a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private final AbstractC20263Qj f146956b;

    /* JADX INFO: renamed from: c */
    @NonNull
    private final AbstractC20263Qj f146957c;

    /* JADX INFO: renamed from: d */
    @NonNull
    private final AbstractC20263Qj f146958d;

    /* JADX INFO: renamed from: e */
    @NonNull
    private final AbstractC20263Qj f146959e;

    /* JADX INFO: renamed from: f */
    @NonNull
    private final InterfaceC20493a0[] f146960f;

    public C20487Zj() {
        this(new C20541bk());
    }

    private C20487Zj(@NonNull AbstractC20263Qj abstractC20263Qj) {
        this(new C20786kk(), new C20569ck(), new C20513ak(), new C20705hk(), C20345U2.m131417a(18) ? new C20732ik() : abstractC20263Qj);
    }

    @VisibleForTesting
    C20487Zj(@NonNull C20786kk c20786kk, @NonNull AbstractC20263Qj abstractC20263Qj, @NonNull AbstractC20263Qj abstractC20263Qj2, @NonNull AbstractC20263Qj abstractC20263Qj3, @NonNull AbstractC20263Qj abstractC20263Qj4) {
        this.f146955a = c20786kk;
        this.f146956b = abstractC20263Qj;
        this.f146957c = abstractC20263Qj2;
        this.f146958d = abstractC20263Qj3;
        this.f146959e = abstractC20263Qj4;
        this.f146960f = new InterfaceC20493a0[]{abstractC20263Qj, abstractC20263Qj2, abstractC20263Qj4, abstractC20263Qj3};
    }

    /* JADX INFO: renamed from: a */
    public void m131731a(CellInfo cellInfo, C20387Vj.a aVar) {
        this.f146955a.m132523a(cellInfo, aVar);
        if (cellInfo instanceof CellInfoGsm) {
            this.f146956b.mo131127a((CellInfoGsm) cellInfo, aVar);
            return;
        }
        if (cellInfo instanceof CellInfoCdma) {
            this.f146957c.mo131127a((CellInfoCdma) cellInfo, aVar);
            return;
        }
        if (cellInfo instanceof CellInfoLte) {
            this.f146958d.mo131127a((CellInfoLte) cellInfo, aVar);
        } else if (C20345U2.m131417a(18) && (cellInfo instanceof CellInfoWcdma)) {
            this.f146959e.mo131127a((CellInfoWcdma) cellInfo, aVar);
        }
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20493a0
    /* JADX INFO: renamed from: a */
    public void mo131128a(@NonNull C21000si c21000si) {
        for (InterfaceC20493a0 interfaceC20493a0 : this.f146960f) {
            interfaceC20493a0.mo131128a(c21000si);
        }
    }
}
