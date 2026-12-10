package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.ai */
/* JADX INFO: loaded from: classes12.dex */
public final class C23975ai extends MessageNano {

    /* JADX INFO: renamed from: d */
    public static volatile C23975ai[] f164360d;

    /* JADX INFO: renamed from: a */
    public boolean f164361a;

    /* JADX INFO: renamed from: b */
    public C23950Zh f164362b;

    /* JADX INFO: renamed from: c */
    public C23926Yh f164363c;

    public C23975ai() {
        m144879a();
    }

    /* JADX INFO: renamed from: a */
    public static C23975ai m144876a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C23975ai) MessageNano.mergeFrom(new C23975ai(), bArr);
    }

    /* JADX INFO: renamed from: b */
    public static C23975ai m144877b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C23975ai().mergeFrom(codedInputByteBufferNano);
    }

    /* JADX INFO: renamed from: b */
    public static C23975ai[] m144878b() {
        if (f164360d == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f164360d == null) {
                        f164360d = new C23975ai[0];
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f164360d;
    }

    /* JADX INFO: renamed from: a */
    public final C23975ai m144879a() {
        this.f164361a = false;
        this.f164362b = null;
        this.f164363c = null;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C23975ai mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                return this;
            }
            if (tag == 8) {
                this.f164361a = codedInputByteBufferNano.readBool();
            } else if (tag == 18) {
                if (this.f164362b == null) {
                    this.f164362b = new C23950Zh();
                }
                codedInputByteBufferNano.readMessage(this.f164362b);
            } else if (tag == 26) {
                if (this.f164363c == null) {
                    this.f164363c = new C23926Yh();
                }
                codedInputByteBufferNano.readMessage(this.f164363c);
            } else if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                return this;
            }
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        boolean z2 = this.f164361a;
        if (z2) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeBoolSize(1, z2);
        }
        C23950Zh c23950Zh = this.f164362b;
        if (c23950Zh != null) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(2, c23950Zh);
        }
        C23926Yh c23926Yh = this.f164363c;
        return c23926Yh != null ? iComputeSerializedSize + CodedOutputByteBufferNano.computeMessageSize(3, c23926Yh) : iComputeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        boolean z2 = this.f164361a;
        if (z2) {
            codedOutputByteBufferNano.writeBool(1, z2);
        }
        C23950Zh c23950Zh = this.f164362b;
        if (c23950Zh != null) {
            codedOutputByteBufferNano.writeMessage(2, c23950Zh);
        }
        C23926Yh c23926Yh = this.f164363c;
        if (c23926Yh != null) {
            codedOutputByteBufferNano.writeMessage(3, c23926Yh);
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
