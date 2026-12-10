package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import io.appmetrica.analytics.coreapi.internal.data.IBinaryDataHelper;
import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;
import io.appmetrica.analytics.coreapi.internal.data.ProtobufStateSerializer;
import io.appmetrica.analytics.coreapi.internal.data.ProtobufStateStorage;
import io.appmetrica.analytics.protobuf.nano.MessageNano;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.bf */
/* JADX INFO: loaded from: classes2.dex */
public final class C23999bf implements ProtobufStateStorage {

    /* JADX INFO: renamed from: a */
    public final String f164422a;

    /* JADX INFO: renamed from: b */
    public final IBinaryDataHelper f164423b;

    /* JADX INFO: renamed from: c */
    public final ProtobufStateSerializer f164424c;

    /* JADX INFO: renamed from: d */
    public final ProtobufConverter f164425d;

    public C23999bf(@NonNull String str, @NonNull IBinaryDataHelper iBinaryDataHelper, @NonNull ProtobufStateSerializer<MessageNano> protobufStateSerializer, @NonNull ProtobufConverter<Object, MessageNano> protobufConverter) {
        this.f164422a = str;
        this.f164423b = iBinaryDataHelper;
        this.f164424c = protobufStateSerializer;
        this.f164425d = protobufConverter;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.ProtobufStateStorage
    public final void delete() {
        this.f164423b.remove(this.f164422a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.appmetrica.analytics.coreapi.internal.data.ProtobufStateStorage
    @NonNull
    public final Object read() {
        try {
            byte[] bArr = this.f164423b.get(this.f164422a);
            if (bArr != null && bArr.length != 0) {
                return this.f164425d.toModel((MessageNano) this.f164424c.toState(bArr));
            }
            return this.f164425d.toModel((MessageNano) this.f164424c.defaultValue());
        } catch (Throwable unused) {
            return this.f164425d.toModel((MessageNano) this.f164424c.defaultValue());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.appmetrica.analytics.coreapi.internal.data.ProtobufStateStorage
    public final void save(@NonNull Object obj) {
        this.f164423b.insert(this.f164422a, this.f164424c.toByteArray((MessageNano) this.f164425d.fromModel(obj)));
    }
}
