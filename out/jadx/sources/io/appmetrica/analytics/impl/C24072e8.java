package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.e8 */
/* JADX INFO: loaded from: classes9.dex */
public final class C24072e8 extends MessageNano {

    /* JADX INFO: renamed from: c */
    public static volatile C24072e8[] f164668c;

    /* JADX INFO: renamed from: a */
    public long f164669a;

    /* JADX INFO: renamed from: b */
    public int f164670b;

    public C24072e8() {
        m145079a();
    }

    /* JADX INFO: renamed from: a */
    public static C24072e8 m145076a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C24072e8) MessageNano.mergeFrom(new C24072e8(), bArr);
    }

    /* JADX INFO: renamed from: b */
    public static C24072e8 m145077b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C24072e8().mergeFrom(codedInputByteBufferNano);
    }

    /* JADX INFO: renamed from: b */
    public static C24072e8[] m145078b() {
        if (f164668c == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f164668c == null) {
                        f164668c = new C24072e8[0];
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f164668c;
    }

    /* JADX INFO: renamed from: a */
    public final C24072e8 m145079a() {
        this.f164669a = 0L;
        this.f164670b = 0;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C24072e8 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                return this;
            }
            if (tag == 8) {
                this.f164669a = codedInputByteBufferNano.readInt64();
            } else if (tag == 16) {
                this.f164670b = codedInputByteBufferNano.readInt32();
            } else if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                return this;
            }
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        long j3 = this.f164669a;
        if (j3 != 0) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeInt64Size(1, j3);
        }
        int i3 = this.f164670b;
        return i3 != 0 ? iComputeSerializedSize + CodedOutputByteBufferNano.computeInt32Size(2, i3) : iComputeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        long j3 = this.f164669a;
        if (j3 != 0) {
            codedOutputByteBufferNano.writeInt64(1, j3);
        }
        int i3 = this.f164670b;
        if (i3 != 0) {
            codedOutputByteBufferNano.writeInt32(2, i3);
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
