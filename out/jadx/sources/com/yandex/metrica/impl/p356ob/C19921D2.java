package com.yandex.metrica.impl.p356ob;

import android.content.Context;
import androidx.annotation.NonNull;
import com.yandex.metrica.CounterConfiguration;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.D2 */
/* JADX INFO: loaded from: classes13.dex */
public class C19921D2 {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final C19946E2 f144951a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private final Context f144952b;

    /* JADX INFO: renamed from: c */
    @NonNull
    private final Map<String, C19896C2> f144953c = new HashMap();

    public C19921D2(@NonNull Context context, @NonNull C19946E2 c19946e2) {
        this.f144952b = context;
        this.f144951a = c19946e2;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public synchronized C19896C2 m130153a(@NonNull String str, @NonNull CounterConfiguration.EnumC19767b enumC19767b) {
        C19896C2 c19896c2;
        c19896c2 = this.f144953c.get(str);
        if (c19896c2 == null) {
            c19896c2 = new C19896C2(str, this.f144952b, enumC19767b, this.f144951a);
            this.f144953c.put(str, c19896c2);
        }
        return c19896c2;
    }
}
