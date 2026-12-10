package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.h8 */
/* JADX INFO: loaded from: classes9.dex */
public final class C24153h8 extends MessageNano {

    /* JADX INFO: renamed from: b */
    public static volatile C24153h8[] f164961b;

    /* JADX INFO: renamed from: a */
    public C24099f8 f164962a;

    public C24153h8() {
        m145243a();
    }

    /* JADX INFO: renamed from: a */
    public static C24153h8 m145240a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C24153h8) MessageNano.mergeFrom(new C24153h8(), bArr);
    }

    /* JADX INFO: renamed from: b */
    public static C24153h8 m145241b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C24153h8().mergeFrom(codedInputByteBufferNano);
    }

    /* JADX INFO: renamed from: b */
    public static C24153h8[] m145242b() {
        if (f164961b == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f164961b == null) {
                        f164961b = new C24153h8[0];
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f164961b;
    }

    /* JADX INFO: renamed from: a */
    public final C24153h8 m145243a() {
        this.f164962a = null;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C24153h8 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                return this;
            }
            if (tag == 10) {
                if (this.f164962a == null) {
                    this.f164962a = new C24099f8();
                }
                codedInputByteBufferNano.readMessage(this.f164962a);
            } else if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                return this;
            }
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        C24099f8 c24099f8 = this.f164962a;
        return c24099f8 != null ? iComputeSerializedSize + CodedOutputByteBufferNano.computeMessageSize(1, c24099f8) : iComputeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        C24099f8 c24099f8 = this.f164962a;
        if (c24099f8 != null) {
            codedOutputByteBufferNano.writeMessage(1, c24099f8);
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
