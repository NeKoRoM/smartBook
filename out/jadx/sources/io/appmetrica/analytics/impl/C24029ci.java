package io.appmetrica.analytics.impl;

import com.google.protobuf.DescriptorProtos;
import com.json.mediationsdk.utils.IronSourceConstants;
import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.ci */
/* JADX INFO: loaded from: classes9.dex */
public final class C24029ci extends MessageNano {

    /* JADX INFO: renamed from: l */
    public static final int f164524l = 0;

    /* JADX INFO: renamed from: m */
    public static final int f164525m = 1;

    /* JADX INFO: renamed from: n */
    public static final int f164526n = 2;

    /* JADX INFO: renamed from: o */
    public static final int f164527o = 1;

    /* JADX INFO: renamed from: p */
    public static final int f164528p = 2;

    /* JADX INFO: renamed from: q */
    public static volatile C24029ci[] f164529q;

    /* JADX INFO: renamed from: a */
    public int f164530a;

    /* JADX INFO: renamed from: b */
    public byte[] f164531b;

    /* JADX INFO: renamed from: c */
    public byte[] f164532c;

    /* JADX INFO: renamed from: d */
    public byte[] f164533d;

    /* JADX INFO: renamed from: e */
    public C23902Xh f164534e;

    /* JADX INFO: renamed from: f */
    public long f164535f;

    /* JADX INFO: renamed from: g */
    public boolean f164536g;

    /* JADX INFO: renamed from: h */
    public int f164537h;

    /* JADX INFO: renamed from: i */
    public int f164538i;

    /* JADX INFO: renamed from: j */
    public C24002bi f164539j;

    /* JADX INFO: renamed from: k */
    public C23975ai f164540k;

    public C24029ci() {
        m144990a();
    }

