package com.yandex.metrica.impl.p356ob;

import androidx.annotation.Nullable;
import com.yandex.metrica.Revenue;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.yo */
/* JADX INFO: loaded from: classes12.dex */
public class C21168yo implements InterfaceC21060uo<Revenue> {

    /* JADX INFO: renamed from: a */
    private final InterfaceC21060uo<List<C21006so>> f149305a = new C21033to();

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC21060uo
    /* JADX INFO: renamed from: a */
    public C21006so mo130566a(@Nullable Revenue revenue) {
        return this.f149305a.mo130566a(Arrays.asList(new C21141xo().mo130566a(revenue.quantity)));
    }
}
