package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.el */
/* JADX INFO: loaded from: classes2.dex */
class C20625el implements InterfaceC19890Bl {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final C20214Ok f147331a;

    C20625el() {
        this(new C20214Ok());
    }

    @VisibleForTesting
    C20625el(@NonNull C20214Ok c20214Ok) {
        this.f147331a = c20214Ok;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC19890Bl
    /* JADX INFO: renamed from: a */
    public boolean mo130112a(@Nullable String str, @NonNull C20543bm c20543bm) {
        if (!c20543bm.f147112g) {
            return !C20345U2.m131419a("allow-parsing", str);
        }
        this.f147331a.getClass();
        return C20345U2.m131419a("do-not-parse", str);
    }
}
