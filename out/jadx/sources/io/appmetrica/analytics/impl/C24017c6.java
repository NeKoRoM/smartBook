package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.c6 */
/* JADX INFO: loaded from: classes3.dex */
public final class C24017c6 extends MessageNano {

    /* JADX INFO: renamed from: c */
    public static volatile C24017c6[] f164464c;

    /* JADX INFO: renamed from: a */
    public int f164465a;

    /* JADX INFO: renamed from: b */
    public String f164466b;

    public C24017c6() {
        m144970a();
    }

    /* JADX INFO: renamed from: a */
    public static C24017c6 m144967a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C24017c6) MessageNano.mergeFrom(new C24017c6(), bArr);
    }

    /* JADX INFO: renamed from: b */
    public static C24017c6 m144968b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C24017c6().mergeFrom(codedInputByteBufferNano);
    }

    /* JADX INFO: renamed from: b */
    public static C24017c6[] m144969b() {
        if (f164464c == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f164464c == null) {
                        f164464c = new C24017c6[0];
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f164464c;
    }

    /* JADX INFO: renamed from: a */
    public final C24017c6 m144970a() {
        this.f164465a = 0;
        this.f164466b = "";
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C24017c6 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                return this;
            }
            if (tag == 8) {
                int int32 = codedInputByteBufferNano.readInt32();
                if (int32 == 0 || int32 == 1 || int32 == 3) {
                    this.f164465a = int32;
                }
            } else if (tag == 18) {
                this.f164466b = codedInputByteBufferNano.readString();
            } else if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                return this;
            }
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        int i3 = this.f164465a;
        if (i3 != 0) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(1, i3);
        }
        return !this.f164466b.equals("") ? iComputeSerializedSize + CodedOutputByteBufferNano.computeStringSize(2, this.f164466b) : iComputeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        int i3 = this.f164465a;
        if (i3 != 0) {
            codedOutputByteBufferNano.writeInt32(1, i3);
        }
        if (!this.f164466b.equals("")) {
            codedOutputByteBufferNano.writeString(2, this.f164466b);
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
