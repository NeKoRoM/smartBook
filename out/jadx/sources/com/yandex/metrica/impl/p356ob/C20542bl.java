package com.yandex.metrica.impl.p356ob;

import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.bl */
/* JADX INFO: loaded from: classes4.dex */
class C20542bl {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final C20089Jk f147103a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private final C20413Wk f147104b;

    /* JADX INFO: renamed from: c */
    private final int f147105c;

    C20542bl(@NonNull AbstractC20488Zk<?> abstractC20488Zk, int i3) {
        this(abstractC20488Zk, i3, new C20089Jk(abstractC20488Zk.m131734b()));
    }

    @VisibleForTesting
    C20542bl(@NonNull AbstractC20488Zk<?> abstractC20488Zk, int i3, @NonNull C20089Jk c20089Jk) {
        this.f147105c = i3;
        this.f147103a = c20089Jk;
        this.f147104b = abstractC20488Zk.m131733a();
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    C20414Wl.b m131870a(@Nullable String str) {
        if (str == null) {
            return null;
        }
        Pair<Boolean, C20414Wl.b> pairM131570a = this.f147104b.m131570a(this.f147105c, str);
        if (pairM131570a != null) {
            return (C20414Wl.b) pairM131570a.second;
        }
        C20414Wl.b bVarM130620a = this.f147103a.m130620a(str);
        this.f147104b.m131572a(this.f147105c, str, bVarM130620a != null, bVarM130620a);
        return bVarM130620a;
    }
}
