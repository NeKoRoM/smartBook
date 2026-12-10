package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.b8 */
/* JADX INFO: loaded from: classes9.dex */
public final class C23992b8 extends MessageNano {

    /* JADX INFO: renamed from: b */
    public static volatile C23992b8[] f164412b;

    /* JADX INFO: renamed from: a */
    public C24019c8 f164413a;

    public C23992b8() {
        m144911a();
    }

    /* JADX INFO: renamed from: a */
    public static C23992b8 m144908a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C23992b8) MessageNano.mergeFrom(new C23992b8(), bArr);
    }

    /* JADX INFO: renamed from: b */
    public static C23992b8 m144909b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C23992b8().mergeFrom(codedInputByteBufferNano);
    }

    /* JADX INFO: renamed from: b */
    public static C23992b8[] m144910b() {
        if (f164412b == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f164412b == null) {
                        f164412b = new C23992b8[0];
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f164412b;
    }

    /* JADX INFO: renamed from: a */
    public final C23992b8 m144911a() {
        this.f164413a = null;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C23992b8 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                return this;
            }
            if (tag == 10) {
                if (this.f164413a == null) {
                    this.f164413a = new C24019c8();
                }
                codedInputByteBufferNano.readMessage(this.f164413a);
            } else if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                return this;
            }
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        C24019c8 c24019c8 = this.f164413a;
        return c24019c8 != null ? iComputeSerializedSize + CodedOutputByteBufferNano.computeMessageSize(1, c24019c8) : iComputeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        C24019c8 c24019c8 = this.f164413a;
        if (c24019c8 != null) {
            codedOutputByteBufferNano.writeMessage(1, c24019c8);
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
