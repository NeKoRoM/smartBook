package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.Converter;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.r7 */
/* JADX INFO: loaded from: classes7.dex */
public final class C24414r7 implements Converter {

    /* JADX INFO: renamed from: a */
    public final C24388q7 f165636a;

    /* JADX WARN: Multi-variable type inference failed */
    public C24414r7() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public C24414r7(@NotNull C24388q7 c24388q7) {
        this.f165636a = c24388q7;
    }

    public /* synthetic */ C24414r7(C24388q7 c24388q7, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? new C24388q7(null, 1, null) : c24388q7);
    }

    /* JADX WARN: Code duplicated, block: B:5:0x000f A[Catch: InvalidProtocolBufferNanoException -> 0x0015, TRY_LEAVE, TryCatch #0 {InvalidProtocolBufferNanoException -> 0x0015, blocks: (B:3:0x0002, B:5:0x000f), top: B:10:0x0002 }] */
    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NotNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C24440s7 toModel(@Nullable byte[] bArr) {
        C24362p7 c24362p7;
        if (bArr != null) {
            try {
                c24362p7 = (C24362p7) MessageNano.mergeFrom(new C24362p7(), bArr);
                if (c24362p7 == null) {
                    c24362p7 = new C24362p7();
                }
            } catch (InvalidProtocolBufferNanoException unused) {
                c24362p7 = new C24362p7();
            }
        } else {
            c24362p7 = new C24362p7();
        }
        return this.f165636a.toModel(c24362p7);
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final byte[] m145763a(@NotNull C24440s7 c24440s7) {
        return MessageNano.toByteArray(this.f165636a.fromModel(c24440s7));
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    public final Object fromModel(Object obj) {
        return MessageNano.toByteArray(this.f165636a.fromModel((C24440s7) obj));
    }
}
