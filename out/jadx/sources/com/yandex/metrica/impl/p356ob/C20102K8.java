package com.yandex.metrica.impl.p356ob;

import android.content.Context;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.K8 */
/* JADX INFO: loaded from: classes6.dex */
public final class C20102K8 {

    /* JADX INFO: renamed from: a */
    private final Map<String, C20052I8> f145534a = new LinkedHashMap();

    /* JADX INFO: renamed from: b */
    @NotNull
    private final Lazy f145535b = LazyKt.m150666b(new a());

    /* JADX INFO: renamed from: c */
    private final Context f145536c;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.K8$a */
    /* JADX INFO: loaded from: classes3.dex */
    static final class a extends Lambda implements Function0<C20027H8> {
        a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public Object invoke() {
            return new C20027H8(C20102K8.this.f145536c, new C20119L0());
        }
    }

    public C20102K8(@NotNull Context context) {
        this.f145536c = context;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final C20027H8 m130646a() {
        return (C20027H8) this.f145535b.getValue();
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final synchronized C20052I8 m130647a(@Nullable String str) {
        C20052I8 c20052i8;
        String strValueOf = String.valueOf(str);
        c20052i8 = this.f145534a.get(strValueOf);
        if (c20052i8 == null) {
            c20052i8 = new C20052I8(this.f145536c, strValueOf, new C20119L0());
            this.f145534a.put(strValueOf, c20052i8);
        }
        return c20052i8;
    }
}
