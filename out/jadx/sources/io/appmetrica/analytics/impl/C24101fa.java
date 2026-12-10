package io.appmetrica.analytics.impl;

import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.text.Charsets;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.fa */
/* JADX INFO: loaded from: classes4.dex */
public final class C24101fa implements InterfaceC23583K9 {

    /* JADX INFO: renamed from: a */
    public final C23462F8 f164792a = new C23462F8();

    @NotNull
    /* JADX INFO: renamed from: a */
    public final C23966a9[] m145133a(@Nullable byte[] bArr) {
        int i3 = 0;
        if (bArr == null) {
            return new C23966a9[0];
        }
        Map<String, byte[]> model = this.f164792a.toModel(bArr);
        C23966a9[] c23966a9Arr = new C23966a9[model.size()];
        for (Object obj : model.entrySet()) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                CollectionsKt.m151052x();
            }
            Map.Entry entry = (Map.Entry) obj;
            C23966a9 c23966a9 = new C23966a9();
            c23966a9.f164349a = ((String) entry.getKey()).getBytes(Charsets.UTF_8);
            c23966a9.f164350b = (byte[]) entry.getValue();
            c23966a9Arr[i3] = c23966a9;
            i3 = i4;
        }
        return c23966a9Arr;
    }
}
