package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.yandex.metrica.billing_interface.C19802a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.j */
/* JADX INFO: loaded from: classes3.dex */
public class C20738j implements InterfaceC20981s {

    /* JADX INFO: renamed from: a */
    private boolean f147626a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private final InterfaceC21035u f147627b;

    /* JADX INFO: renamed from: c */
    @NonNull
    private final Map<String, C19802a> f147628c = new HashMap();

    public C20738j(@NonNull InterfaceC21035u interfaceC21035u) {
        C21093w3 c21093w3 = (C21093w3) interfaceC21035u;
        for (C19802a c19802a : c21093w3.m133310a()) {
            this.f147628c.put(c19802a.f144658b, c19802a);
        }
        this.f147626a = c21093w3.m133312b();
        this.f147627b = c21093w3;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20981s
    @Nullable
    /* JADX INFO: renamed from: a */
    public C19802a mo132287a(@NonNull String str) {
        return this.f147628c.get(str);
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20981s
    @WorkerThread
    /* JADX INFO: renamed from: a */
    public void mo132288a(@NonNull Map<String, C19802a> map) {
        for (C19802a c19802a : map.values()) {
            this.f147628c.put(c19802a.f144658b, c19802a);
        }
        ((C21093w3) this.f147627b).m133311a(new ArrayList(this.f147628c.values()), this.f147626a);
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20981s
    /* JADX INFO: renamed from: a */
    public boolean mo132289a() {
        return this.f147626a;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20981s
    /* JADX INFO: renamed from: b */
    public void mo132290b() {
        if (this.f147626a) {
            return;
        }
        this.f147626a = true;
        ((C21093w3) this.f147627b).m133311a(new ArrayList(this.f147628c.values()), this.f147626a);
    }
}
