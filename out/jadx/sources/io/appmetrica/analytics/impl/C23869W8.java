package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.W8 */
/* JADX INFO: loaded from: classes9.dex */
public final class C23869W8 extends MessageNano {

    /* JADX INFO: renamed from: c */
    public static volatile C23869W8[] f164029c;

    /* JADX INFO: renamed from: a */
    public String f164030a;

    /* JADX INFO: renamed from: b */
    public String f164031b;

    public C23869W8() {
        m144693a();
    }

    /* JADX INFO: renamed from: a */
    public static C23869W8 m144690a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C23869W8) MessageNano.mergeFrom(new C23869W8(), bArr);
    }

    /* JADX INFO: renamed from: b */
    public static C23869W8 m144691b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C23869W8().mergeFrom(codedInputByteBufferNano);
    }

    /* JADX INFO: renamed from: b */
    public static C23869W8[] m144692b() {
        if (f164029c == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f164029c == null) {
                        f164029c = new C23869W8[0];
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f164029c;
    }

    /* JADX INFO: renamed from: a */
    public final C23869W8 m144693a() {
        this.f164030a = "";
        this.f164031b = "";
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C23869W8 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                return this;
            }
            if (tag == 10) {
                this.f164030a = codedInputByteBufferNano.readString();
            } else if (tag == 18) {
                this.f164031b = codedInputByteBufferNano.readString();
            } else if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                return this;
            }
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        return CodedOutputByteBufferNano.computeStringSize(2, this.f164031b) + CodedOutputByteBufferNano.computeStringSize(1, this.f164030a) + super.computeSerializedSize();
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        codedOutputByteBufferNano.writeString(1, this.f164030a);
        codedOutputByteBufferNano.writeString(2, this.f164031b);
        super.writeTo(codedOutputByteBufferNano);
    }
}
