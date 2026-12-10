package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.d6 */
/* JADX INFO: loaded from: classes3.dex */
public final class C24044d6 extends MessageNano {

    /* JADX INFO: renamed from: g */
    public static volatile C24044d6[] f164574g;

    /* JADX INFO: renamed from: a */
    public String f164575a;

    /* JADX INFO: renamed from: b */
    public String f164576b;

    /* JADX INFO: renamed from: c */
    public int f164577c;

    /* JADX INFO: renamed from: d */
    public String f164578d;

    /* JADX INFO: renamed from: e */
    public boolean f164579e;

    /* JADX INFO: renamed from: f */
    public int f164580f;

    public C24044d6() {
        m145018a();
    }

    /* JADX INFO: renamed from: a */
    public static C24044d6 m145015a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C24044d6) MessageNano.mergeFrom(new C24044d6(), bArr);
    }

    /* JADX INFO: renamed from: b */
    public static C24044d6 m145016b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C24044d6().mergeFrom(codedInputByteBufferNano);
    }

    /* JADX INFO: renamed from: b */
    public static C24044d6[] m145017b() {
        if (f164574g == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f164574g == null) {
                        f164574g = new C24044d6[0];
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f164574g;
    }

    /* JADX INFO: renamed from: a */
    public final C24044d6 m145018a() {
        this.f164575a = "";
        this.f164576b = "";
        this.f164577c = -1;
        this.f164578d = "";
        this.f164579e = false;
        this.f164580f = -1;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C24044d6 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                return this;
            }
            if (tag == 10) {
                this.f164575a = codedInputByteBufferNano.readString();
            } else if (tag == 18) {
                this.f164576b = codedInputByteBufferNano.readString();
            } else if (tag == 24) {
                this.f164577c = codedInputByteBufferNano.readSInt32();
            } else if (tag == 34) {
                this.f164578d = codedInputByteBufferNano.readString();
            } else if (tag == 40) {
                this.f164579e = codedInputByteBufferNano.readBool();
            } else if (tag == 48) {
                this.f164580f = codedInputByteBufferNano.readSInt32();
            } else if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                return this;
            }
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        if (!this.f164575a.equals("")) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeStringSize(1, this.f164575a);
        }
        if (!this.f164576b.equals("")) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeStringSize(2, this.f164576b);
        }
        int i3 = this.f164577c;
        if (i3 != -1) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeSInt32Size(3, i3);
        }
        if (!this.f164578d.equals("")) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeStringSize(4, this.f164578d);
        }
        boolean z2 = this.f164579e;
        if (z2) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeBoolSize(5, z2);
        }
        int i4 = this.f164580f;
        return i4 != -1 ? iComputeSerializedSize + CodedOutputByteBufferNano.computeSInt32Size(6, i4) : iComputeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        if (!this.f164575a.equals("")) {
            codedOutputByteBufferNano.writeString(1, this.f164575a);
        }
        if (!this.f164576b.equals("")) {
            codedOutputByteBufferNano.writeString(2, this.f164576b);
        }
        int i3 = this.f164577c;
        if (i3 != -1) {
            codedOutputByteBufferNano.writeSInt32(3, i3);
        }
        if (!this.f164578d.equals("")) {
            codedOutputByteBufferNano.writeString(4, this.f164578d);
        }
        boolean z2 = this.f164579e;
        if (z2) {
            codedOutputByteBufferNano.writeBool(5, z2);
        }
        int i4 = this.f164580f;
        if (i4 != -1) {
            codedOutputByteBufferNano.writeSInt32(6, i4);
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
