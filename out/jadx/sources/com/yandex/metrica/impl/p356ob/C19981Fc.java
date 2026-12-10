package com.yandex.metrica.impl.p356ob;

import android.location.Location;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Fc */
/* JADX INFO: loaded from: classes12.dex */
public class C19981Fc extends AbstractC20577d0 {

    /* JADX INFO: renamed from: b */
    @NonNull
    private final C20644fd f145171b;

    public C19981Fc(@Nullable AbstractC20577d0 abstractC20577d0, @NonNull C20644fd c20644fd) {
        super(abstractC20577d0);
        this.f145171b = c20644fd;
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20577d0
    /* JADX INFO: renamed from: b */
    public void mo130305b(@Nullable Object obj) {
        Location location = (Location) obj;
        if (location != null) {
            this.f145171b.mo130932b(location);
        }
    }
}
