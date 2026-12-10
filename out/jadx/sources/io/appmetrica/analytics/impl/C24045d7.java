package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.Converter;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.d7 */
/* JADX INFO: loaded from: classes6.dex */
public final class C24045d7 implements Converter {

    /* JADX INFO: renamed from: a */
    public final C24018c7 f164581a;

    /* JADX WARN: Multi-variable type inference failed */
    public C24045d7() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public C24045d7(@NotNull C24018c7 c24018c7) {
        this.f164581a = c24018c7;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ C24045d7(C24018c7 c24018c7, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i3 & 1) != 0) {
            c24018c7 = new C24018c7(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }
        this(c24018c7);
    }

    /* JADX WARN: Code duplicated, block: B:5:0x000f A[Catch: InvalidProtocolBufferNanoException -> 0x0015, TRY_LEAVE, TryCatch #0 {InvalidProtocolBufferNanoException -> 0x0015, blocks: (B:3:0x0002, B:5:0x000f), top: B:10:0x0002 }] */
    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NotNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C24071e7 toModel(@Nullable byte[] bArr) {
        C24310n7 c24310n7;
        if (bArr != null) {
            try {
                c24310n7 = (C24310n7) MessageNano.mergeFrom(new C24310n7(), bArr);
                if (c24310n7 == null) {
                    c24310n7 = new C24310n7();
                }
            } catch (InvalidProtocolBufferNanoException unused) {
                c24310n7 = new C24310n7();
            }
        } else {
            c24310n7 = new C24310n7();
        }
        return this.f164581a.toModel(c24310n7);
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final byte[] m145021a(@NotNull C24071e7 c24071e7) {
        return MessageNano.toByteArray(this.f164581a.fromModel(c24071e7));
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    public final Object fromModel(Object obj) {
        return MessageNano.toByteArray(this.f164581a.fromModel((C24071e7) obj));
    }
}
