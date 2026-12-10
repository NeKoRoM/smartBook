package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.ql */
/* JADX INFO: loaded from: classes9.dex */
public final class C24402ql extends MessageNano {

    /* JADX INFO: renamed from: b */
    public static volatile C24402ql[] f165603b;

    /* JADX INFO: renamed from: a */
    public long f165604a;

    public C24402ql() {
        m145739a();
    }

    /* JADX INFO: renamed from: a */
    public static C24402ql m145736a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C24402ql) MessageNano.mergeFrom(new C24402ql(), bArr);
    }

    /* JADX INFO: renamed from: b */
    public static C24402ql m145737b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C24402ql().mergeFrom(codedInputByteBufferNano);
    }

    /* JADX INFO: renamed from: b */
    public static C24402ql[] m145738b() {
        if (f165603b == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f165603b == null) {
                        f165603b = new C24402ql[0];
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f165603b;
    }

    /* JADX INFO: renamed from: a */
    public final C24402ql m145739a() {
        this.f165604a = 10000L;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C24402ql mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                return this;
            }
            if (tag == 8) {
                this.f165604a = codedInputByteBufferNano.readInt64();
            } else if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                return this;
            }
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        long j3 = this.f165604a;
        return j3 != 10000 ? iComputeSerializedSize + CodedOutputByteBufferNano.computeInt64Size(1, j3) : iComputeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        long j3 = this.f165604a;
        if (j3 != 10000) {
            codedOutputByteBufferNano.writeInt64(1, j3);
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
