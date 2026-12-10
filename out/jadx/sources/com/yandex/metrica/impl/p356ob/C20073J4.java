package com.yandex.metrica.impl.p356ob;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.J4 */
/* JADX INFO: loaded from: classes3.dex */
public class C20073J4 {

    /* JADX INFO: renamed from: a */
    private final HashMap<String, C20959r4> f145449a = new HashMap<>();

    /* JADX INFO: renamed from: b */
    private final HashMap<String, C20471Z3> f145450b = new HashMap<>();

    /* JADX INFO: renamed from: c */
    private final Context f145451c;

    public C20073J4(@NonNull Context context) {
        this.f145451c = context.getApplicationContext();
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    private <T extends InterfaceC20797l4> T m130589a(@NonNull C20553c4 c20553c4, @NonNull C20421X3 c20421x3, @NonNull InterfaceC20689h4<T> interfaceC20689h4, @NonNull Map<String, T> map) {
        T t2 = map.get(c20553c4.toString());
        if (t2 != null) {
            t2.mo131705a(c20421x3);
            return t2;
        }
        T t3 = (T) interfaceC20689h4.mo131774a(this.f145451c, c20553c4, c20421x3);
        map.put(c20553c4.toString(), t3);
        return t3;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public synchronized C20471Z3 m130590a(@NonNull C20553c4 c20553c4, @NonNull C20421X3 c20421x3, @NonNull InterfaceC20689h4<C20471Z3> interfaceC20689h4) {
        return (C20471Z3) m130589a(c20553c4, c20421x3, interfaceC20689h4, this.f145450b);
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public synchronized C20959r4 m130591a(@NonNull C20553c4 c20553c4) {
        return this.f145449a.get(c20553c4.toString());
    }

    @NonNull
    /* JADX INFO: renamed from: b */
    public synchronized C20959r4 m130592b(@NonNull C20553c4 c20553c4, @NonNull C20421X3 c20421x3, @NonNull InterfaceC20689h4<C20959r4> interfaceC20689h4) {
        return (C20959r4) m130589a(c20553c4, c20421x3, interfaceC20689h4, this.f145449a);
    }
}
