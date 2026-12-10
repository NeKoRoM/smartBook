package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.yc */
/* JADX INFO: loaded from: classes5.dex */
class C21156yc {

    /* JADX INFO: renamed from: a */
    @Nullable
    private C20355Uc f149261a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private final C19877B8 f149262b;

    /* JADX INFO: renamed from: c */
    @NonNull
    private final C19852A8 f149263c;

    public C21156yc(@Nullable C20355Uc c20355Uc, @NonNull C19877B8 c19877b8, @NonNull C19852A8 c19852a8) {
        this.f149261a = c20355Uc;
        this.f149262b = c19877b8;
        this.f149263c = c19852a8;
    }

    /* JADX INFO: renamed from: a */
    public void m133431a() {
        C20355Uc c20355Uc = this.f149261a;
        if (c20355Uc != null) {
            long jM132875c = this.f149262b.m132875c();
            int i3 = c20355Uc.f146402f;
            if (jM132875c > i3) {
                this.f149262b.m132872b((int) (i3 * 0.1f));
            }
            C20355Uc c20355Uc2 = this.f149261a;
            long jM132875c2 = this.f149263c.m132875c();
            int i4 = c20355Uc2.f146402f;
            if (jM132875c2 > i4) {
                this.f149263c.m132872b((int) (i4 * 0.1f));
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m133432a(@Nullable C20355Uc c20355Uc) {
        this.f149261a = c20355Uc;
    }
}
