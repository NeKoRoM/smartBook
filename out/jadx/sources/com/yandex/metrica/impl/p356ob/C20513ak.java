package com.yandex.metrica.impl.p356ob;

import android.annotation.TargetApi;
import android.telephony.CellInfo;
import android.telephony.CellInfoCdma;
import androidx.annotation.NonNull;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ak */
/* JADX INFO: loaded from: classes7.dex */
@TargetApi(17)
public class C20513ak extends AbstractC20263Qj {
    @Override // com.yandex.metrica.impl.p356ob.AbstractC20263Qj
    /* JADX INFO: renamed from: b */
    protected void mo131129b(@NonNull CellInfo cellInfo, @NonNull C20387Vj.a aVar) {
        aVar.m131552l(Integer.valueOf(((CellInfoCdma) cellInfo).getCellSignalStrength().getDbm()));
        aVar.m131536a(2);
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20263Qj
    /* JADX INFO: renamed from: c */
    protected void mo131130c(@NonNull CellInfo cellInfo, @NonNull C20387Vj.a aVar) {
    }
}
