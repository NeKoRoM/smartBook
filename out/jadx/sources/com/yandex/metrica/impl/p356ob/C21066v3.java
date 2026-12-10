package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import com.yandex.metrica.billing_interface.C19805d;
import java.util.List;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.v3 */
/* JADX INFO: loaded from: classes3.dex */
public class C21066v3 implements InterfaceC21008t {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final InterfaceC20824m4 f148931a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private final InterfaceExecutorC21005sn f148932b;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.v3$a */
    /* JADX INFO: loaded from: classes8.dex */
    class a extends AbstractRunnableC20116Km {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C19805d f148933a;

        a(C19805d c19805d) {
            this.f148933a = c19805d;
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractRunnableC20116Km
        /* JADX INFO: renamed from: a */
        public void mo130669a() throws Exception {
            InterfaceC20824m4 interfaceC20824m4 = C21066v3.this.f148931a;
            C21066v3 c21066v3 = C21066v3.this;
            C19805d c19805d = this.f148933a;
            c21066v3.getClass();
            interfaceC20824m4.mo131345a(C20766k0.m132394a().mo131273a(new C19872B3(c19805d).m130093a()));
        }
    }

    public C21066v3(@NonNull InterfaceC20824m4 interfaceC20824m4, @NonNull InterfaceExecutorC21005sn interfaceExecutorC21005sn) {
        this.f148931a = interfaceC20824m4;
        this.f148932b = interfaceExecutorC21005sn;
    }

    /* JADX INFO: renamed from: a */
    public void m133142a(@NonNull List<C19805d> list) {
        for (C19805d c19805d : list) {
            ((C20978rn) this.f148932b).execute(new a(c19805d));
        }
    }
}
