package com.yandex.metrica.impl.p356ob;

import android.content.Context;
import androidx.annotation.NonNull;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Pa */
/* JADX INFO: loaded from: classes11.dex */
class C20229Pa implements InterfaceC21152y8 {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final InterfaceC21152y8 f145888a;

    C20229Pa(@NonNull Context context, @NonNull EnumC19927D8 enumC19927D8, @NonNull InterfaceC21152y8 interfaceC21152y8) {
        this.f145888a = interfaceC21152y8;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC21152y8
    /* JADX INFO: renamed from: a */
    public void mo130870a(@NonNull String str, @NonNull byte[] bArr) {
        this.f145888a.mo130870a(str, bArr);
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC21152y8
    /* JADX INFO: renamed from: a */
    public byte[] mo130871a(@NonNull String str) {
        return this.f145888a.mo130871a(str);
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC21152y8
    /* JADX INFO: renamed from: b */
    public void mo130872b(@NonNull String str) {
        this.f145888a.mo130872b(str);
    }
}
