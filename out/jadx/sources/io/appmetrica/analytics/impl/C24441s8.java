package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.s8 */
/* JADX INFO: loaded from: classes3.dex */
public final class C24441s8 extends MessageNano {

    /* JADX INFO: renamed from: g */
    public static final int f165675g = 0;

    /* JADX INFO: renamed from: h */
    public static final int f165676h = 1;

    /* JADX INFO: renamed from: i */
    public static final int f165677i = 2;

    /* JADX INFO: renamed from: j */
    public static final int f165678j = 3;

    /* JADX INFO: renamed from: k */
    public static final int f165679k = 4;

    /* JADX INFO: renamed from: l */
    public static final int f165680l = 5;

    /* JADX INFO: renamed from: m */
    public static final int f165681m = 6;

    /* JADX INFO: renamed from: n */
    public static final int f165682n = 7;

    /* JADX INFO: renamed from: o */
    public static volatile C24441s8[] f165683o;

    /* JADX INFO: renamed from: a */
    public int f165684a;

    /* JADX INFO: renamed from: b */
    public C24415r8 f165685b;

    /* JADX INFO: renamed from: c */
    public C24363p8 f165686c;

    /* JADX INFO: renamed from: d */
    public C24389q8 f165687d;

    /* JADX INFO: renamed from: e */
    public C23992b8 f165688e;

    /* JADX INFO: renamed from: f */
    public C24153h8 f165689f;

    public C24441s8() {
        m145798a();
    }

    /* JADX INFO: renamed from: a */
    public static C24441s8 m145795a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C24441s8) MessageNano.mergeFrom(new C24441s8(), bArr);
    }

    /* JADX INFO: renamed from: b */
    public static C24441s8 m145796b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C24441s8().mergeFrom(codedInputByteBufferNano);
    }

    /* JADX INFO: renamed from: b */
    public static C24441s8[] m145797b() {
        if (f165683o == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f165683o == null) {
                        f165683o = new C24441s8[0];
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f165683o;
    }

    /* JADX INFO: renamed from: a */
    public final C24441s8 m145798a() {
        this.f165684a = 0;
        this.f165685b = null;
        this.f165686c = null;
        this.f165687d = null;
        this.f165688e = null;
        this.f165689f = null;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C24441s8 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                return this;
            }
            if (tag == 8) {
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
                        this.f165684a = int32;
                        break;
                }
            } else if (tag == 18) {
                if (this.f165685b == null) {
                    this.f165685b = new C24415r8();
                }
                codedInputByteBufferNano.readMessage(this.f165685b);
            } else if (tag == 26) {
                if (this.f165686c == null) {
                    this.f165686c = new C24363p8();
                }
                codedInputByteBufferNano.readMessage(this.f165686c);
            } else if (tag == 34) {
                if (this.f165687d == null) {
                    this.f165687d = new C24389q8();
                }
                codedInputByteBufferNano.readMessage(this.f165687d);
            } else if (tag == 42) {
                if (this.f165688e == null) {
                    this.f165688e = new C23992b8();
                }
                codedInputByteBufferNano.readMessage(this.f165688e);
            } else if (tag == 50) {
                if (this.f165689f == null) {
                    this.f165689f = new C24153h8();
                }
                codedInputByteBufferNano.readMessage(this.f165689f);
            } else if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                return this;
            }
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        int i3 = this.f165684a;
        if (i3 != 0) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(1, i3);
        }
        C24415r8 c24415r8 = this.f165685b;
        if (c24415r8 != null) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(2, c24415r8);
        }
        C24363p8 c24363p8 = this.f165686c;
        if (c24363p8 != null) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(3, c24363p8);
        }
        C24389q8 c24389q8 = this.f165687d;
        if (c24389q8 != null) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(4, c24389q8);
        }
        C23992b8 c23992b8 = this.f165688e;
        if (c23992b8 != null) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(5, c23992b8);
        }
        C24153h8 c24153h8 = this.f165689f;
        return c24153h8 != null ? iComputeSerializedSize + CodedOutputByteBufferNano.computeMessageSize(6, c24153h8) : iComputeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        int i3 = this.f165684a;
        if (i3 != 0) {
            codedOutputByteBufferNano.writeInt32(1, i3);
        }
        C24415r8 c24415r8 = this.f165685b;
        if (c24415r8 != null) {
            codedOutputByteBufferNano.writeMessage(2, c24415r8);
        }
        C24363p8 c24363p8 = this.f165686c;
        if (c24363p8 != null) {
            codedOutputByteBufferNano.writeMessage(3, c24363p8);
        }
        C24389q8 c24389q8 = this.f165687d;
        if (c24389q8 != null) {
            codedOutputByteBufferNano.writeMessage(4, c24389q8);
        }
        C23992b8 c23992b8 = this.f165688e;
        if (c23992b8 != null) {
            codedOutputByteBufferNano.writeMessage(5, c23992b8);
        }
        C24153h8 c24153h8 = this.f165689f;
        if (c24153h8 != null) {
            codedOutputByteBufferNano.writeMessage(6, c24153h8);
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
