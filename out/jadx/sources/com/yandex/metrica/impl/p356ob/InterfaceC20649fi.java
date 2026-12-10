package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import java.io.IOException;
import java.net.ServerSocket;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.fi */
/* JADX INFO: loaded from: classes8.dex */
public interface InterfaceC20649fi {

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.fi$a */
    /* JADX INFO: loaded from: classes10.dex */
    public static class a extends Throwable {
        a(@NonNull String str, @NonNull Throwable th) {
            super(str, th);
        }
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    ServerSocket mo131196a(int i3) throws IOException, a;
}
