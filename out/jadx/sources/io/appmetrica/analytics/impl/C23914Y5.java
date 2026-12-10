package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Y5 */
/* JADX INFO: loaded from: classes9.dex */
public final class C23914Y5 extends MessageNano {

    /* JADX INFO: renamed from: c */
    public static volatile C23914Y5[] f164190c;

    /* JADX INFO: renamed from: a */
    public byte[] f164191a;

    /* JADX INFO: renamed from: b */
    public C24017c6 f164192b;

    public C23914Y5() {
        m144775a();
    }

    /* JADX INFO: renamed from: a */
    public static C23914Y5 m144772a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C23914Y5) MessageNano.mergeFrom(new C23914Y5(), bArr);
    }

    /* JADX INFO: renamed from: b */
    public static C23914Y5 m144773b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C23914Y5().mergeFrom(codedInputByteBufferNano);
    }

    /* JADX INFO: renamed from: b */
    public static C23914Y5[] m144774b() {
        if (f164190c == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f164190c == null) {
                        f164190c = new C23914Y5[0];
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f164190c;
    }

    /* JADX INFO: renamed from: a */
    public final C23914Y5 m144775a() {
        this.f164191a = WireFormatNano.EMPTY_BYTES;
        this.f164192b = null;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C23914Y5 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                return this;
            }
            if (tag == 10) {
                this.f164191a = codedInputByteBufferNano.readBytes();
            } else if (tag == 18) {
                if (this.f164192b == null) {
                    this.f164192b = new C24017c6();
                }
                codedInputByteBufferNano.readMessage(this.f164192b);
            } else if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                return this;
            }
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        if (!Arrays.equals(this.f164191a, WireFormatNano.EMPTY_BYTES)) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeBytesSize(1, this.f164191a);
        }
        C24017c6 c24017c6 = this.f164192b;
        return c24017c6 != null ? iComputeSerializedSize + CodedOutputByteBufferNano.computeMessageSize(2, c24017c6) : iComputeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        if (!Arrays.equals(this.f164191a, WireFormatNano.EMPTY_BYTES)) {
            codedOutputByteBufferNano.writeBytes(1, this.f164191a);
        }
        C24017c6 c24017c6 = this.f164192b;
        if (c24017c6 != null) {
            codedOutputByteBufferNano.writeMessage(2, c24017c6);
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