    /* JADX INFO: renamed from: a */
    public static C24029ci m144987a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C24029ci) MessageNano.mergeFrom(new C24029ci(), bArr);
    }

    /* JADX INFO: renamed from: b */
    public static C24029ci m144988b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C24029ci().mergeFrom(codedInputByteBufferNano);
    }

    /* JADX INFO: renamed from: b */
    public static C24029ci[] m144989b() {
        if (f164529q == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f164529q == null) {
                        f164529q = new C24029ci[0];
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f164529q;
    }

    /* JADX INFO: renamed from: a */
    public final C24029ci m144990a() {
        this.f164530a = 1;
        byte[] bArr = WireFormatNano.EMPTY_BYTES;
        this.f164531b = bArr;
        this.f164532c = bArr;
        this.f164533d = bArr;
        this.f164534e = null;
        this.f164535f = 0L;
        this.f164536g = false;
        this.f164537h = 0;
        this.f164538i = 1;
        this.f164539j = null;
        this.f164540k = null;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C24029ci mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            switch (tag) {
                case 0:
                    return this;
                case 8:
                    this.f164530a = codedInputByteBufferNano.readUInt32();
                    break;
                case 26:
                    this.f164531b = codedInputByteBufferNano.readBytes();
                    break;
                case DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER /* 34 */:
                    this.f164532c = codedInputByteBufferNano.readBytes();
                    break;
                case 42:
                    this.f164533d = codedInputByteBufferNano.readBytes();
                    break;
                case 50:
                    if (this.f164534e == null) {
                        this.f164534e = new C23902Xh();
                    }
                    codedInputByteBufferNano.readMessage(this.f164534e);
                    break;
                case IronSourceConstants.REGISTER_TRIGGER_FAIL /* 56 */:
                    this.f164535f = codedInputByteBufferNano.readInt64();
                    break;
                case 64:
                    this.f164536g = codedInputByteBufferNano.readBool();
                    break;
                case IronSourceConstants.TEST_SUITE_FAILED_TO_OPEN /* 72 */:
                    int int32 = codedInputByteBufferNano.readInt32();
                    if (int32 == 0 || int32 == 1 || int32 == 2) {
                        this.f164537h = int32;
                    }
                    break;
                case 80:
                    int int33 = codedInputByteBufferNano.readInt32();
                    if (int33 == 1 || int33 == 2) {
                        this.f164538i = int33;
                    }
                    break;
                case 90:
                    if (this.f164539j == null) {
                        this.f164539j = new C24002bi();
                    }
                    codedInputByteBufferNano.readMessage(this.f164539j);
                    break;
                case 98:
                    if (this.f164540k == null) {
                        this.f164540k = new C23975ai();
                    }
                    codedInputByteBufferNano.readMessage(this.f164540k);
                    break;
                default:
                    if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                        return this;
                    }
                    break;
                    break;
            }
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        int i3 = this.f164530a;
        if (i3 != 1) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeUInt32Size(1, i3);
        }
        int iComputeBytesSize = CodedOutputByteBufferNano.computeBytesSize(3, this.f164531b) + iComputeSerializedSize;
        byte[] bArr = this.f164532c;
        byte[] bArr2 = WireFormatNano.EMPTY_BYTES;
        if (!Arrays.equals(bArr, bArr2)) {
            iComputeBytesSize += CodedOutputByteBufferNano.computeBytesSize(4, this.f164532c);
        }
        if (!Arrays.equals(this.f164533d, bArr2)) {
            iComputeBytesSize += CodedOutputByteBufferNano.computeBytesSize(5, this.f164533d);
        }
        C23902Xh c23902Xh = this.f164534e;
        if (c23902Xh != null) {
            iComputeBytesSize += CodedOutputByteBufferNano.computeMessageSize(6, c23902Xh);
        }
        long j3 = this.f164535f;
        if (j3 != 0) {
            iComputeBytesSize += CodedOutputByteBufferNano.computeInt64Size(7, j3);
        }
        boolean z2 = this.f164536g;
        if (z2) {
            iComputeBytesSize += CodedOutputByteBufferNano.computeBoolSize(8, z2);
        }
        int i4 = this.f164537h;
        if (i4 != 0) {
            iComputeBytesSize += CodedOutputByteBufferNano.computeInt32Size(9, i4);
        }
        int i5 = this.f164538i;
        if (i5 != 1) {
            iComputeBytesSize += CodedOutputByteBufferNano.computeInt32Size(10, i5);
        }
        C24002bi c24002bi = this.f164539j;
        if (c24002bi != null) {
            iComputeBytesSize += CodedOutputByteBufferNano.computeMessageSize(11, c24002bi);
        }
        C23975ai c23975ai = this.f164540k;
        return c23975ai != null ? iComputeBytesSize + CodedOutputByteBufferNano.computeMessageSize(12, c23975ai) : iComputeBytesSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        int i3 = this.f164530a;
        if (i3 != 1) {
            codedOutputByteBufferNano.writeUInt32(1, i3);
        }
        codedOutputByteBufferNano.writeBytes(3, this.f164531b);
        byte[] bArr = this.f164532c;
        byte[] bArr2 = WireFormatNano.EMPTY_BYTES;
        if (!Arrays.equals(bArr, bArr2)) {
            codedOutputByteBufferNano.writeBytes(4, this.f164532c);
        }
        if (!Arrays.equals(this.f164533d, bArr2)) {
            codedOutputByteBufferNano.writeBytes(5, this.f164533d);
        }
        C23902Xh c23902Xh = this.f164534e;
        if (c23902Xh != null) {
            codedOutputByteBufferNano.writeMessage(6, c23902Xh);
        }
        long j3 = this.f164535f;
        if (j3 != 0) {
            codedOutputByteBufferNano.writeInt64(7, j3);
        }
        boolean z2 = this.f164536g;
        if (z2) {
            codedOutputByteBufferNano.writeBool(8, z2);
        }
        int i4 = this.f164537h;
        if (i4 != 0) {
            codedOutputByteBufferNano.writeInt32(9, i4);
        }
        int i5 = this.f164538i;
        if (i5 != 1) {
            codedOutputByteBufferNano.writeInt32(10, i5);
        }
        C24002bi c24002bi = this.f164539j;
        if (c24002bi != null) {
            codedOutputByteBufferNano.writeMessage(11, c24002bi);
        }
        C23975ai c23975ai = this.f164540k;
        if (c23975ai != null) {
            codedOutputByteBufferNano.writeMessage(12, c23975ai);
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
