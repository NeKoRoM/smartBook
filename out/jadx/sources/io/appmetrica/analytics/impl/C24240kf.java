package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.kf */
/* JADX INFO: loaded from: classes3.dex */
public final class C24240kf extends MessageNano {

    /* JADX INFO: renamed from: e */
    public static final int f165195e = 0;

    /* JADX INFO: renamed from: f */
    public static final int f165196f = 1;

    /* JADX INFO: renamed from: g */
    public static final int f165197g = 2;

    /* JADX INFO: renamed from: h */
    public static volatile C24240kf[] f165198h;

    /* JADX INFO: renamed from: a */
    public byte[] f165199a;

    /* JADX INFO: renamed from: b */
    public long f165200b;

    /* JADX INFO: renamed from: c */
    public long f165201c;

    /* JADX INFO: renamed from: d */
    public int f165202d;

    public C24240kf() {
        m145403a();
    }

    /* JADX INFO: renamed from: a */
    public static C24240kf m145400a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C24240kf) MessageNano.mergeFrom(new C24240kf(), bArr);
    }

    /* JADX INFO: renamed from: b */
    public static C24240kf m145401b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C24240kf().mergeFrom(codedInputByteBufferNano);
    }

    /* JADX INFO: renamed from: b */
    public static C24240kf[] m145402b() {
        if (f165198h == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f165198h == null) {
                        f165198h = new C24240kf[0];
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f165198h;
    }

    /* JADX INFO: renamed from: a */
    public final C24240kf m145403a() {
        this.f165199a = WireFormatNano.EMPTY_BYTES;
        this.f165200b = 0L;
        this.f165201c = 0L;
        this.f165202d = 0;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C24240kf mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                return this;
            }
            if (tag == 10) {
                this.f165199a = codedInputByteBufferNano.readBytes();
            } else if (tag == 16) {
                this.f165200b = codedInputByteBufferNano.readUInt64();
            } else if (tag == 24) {
                this.f165201c = codedInputByteBufferNano.readUInt64();
            } else if (tag == 32) {
                int int32 = codedInputByteBufferNano.readInt32();
                if (int32 == 0 || int32 == 1 || int32 == 2) {
                    this.f165202d = int32;
                }
            } else if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                return this;
            }
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeBytesSize = CodedOutputByteBufferNano.computeBytesSize(1, this.f165199a) + super.computeSerializedSize();
        long j3 = this.f165200b;
        if (j3 != 0) {
            iComputeBytesSize += CodedOutputByteBufferNano.computeUInt64Size(2, j3);
        }
        long j4 = this.f165201c;
        if (j4 != 0) {
            iComputeBytesSize += CodedOutputByteBufferNano.computeUInt64Size(3, j4);
        }
        int i3 = this.f165202d;
        return i3 != 0 ? iComputeBytesSize + CodedOutputByteBufferNano.computeInt32Size(4, i3) : iComputeBytesSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        codedOutputByteBufferNano.writeBytes(1, this.f165199a);
        long j3 = this.f165200b;
        if (j3 != 0) {
            codedOutputByteBufferNano.writeUInt64(2, j3);
        }
        long j4 = this.f165201c;
        if (j4 != 0) {
            codedOutputByteBufferNano.writeUInt64(3, j4);
        }
        int i3 = this.f165202d;
        if (i3 != 0) {
            codedOutputByteBufferNano.writeInt32(4, i3);
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
