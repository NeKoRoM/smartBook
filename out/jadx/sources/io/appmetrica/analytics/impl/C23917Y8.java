package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Y8 */
/* JADX INFO: loaded from: classes3.dex */
public final class C23917Y8 extends MessageNano {

    /* JADX INFO: renamed from: c */
    public static volatile C23917Y8[] f164196c;

    /* JADX INFO: renamed from: a */
    public String f164197a;

    /* JADX INFO: renamed from: b */
    public long f164198b;

    public C23917Y8() {
        m144780a();
    }

    /* JADX INFO: renamed from: a */
    public static C23917Y8 m144777a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C23917Y8) MessageNano.mergeFrom(new C23917Y8(), bArr);
    }

    /* JADX INFO: renamed from: b */
    public static C23917Y8 m144778b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C23917Y8().mergeFrom(codedInputByteBufferNano);
    }

    /* JADX INFO: renamed from: b */
    public static C23917Y8[] m144779b() {
        if (f164196c == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f164196c == null) {
                        f164196c = new C23917Y8[0];
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f164196c;
    }

    /* JADX INFO: renamed from: a */
    public final C23917Y8 m144780a() {
        this.f164197a = "";
        this.f164198b = 0L;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C23917Y8 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                return this;
            }
            if (tag == 10) {
                this.f164197a = codedInputByteBufferNano.readString();
            } else if (tag == 16) {
                this.f164198b = codedInputByteBufferNano.readUInt64();
            } else if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                return this;
            }
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        return CodedOutputByteBufferNano.computeUInt64Size(2, this.f164198b) + CodedOutputByteBufferNano.computeStringSize(1, this.f164197a) + super.computeSerializedSize();
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        codedOutputByteBufferNano.writeString(1, this.f164197a);
        codedOutputByteBufferNano.writeUInt64(2, this.f164198b);
        super.writeTo(codedOutputByteBufferNano);
    }
}
