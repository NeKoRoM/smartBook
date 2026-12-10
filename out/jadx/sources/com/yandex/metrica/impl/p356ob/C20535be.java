package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.be */
/* JADX INFO: loaded from: classes2.dex */
public class C20535be implements InterfaceC20591de {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final InterfaceC20591de f147091a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private final InterfaceC20591de f147092b;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.be$a */
    /* JADX INFO: loaded from: classes14.dex */
    public static class a {

        /* JADX INFO: renamed from: a */
        @NonNull
        private InterfaceC20591de f147093a;

        /* JADX INFO: renamed from: b */
        @NonNull
        private InterfaceC20591de f147094b;

        public a(@NonNull InterfaceC20591de interfaceC20591de, @NonNull InterfaceC20591de interfaceC20591de2) {
            this.f147093a = interfaceC20591de;
            this.f147094b = interfaceC20591de2;
        }

        /* JADX INFO: renamed from: a */
        public a m131862a(@NonNull C20262Qi c20262Qi) {
            this.f147094b = new C20834me(c20262Qi.m131030E());
            return this;
        }

        /* JADX INFO: renamed from: a */
        public a m131863a(boolean z2) {
            this.f147093a = new C20618ee(z2);
            return this;
        }

        /* JADX INFO: renamed from: a */
        public C20535be m131864a() {
            return new C20535be(this.f147093a, this.f147094b);
        }
    }

    @VisibleForTesting
    C20535be(@NonNull InterfaceC20591de interfaceC20591de, @NonNull InterfaceC20591de interfaceC20591de2) {
        this.f147091a = interfaceC20591de;
        this.f147092b = interfaceC20591de2;
    }

    /* JADX INFO: renamed from: b */
    public static a m131859b() {
        return new a(new C20618ee(false), new C20834me(null));
    }

    /* JADX INFO: renamed from: a */
    public a m131860a() {
        return new a(this.f147091a, this.f147092b);
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20591de
    /* JADX INFO: renamed from: a */
    public boolean mo131861a(@NonNull String str) {
        return this.f147092b.mo131861a(str) && this.f147091a.mo131861a(str);
    }

    public String toString() {
        return "AskForPermissionsStrategy{mLocationFlagStrategy=" + this.f147091a + ", mStartupStateStrategy=" + this.f147092b + '}';
    }
}
