package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import com.yandex.metrica.impl.p355ac.CrashpadServiceHelper;
import java.io.File;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.d8 */
/* JADX INFO: loaded from: classes14.dex */
@RequiresApi
public class C20585d8 implements InterfaceC20176N7<C20475Z7> {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final C20633f2 f147176a;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.d8$a */
    /* JADX INFO: loaded from: classes.dex */
    class a implements InterfaceC20390Vm<String, C20766k0> {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C20475Z7 f147177a;

        a(C20585d8 c20585d8, C20475Z7 c20475z7) {
            this.f147177a = c20475z7;
        }

        @Override // com.yandex.metrica.impl.p356ob.InterfaceC20390Vm
        /* JADX INFO: renamed from: a */
        public C20766k0 mo130123a(String str) {
            return C20069J0.m130569a(str, AbstractC21193zm.m133546b(this.f147177a.f146897b.m130125a())).m132419c(this.f147177a.f146898c.f148327a);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.d8$b */
    /* JADX INFO: loaded from: classes4.dex */
    class b implements InterfaceC20390Vm<String, C20766k0> {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C20475Z7 f147178a;

        b(C20585d8 c20585d8, C20475Z7 c20475z7) {
            this.f147178a = c20475z7;
        }

        @Override // com.yandex.metrica.impl.p356ob.InterfaceC20390Vm
        /* JADX INFO: renamed from: a */
        public C20766k0 mo130123a(String str) {
            return C20069J0.m130575b(str, AbstractC21193zm.m133546b(this.f147178a.f146897b.m130125a())).m132419c(this.f147178a.f146898c.f148327a);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.d8$c */
    /* JADX INFO: loaded from: classes7.dex */
    public static class c implements InterfaceC20365Um<File> {

        /* JADX INFO: renamed from: a */
        @NonNull
        private final String f147179a;

        public c(@NonNull String str) {
            this.f147179a = str;
        }

        @Override // com.yandex.metrica.impl.p356ob.InterfaceC20365Um
        /* JADX INFO: renamed from: b */
        public void mo130081b(File file) {
            CrashpadServiceHelper.m130008a(this.f147179a);
        }
    }

    public C20585d8(@NonNull C20633f2 c20633f2) {
        this.f147176a = c20633f2;
    }

    /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method */
    public void a2(@NonNull C20475Z7 c20475z7) {
        this.f147176a.m132054a(c20475z7, new a(this, c20475z7));
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20176N7
    /* JADX INFO: renamed from: a */
    public void mo130816a(@NonNull C20475Z7 c20475z7) {
        C20475Z7 c20475z8 = c20475z7;
        this.f147176a.m132054a(c20475z8, new b(this, c20475z8));
    }

    /* JADX INFO: renamed from: b, reason: avoid collision after fix types in other method */
    public void b2(@NonNull C20475Z7 c20475z7) {
        this.f147176a.m132054a(c20475z7, new b(this, c20475z7));
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20176N7
    /* JADX INFO: renamed from: b */
    public void mo130817b(@NonNull C20475Z7 c20475z7) {
        C20475Z7 c20475z8 = c20475z7;
        this.f147176a.m132054a(c20475z8, new a(this, c20475z8));
    }
}
