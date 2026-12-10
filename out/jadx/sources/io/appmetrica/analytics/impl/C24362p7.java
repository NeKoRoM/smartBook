package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.p7 */
/* JADX INFO: loaded from: classes3.dex */
public final class C24362p7 extends MessageNano {

    /* JADX INFO: renamed from: d */
    public static volatile C24362p7[] f165517d;

    /* JADX INFO: renamed from: a */
    public long f165518a;

    /* JADX INFO: renamed from: b */
    public long f165519b;

    /* JADX INFO: renamed from: c */
    public int f165520c;

    public C24362p7() {
        m145661a();
    }

    /* JADX INFO: renamed from: a */
    public static C24362p7 m145658a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C24362p7) MessageNano.mergeFrom(new C24362p7(), bArr);
    }

    /* JADX INFO: renamed from: b */
    public static C24362p7 m145659b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C24362p7().mergeFrom(codedInputByteBufferNano);
    }

    /* JADX INFO: renamed from: b */
    public static C24362p7[] m145660b() {
        if (f165517d == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f165517d == null) {
                        f165517d = new C24362p7[0];
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f165517d;
    }

    /* JADX INFO: renamed from: a */
    public final C24362p7 m145661a() {
        this.f165518a = -1L;
        this.f165519b = -1L;
        this.f165520c = -1;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C24362p7 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                return this;
            }
            if (tag == 8) {
                this.f165518a = codedInputByteBufferNano.readInt64();
            } else if (tag == 16) {
                this.f165519b = codedInputByteBufferNano.readInt64();
            } else if (tag == 24) {
                int int32 = codedInputByteBufferNano.readInt32();
                if (int32 == -1 || int32 == 0 || int32 == 1) {
                    this.f165520c = int32;
                }
            } else if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                return this;
            }
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        long j3 = this.f165518a;
        if (j3 != -1) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeInt64Size(1, j3);
        }
        long j4 = this.f165519b;
        if (j4 != -1) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeInt64Size(2, j4);
        }
        int i3 = this.f165520c;
        return i3 != -1 ? iComputeSerializedSize + CodedOutputByteBufferNano.computeInt32Size(3, i3) : iComputeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        long j3 = this.f165518a;
        if (j3 != -1) {
            codedOutputByteBufferNano.writeInt64(1, j3);
        }
        long j4 = this.f165519b;
        if (j4 != -1) {
            codedOutputByteBufferNano.writeInt64(2, j4);
        }
        int i3 = this.f165520c;
        if (i3 != -1) {
            codedOutputByteBufferNano.writeInt32(3, i3);
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
