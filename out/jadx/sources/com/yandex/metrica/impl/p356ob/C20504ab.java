package com.yandex.metrica.impl.p356ob;

import android.content.Context;
import androidx.annotation.NonNull;
import com.yandex.metrica.YandexMetricaConfig;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ab */
/* JADX INFO: loaded from: classes6.dex */
public class C20504ab {

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ab$a */
    class a implements InterfaceC20390Vm<C20428Xa, C20403Wa> {
        a(C20504ab c20504ab) {
        }

        @Override // com.yandex.metrica.impl.p356ob.InterfaceC20390Vm
        /* JADX INFO: renamed from: a */
        public C20403Wa mo130123a(@NonNull C20428Xa c20428Xa) {
            return c20428Xa.f146739a;
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ab$b */
    /* JADX INFO: loaded from: classes9.dex */
    class b implements InterfaceC20390Vm<C20428Xa, C20403Wa> {
        b(C20504ab c20504ab) {
        }

        @Override // com.yandex.metrica.impl.p356ob.InterfaceC20390Vm
        /* JADX INFO: renamed from: a */
        public C20403Wa mo130123a(@NonNull C20428Xa c20428Xa) {
            return c20428Xa.f146741c;
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ab$c */
    /* JADX INFO: loaded from: classes10.dex */
    class c implements InterfaceC20560cb {
        c(C20504ab c20504ab) {
        }

        @Override // com.yandex.metrica.impl.p356ob.InterfaceC20560cb
        /* JADX INFO: renamed from: a */
        public long mo131444a(@NonNull C19928D9 c19928d9) {
            return c19928d9.m130162c(Long.MAX_VALUE);
        }

        @Override // com.yandex.metrica.impl.p356ob.InterfaceC20560cb
        /* JADX INFO: renamed from: a */
        public void mo131445a(@NonNull C19928D9 c19928d9, long j3) {
            c19928d9.m130164e(j3);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ab$d */
    /* JADX INFO: loaded from: classes14.dex */
    class d implements InterfaceC20390Vm<C20428Xa, C20403Wa> {
        d(C20504ab c20504ab) {
        }

        @Override // com.yandex.metrica.impl.p356ob.InterfaceC20390Vm
        /* JADX INFO: renamed from: a */
        public C20403Wa mo130123a(@NonNull C20428Xa c20428Xa) {
            return c20428Xa.f146740b;
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ab$e */
    /* JADX INFO: loaded from: classes2.dex */
    class e implements InterfaceC20560cb {
        e(C20504ab c20504ab) {
        }

        @Override // com.yandex.metrica.impl.p356ob.InterfaceC20560cb
        /* JADX INFO: renamed from: a */
        public long mo131444a(@NonNull C19928D9 c19928d9) {
            return c19928d9.m130161b(Long.MAX_VALUE);
        }

        @Override // com.yandex.metrica.impl.p356ob.InterfaceC20560cb
        /* JADX INFO: renamed from: a */
        public void mo131445a(@NonNull C19928D9 c19928d9, long j3) {
            c19928d9.m130163d(j3);
        }
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public C20478Za<YandexMetricaConfig> m131779a(@NonNull Context context, @NonNull InterfaceC20494a1 interfaceC20494a1) {
        C19941Dm c19941Dm = new C19941Dm();
        return new C20478Za<>(context, interfaceC20494a1, "activation", new C20328Ta(c19941Dm, new C20615eb()), new a(this), new C20353Ua(c19941Dm));
    }

    @NonNull
    /* JADX INFO: renamed from: b */
    public C20478Za<C20222P3> m131780b(@NonNull Context context, @NonNull InterfaceC20494a1 interfaceC20494a1) {
        return new C20478Za<>(context, interfaceC20494a1, "clids_info", new C20378Va(), new d(this), new e(this));
    }

    @NonNull
    /* JADX INFO: renamed from: c */
    public C20478Za<C19883Be> m131781c(@NonNull Context context, @NonNull InterfaceC20494a1 interfaceC20494a1) {
        return new C20478Za<>(context, interfaceC20494a1, "preload_info", new C20588db(), new b(this), new c(this));
    }
}
