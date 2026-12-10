package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.W5 */
/* JADX INFO: loaded from: classes3.dex */
public final class C23866W5 extends MessageNano {

    /* JADX INFO: renamed from: d */
    public static volatile C23866W5[] f164017d;

    /* JADX INFO: renamed from: a */
    public C23842V5 f164018a;

    /* JADX INFO: renamed from: b */
    public String f164019b;

    /* JADX INFO: renamed from: c */
    public int f164020c;

    public C23866W5() {
        m144688a();
    }

    /* JADX INFO: renamed from: a */
    public static C23866W5 m144685a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C23866W5) MessageNano.mergeFrom(new C23866W5(), bArr);
    }

    /* JADX INFO: renamed from: b */
    public static C23866W5 m144686b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C23866W5().mergeFrom(codedInputByteBufferNano);
    }

    /* JADX INFO: renamed from: b */
    public static C23866W5[] m144687b() {
        if (f164017d == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f164017d == null) {
                        f164017d = new C23866W5[0];
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f164017d;
    }

    /* JADX INFO: renamed from: a */
    public final C23866W5 m144688a() {
        this.f164018a = null;
        this.f164019b = "";
        this.f164020c = -1;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C23866W5 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                return this;
            }
            if (tag == 10) {
                if (this.f164018a == null) {
                    this.f164018a = new C23842V5();
                }
                codedInputByteBufferNano.readMessage(this.f164018a);
            } else if (tag == 18) {
                this.f164019b = codedInputByteBufferNano.readString();
            } else if (tag == 24) {
                int int32 = codedInputByteBufferNano.readInt32();
                if (int32 == -1 || int32 == 0 || int32 == 1) {
                    this.f164020c = int32;
                }
            } else if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                return this;
            }
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        C23842V5 c23842v5 = this.f164018a;
        if (c23842v5 != null) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(1, c23842v5);
        }
        if (!this.f164019b.equals("")) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeStringSize(2, this.f164019b);
        }
        int i3 = this.f164020c;
        return i3 != -1 ? iComputeSerializedSize + CodedOutputByteBufferNano.computeInt32Size(3, i3) : iComputeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        C23842V5 c23842v5 = this.f164018a;
        if (c23842v5 != null) {
            codedOutputByteBufferNano.writeMessage(1, c23842v5);
        }
        if (!this.f164019b.equals("")) {
            codedOutputByteBufferNano.writeString(2, this.f164019b);
        }
        int i3 = this.f164020c;
        if (i3 != -1) {
            codedOutputByteBufferNano.writeInt32(3, i3);
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
