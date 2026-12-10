package com.yandex.metrica.impl.p356ob;

import android.annotation.TargetApi;
import android.telephony.CellInfo;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Tj */
/* JADX INFO: loaded from: classes8.dex */
@TargetApi(17)
public class C20337Tj implements InterfaceC20840mk {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final C20487Zj f146369a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private final C20462Yj f146370b;

    public C20337Tj() {
        this(new C20487Zj(), new C20462Yj());
    }

    @VisibleForTesting
    C20337Tj(@NonNull C20487Zj c20487Zj, @NonNull C20462Yj c20462Yj) {
        this.f146369a = c20487Zj;
        this.f146370b = c20462Yj;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20840mk
    @NonNull
    /* JADX INFO: renamed from: a */
    public C20387Vj mo131373a(@NonNull CellInfo cellInfo) {
        C20387Vj.a aVar = new C20387Vj.a();
        this.f146369a.m131731a(cellInfo, aVar);
        return this.f146370b.m131691a(new C20387Vj(aVar));
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20493a0
    /* JADX INFO: renamed from: a */
    public void mo131128a(@NonNull C21000si c21000si) {
        this.f146369a.mo131128a(c21000si);
    }
}
