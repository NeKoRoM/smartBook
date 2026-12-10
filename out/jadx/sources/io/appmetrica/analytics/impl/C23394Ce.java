package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Ce */
/* JADX INFO: loaded from: classes3.dex */
public final class C23394Ce extends MessageNano {

    /* JADX INFO: renamed from: f */
    public static volatile C23394Ce[] f163053f;

    /* JADX INFO: renamed from: a */
    public String f163054a;

    /* JADX INFO: renamed from: b */
    public String f163055b;

    /* JADX INFO: renamed from: c */
    public boolean f163056c;

    /* JADX INFO: renamed from: d */
    public boolean f163057d;

    /* JADX INFO: renamed from: e */
    public int f163058e;

    public C23394Ce() {
        m144025a();
    }

    /* JADX INFO: renamed from: a */
    public static C23394Ce m144022a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C23394Ce) MessageNano.mergeFrom(new C23394Ce(), bArr);
    }

    /* JADX INFO: renamed from: b */
    public static C23394Ce m144023b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C23394Ce().mergeFrom(codedInputByteBufferNano);
    }

    /* JADX INFO: renamed from: b */
    public static C23394Ce[] m144024b() {
        if (f163053f == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f163053f == null) {
                        f163053f = new C23394Ce[0];
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f163053f;
    }

    /* JADX INFO: renamed from: a */
    public final C23394Ce m144025a() {
        this.f163054a = "";
        this.f163055b = "";
        this.f163056c = false;
        this.f163057d = false;
        this.f163058e = 0;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C23394Ce mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                return this;
            }
            if (tag == 10) {
                this.f163054a = codedInputByteBufferNano.readString();
            } else if (tag == 18) {
                this.f163055b = codedInputByteBufferNano.readString();
            } else if (tag == 24) {
                this.f163056c = codedInputByteBufferNano.readBool();
            } else if (tag == 32) {
                this.f163057d = codedInputByteBufferNano.readBool();
            } else if (tag == 40) {
                int int32 = codedInputByteBufferNano.readInt32();
                if (int32 == 0 || int32 == 1 || int32 == 2 || int32 == 3) {
                    this.f163058e = int32;
                }
            } else if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                return this;
            }
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        if (!this.f163054a.equals("")) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeStringSize(1, this.f163054a);
        }
        if (!this.f163055b.equals("")) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeStringSize(2, this.f163055b);
        }
        boolean z2 = this.f163056c;
        if (z2) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeBoolSize(3, z2);
        }
        boolean z3 = this.f163057d;
        if (z3) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeBoolSize(4, z3);
        }
        return CodedOutputByteBufferNano.computeInt32Size(5, this.f163058e) + iComputeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        if (!this.f163054a.equals("")) {
            codedOutputByteBufferNano.writeString(1, this.f163054a);
        }
        if (!this.f163055b.equals("")) {
            codedOutputByteBufferNano.writeString(2, this.f163055b);
        }
        boolean z2 = this.f163056c;
        if (z2) {
            codedOutputByteBufferNano.writeBool(3, z2);
        }
        boolean z3 = this.f163057d;
        if (z3) {
            codedOutputByteBufferNano.writeBool(4, z3);
        }
        codedOutputByteBufferNano.writeInt32(5, this.f163058e);
        super.writeTo(codedOutputByteBufferNano);
    }
}
