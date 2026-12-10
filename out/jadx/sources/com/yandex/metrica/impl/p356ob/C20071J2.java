package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.J2 */
/* JADX INFO: loaded from: classes9.dex */
public class C20071J2 implements InterfaceC20294S1<C21082vj> {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final C21055uj f145443a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private final C20531ba f145444b;

    public C20071J2() {
        this(new C21055uj(), new C20531ba());
    }

    @VisibleForTesting
    C20071J2(@NonNull C21055uj c21055uj, @NonNull C20531ba c20531ba) {
        this.f145443a = c21055uj;
        this.f145444b = c20531ba;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20294S1
    @Nullable
    /* JADX INFO: renamed from: a */
    public C21082vj mo130583a(int i3, byte[] bArr, @NonNull Map map) {
        if (200 == i3) {
            List list = (List) map.get("Content-Encoding");
            if (!C20345U2.m131423b(list) && "encrypted".equals(list.get(0))) {
                bArr = this.f145444b.m131856a(bArr, "hBnBQbZrmjPXEWVJ");
            }
            if (bArr != null) {
                C21082vj c21082vjM133126a = this.f145443a.m133126a(bArr);
                if (C21082vj.a.OK == c21082vjM133126a.m133291z()) {
                    return c21082vjM133126a;
                }
            }
        }
        return null;
    }
}
