package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.sl */
/* JADX INFO: loaded from: classes9.dex */
public final class C24454sl extends MessageNano {

    /* JADX INFO: renamed from: b */
    public static volatile C24454sl[] f165715b;

    /* JADX INFO: renamed from: a */
    public long f165716a;

    public C24454sl() {
        m145809a();
    }

    /* JADX INFO: renamed from: a */
    public static C24454sl m145806a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C24454sl) MessageNano.mergeFrom(new C24454sl(), bArr);
    }

    /* JADX INFO: renamed from: b */
    public static C24454sl m145807b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C24454sl().mergeFrom(codedInputByteBufferNano);
    }

    /* JADX INFO: renamed from: b */
    public static C24454sl[] m145808b() {
        if (f165715b == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f165715b == null) {
                        f165715b = new C24454sl[0];
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f165715b;
    }

    /* JADX INFO: renamed from: a */
    public final C24454sl m145809a() {
        this.f165716a = 864000000L;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C24454sl mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                return this;
            }
            if (tag == 8) {
                this.f165716a = codedInputByteBufferNano.readInt64();
            } else if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                return this;
            }
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        long j3 = this.f165716a;
        return j3 != 864000000 ? iComputeSerializedSize + CodedOutputByteBufferNano.computeInt64Size(1, j3) : iComputeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        long j3 = this.f165716a;
        if (j3 != 864000000) {
            codedOutputByteBufferNano.writeInt64(1, j3);
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
