package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.c8 */
/* JADX INFO: loaded from: classes3.dex */
public final class C24019c8 extends MessageNano {

    /* JADX INFO: renamed from: e */
    public static volatile C24019c8[] f164469e;

    /* JADX INFO: renamed from: a */
    public C24259l8 f164470a;

    /* JADX INFO: renamed from: b */
    public C24311n8 f164471b;

    /* JADX INFO: renamed from: c */
    public C24072e8 f164472c;

    /* JADX INFO: renamed from: d */
    public C24233k8 f164473d;

    public C24019c8() {
        m144977a();
    }

    /* JADX INFO: renamed from: a */
    public static C24019c8 m144974a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C24019c8) MessageNano.mergeFrom(new C24019c8(), bArr);
    }

    /* JADX INFO: renamed from: b */
    public static C24019c8 m144975b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C24019c8().mergeFrom(codedInputByteBufferNano);
    }

    /* JADX INFO: renamed from: b */
    public static C24019c8[] m144976b() {
        if (f164469e == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f164469e == null) {
                        f164469e = new C24019c8[0];
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f164469e;
    }

    /* JADX INFO: renamed from: a */
    public final C24019c8 m144977a() {
        this.f164470a = null;
        this.f164471b = null;
        this.f164472c = null;
        this.f164473d = null;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C24019c8 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                return this;
            }
            if (tag == 10) {
                if (this.f164470a == null) {
                    this.f164470a = new C24259l8();
                }
                codedInputByteBufferNano.readMessage(this.f164470a);
            } else if (tag == 18) {
                if (this.f164471b == null) {
                    this.f164471b = new C24311n8();
                }
                codedInputByteBufferNano.readMessage(this.f164471b);
            } else if (tag == 26) {
                if (this.f164472c == null) {
                    this.f164472c = new C24072e8();
                }
                codedInputByteBufferNano.readMessage(this.f164472c);
            } else if (tag == 34) {
                if (this.f164473d == null) {
                    this.f164473d = new C24233k8();
                }
                codedInputByteBufferNano.readMessage(this.f164473d);
            } else if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                return this;
            }
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        C24259l8 c24259l8 = this.f164470a;
        if (c24259l8 != null) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(1, c24259l8);
        }
        C24311n8 c24311n8 = this.f164471b;
        if (c24311n8 != null) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(2, c24311n8);
        }
        C24072e8 c24072e8 = this.f164472c;
        if (c24072e8 != null) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(3, c24072e8);
        }
        C24233k8 c24233k8 = this.f164473d;
        return c24233k8 != null ? iComputeSerializedSize + CodedOutputByteBufferNano.computeMessageSize(4, c24233k8) : iComputeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        C24259l8 c24259l8 = this.f164470a;
        if (c24259l8 != null) {
            codedOutputByteBufferNano.writeMessage(1, c24259l8);
        }
        C24311n8 c24311n8 = this.f164471b;
        if (c24311n8 != null) {
            codedOutputByteBufferNano.writeMessage(2, c24311n8);
        }
        C24072e8 c24072e8 = this.f164472c;
        if (c24072e8 != null) {
            codedOutputByteBufferNano.writeMessage(3, c24072e8);
        }
        C24233k8 c24233k8 = this.f164473d;
        if (c24233k8 != null) {
            codedOutputByteBufferNano.writeMessage(4, c24233k8);
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
