package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.M3 */
/* JADX INFO: loaded from: classes9.dex */
public final class C23625M3 extends MessageNano {

    /* JADX INFO: renamed from: c */
    public static volatile C23625M3[] f163555c;

    /* JADX INFO: renamed from: a */
    public String f163556a;

    /* JADX INFO: renamed from: b */
    public String f163557b;

    public C23625M3() {
        m144374a();
    }

    /* JADX INFO: renamed from: a */
    public static C23625M3 m144371a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C23625M3) MessageNano.mergeFrom(new C23625M3(), bArr);
    }

    /* JADX INFO: renamed from: b */
    public static C23625M3 m144372b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C23625M3().mergeFrom(codedInputByteBufferNano);
    }

    /* JADX INFO: renamed from: b */
    public static C23625M3[] m144373b() {
        if (f163555c == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f163555c == null) {
                        f163555c = new C23625M3[0];
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f163555c;
    }

    /* JADX INFO: renamed from: a */
    public final C23625M3 m144374a() {
        this.f163556a = "";
        this.f163557b = "";
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C23625M3 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                return this;
            }
            if (tag == 10) {
                this.f163556a = codedInputByteBufferNano.readString();
            } else if (tag == 18) {
                this.f163557b = codedInputByteBufferNano.readString();
            } else if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                return this;
            }
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        if (!this.f163556a.equals("")) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeStringSize(1, this.f163556a);
        }
        return !this.f163557b.equals("") ? iComputeSerializedSize + CodedOutputByteBufferNano.computeStringSize(2, this.f163557b) : iComputeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        if (!this.f163556a.equals("")) {
            codedOutputByteBufferNano.writeString(1, this.f163556a);
        }
        if (!this.f163557b.equals("")) {
            codedOutputByteBufferNano.writeString(2, this.f163557b);
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
