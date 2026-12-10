package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.xl */
/* JADX INFO: loaded from: classes9.dex */
public final class C24584xl extends MessageNano {

    /* JADX INFO: renamed from: b */
    public static volatile C24584xl[] f165970b;

    /* JADX INFO: renamed from: a */
    public long f165971a;

    public C24584xl() {
        m145967a();
    }

    /* JADX INFO: renamed from: a */
    public static C24584xl m145964a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C24584xl) MessageNano.mergeFrom(new C24584xl(), bArr);
    }

    /* JADX INFO: renamed from: b */
    public static C24584xl m145965b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C24584xl().mergeFrom(codedInputByteBufferNano);
    }

    /* JADX INFO: renamed from: b */
    public static C24584xl[] m145966b() {
        if (f165970b == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f165970b == null) {
                        f165970b = new C24584xl[0];
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f165970b;
    }

    /* JADX INFO: renamed from: a */
    public final C24584xl m145967a() {
        this.f165971a = 18000000L;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C24584xl mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                return this;
            }
            if (tag == 8) {
                this.f165971a = codedInputByteBufferNano.readInt64();
            } else if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                return this;
            }
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        return CodedOutputByteBufferNano.computeInt64Size(1, this.f165971a) + super.computeSerializedSize();
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        codedOutputByteBufferNano.writeInt64(1, this.f165971a);
        super.writeTo(codedOutputByteBufferNano);
    }
}
