package com.yandex.metrica.impl.p356ob;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import java.io.File;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.f2 */
/* JADX INFO: loaded from: classes14.dex */
public class C20633f2 {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final Context f147346a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private final InterfaceExecutorC21005sn f147347b;

    /* JADX INFO: renamed from: c */
    @NonNull
    private final C19923D4 f147348c;

    /* JADX INFO: renamed from: d */
    @NonNull
    private final C20119L0 f147349d;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.f2$a */
    /* JADX INFO: loaded from: classes12.dex */
    class a implements InterfaceC20365Um<C20026H7> {
        a() {
        }

        @Override // com.yandex.metrica.impl.p356ob.InterfaceC20365Um
        /* JADX INFO: renamed from: b */
        public void mo130081b(C20026H7 c20026h7) {
            C20026H7 c20026h8 = c20026h7;
            C20633f2 c20633f2 = C20633f2.this;
            C19898C4 c19898c4 = new C19898C4(c20026h8.m130396a(), c20026h8.m130401f(), c20026h8.m130402g(), c20026h8.m130403h(), c20026h8.m130404i());
            String strM130400e = c20026h8.m130400e();
            byte[] bArrM130398c = c20026h8.m130398c();
            int iM130397b = c20026h8.m130397b();
            HashMap<C20292S.a, Integer> mapM130405j = c20026h8.m130405j();
            String strM130399d = c20026h8.m130399d();
            C20066Im c20066ImM133546b = AbstractC21193zm.m133546b(c20026h8.m130396a());
            List<Integer> list = C20069J0.f145440i;
            C20292S c20292sM131272a = new C20292S(bArrM130398c, strM130400e, EnumC20767k1.EVENT_TYPE_EXCEPTION_UNHANDLED_FROM_FILE.m132437b(), c20066ImM133546b).m131272a(mapM130405j);
            c20292sM131272a.f147792h = iM130397b;
            c20633f2.m132053a(c19898c4, c20292sM131272a.m132419c(strM130399d), new C20421X3(new C20783kh.b(null, null, null, null, null, null, false, null), new C20421X3.a(), null));
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.f2$b */
    /* JADX INFO: loaded from: classes.dex */
    @VisibleForTesting
    protected class b implements InterfaceC20365Um<String> {

        /* JADX INFO: renamed from: a */
        private final C19898C4 f147351a;

        /* JADX INFO: renamed from: b */
        private final InterfaceC20390Vm<String, C20766k0> f147352b;

        public b(C19898C4 c19898c4, InterfaceC20390Vm<String, C20766k0> interfaceC20390Vm) {
            this.f147351a = c19898c4;
            this.f147352b = interfaceC20390Vm;
        }

        @Override // com.yandex.metrica.impl.p356ob.InterfaceC20365Um
        /* JADX INFO: renamed from: b */
        public void mo130081b(@NonNull String str) {
            C20633f2.this.m132053a(this.f147351a, this.f147352b.mo130123a(str), new C20421X3(new C20783kh.b(null, null, null, null, null, null, false, null), new C20421X3.a(), null));
        }
    }

    @VisibleForTesting
    C20633f2(@NonNull Context context, @NonNull C19923D4 c19923d4, @NonNull InterfaceExecutorC21005sn interfaceExecutorC21005sn, @NonNull C20119L0 c20119l0) {
        this.f147346a = context;
        this.f147347b = interfaceExecutorC21005sn;
        this.f147348c = c19923d4;
        this.f147349d = c20119l0;
    }

    /* JADX INFO: renamed from: a */
    public void m132053a(@NonNull C19898C4 c19898c4, @NonNull C20766k0 c20766k0, @NonNull C20421X3 c20421x3) {
        this.f147348c.m130155a(c19898c4, c20421x3).mo130017a(c20766k0, c20421x3);
        this.f147348c.m130156a(c19898c4.m130126b(), c19898c4.m130127c().intValue(), c19898c4.m130128d());
    }

    @RequiresApi
    /* JADX INFO: renamed from: a */
    public void m132054a(@NonNull C20475Z7 c20475z7, @NonNull InterfaceC20390Vm<String, C20766k0> interfaceC20390Vm) {
        InterfaceExecutorC21005sn interfaceExecutorC21005sn = this.f147347b;
        C20119L0 c20119l0 = this.f147349d;
        String str = c20475z7.f146896a.f147137b;
        c20119l0.getClass();
        ((C20978rn) interfaceExecutorC21005sn).execute(new RunnableC20528b7(new File(str), new C20251Q7(new C20101K7(EnumC20201O7.CRASHPAD, c20475z7.f146898c.f148328b), new C20226P7(new C21124x7())), new C20585d8.c(c20475z7.f146896a.f147136a), new b(c20475z7.f146897b, interfaceC20390Vm)));
    }

    /* JADX INFO: renamed from: a */
    public void m132055a(C20766k0 c20766k0, Bundle bundle) {
        if (EnumC20767k1.EVENT_TYPE_UNDEFINED.m132437b() == c20766k0.f147789e) {
            return;
        }
        ((C20978rn) this.f147347b).execute(new RunnableC20687h2(this.f147346a, c20766k0, bundle, this.f147348c));
    }

    /* JADX INFO: renamed from: a */
    public void m132056a(@NonNull File file) {
        C20051I7 c20051i7 = new C20051I7();
        ((C20978rn) this.f147347b).execute(new RunnableC20528b7(file, c20051i7, c20051i7, new a()));
    }
}
