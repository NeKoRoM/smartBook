package com.yandex.metrica.impl.p356ob;

import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yandex.metrica.impl.p356ob.C20594dh;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ph */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC20918ph<T extends C20594dh> implements InterfaceC20864nh<T> {

    /* JADX INFO: renamed from: a */
    @Nullable
    private C20708hn f148467a;

    /* JADX INFO: renamed from: a */
    public void m132780a(@NonNull Uri.Builder builder) {
        if (this.f148467a != null) {
            builder.appendQueryParameter(CommonUrlParts.ENCRYPTED_REQUEST, "1");
        }
    }

    /* JADX INFO: renamed from: a */
    public void m132781a(@NonNull C20708hn c20708hn) {
        this.f148467a = c20708hn;
    }
}
