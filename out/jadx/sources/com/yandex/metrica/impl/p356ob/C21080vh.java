package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yandex.metrica.rtm.wrapper.InterfaceC21209e;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.vh */
/* JADX INFO: loaded from: classes3.dex */
public class C21080vh implements InterfaceC20719i7 {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final InterfaceC21209e f149048a;

    public C21080vh(@NonNull InterfaceC21209e interfaceC21209e) {
        this.f149048a = interfaceC21209e;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20719i7
    /* JADX INFO: renamed from: a */
    public void mo132166a(@Nullable Throwable th, @NonNull C20611e7 c20611e7) {
        this.f149048a.reportException(th == null ? "" : th.getClass().getName(), th);
    }
}
