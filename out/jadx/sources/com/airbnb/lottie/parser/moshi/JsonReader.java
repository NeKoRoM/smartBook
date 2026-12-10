package com.airbnb.lottie.parser.moshi;

import java.io.Closeable;
import java.io.IOException;
import java.util.Arrays;
import okio.Buffer;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.ByteString;

/* JADX INFO: loaded from: classes12.dex */
public abstract class JsonReader implements Closeable {

    /* JADX INFO: renamed from: i */
    private static final String[] f51733i = new String[128];

    /* JADX INFO: renamed from: b */
    int f51734b;

    /* JADX INFO: renamed from: c */
    int[] f51735c = new int[32];

    /* JADX INFO: renamed from: d */
    String[] f51736d = new String[32];

    /* JADX INFO: renamed from: f */
    int[] f51737f = new int[32];

    /* JADX INFO: renamed from: g */
    boolean f51738g;

    /* JADX INFO: renamed from: h */
    boolean f51739h;

    /* JADX INFO: loaded from: classes3.dex */
    public static final class Options {

        /* JADX INFO: renamed from: a */
        final String[] f51740a;

        /* JADX INFO: renamed from: b */
        final okio.Options f51741b;

        private Options(String[] strArr, okio.Options options) {
            this.f51740a = strArr;
            this.f51741b = options;
        }

        /* JADX INFO: renamed from: a */
        public static Options m44259a(String... strArr) {
            try {
                ByteString[] byteStringArr = new ByteString[strArr.length];
                Buffer buffer = new Buffer();
                for (int i3 = 0; i3 < strArr.length; i3++) {
                    JsonReader.m44241t(buffer, strArr[i3]);
                    buffer.readByte();
                    byteStringArr[i3] = buffer.readByteString();
                }
                return new Options((String[]) strArr.clone(), okio.Options.m161947of(byteStringArr));
            } catch (IOException e3) {
                throw new AssertionError(e3);
            }
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    public enum Token {
        BEGIN_ARRAY,
        END_ARRAY,
        BEGIN_OBJECT,
        END_OBJECT,
        NAME,
        STRING,
        NUMBER,
        BOOLEAN,
        NULL,
        END_DOCUMENT
    }

    static {
        for (int i3 = 0; i3 <= 31; i3++) {
            f51733i[i3] = String.format("\\u%04x", Integer.valueOf(i3));
        }
        String[] strArr = f51733i;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
    }

    JsonReader() {
    }

    /* JADX INFO: renamed from: m */
    public static JsonReader m44240m(BufferedSource bufferedSource) {
        return new JsonUtf8Reader(bufferedSource);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:16:0x002b  */
    /* JADX INFO: renamed from: t */
    public static void m44241t(BufferedSink bufferedSink, String str) throws IOException {
        String str2;
        String[] strArr = f51733i;
        bufferedSink.writeByte(34);
        int length = str.length();
        int i3 = 0;
        for (int i4 = 0; i4 < length; i4++) {
            char cCharAt = str.charAt(i4);
            if (cCharAt < 128) {
                str2 = strArr[cCharAt];
                if (str2 != null) {
                    if (i3 < i4) {
                        bufferedSink.writeUtf8(str, i3, i4);
                    }
                    bufferedSink.writeUtf8(str2);
                    i3 = i4 + 1;
                }
            } else {
                if (cCharAt == 8232) {
                    str2 = "\\u2028";
                } else if (cCharAt == 8233) {
                    str2 = "\\u2029";
                }
                if (i3 < i4) {
                    bufferedSink.writeUtf8(str, i3, i4);
                }
                bufferedSink.writeUtf8(str2);
                i3 = i4 + 1;
            }
        }
        if (i3 < length) {
            bufferedSink.writeUtf8(str, i3, length);
        }
        bufferedSink.writeByte(34);
    }

    /* JADX INFO: renamed from: F */
    public final String m44242F() {
        return JsonScope.m44260a(this.f51734b, this.f51735c, this.f51736d, this.f51737f);
    }

    /* JADX INFO: renamed from: b */
    public abstract void mo44243b();

    /* JADX INFO: renamed from: c */
    public abstract void mo44244c();

    /* JADX INFO: renamed from: d */
    public abstract void mo44245d();

    /* JADX INFO: renamed from: e */
    public abstract void mo44246e();

    /* JADX INFO: renamed from: g */
    public abstract boolean mo44247g();

    /* JADX INFO: renamed from: h */
    public abstract boolean mo44248h();

    /* JADX INFO: renamed from: i */
    public abstract double mo44249i();

    /* JADX INFO: renamed from: j */
    public abstract int mo44250j();

    /* JADX INFO: renamed from: k */
    public abstract String mo44251k();

    /* JADX INFO: renamed from: l */
    public abstract String mo44252l();

    /* JADX INFO: renamed from: n */
    public abstract Token mo44253n();

    /* JADX INFO: renamed from: p */
    final void m44254p(int i3) {
        int i4 = this.f51734b;
        int[] iArr = this.f51735c;
        if (i4 == iArr.length) {
            if (i4 == 256) {
                throw new JsonDataException("Nesting too deep at " + m44242F());
            }
            this.f51735c = Arrays.copyOf(iArr, iArr.length * 2);
            String[] strArr = this.f51736d;
            this.f51736d = (String[]) Arrays.copyOf(strArr, strArr.length * 2);
            int[] iArr2 = this.f51737f;
            this.f51737f = Arrays.copyOf(iArr2, iArr2.length * 2);
        }
        int[] iArr3 = this.f51735c;
        int i5 = this.f51734b;
        this.f51734b = i5 + 1;
        iArr3[i5] = i3;
    }

    /* JADX INFO: renamed from: q */
    public abstract int mo44255q(Options options);

    /* JADX INFO: renamed from: r */
    public abstract void mo44256r();

    /* JADX INFO: renamed from: s */
    public abstract void mo44257s();

    /* JADX INFO: renamed from: u */
    final JsonEncodingException m44258u(String str) throws JsonEncodingException {
        throw new JsonEncodingException(str + " at path " + m44242F());
    }
}
