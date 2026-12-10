package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.g8 */
/* JADX INFO: loaded from: classes9.dex */
public final class C24126g8 extends MessageNano {

    /* JADX INFO: renamed from: c */
    public static volatile C24126g8[] f164865c;

    /* JADX INFO: renamed from: a */
    public int f164866a;

    /* JADX INFO: renamed from: b */
    public C24019c8 f164867b;

    public C24126g8() {
        m145195a();
    }

    /* JADX INFO: renamed from: a */
    public static C24126g8 m145192a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C24126g8) MessageNano.mergeFrom(new C24126g8(), bArr);
    }

    /* JADX INFO: renamed from: b */
    public static C24126g8 m145193b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C24126g8().mergeFrom(codedInputByteBufferNano);
    }

    /* JADX INFO: renamed from: b */
    public static C24126g8[] m145194b() {
        if (f164865c == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f164865c == null) {
                        f164865c = new C24126g8[0];
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f164865c;
    }

    /* JADX INFO: renamed from: a */
    public final C24126g8 m145195a() {
        this.f164866a = 0;
        this.f164867b = null;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C24126g8 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                return this;
            }
            if (tag == 8) {
                this.f164866a = codedInputByteBufferNano.readUInt32();
            } else if (tag == 18) {
                if (this.f164867b == null) {
                    this.f164867b = new C24019c8();
                }
                codedInputByteBufferNano.readMessage(this.f164867b);
            } else if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                return this;
            }
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        int i3 = this.f164866a;
        if (i3 != 0) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeUInt32Size(1, i3);
        }
        C24019c8 c24019c8 = this.f164867b;
        return c24019c8 != null ? iComputeSerializedSize + CodedOutputByteBufferNano.computeMessageSize(2, c24019c8) : iComputeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        int i3 = this.f164866a;
        if (i3 != 0) {
            codedOutputByteBufferNano.writeUInt32(1, i3);
        }
        C24019c8 c24019c8 = this.f164867b;
        if (c24019c8 != null) {
            codedOutputByteBufferNano.writeMessage(2, c24019c8);
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
