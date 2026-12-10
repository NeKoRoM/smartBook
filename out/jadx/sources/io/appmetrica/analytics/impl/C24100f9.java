package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.f9 */
/* JADX INFO: loaded from: classes12.dex */
public final class C24100f9 extends MessageNano {

    /* JADX INFO: renamed from: e */
    public static volatile C24100f9[] f164787e;

    /* JADX INFO: renamed from: a */
    public int f164788a;

    /* JADX INFO: renamed from: b */
    public int f164789b;

    /* JADX INFO: renamed from: c */
    public String f164790c;

    /* JADX INFO: renamed from: d */
    public boolean f164791d;

    public C24100f9() {
        m145131a();
    }

    /* JADX INFO: renamed from: a */
    public static C24100f9 m145128a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C24100f9) MessageNano.mergeFrom(new C24100f9(), bArr);
    }

    /* JADX INFO: renamed from: b */
    public static C24100f9 m145129b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C24100f9().mergeFrom(codedInputByteBufferNano);
    }

    /* JADX INFO: renamed from: b */
    public static C24100f9[] m145130b() {
        if (f164787e == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f164787e == null) {
                        f164787e = new C24100f9[0];
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f164787e;
    }

    /* JADX INFO: renamed from: a */
    public final C24100f9 m145131a() {
        this.f164788a = 0;
        this.f164789b = 0;
        this.f164790c = "";
        this.f164791d = false;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C24100f9 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                return this;
            }
            if (tag == 8) {
                this.f164788a = codedInputByteBufferNano.readUInt32();
            } else if (tag == 16) {
                this.f164789b = codedInputByteBufferNano.readUInt32();
            } else if (tag == 26) {
                this.f164790c = codedInputByteBufferNano.readString();
            } else if (tag == 32) {
                this.f164791d = codedInputByteBufferNano.readBool();
            } else if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                return this;
            }
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        int i3 = this.f164788a;
        if (i3 != 0) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeUInt32Size(1, i3);
        }
        int i4 = this.f164789b;
        if (i4 != 0) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeUInt32Size(2, i4);
        }
        if (!this.f164790c.equals("")) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeStringSize(3, this.f164790c);
        }
        boolean z2 = this.f164791d;
        return z2 ? iComputeSerializedSize + CodedOutputByteBufferNano.computeBoolSize(4, z2) : iComputeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        int i3 = this.f164788a;
        if (i3 != 0) {
            codedOutputByteBufferNano.writeUInt32(1, i3);
        }
        int i4 = this.f164789b;
        if (i4 != 0) {
            codedOutputByteBufferNano.writeUInt32(2, i4);
        }
        if (!this.f164790c.equals("")) {
            codedOutputByteBufferNano.writeString(3, this.f164790c);
        }
        boolean z2 = this.f164791d;
        if (z2) {
            codedOutputByteBufferNano.writeBool(4, z2);
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
