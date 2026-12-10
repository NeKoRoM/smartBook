package com.yandex.mobile.ads.impl;

import android.content.Context;
import com.yandex.mobile.ads.C21220R;
import java.io.IOException;
import java.io.InputStream;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.p400io.ByteStreamsKt;
import kotlin.p400io.CloseableKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class tn1 extends C21739hk {

    /* JADX INFO: renamed from: b */
    private final Context f158850b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tn1(@NotNull Context context) {
        super(context);
        Intrinsics.m151744j(context, "context");
        this.f158850b = context.getApplicationContext();
    }

    @Override // com.yandex.mobile.ads.impl.C21739hk, com.yandex.mobile.ads.impl.InterfaceC22779xs
    @NotNull
    /* JADX INFO: renamed from: a */
    public final byte[][] mo137043a() {
        try {
            InputStream inputStreamOpenRawResource = this.f158850b.getResources().openRawResource(C21220R.raw.monetization_ads_sdkinternalca);
            try {
                Intrinsics.m151741g(inputStreamOpenRawResource);
                byte[] bArrM151479c = ByteStreamsKt.m151479c(inputStreamOpenRawResource);
                CloseableKt.m151481a(inputStreamOpenRawResource, null);
                return (byte[][]) ArraysKt.m150857L(super.mo137043a(), new byte[][]{bArrM151479c});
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
