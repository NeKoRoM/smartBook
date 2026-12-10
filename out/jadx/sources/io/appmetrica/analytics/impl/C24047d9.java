package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.d9 */
/* JADX INFO: loaded from: classes12.dex */
public final class C24047d9 extends MessageNano {

    /* JADX INFO: renamed from: d */
    public static final int f164584d = 0;

    /* JADX INFO: renamed from: e */
    public static final int f164585e = 1;

    /* JADX INFO: renamed from: f */
    public static final int f164586f = 2;

    /* JADX INFO: renamed from: g */
    public static volatile C24047d9[] f164587g;

    /* JADX INFO: renamed from: a */
    public C24127g9 f164588a;

    /* JADX INFO: renamed from: b */
    public String f164589b;

    /* JADX INFO: renamed from: c */
    public int f164590c;

    public C24047d9() {
        m145030a();
    }

    /* JADX INFO: renamed from: a */
    public static C24047d9 m145027a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C24047d9) MessageNano.mergeFrom(new C24047d9(), bArr);
    }

    /* JADX INFO: renamed from: b */
    public static C24047d9 m145028b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C24047d9().mergeFrom(codedInputByteBufferNano);
    }

    /* JADX INFO: renamed from: b */
    public static C24047d9[] m145029b() {
        if (f164587g == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f164587g == null) {
                        f164587g = new C24047d9[0];
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f164587g;
    }

    /* JADX INFO: renamed from: a */
    public final C24047d9 m145030a() {
        this.f164588a = null;
        this.f164589b = "";
        this.f164590c = 0;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C24047d9 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                return this;
            }
            if (tag == 10) {
                if (this.f164588a == null) {
                    this.f164588a = new C24127g9();
                }
                codedInputByteBufferNano.readMessage(this.f164588a);
            } else if (tag == 18) {
                this.f164589b = codedInputByteBufferNano.readString();
            } else if (tag == 40) {
                int int32 = codedInputByteBufferNano.readInt32();
                if (int32 == 0 || int32 == 1 || int32 == 2) {
                    this.f164590c = int32;
                }
            } else if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                return this;
            }
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        C24127g9 c24127g9 = this.f164588a;
        if (c24127g9 != null) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(1, c24127g9);
        }
        int iComputeStringSize = CodedOutputByteBufferNano.computeStringSize(2, this.f164589b) + iComputeSerializedSize;
        int i3 = this.f164590c;
        return i3 != 0 ? iComputeStringSize + CodedOutputByteBufferNano.computeInt32Size(5, i3) : iComputeStringSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        C24127g9 c24127g9 = this.f164588a;
        if (c24127g9 != null) {
            codedOutputByteBufferNano.writeMessage(1, c24127g9);
        }
        codedOutputByteBufferNano.writeString(2, this.f164589b);
        int i3 = this.f164590c;
        if (i3 != 0) {
            codedOutputByteBufferNano.writeInt32(5, i3);
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
