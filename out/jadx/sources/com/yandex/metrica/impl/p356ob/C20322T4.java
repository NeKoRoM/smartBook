package com.yandex.metrica.impl.p356ob;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.CounterConfiguration;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.T4 */
/* JADX INFO: loaded from: classes4.dex */
public class C20322T4 implements InterfaceC20743j4, InterfaceC20447Y4, InterfaceC20770k4 {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final C20553c4 f146325a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private final C21171z0 f146326b;

    /* JADX INFO: renamed from: c */
    @NonNull
    private C20347U4 f146327c;

    /* JADX INFO: renamed from: d */
    @NonNull
    private C21175z4 f146328d;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.T4$a */
    /* JADX INFO: loaded from: classes3.dex */
    static class a {
        a() {
        }

        /* JADX INFO: renamed from: a */
        public C20347U4 m131347a(@NonNull Context context, @NonNull C20553c4 c20553c4, @NonNull C20262Qi c20262Qi, @NonNull C20422X4.a aVar) {
            return new C20347U4(new C20422X4.b(context, c20553c4.m131879b()), c20262Qi, aVar);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.T4$b */
    /* JADX INFO: loaded from: classes7.dex */
    static class b {

        /* JADX INFO: renamed from: a */
        @NonNull
        private final C20875o1 f146329a;

        b() {
            this(C20219P0.m130902i().m130913j());
        }

        @VisibleForTesting
        b(@NonNull C20875o1 c20875o1) {
            this.f146329a = c20875o1;
        }

        /* JADX INFO: renamed from: a */
        public C21171z0<C20322T4> m131348a(@NonNull C20322T4 c20322t4, @NonNull AbstractC20411Wi abstractC20411Wi, @NonNull C20472Z4 c20472z4, @NonNull C20052I8 c20052i8) {
            C21171z0<C20322T4> c21171z0 = new C21171z0<>(c20322t4, abstractC20411Wi.mo131569a(), c20472z4, c20052i8);
            this.f146329a.m132691a(c21171z0);
            return c21171z0;
        }
    }

    public C20322T4(@NonNull Context context, @NonNull C20553c4 c20553c4, @NonNull C20421X3.a aVar, @NonNull C20262Qi c20262Qi, @NonNull AbstractC20411Wi abstractC20411Wi, @NonNull CounterConfiguration.EnumC19767b enumC19767b) {
        this(context, c20553c4, aVar, c20262Qi, abstractC20411Wi, enumC19767b, new C20472Z4(), new b(), new a(), new C21175z4(context, c20553c4), C20219P0.m130902i().m130928y().m130647a(c20553c4.m131878a()));
    }

    public C20322T4(@NonNull Context context, @NonNull C20553c4 c20553c4, @NonNull C20421X3.a aVar, @NonNull C20262Qi c20262Qi, @NonNull AbstractC20411Wi abstractC20411Wi, @NonNull CounterConfiguration.EnumC19767b enumC19767b, @NonNull C20472Z4 c20472z4, @NonNull b bVar, @NonNull a aVar2, @NonNull C21175z4 c21175z4, @NonNull C20052I8 c20052i8) {
        this.f146325a = c20553c4;
        this.f146328d = c21175z4;
        this.f146326b = bVar.m131348a(this, abstractC20411Wi, c20472z4, c20052i8);
        synchronized (this) {
            this.f146328d.m133522a(c20262Qi.m131041P());
            this.f146327c = aVar2.m131347a(context, c20553c4, c20262Qi, new C20422X4.a(aVar));
        }
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20447Y4
    @NonNull
    /* JADX INFO: renamed from: a */
    public C20422X4 mo131343a() {
        return this.f146327c.m132124b();
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20137Li
    /* JADX INFO: renamed from: a */
    public void mo130718a(@NonNull EnumC20037Hi enumC20037Hi, @Nullable C20262Qi c20262Qi) {
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20137Li
    /* JADX INFO: renamed from: a */
    public synchronized void mo130719a(@Nullable C20262Qi c20262Qi) {
        this.f146327c.m132121a(c20262Qi);
        this.f146328d.m133522a(c20262Qi.m131041P());
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20824m4
    /* JADX INFO: renamed from: a */
    public void mo131344a(@NonNull C20421X3.a aVar) {
        this.f146327c.m132123a(aVar);
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20824m4
    /* JADX INFO: renamed from: a */
    public void mo131345a(@NonNull C20766k0 c20766k0) {
        this.f146326b.m133513a(c20766k0);
    }

    /* JADX INFO: renamed from: b */
    public void m131346b() {
        if (this.f146328d.m133523a(this.f146327c.m132124b().m131591E())) {
            this.f146326b.m133513a(C20069J0.m130568a());
            this.f146328d.m133521a();
        }
    }
}
