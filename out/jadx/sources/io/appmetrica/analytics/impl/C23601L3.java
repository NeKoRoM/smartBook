package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.L3 */
/* JADX INFO: loaded from: classes3.dex */
public final class C23601L3 extends MessageNano {

    /* JADX INFO: renamed from: c */
    public static volatile C23601L3[] f163512c;

    /* JADX INFO: renamed from: a */
    public C23649N3 f163513a;

    /* JADX INFO: renamed from: b */
    public int f163514b;

    public C23601L3() {
        m144316a();
    }

    /* JADX INFO: renamed from: a */
    public static C23601L3 m144313a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C23601L3) MessageNano.mergeFrom(new C23601L3(), bArr);
    }

    /* JADX INFO: renamed from: b */
    public static C23601L3 m144314b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C23601L3().mergeFrom(codedInputByteBufferNano);
    }

    /* JADX INFO: renamed from: b */
    public static C23601L3[] m144315b() {
        if (f163512c == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f163512c == null) {
                        f163512c = new C23601L3[0];
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f163512c;
    }

    /* JADX INFO: renamed from: a */
    public final C23601L3 m144316a() {
        this.f163513a = null;
        this.f163514b = 0;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C23601L3 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                return this;
            }
            if (tag == 10) {
                if (this.f163513a == null) {
                    this.f163513a = new C23649N3();
                }
                codedInputByteBufferNano.readMessage(this.f163513a);
            } else if (tag == 16) {
                int int32 = codedInputByteBufferNano.readInt32();
                if (int32 == 0 || int32 == 1 || int32 == 2 || int32 == 3) {
                    this.f163514b = int32;
                }
            } else if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                return this;
            }
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        C23649N3 c23649n3 = this.f163513a;
        if (c23649n3 != null) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(1, c23649n3);
        }
        int i3 = this.f163514b;
        return i3 != 0 ? iComputeSerializedSize + CodedOutputByteBufferNano.computeInt32Size(2, i3) : iComputeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        C23649N3 c23649n3 = this.f163513a;
        if (c23649n3 != null) {
            codedOutputByteBufferNano.writeMessage(1, c23649n3);
        }
        int i3 = this.f163514b;
        if (i3 != 0) {
            codedOutputByteBufferNano.writeInt32(2, i3);
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
