package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.Converter;
import java.nio.charset.Charset;
import java.util.Map;
import kotlin.text.Charsets;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.ae */
/* JADX INFO: loaded from: classes6.dex */
public final class C23971ae implements Converter {
    @NotNull
    /* JADX INFO: renamed from: a */
    public final Map<String, String> m144873a(@NotNull C23890X5[] c23890x5Arr) {
        throw new UnsupportedOperationException();
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NotNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C23890X5[] fromModel(@NotNull Map<String, String> map) {
        int size = map.size();
        C23890X5[] c23890x5Arr = new C23890X5[size];
        int i3 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            c23890x5Arr[i4] = new C23890X5();
        }
        for (Map.Entry<String, String> entry : map.entrySet()) {
            C23890X5 c23890x5 = c23890x5Arr[i3];
            String key = entry.getKey();
            Charset charset = Charsets.UTF_8;
            c23890x5.f164110a = key.getBytes(charset);
            c23890x5Arr[i3].f164111b = entry.getValue().getBytes(charset);
            i3++;
        }
        return c23890x5Arr;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    public final Object toModel(Object obj) {
        throw new UnsupportedOperationException();
    }
}
