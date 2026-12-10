package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.me */
/* JADX INFO: loaded from: classes.dex */
public class C20834me implements InterfaceC20591de {

    /* JADX INFO: renamed from: a */
    @NonNull
    private Set<String> f148222a;

    public C20834me(@Nullable List<C20726ie> list) {
        if (list == null) {
            this.f148222a = new HashSet();
            return;
        }
        this.f148222a = new HashSet(list.size());
        for (C20726ie c20726ie : list) {
            if (c20726ie.f147606b) {
                this.f148222a.add(c20726ie.f147605a);
            }
        }
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20591de
    /* JADX INFO: renamed from: a */
    public boolean mo131861a(@NonNull String str) {
        return this.f148222a.contains(str);
    }

    public String toString() {
        return "StartupBasedPermissionStrategy{mEnabledPermissions=" + this.f148222a + '}';
    }
}
