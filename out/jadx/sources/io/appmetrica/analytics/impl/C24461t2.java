package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.t2 */
/* JADX INFO: loaded from: classes3.dex */
public final class C24461t2 extends MessageNano {

    /* JADX INFO: renamed from: f */
    public static volatile C24461t2[] f165748f;

    /* JADX INFO: renamed from: a */
    public int f165749a;

    /* JADX INFO: renamed from: b */
    public String f165750b;

    /* JADX INFO: renamed from: c */
    public String f165751c;

    /* JADX INFO: renamed from: d */
    public long f165752d;

    /* JADX INFO: renamed from: e */
    public long f165753e;

    public C24461t2() {
        m145827a();
    }

    /* JADX INFO: renamed from: a */
    public static C24461t2 m145824a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C24461t2) MessageNano.mergeFrom(new C24461t2(), bArr);
    }

    /* JADX INFO: renamed from: b */
    public static C24461t2 m145825b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C24461t2().mergeFrom(codedInputByteBufferNano);
    }

    /* JADX INFO: renamed from: b */
    public static C24461t2[] m145826b() {
        if (f165748f == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f165748f == null) {
                        f165748f = new C24461t2[0];
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f165748f;
    }

    /* JADX INFO: renamed from: a */
    public final C24461t2 m145827a() {
        this.f165749a = 1;
        this.f165750b = "";
        this.f165751c = "";
        this.f165752d = 0L;
        this.f165753e = 0L;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C24461t2 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                return this;
            }
            if (tag == 8) {
                int int32 = codedInputByteBufferNano.readInt32();
                if (int32 == 1 || int32 == 2 || int32 == 3) {
                    this.f165749a = int32;
                }
            } else if (tag == 18) {
                this.f165750b = codedInputByteBufferNano.readString();
            } else if (tag == 26) {
                this.f165751c = codedInputByteBufferNano.readString();
            } else if (tag == 32) {
                this.f165752d = codedInputByteBufferNano.readUInt64();
            } else if (tag == 40) {
                this.f165753e = codedInputByteBufferNano.readUInt64();
            } else if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                return this;
            }
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        return CodedOutputByteBufferNano.computeUInt64Size(5, this.f165753e) + CodedOutputByteBufferNano.computeUInt64Size(4, this.f165752d) + CodedOutputByteBufferNano.computeStringSize(3, this.f165751c) + CodedOutputByteBufferNano.computeStringSize(2, this.f165750b) + CodedOutputByteBufferNano.computeInt32Size(1, this.f165749a) + super.computeSerializedSize();
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        codedOutputByteBufferNano.writeInt32(1, this.f165749a);
        codedOutputByteBufferNano.writeString(2, this.f165750b);
        codedOutputByteBufferNano.writeString(3, this.f165751c);
        codedOutputByteBufferNano.writeUInt64(4, this.f165752d);
        codedOutputByteBufferNano.writeUInt64(5, this.f165753e);
        super.writeTo(codedOutputByteBufferNano);
    }
}
