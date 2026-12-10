package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.De */
/* JADX INFO: loaded from: classes9.dex */
public final class C23419De extends MessageNano {

    /* JADX INFO: renamed from: d */
    public static volatile C23419De[] f163112d;

    /* JADX INFO: renamed from: a */
    public String f163113a;

    /* JADX INFO: renamed from: b */
    public String f163114b;

    /* JADX INFO: renamed from: c */
    public int f163115c;

    public C23419De() {
        m144079a();
    }

    /* JADX INFO: renamed from: a */
    public static C23419De m144076a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C23419De) MessageNano.mergeFrom(new C23419De(), bArr);
    }

    /* JADX INFO: renamed from: b */
    public static C23419De m144077b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C23419De().mergeFrom(codedInputByteBufferNano);
    }

    /* JADX INFO: renamed from: b */
    public static C23419De[] m144078b() {
        if (f163112d == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f163112d == null) {
                        f163112d = new C23419De[0];
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f163112d;
    }

    /* JADX INFO: renamed from: a */
    public final C23419De m144079a() {
        this.f163113a = "";
        this.f163114b = "";
        this.f163115c = 0;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C23419De mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                return this;
            }
            if (tag == 10) {
                this.f163113a = codedInputByteBufferNano.readString();
            } else if (tag == 18) {
                this.f163114b = codedInputByteBufferNano.readString();
            } else if (tag == 24) {
                int int32 = codedInputByteBufferNano.readInt32();
                if (int32 == 0 || int32 == 1 || int32 == 2 || int32 == 3) {
                    this.f163115c = int32;
                }
            } else if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                return this;
            }
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        if (!this.f163113a.equals("")) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeStringSize(1, this.f163113a);
        }
        if (!this.f163114b.equals("")) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeStringSize(2, this.f163114b);
        }
        return CodedOutputByteBufferNano.computeInt32Size(3, this.f163115c) + iComputeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        if (!this.f163113a.equals("")) {
            codedOutputByteBufferNano.writeString(1, this.f163113a);
        }
        if (!this.f163114b.equals("")) {
            codedOutputByteBufferNano.writeString(2, this.f163114b);
        }
        codedOutputByteBufferNano.writeInt32(3, this.f163115c);
        super.writeTo(codedOutputByteBufferNano);
    }
}
