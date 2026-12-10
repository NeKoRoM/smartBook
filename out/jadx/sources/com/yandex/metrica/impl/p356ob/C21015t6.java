package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.t6 */
/* JADX INFO: loaded from: classes11.dex */
public final class C21015t6 {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final EnumC21177z6 f148753a;

    /* JADX INFO: renamed from: b */
    @Nullable
    private final Integer f148754b;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.t6$b */
    /* JADX INFO: loaded from: classes8.dex */
    static final class b {

        /* JADX INFO: renamed from: a */
        @NonNull
        private EnumC21177z6 f148755a;

        /* JADX INFO: renamed from: b */
        @Nullable
        private Integer f148756b;

        private b(EnumC21177z6 enumC21177z6) {
            this.f148755a = enumC21177z6;
        }

        /* JADX INFO: renamed from: a */
        public b m133007a(int i3) {
            this.f148756b = Integer.valueOf(i3);
            return this;
        }

        /* JADX INFO: renamed from: a */
        public C21015t6 m133008a() {
            return new C21015t6(this);
        }
    }

    private C21015t6(b bVar) {
        this.f148753a = bVar.f148755a;
        this.f148754b = bVar.f148756b;
    }

    /* JADX INFO: renamed from: a */
    public static final b m133002a(EnumC21177z6 enumC21177z6) {
        return new b(enumC21177z6);
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public Integer m133003a() {
        return this.f148754b;
    }

    @NonNull
    /* JADX INFO: renamed from: b */
    public EnumC21177z6 m133004b() {
        return this.f148753a;
    }
}
