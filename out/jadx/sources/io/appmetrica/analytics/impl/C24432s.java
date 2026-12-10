package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.s */
/* JADX INFO: loaded from: classes12.dex */
public final class C24432s extends MessageNano {

    /* JADX INFO: renamed from: c */
    public static volatile C24432s[] f165661c;

    /* JADX INFO: renamed from: a */
    public long f165662a;

    /* JADX INFO: renamed from: b */
    public int f165663b;

    public C24432s() {
        m145784a();
    }

    /* JADX INFO: renamed from: a */
    public static C24432s m145781a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C24432s) MessageNano.mergeFrom(new C24432s(), bArr);
    }

    /* JADX INFO: renamed from: b */
    public static C24432s m145782b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C24432s().mergeFrom(codedInputByteBufferNano);
    }

    /* JADX INFO: renamed from: b */
    public static C24432s[] m145783b() {
        if (f165661c == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f165661c == null) {
                        f165661c = new C24432s[0];
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f165661c;
    }

    /* JADX INFO: renamed from: a */
    public final C24432s m145784a() {
        this.f165662a = 0L;
        this.f165663b = 0;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C24432s mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                return this;
            }
            if (tag == 8) {
                this.f165662a = codedInputByteBufferNano.readInt64();
            } else if (tag == 16) {
                this.f165663b = codedInputByteBufferNano.readInt32();
            } else if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                return this;
            }
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        long j3 = this.f165662a;
        if (j3 != 0) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeInt64Size(1, j3);
        }
        int i3 = this.f165663b;
        return i3 != 0 ? iComputeSerializedSize + CodedOutputByteBufferNano.computeInt32Size(2, i3) : iComputeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        long j3 = this.f165662a;
        if (j3 != 0) {
            codedOutputByteBufferNano.writeInt64(1, j3);
        }
        int i3 = this.f165663b;
        if (i3 != 0) {
            codedOutputByteBufferNano.writeInt32(2, i3);
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
