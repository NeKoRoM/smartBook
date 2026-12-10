package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.rl */
/* JADX INFO: loaded from: classes9.dex */
public final class C24428rl extends MessageNano {

    /* JADX INFO: renamed from: c */
    public static volatile C24428rl[] f165655c;

    /* JADX INFO: renamed from: a */
    public String f165656a;

    /* JADX INFO: renamed from: b */
    public String[] f165657b;

    public C24428rl() {
        m145778a();
    }

    /* JADX INFO: renamed from: a */
    public static C24428rl m145775a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C24428rl) MessageNano.mergeFrom(new C24428rl(), bArr);
    }

    /* JADX INFO: renamed from: b */
    public static C24428rl m145776b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C24428rl().mergeFrom(codedInputByteBufferNano);
    }

    /* JADX INFO: renamed from: b */
    public static C24428rl[] m145777b() {
        if (f165655c == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f165655c == null) {
                        f165655c = new C24428rl[0];
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f165655c;
    }

    /* JADX INFO: renamed from: a */
    public final C24428rl m145778a() {
        this.f165656a = "";
        this.f165657b = WireFormatNano.EMPTY_STRING_ARRAY;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C24428rl mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                return this;
            }
            if (tag == 10) {
                this.f165656a = codedInputByteBufferNano.readString();
            } else if (tag == 18) {
                int repeatedFieldArrayLength = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 18);
                String[] strArr = this.f165657b;
                int length = strArr == null ? 0 : strArr.length;
                int i3 = repeatedFieldArrayLength + length;
                String[] strArr2 = new String[i3];
                if (length != 0) {
                    System.arraycopy(strArr, 0, strArr2, 0, length);
                }
                while (length < i3 - 1) {
                    strArr2[length] = codedInputByteBufferNano.readString();
                    codedInputByteBufferNano.readTag();
                    length++;
                }
                strArr2[length] = codedInputByteBufferNano.readString();
                this.f165657b = strArr2;
            } else if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                return this;
            }
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        if (!this.f165656a.equals("")) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeStringSize(1, this.f165656a);
        }
        String[] strArr = this.f165657b;
        if (strArr == null || strArr.length <= 0) {
            return iComputeSerializedSize;
        }
        int i3 = 0;
        int iComputeStringSizeNoTag = 0;
        int i4 = 0;
        while (true) {
            String[] strArr2 = this.f165657b;
            if (i3 >= strArr2.length) {
                return iComputeSerializedSize + iComputeStringSizeNoTag + i4;
            }
            String str = strArr2[i3];
            if (str != null) {
                i4++;
                iComputeStringSizeNoTag = CodedOutputByteBufferNano.computeStringSizeNoTag(str) + iComputeStringSizeNoTag;
            }
            i3++;
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        if (!this.f165656a.equals("")) {
            codedOutputByteBufferNano.writeString(1, this.f165656a);
        }
        String[] strArr = this.f165657b;
        if (strArr != null && strArr.length > 0) {
            int i3 = 0;
            while (true) {
                String[] strArr2 = this.f165657b;
                if (i3 >= strArr2.length) {
                    break;
                }
                String str = strArr2[i3];
                if (str != null) {
                    codedOutputByteBufferNano.writeString(2, str);
                }
                i3++;
            }
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
