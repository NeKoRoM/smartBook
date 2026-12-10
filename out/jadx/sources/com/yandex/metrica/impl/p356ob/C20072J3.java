package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yandex.metrica.impl.p356ob.C20022H3;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.J3 */
/* JADX INFO: loaded from: classes12.dex */
public class C20072J3<T extends C20022H3> {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final InterfaceC20047I3<T> f145445a;

    /* JADX INFO: renamed from: b */
    @Nullable
    private final InterfaceC19997G3<T> f145446b;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.J3$b */
    /* JADX INFO: loaded from: classes13.dex */
    public static final class b<T extends C20022H3> {

        /* JADX INFO: renamed from: a */
        @NonNull
        final InterfaceC20047I3<T> f145447a;

        /* JADX INFO: renamed from: b */
        @Nullable
        InterfaceC19997G3<T> f145448b;

        b(@NonNull InterfaceC20047I3<T> interfaceC20047I3) {
            this.f145447a = interfaceC20047I3;
        }

        @NonNull
        /* JADX INFO: renamed from: a */
        public b<T> m130587a(@NonNull InterfaceC19997G3<T> interfaceC19997G3) {
            this.f145448b = interfaceC19997G3;
            return this;
        }

        @NonNull
        /* JADX INFO: renamed from: a */
        public C20072J3<T> m130588a() {
            return new C20072J3<>(this);
        }
    }

    private C20072J3(@NonNull b bVar) {
        this.f145445a = bVar.f145447a;
        this.f145446b = bVar.f145448b;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static <T extends C20022H3> b<T> m130584a(@NonNull InterfaceC20047I3<T> interfaceC20047I3) {
        return new b<>(interfaceC20047I3);
    }

    /* JADX INFO: renamed from: a */
    final boolean m130585a(@NonNull C20022H3 c20022h3) {
        InterfaceC19997G3<T> interfaceC19997G3 = this.f145446b;
        if (interfaceC19997G3 == null) {
            return false;
        }
        return interfaceC19997G3.mo130121a(c20022h3);
    }

    /* JADX INFO: renamed from: b */
    public void m130586b(@NonNull C20022H3 c20022h3) {
        this.f145445a.mo130152a(c20022h3);
    }
}
