package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.backport.Function;
import io.appmetrica.analytics.coreutils.internal.p389io.Base64Utils;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import kotlin.p400io.ByteStreamsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.hd */
/* JADX INFO: loaded from: classes8.dex */
public final class C24158hd implements Function {

    /* JADX INFO: renamed from: a */
    public final C24185id f164972a;

    /* JADX INFO: renamed from: b */
    public final C24131gd f164973b;

    public C24158hd(@NotNull C24185id c24185id, @NotNull C24131gd c24131gd) {
        this.f164972a = c24185id;
        this.f164973b = c24131gd;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.backport.Function
    @Nullable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final String apply(@NotNull File file) {
        byte[] bArrM151479c;
        FileInputStream fileInputStream;
        try {
            String absolutePath = file.getAbsolutePath();
            if (absolutePath != null) {
                try {
                    fileInputStream = new FileInputStream(new File(absolutePath));
                    try {
                        bArrM151479c = ByteStreamsKt.m151479c(fileInputStream);
                        AbstractC24168hn.m145263a((Closeable) fileInputStream);
                    } catch (Throwable unused) {
                        AbstractC24168hn.m145263a((Closeable) fileInputStream);
                        bArrM151479c = null;
                    }
                } catch (Throwable unused2) {
                    fileInputStream = null;
                }
            } else {
                bArrM151479c = null;
            }
            if (bArrM151479c == null) {
                return null;
            }
            if (bArrM151479c.length == 0) {
                bArrM151479c = null;
            }
            if (bArrM151479c != null) {
                return Base64Utils.compressBase64(MessageNano.toByteArray(this.f164973b.fromModel(new C24212jd(bArrM151479c, this.f164972a))));
            }
            return null;
        } catch (Throwable unused3) {
            return null;
        }
    }
}
