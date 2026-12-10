package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.b9 */
/* JADX INFO: loaded from: classes12.dex */
public final class C23993b9 extends MessageNano {

    /* JADX INFO: renamed from: c */
    public static volatile C23993b9[] f164414c;

    /* JADX INFO: renamed from: a */
    public int f164415a;

    /* JADX INFO: renamed from: b */
    public String f164416b;

    public C23993b9() {
        m144916a();
    }

    /* JADX INFO: renamed from: a */
    public static C23993b9 m144913a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C23993b9) MessageNano.mergeFrom(new C23993b9(), bArr);
    }

    /* JADX INFO: renamed from: b */
    public static C23993b9 m144914b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C23993b9().mergeFrom(codedInputByteBufferNano);
    }

    /* JADX INFO: renamed from: b */
    public static C23993b9[] m144915b() {
        if (f164414c == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f164414c == null) {
                        f164414c = new C23993b9[0];
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f164414c;
    }

    /* JADX INFO: renamed from: a */
    public final C23993b9 m144916a() {
        this.f164415a = 2;
        this.f164416b = "";
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C23993b9 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                return this;
            }
            if (tag == 24) {
                int int32 = codedInputByteBufferNano.readInt32();
                switch (int32) {
                    case 0:
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                    case 8:
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                        this.f164415a = int32;
                        break;
                }
            } else if (tag == 34) {
                this.f164416b = codedInputByteBufferNano.readString();
            } else if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                return this;
            }
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        int i3 = this.f164415a;
        if (i3 != 2) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(3, i3);
        }
        return !this.f164416b.equals("") ? iComputeSerializedSize + CodedOutputByteBufferNano.computeStringSize(4, this.f164416b) : iComputeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        int i3 = this.f164415a;
        if (i3 != 2) {
            codedOutputByteBufferNano.writeInt32(3, i3);
        }
        if (!this.f164416b.equals("")) {
            codedOutputByteBufferNano.writeString(4, this.f164416b);
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
