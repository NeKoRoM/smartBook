package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.e7 */
/* JADX INFO: loaded from: classes3.dex */
public class C20611e7 {

    /* JADX INFO: renamed from: a */
    @Nullable
    public final C20827m7 f147285a;

    /* JADX INFO: renamed from: b */
    @NonNull
    public final List<C20827m7> f147286b;

    /* JADX INFO: renamed from: c */
    @Nullable
    public final String f147287c;

    public C20611e7(@Nullable C20827m7 c20827m7, @Nullable List<C20827m7> list, @Nullable String str) {
        this.f147285a = c20827m7;
        this.f147286b = list == null ? Collections.emptyList() : Collections.unmodifiableList(list);
        this.f147287c = str;
    }
}
