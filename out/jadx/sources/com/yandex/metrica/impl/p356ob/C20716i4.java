package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import org.json.JSONException;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.i4 */
/* JADX INFO: loaded from: classes4.dex */
public class C20716i4 {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final C19903C9 f147582a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private final C20052I8 f147583b;

    public C20716i4(@NonNull C20052I8 c20052i8) {
        this(c20052i8, new C19903C9(c20052i8));
    }

    @VisibleForTesting
    C20716i4(@NonNull C20052I8 c20052i8, @NonNull C19903C9 c19903c9) {
        this.f147583b = c20052i8;
        this.f147582a = c19903c9;
    }

    /* JADX INFO: renamed from: a */
    public int m132265a() {
        int iM130467d = this.f147583b.m130467d();
        this.f147583b.m130457a(iM130467d + 1);
        return iM130467d;
    }

    /* JADX INFO: renamed from: a */
    public int m132266a(int i3) throws JSONException {
        int iM130134a = this.f147582a.m130134a(i3);
        this.f147582a.m130135a(i3, iM130134a + 1);
        return iM130134a;
    }
}
