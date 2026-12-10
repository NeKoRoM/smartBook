package com.yandex.mobile.ads.impl;

import android.content.Context;
import com.yandex.mobile.ads.C21220R;
import java.io.IOException;
import java.io.InputStream;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.p400io.ByteStreamsKt;
import kotlin.p400io.CloseableKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.hk */
/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public class C21739hk implements InterfaceC22779xs {

    /* JADX INFO: renamed from: a */
    private final Context f153238a;

    public C21739hk(@NotNull Context context) {
        Intrinsics.m151744j(context, "context");
        this.f153238a = context.getApplicationContext();
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22779xs
    @NotNull
    /* JADX INFO: renamed from: a */
    public byte[][] mo137043a() {
        try {
            InputStream inputStreamOpenRawResource = this.f153238a.getResources().openRawResource(C21220R.raw.monetization_ads_bundled_cert);
            try {
                Intrinsics.m151741g(inputStreamOpenRawResource);
                byte[] bArrM151479c = ByteStreamsKt.m151479c(inputStreamOpenRawResource);
                CloseableKt.m151481a(inputStreamOpenRawResource, null);
                return new byte[][]{bArrM151479c};
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.m151481a(inputStreamOpenRawResource, th);
                    throw th2;
                }
            }
        } catch (IOException e3) {
            throw new IllegalStateException("Failed to create cert", e3);
        }
    }
}
