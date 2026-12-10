package androidx.exifinterface.media;

import android.content.res.AssetManager;
import android.media.MediaDataSource;
import android.media.MediaMetadataRetriever;
import android.os.Build;
import android.system.OsConstants;
import android.util.Log;
import androidx.annotation.RestrictTo;
import com.applovin.exoplayer2.common.base.Ascii;
import com.json.mediationsdk.logger.IronSourceError;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.kursx.smartbook.p211db.model.Word;
import com.mbridge.msdk.newreward.player.view.floatview.FloatWebTemplateView;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.unity3d.services.UnityAdsConstants;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.DataInput;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import java.util.regex.Pattern;
import java.util.zip.CRC32;
import okio.Segment;

/* JADX INFO: loaded from: classes8.dex */
public class ExifInterface {

    /* JADX INFO: renamed from: T */
    private static SimpleDateFormat f37517T;

    /* JADX INFO: renamed from: U */
    private static SimpleDateFormat f37518U;

    /* JADX INFO: renamed from: Y */
    private static final ExifTag[] f37522Y;

    /* JADX INFO: renamed from: Z */
    private static final ExifTag[] f37523Z;

    /* JADX INFO: renamed from: a0 */
    private static final ExifTag[] f37524a0;

    /* JADX INFO: renamed from: b0 */
    private static final ExifTag[] f37525b0;

    /* JADX INFO: renamed from: c0 */
    private static final ExifTag[] f37526c0;

    /* JADX INFO: renamed from: d0 */
    private static final ExifTag f37527d0;

    /* JADX INFO: renamed from: e0 */
    private static final ExifTag[] f37528e0;

    /* JADX INFO: renamed from: f0 */
    private static final ExifTag[] f37529f0;

    /* JADX INFO: renamed from: g0 */
    private static final ExifTag[] f37530g0;

    /* JADX INFO: renamed from: h0 */
    private static final ExifTag[] f37531h0;

    /* JADX INFO: renamed from: i0 */
    static final ExifTag[][] f37532i0;

    /* JADX INFO: renamed from: j0 */
    private static final ExifTag[] f37533j0;

    /* JADX INFO: renamed from: k0 */
    private static final HashMap[] f37534k0;

    /* JADX INFO: renamed from: l0 */
    private static final HashMap[] f37535l0;

    /* JADX INFO: renamed from: m0 */
    private static final HashSet f37536m0;

    /* JADX INFO: renamed from: n0 */
    private static final HashMap f37537n0;

    /* JADX INFO: renamed from: o0 */
    static final Charset f37538o0;

    /* JADX INFO: renamed from: p0 */
    static final byte[] f37539p0;

    /* JADX INFO: renamed from: q0 */
    private static final byte[] f37540q0;

    /* JADX INFO: renamed from: r0 */
    private static final Pattern f37541r0;

    /* JADX INFO: renamed from: s0 */
    private static final Pattern f37542s0;

    /* JADX INFO: renamed from: t0 */
    private static final Pattern f37543t0;

    /* JADX INFO: renamed from: u0 */
    private static final Pattern f37545u0;

    /* JADX INFO: renamed from: a */
    private String f37551a;

    /* JADX INFO: renamed from: b */
    private FileDescriptor f37552b;

    /* JADX INFO: renamed from: c */
    private AssetManager.AssetInputStream f37553c;

    /* JADX INFO: renamed from: d */
    private int f37554d;

    /* JADX INFO: renamed from: e */
    private boolean f37555e;

    /* JADX INFO: renamed from: f */
    private final HashMap[] f37556f;

    /* JADX INFO: renamed from: g */
    private Set f37557g;

    /* JADX INFO: renamed from: h */
    private ByteOrder f37558h;

    /* JADX INFO: renamed from: i */
    private boolean f37559i;

    /* JADX INFO: renamed from: j */
    private boolean f37560j;

    /* JADX INFO: renamed from: k */
    private boolean f37561k;

    /* JADX INFO: renamed from: l */
    private int f37562l;

    /* JADX INFO: renamed from: m */
    private int f37563m;

    /* JADX INFO: renamed from: n */
    private byte[] f37564n;

    /* JADX INFO: renamed from: o */
    private int f37565o;

    /* JADX INFO: renamed from: p */
    private int f37566p;

    /* JADX INFO: renamed from: q */
    private int f37567q;

    /* JADX INFO: renamed from: r */
    private int f37568r;

    /* JADX INFO: renamed from: s */
    private int f37569s;

    /* JADX INFO: renamed from: t */
    private boolean f37570t;

    /* JADX INFO: renamed from: u */
    private static final boolean f37544u = Log.isLoggable("ExifInterface", 3);

    /* JADX INFO: renamed from: v */
    private static final List f37546v = Arrays.asList(1, 6, 3, 8);

    /* JADX INFO: renamed from: w */
    private static final List f37547w = Arrays.asList(2, 7, 4, 5);

    /* JADX INFO: renamed from: x */
    public static final int[] f37548x = {8, 8, 8};

    /* JADX INFO: renamed from: y */
    public static final int[] f37549y = {4};

    /* JADX INFO: renamed from: z */
    public static final int[] f37550z = {8};

    /* JADX INFO: renamed from: A */
    static final byte[] f37498A = {-1, -40, -1};

    /* JADX INFO: renamed from: B */
    private static final byte[] f37499B = {102, 116, 121, 112};

    /* JADX INFO: renamed from: C */
    private static final byte[] f37500C = {109, 105, 102, 49};

    /* JADX INFO: renamed from: D */
    private static final byte[] f37501D = {104, 101, 105, 99};

    /* JADX INFO: renamed from: E */
    private static final byte[] f37502E = {79, 76, 89, 77, 80, 0};

    /* JADX INFO: renamed from: F */
    private static final byte[] f37503F = {79, 76, 89, 77, 80, 85, 83, 0, 73, 73};

    /* JADX INFO: renamed from: G */
    private static final byte[] f37504G = {-119, 80, 78, 71, Ascii.f52480CR, 10, Ascii.SUB, 10};

    /* JADX INFO: renamed from: H */
    private static final byte[] f37505H = {101, 88, 73, 102};

    /* JADX INFO: renamed from: I */
    private static final byte[] f37506I = {73, 72, 68, 82};

    /* JADX INFO: renamed from: J */
    private static final byte[] f37507J = {73, 69, 78, 68};

    /* JADX INFO: renamed from: K */
    private static final byte[] f37508K = {82, 73, 70, 70};

    /* JADX INFO: renamed from: L */
    private static final byte[] f37509L = {87, 69, 66, 80};

    /* JADX INFO: renamed from: M */
    private static final byte[] f37510M = {69, 88, 73, 70};

    /* JADX INFO: renamed from: N */
    private static final byte[] f37511N = {-99, 1, 42};

    /* JADX INFO: renamed from: O */
    private static final byte[] f37512O = "VP8X".getBytes(Charset.defaultCharset());

    /* JADX INFO: renamed from: P */
    private static final byte[] f37513P = "VP8L".getBytes(Charset.defaultCharset());

    /* JADX INFO: renamed from: Q */
    private static final byte[] f37514Q = "VP8 ".getBytes(Charset.defaultCharset());

    /* JADX INFO: renamed from: R */
    private static final byte[] f37515R = "ANIM".getBytes(Charset.defaultCharset());

    /* JADX INFO: renamed from: S */
    private static final byte[] f37516S = "ANMF".getBytes(Charset.defaultCharset());

    /* JADX INFO: renamed from: V */
    static final String[] f37519V = {"", "BYTE", "STRING", "USHORT", "ULONG", "URATIONAL", "SBYTE", "UNDEFINED", "SSHORT", "SLONG", "SRATIONAL", "SINGLE", "DOUBLE", "IFD"};

    /* JADX INFO: renamed from: W */
    static final int[] f37520W = {0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8, 1};

    /* JADX INFO: renamed from: X */
    static final byte[] f37521X = {65, 83, 67, 73, 73, 0, 0, 0};

    /* JADX INFO: loaded from: classes4.dex */
    private static class ByteOrderedDataInputStream extends InputStream implements DataInput {

        /* JADX INFO: renamed from: b */
        protected final DataInputStream f37574b;

        /* JADX INFO: renamed from: c */
        protected int f37575c;

        /* JADX INFO: renamed from: d */
        private ByteOrder f37576d;

        /* JADX INFO: renamed from: f */
        private byte[] f37577f;

        /* JADX INFO: renamed from: g */
        private int f37578g;

        ByteOrderedDataInputStream(InputStream inputStream) {
            this(inputStream, ByteOrder.BIG_ENDIAN);
        }

        ByteOrderedDataInputStream(InputStream inputStream, ByteOrder byteOrder) {
            DataInputStream dataInputStream = new DataInputStream(inputStream);
            this.f37574b = dataInputStream;
            dataInputStream.mark(0);
            this.f37575c = 0;
            this.f37576d = byteOrder;
            this.f37578g = inputStream instanceof ByteOrderedDataInputStream ? ((ByteOrderedDataInputStream) inputStream).m30723a() : -1;
        }

        ByteOrderedDataInputStream(byte[] bArr) {
            this(new ByteArrayInputStream(bArr), ByteOrder.BIG_ENDIAN);
            this.f37578g = bArr.length;
        }

        /* JADX INFO: renamed from: a */
        public int m30723a() {
            return this.f37578g;
        }

        @Override // java.io.InputStream
        public int available() {
            return this.f37574b.available();
        }

        /* JADX INFO: renamed from: b */
        public int m30724b() {
            return this.f37575c;
        }

        /* JADX INFO: renamed from: c */
        public long m30725c() {
            return ((long) readInt()) & 4294967295L;
        }

        /* JADX INFO: renamed from: d */
        public void m30726d(ByteOrder byteOrder) {
            this.f37576d = byteOrder;
        }

        /* JADX INFO: renamed from: e */
        public void m30727e(int i3) throws IOException {
            int i4 = 0;
            while (i4 < i3) {
                int i5 = i3 - i4;
                int iSkip = (int) this.f37574b.skip(i5);
                if (iSkip <= 0) {
                    if (this.f37577f == null) {
                        this.f37577f = new byte[Segment.SIZE];
                    }
                    iSkip = this.f37574b.read(this.f37577f, 0, Math.min(Segment.SIZE, i5));
                    if (iSkip == -1) {
                        throw new EOFException("Reached EOF while skipping " + i3 + " bytes.");
                    }
                }
                i4 += iSkip;
            }
            this.f37575c += i4;
        }

        @Override // java.io.InputStream
        public void mark(int i3) {
            throw new UnsupportedOperationException("Mark is currently unsupported");
        }

        @Override // java.io.InputStream
        public int read() {
            this.f37575c++;
            return this.f37574b.read();
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i3, int i4) throws IOException {
            int i5 = this.f37574b.read(bArr, i3, i4);
            this.f37575c += i5;
            return i5;
        }

        @Override // java.io.DataInput
        public boolean readBoolean() {
            this.f37575c++;
            return this.f37574b.readBoolean();
        }

        @Override // java.io.DataInput
        public byte readByte() throws IOException {
            this.f37575c++;
            int i3 = this.f37574b.read();
            if (i3 >= 0) {
                return (byte) i3;
            }
            throw new EOFException();
        }

        @Override // java.io.DataInput
        public char readChar() {
            this.f37575c += 2;
            return this.f37574b.readChar();
        }

        @Override // java.io.DataInput
        public double readDouble() {
            return Double.longBitsToDouble(readLong());
        }

        @Override // java.io.DataInput
        public float readFloat() {
            return Float.intBitsToFloat(readInt());
        }

        @Override // java.io.DataInput
        public void readFully(byte[] bArr) throws IOException {
            this.f37575c += bArr.length;
            this.f37574b.readFully(bArr);
        }

        @Override // java.io.DataInput
        public void readFully(byte[] bArr, int i3, int i4) throws IOException {
            this.f37575c += i4;
            this.f37574b.readFully(bArr, i3, i4);
        }

        @Override // java.io.DataInput
        public int readInt() throws IOException {
            this.f37575c += 4;
            int i3 = this.f37574b.read();
            int i4 = this.f37574b.read();
            int i5 = this.f37574b.read();
            int i6 = this.f37574b.read();
            if ((i3 | i4 | i5 | i6) < 0) {
                throw new EOFException();
            }
            ByteOrder byteOrder = this.f37576d;
            if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
                return (i6 << 24) + (i5 << 16) + (i4 << 8) + i3;
            }
            if (byteOrder == ByteOrder.BIG_ENDIAN) {
                return (i3 << 24) + (i4 << 16) + (i5 << 8) + i6;
            }
            throw new IOException("Invalid byte order: " + this.f37576d);
        }

        @Override // java.io.DataInput
        public String readLine() {
            Log.d("ExifInterface", "Currently unsupported");
            return null;
        }

        @Override // java.io.DataInput
        public long readLong() throws IOException {
            this.f37575c += 8;
            int i3 = this.f37574b.read();
            int i4 = this.f37574b.read();
            int i5 = this.f37574b.read();
            int i6 = this.f37574b.read();
            int i7 = this.f37574b.read();
            int i8 = this.f37574b.read();
            int i9 = this.f37574b.read();
            int i10 = this.f37574b.read();
            if ((i3 | i4 | i5 | i6 | i7 | i8 | i9 | i10) < 0) {
                throw new EOFException();
            }
            ByteOrder byteOrder = this.f37576d;
            if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
                return (((long) i10) << 56) + (((long) i9) << 48) + (((long) i8) << 40) + (((long) i7) << 32) + (((long) i6) << 24) + (((long) i5) << 16) + (((long) i4) << 8) + ((long) i3);
            }
            if (byteOrder == ByteOrder.BIG_ENDIAN) {
                return (((long) i3) << 56) + (((long) i4) << 48) + (((long) i5) << 40) + (((long) i6) << 32) + (((long) i7) << 24) + (((long) i8) << 16) + (((long) i9) << 8) + ((long) i10);
            }
            throw new IOException("Invalid byte order: " + this.f37576d);
        }

        @Override // java.io.DataInput
        public short readShort() throws IOException {
            this.f37575c += 2;
            int i3 = this.f37574b.read();
            int i4 = this.f37574b.read();
            if ((i3 | i4) < 0) {
                throw new EOFException();
            }
            ByteOrder byteOrder = this.f37576d;
            if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
                return (short) ((i4 << 8) + i3);
            }
            if (byteOrder == ByteOrder.BIG_ENDIAN) {
                return (short) ((i3 << 8) + i4);
            }
            throw new IOException("Invalid byte order: " + this.f37576d);
        }

        @Override // java.io.DataInput
        public String readUTF() {
            this.f37575c += 2;
            return this.f37574b.readUTF();
        }

        @Override // java.io.DataInput
        public int readUnsignedByte() {
            this.f37575c++;
            return this.f37574b.readUnsignedByte();
        }

        @Override // java.io.DataInput
        public int readUnsignedShort() throws IOException {
            this.f37575c += 2;
            int i3 = this.f37574b.read();
            int i4 = this.f37574b.read();
            if ((i3 | i4) < 0) {
                throw new EOFException();
            }
            ByteOrder byteOrder = this.f37576d;
            if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
                return (i4 << 8) + i3;
            }
            if (byteOrder == ByteOrder.BIG_ENDIAN) {
                return (i3 << 8) + i4;
            }
            throw new IOException("Invalid byte order: " + this.f37576d);
        }

        @Override // java.io.InputStream
        public void reset() {
            throw new UnsupportedOperationException("Reset is currently unsupported");
        }

        @Override // java.io.DataInput
        public int skipBytes(int i3) {
            throw new UnsupportedOperationException("skipBytes is currently unsupported");
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    private static class ByteOrderedDataOutputStream extends FilterOutputStream {

        /* JADX INFO: renamed from: b */
        final OutputStream f37579b;

        @Override // java.io.FilterOutputStream, java.io.OutputStream
        public void write(byte[] bArr) throws IOException {
            this.f37579b.write(bArr);
        }

        @Override // java.io.FilterOutputStream, java.io.OutputStream
        public void write(byte[] bArr, int i3, int i4) throws IOException {
            this.f37579b.write(bArr, i3, i4);
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    private static class ExifAttribute {

        /* JADX INFO: renamed from: a */
        public final int f37580a;

        /* JADX INFO: renamed from: b */
        public final int f37581b;

        /* JADX INFO: renamed from: c */
        public final long f37582c;

        /* JADX INFO: renamed from: d */
        public final byte[] f37583d;

        ExifAttribute(int i3, int i4, long j3, byte[] bArr) {
            this.f37580a = i3;
            this.f37581b = i4;
            this.f37582c = j3;
            this.f37583d = bArr;
        }

        ExifAttribute(int i3, int i4, byte[] bArr) {
            this(i3, i4, -1L, bArr);
        }

        /* JADX INFO: renamed from: a */
        public static ExifAttribute m30728a(String str) {
            byte[] bytes = (str + (char) 0).getBytes(ExifInterface.f37538o0);
            return new ExifAttribute(2, bytes.length, bytes);
        }

        /* JADX INFO: renamed from: b */
        public static ExifAttribute m30729b(long j3, ByteOrder byteOrder) {
            return m30730c(new long[]{j3}, byteOrder);
        }

        /* JADX INFO: renamed from: c */
        public static ExifAttribute m30730c(long[] jArr, ByteOrder byteOrder) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[ExifInterface.f37520W[4] * jArr.length]);
            byteBufferWrap.order(byteOrder);
            for (long j3 : jArr) {
                byteBufferWrap.putInt((int) j3);
            }
            return new ExifAttribute(4, jArr.length, byteBufferWrap.array());
        }

        /* JADX INFO: renamed from: d */
        public static ExifAttribute m30731d(Rational rational, ByteOrder byteOrder) {
            return m30732e(new Rational[]{rational}, byteOrder);
        }

        /* JADX INFO: renamed from: e */
        public static ExifAttribute m30732e(Rational[] rationalArr, ByteOrder byteOrder) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[ExifInterface.f37520W[5] * rationalArr.length]);
            byteBufferWrap.order(byteOrder);
            for (Rational rational : rationalArr) {
                byteBufferWrap.putInt((int) rational.f37588a);
                byteBufferWrap.putInt((int) rational.f37589b);
            }
            return new ExifAttribute(5, rationalArr.length, byteBufferWrap.array());
        }

        /* JADX INFO: renamed from: f */
        public static ExifAttribute m30733f(int i3, ByteOrder byteOrder) {
            return m30734g(new int[]{i3}, byteOrder);
        }

        /* JADX INFO: renamed from: g */
        public static ExifAttribute m30734g(int[] iArr, ByteOrder byteOrder) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[ExifInterface.f37520W[3] * iArr.length]);
            byteBufferWrap.order(byteOrder);
            for (int i3 : iArr) {
                byteBufferWrap.putShort((short) i3);
            }
            return new ExifAttribute(3, iArr.length, byteBufferWrap.array());
        }

        /* JADX INFO: renamed from: h */
        public double m30735h(ByteOrder byteOrder) throws Throwable {
            Object objM30738k = m30738k(byteOrder);
            if (objM30738k == null) {
                throw new NumberFormatException("NULL can't be converted to a double value");
            }
            if (objM30738k instanceof String) {
                return Double.parseDouble((String) objM30738k);
            }
            if (objM30738k instanceof long[]) {
                long[] jArr = (long[]) objM30738k;
                if (jArr.length == 1) {
                    return jArr[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (objM30738k instanceof int[]) {
                int[] iArr = (int[]) objM30738k;
                if (iArr.length == 1) {
                    return iArr[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (objM30738k instanceof double[]) {
                double[] dArr = (double[]) objM30738k;
                if (dArr.length == 1) {
                    return dArr[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (!(objM30738k instanceof Rational[])) {
                throw new NumberFormatException("Couldn't find a double value");
            }
            Rational[] rationalArr = (Rational[]) objM30738k;
            if (rationalArr.length == 1) {
                return rationalArr[0].m30740a();
            }
            throw new NumberFormatException("There are more than one component");
        }

        /* JADX INFO: renamed from: i */
        public int m30736i(ByteOrder byteOrder) throws Throwable {
            Object objM30738k = m30738k(byteOrder);
            if (objM30738k == null) {
                throw new NumberFormatException("NULL can't be converted to a integer value");
            }
            if (objM30738k instanceof String) {
                return Integer.parseInt((String) objM30738k);
            }
            if (objM30738k instanceof long[]) {
                long[] jArr = (long[]) objM30738k;
                if (jArr.length == 1) {
                    return (int) jArr[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (!(objM30738k instanceof int[])) {
                throw new NumberFormatException("Couldn't find a integer value");
            }
            int[] iArr = (int[]) objM30738k;
            if (iArr.length == 1) {
                return iArr[0];
            }
            throw new NumberFormatException("There are more than one component");
        }

        /* JADX INFO: renamed from: j */
        public String m30737j(ByteOrder byteOrder) throws Throwable {
            Object objM30738k = m30738k(byteOrder);
            if (objM30738k == null) {
                return null;
            }
            if (objM30738k instanceof String) {
                return (String) objM30738k;
            }
            StringBuilder sb = new StringBuilder();
            int i3 = 0;
            if (objM30738k instanceof long[]) {
                long[] jArr = (long[]) objM30738k;
                while (i3 < jArr.length) {
                    sb.append(jArr[i3]);
                    i3++;
                    if (i3 != jArr.length) {
                        sb.append(StringUtils.COMMA);
                    }
                }
                return sb.toString();
            }
            if (objM30738k instanceof int[]) {
                int[] iArr = (int[]) objM30738k;
                while (i3 < iArr.length) {
                    sb.append(iArr[i3]);
                    i3++;
                    if (i3 != iArr.length) {
                        sb.append(StringUtils.COMMA);
                    }
                }
                return sb.toString();
            }
            if (objM30738k instanceof double[]) {
                double[] dArr = (double[]) objM30738k;
                while (i3 < dArr.length) {
                    sb.append(dArr[i3]);
                    i3++;
                    if (i3 != dArr.length) {
                        sb.append(StringUtils.COMMA);
                    }
                }
                return sb.toString();
            }
            if (!(objM30738k instanceof Rational[])) {
                return null;
            }
            Rational[] rationalArr = (Rational[]) objM30738k;
            while (i3 < rationalArr.length) {
                sb.append(rationalArr[i3].f37588a);
                sb.append('/');
                sb.append(rationalArr[i3].f37589b);
                i3++;
                if (i3 != rationalArr.length) {
                    sb.append(StringUtils.COMMA);
                }
            }
            return sb.toString();
        }

        /* JADX WARN: Code duplicated, block: B:162:0x018f A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Not initialized variable reg: 5, insn: 0x0030: MOVE (r4 I:??[OBJECT, ARRAY]) = (r5 I:??[OBJECT, ARRAY]), block:B:17:0x0030 */
        /* JADX INFO: renamed from: k */
        Object m30738k(ByteOrder byteOrder) throws Throwable {
            ByteOrderedDataInputStream byteOrderedDataInputStream;
            InputStream inputStream;
            byte b3;
            byte b4;
            int length = 0;
            InputStream inputStream2 = null;
            try {
                try {
                    byteOrderedDataInputStream = new ByteOrderedDataInputStream(this.f37583d);
                    try {
                        byteOrderedDataInputStream.m30726d(byteOrder);
                        switch (this.f37580a) {
                            case 1:
                            case 6:
                                byte[] bArr = this.f37583d;
                                if (bArr.length != 1 || (b3 = bArr[0]) < 0 || b3 > 1) {
                                    String str = new String(bArr, ExifInterface.f37538o0);
                                    try {
                                        byteOrderedDataInputStream.close();
                                        break;
                                    } catch (IOException e3) {
                                        Log.e("ExifInterface", "IOException occurred while closing InputStream", e3);
                                    }
                                    return str;
                                }
                                String str2 = new String(new char[]{(char) (b3 + 48)});
                                try {
                                    byteOrderedDataInputStream.close();
                                    break;
                                } catch (IOException e4) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e4);
                                }
                                return str2;
                            case 2:
                            case 7:
                                if (this.f37581b >= ExifInterface.f37521X.length) {
                                    int i3 = 0;
                                    while (true) {
                                        byte[] bArr2 = ExifInterface.f37521X;
                                        if (i3 >= bArr2.length) {
                                            length = bArr2.length;
                                        } else if (this.f37583d[i3] == bArr2[i3]) {
                                            i3++;
                                        }
                                    }
                                }
                                StringBuilder sb = new StringBuilder();
                                while (length < this.f37581b && (b4 = this.f37583d[length]) != 0) {
                                    if (b4 >= 32) {
                                        sb.append((char) b4);
                                    } else {
                                        sb.append('?');
                                    }
                                    length++;
                                }
                                String string = sb.toString();
                                try {
                                    byteOrderedDataInputStream.close();
                                    break;
                                } catch (IOException e5) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e5);
                                }
                                return string;
                            case 3:
                                int[] iArr = new int[this.f37581b];
                                while (length < this.f37581b) {
                                    iArr[length] = byteOrderedDataInputStream.readUnsignedShort();
                                    length++;
                                }
                                try {
                                    byteOrderedDataInputStream.close();
                                    break;
                                } catch (IOException e6) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e6);
                                }
                                return iArr;
                            case 4:
                                long[] jArr = new long[this.f37581b];
                                while (length < this.f37581b) {
                                    jArr[length] = byteOrderedDataInputStream.m30725c();
                                    length++;
                                }
                                try {
                                    byteOrderedDataInputStream.close();
                                    break;
                                } catch (IOException e7) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e7);
                                }
                                return jArr;
                            case 5:
                                Rational[] rationalArr = new Rational[this.f37581b];
                                while (length < this.f37581b) {
                                    rationalArr[length] = new Rational(byteOrderedDataInputStream.m30725c(), byteOrderedDataInputStream.m30725c());
                                    length++;
                                }
                                try {
                                    byteOrderedDataInputStream.close();
                                    break;
                                } catch (IOException e8) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e8);
                                }
                                return rationalArr;
                            case 8:
                                int[] iArr2 = new int[this.f37581b];
                                while (length < this.f37581b) {
                                    iArr2[length] = byteOrderedDataInputStream.readShort();
                                    length++;
                                }
                                try {
                                    byteOrderedDataInputStream.close();
                                    break;
                                } catch (IOException e9) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e9);
                                }
                                return iArr2;
                            case 9:
                                int[] iArr3 = new int[this.f37581b];
                                while (length < this.f37581b) {
                                    iArr3[length] = byteOrderedDataInputStream.readInt();
                                    length++;
                                }
                                try {
                                    byteOrderedDataInputStream.close();
                                    break;
                                } catch (IOException e10) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e10);
                                }
                                return iArr3;
                            case 10:
                                Rational[] rationalArr2 = new Rational[this.f37581b];
                                while (length < this.f37581b) {
                                    rationalArr2[length] = new Rational(byteOrderedDataInputStream.readInt(), byteOrderedDataInputStream.readInt());
                                    length++;
                                }
                                try {
                                    byteOrderedDataInputStream.close();
                                    break;
                                } catch (IOException e11) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e11);
                                }
                                return rationalArr2;
                            case 11:
                                double[] dArr = new double[this.f37581b];
                                while (length < this.f37581b) {
                                    dArr[length] = byteOrderedDataInputStream.readFloat();
                                    length++;
                                }
                                try {
                                    byteOrderedDataInputStream.close();
                                    break;
                                } catch (IOException e12) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e12);
                                }
                                return dArr;
                            case 12:
                                double[] dArr2 = new double[this.f37581b];
                                while (length < this.f37581b) {
                                    dArr2[length] = byteOrderedDataInputStream.readDouble();
                                    length++;
                                }
                                try {
                                    byteOrderedDataInputStream.close();
                                    break;
                                } catch (IOException e13) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e13);
                                }
                                return dArr2;
                            default:
                                try {
                                    byteOrderedDataInputStream.close();
                                    break;
                                } catch (IOException e14) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e14);
                                }
                                return null;
                        }
                    } catch (IOException e15) {
                        e = e15;
                        Log.w("ExifInterface", "IOException occurred during reading a value", e);
                        if (byteOrderedDataInputStream != null) {
                            try {
                                byteOrderedDataInputStream.close();
                            } catch (IOException e16) {
                                Log.e("ExifInterface", "IOException occurred while closing InputStream", e16);
                            }
                        }
                        return null;
                    }
                } catch (Throwable th) {
                    th = th;
                    inputStream2 = inputStream;
                    if (inputStream2 != null) {
                        try {
                            inputStream2.close();
                        } catch (IOException e17) {
                            Log.e("ExifInterface", "IOException occurred while closing InputStream", e17);
                        }
                    }
                    throw th;
                }
            } catch (IOException e18) {
                e = e18;
                byteOrderedDataInputStream = null;
            } catch (Throwable th2) {
                th = th2;
                if (inputStream2 != null) {
                    inputStream2.close();
                }
                throw th;
            }
        }

        public String toString() {
            return "(" + ExifInterface.f37519V[this.f37580a] + ", data length:" + this.f37583d.length + ")";
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface ExifStreamType {
    }

    /* JADX INFO: loaded from: classes2.dex */
    static class ExifTag {

        /* JADX INFO: renamed from: a */
        public final int f37584a;

        /* JADX INFO: renamed from: b */
        public final String f37585b;

        /* JADX INFO: renamed from: c */
        public final int f37586c;

        /* JADX INFO: renamed from: d */
        public final int f37587d;

        ExifTag(String str, int i3, int i4) {
            this.f37585b = str;
            this.f37584a = i3;
            this.f37586c = i4;
            this.f37587d = -1;
        }

        ExifTag(String str, int i3, int i4, int i5) {
            this.f37585b = str;
            this.f37584a = i3;
            this.f37586c = i4;
            this.f37587d = i5;
        }

        /* JADX INFO: renamed from: a */
        boolean m30739a(int i3) {
            int i4;
            int i5 = this.f37586c;
            if (i5 == 7 || i3 == 7 || i5 == i3 || (i4 = this.f37587d) == i3) {
                return true;
            }
            if ((i5 == 4 || i4 == 4) && i3 == 3) {
                return true;
            }
            if ((i5 == 9 || i4 == 9) && i3 == 8) {
                return true;
            }
            return (i5 == 12 || i4 == 12) && i3 == 11;
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface IfdType {
    }

    /* JADX INFO: loaded from: classes12.dex */
    private static class Rational {

        /* JADX INFO: renamed from: a */
        public final long f37588a;

        /* JADX INFO: renamed from: b */
        public final long f37589b;

        Rational(long j3, long j4) {
            if (j4 == 0) {
                this.f37588a = 0L;
                this.f37589b = 1L;
            } else {
                this.f37588a = j3;
                this.f37589b = j4;
            }
        }

        /* JADX INFO: renamed from: a */
        public double m30740a() {
            return this.f37588a / this.f37589b;
        }

        public String toString() {
            return this.f37588a + UnityAdsConstants.DefaultUrls.AD_ASSET_PATH + this.f37589b;
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    private static class SeekableByteOrderedDataInputStream extends ByteOrderedDataInputStream {
        SeekableByteOrderedDataInputStream(InputStream inputStream) {
            super(inputStream);
            if (!inputStream.markSupported()) {
                throw new IllegalArgumentException("Cannot create SeekableByteOrderedDataInputStream with stream that does not support mark/reset");
            }
            this.f37574b.mark(Integer.MAX_VALUE);
        }

        SeekableByteOrderedDataInputStream(byte[] bArr) {
            super(bArr);
            this.f37574b.mark(Integer.MAX_VALUE);
        }

        public void seek(long j3) throws IOException {
            int i3 = this.f37575c;
            if (i3 > j3) {
                this.f37575c = 0;
                this.f37574b.reset();
            } else {
                j3 -= (long) i3;
            }
            m30727e((int) j3);
        }
    }

    static {
        ExifTag[] exifTagArr = {new ExifTag("NewSubfileType", 254, 4), new ExifTag("SubfileType", 255, 4), new ExifTag("ImageWidth", 256, 3, 4), new ExifTag("ImageLength", 257, 3, 4), new ExifTag("BitsPerSample", 258, 3), new ExifTag("Compression", 259, 3), new ExifTag("PhotometricInterpretation", 262, 3), new ExifTag("ImageDescription", 270, 2), new ExifTag("Make", 271, 2), new ExifTag("Model", 272, 2), new ExifTag("StripOffsets", FloatWebTemplateView.FLOAT_MINI_CARD, 3, 4), new ExifTag("Orientation", 274, 3), new ExifTag("SamplesPerPixel", 277, 3), new ExifTag("RowsPerStrip", 278, 3, 4), new ExifTag("StripByteCounts", 279, 3, 4), new ExifTag("XResolution", 282, 5), new ExifTag("YResolution", 283, 5), new ExifTag("PlanarConfiguration", 284, 3), new ExifTag("ResolutionUnit", 296, 3), new ExifTag("TransferFunction", 301, 3), new ExifTag("Software", 305, 2), new ExifTag("DateTime", 306, 2), new ExifTag("Artist", 315, 2), new ExifTag("WhitePoint", 318, 5), new ExifTag("PrimaryChromaticities", 319, 5), new ExifTag("SubIFDPointer", 330, 4), new ExifTag("JPEGInterchangeFormat", 513, 4), new ExifTag("JPEGInterchangeFormatLength", IronSourceConstants.INIT_COMPLETE, 4), new ExifTag("YCbCrCoefficients", 529, 5), new ExifTag("YCbCrSubSampling", IronSourceError.ERROR_AD_UNIT_CAPPED, 3), new ExifTag("YCbCrPositioning", 531, 3), new ExifTag("ReferenceBlackWhite", 532, 5), new ExifTag("Copyright", 33432, 2), new ExifTag("ExifIFDPointer", 34665, 4), new ExifTag("GPSInfoIFDPointer", 34853, 4), new ExifTag("SensorTopBorder", 4, 4), new ExifTag("SensorLeftBorder", 5, 4), new ExifTag("SensorBottomBorder", 6, 4), new ExifTag("SensorRightBorder", 7, 4), new ExifTag("ISO", 23, 3), new ExifTag("JpgFromRaw", 46, 7), new ExifTag("Xmp", IronSourceError.ERROR_NT_LOAD_AFTER_INIT_FAILED, 1)};
        f37522Y = exifTagArr;
        ExifTag[] exifTagArr2 = {new ExifTag("ExposureTime", 33434, 5), new ExifTag("FNumber", 33437, 5), new ExifTag("ExposureProgram", 34850, 3), new ExifTag("SpectralSensitivity", 34852, 2), new ExifTag("PhotographicSensitivity", 34855, 3), new ExifTag("OECF", 34856, 7), new ExifTag("SensitivityType", 34864, 3), new ExifTag("StandardOutputSensitivity", 34865, 4), new ExifTag("RecommendedExposureIndex", 34866, 4), new ExifTag("ISOSpeed", 34867, 4), new ExifTag("ISOSpeedLatitudeyyy", 34868, 4), new ExifTag("ISOSpeedLatitudezzz", 34869, 4), new ExifTag("ExifVersion", 36864, 2), new ExifTag("DateTimeOriginal", 36867, 2), new ExifTag("DateTimeDigitized", 36868, 2), new ExifTag("OffsetTime", 36880, 2), new ExifTag("OffsetTimeOriginal", 36881, 2), new ExifTag("OffsetTimeDigitized", 36882, 2), new ExifTag("ComponentsConfiguration", 37121, 7), new ExifTag("CompressedBitsPerPixel", 37122, 5), new ExifTag("ShutterSpeedValue", 37377, 10), new ExifTag("ApertureValue", 37378, 5), new ExifTag("BrightnessValue", 37379, 10), new ExifTag("ExposureBiasValue", 37380, 10), new ExifTag("MaxApertureValue", 37381, 5), new ExifTag("SubjectDistance", 37382, 5), new ExifTag("MeteringMode", 37383, 3), new ExifTag("LightSource", 37384, 3), new ExifTag("Flash", 37385, 3), new ExifTag("FocalLength", 37386, 5), new ExifTag("SubjectArea", 37396, 3), new ExifTag("MakerNote", 37500, 7), new ExifTag("UserComment", 37510, 7), new ExifTag("SubSecTime", 37520, 2), new ExifTag("SubSecTimeOriginal", 37521, 2), new ExifTag("SubSecTimeDigitized", 37522, 2), new ExifTag("FlashpixVersion", 40960, 7), new ExifTag("ColorSpace", 40961, 3), new ExifTag("PixelXDimension", 40962, 3, 4), new ExifTag("PixelYDimension", 40963, 3, 4), new ExifTag("RelatedSoundFile", 40964, 2), new ExifTag("InteroperabilityIFDPointer", 40965, 4), new ExifTag("FlashEnergy", 41483, 5), new ExifTag("SpatialFrequencyResponse", 41484, 7), new ExifTag("FocalPlaneXResolution", 41486, 5), new ExifTag("FocalPlaneYResolution", 41487, 5), new ExifTag("FocalPlaneResolutionUnit", 41488, 3), new ExifTag("SubjectLocation", 41492, 3), new ExifTag("ExposureIndex", 41493, 5), new ExifTag("SensingMethod", 41495, 3), new ExifTag("FileSource", 41728, 7), new ExifTag("SceneType", 41729, 7), new ExifTag("CFAPattern", 41730, 7), new ExifTag("CustomRendered", 41985, 3), new ExifTag("ExposureMode", 41986, 3), new ExifTag("WhiteBalance", 41987, 3), new ExifTag("DigitalZoomRatio", 41988, 5), new ExifTag("FocalLengthIn35mmFilm", 41989, 3), new ExifTag("SceneCaptureType", 41990, 3), new ExifTag("GainControl", 41991, 3), new ExifTag("Contrast", 41992, 3), new ExifTag("Saturation", 41993, 3), new ExifTag("Sharpness", 41994, 3), new ExifTag("DeviceSettingDescription", 41995, 7), new ExifTag("SubjectDistanceRange", 41996, 3), new ExifTag("ImageUniqueID", 42016, 2), new ExifTag("CameraOwnerName", 42032, 2), new ExifTag("BodySerialNumber", 42033, 2), new ExifTag("LensSpecification", 42034, 5), new ExifTag("LensMake", 42035, 2), new ExifTag("LensModel", 42036, 2), new ExifTag("Gamma", 42240, 5), new ExifTag("DNGVersion", 50706, 1), new ExifTag("DefaultCropSize", 50720, 3, 4)};
        f37523Z = exifTagArr2;
        ExifTag[] exifTagArr3 = {new ExifTag("GPSVersionID", 0, 1), new ExifTag("GPSLatitudeRef", 1, 2), new ExifTag("GPSLatitude", 2, 5, 10), new ExifTag("GPSLongitudeRef", 3, 2), new ExifTag("GPSLongitude", 4, 5, 10), new ExifTag("GPSAltitudeRef", 5, 1), new ExifTag("GPSAltitude", 6, 5), new ExifTag("GPSTimeStamp", 7, 5), new ExifTag("GPSSatellites", 8, 2), new ExifTag("GPSStatus", 9, 2), new ExifTag("GPSMeasureMode", 10, 2), new ExifTag("GPSDOP", 11, 5), new ExifTag("GPSSpeedRef", 12, 2), new ExifTag("GPSSpeed", 13, 5), new ExifTag("GPSTrackRef", 14, 2), new ExifTag("GPSTrack", 15, 5), new ExifTag("GPSImgDirectionRef", 16, 2), new ExifTag("GPSImgDirection", 17, 5), new ExifTag("GPSMapDatum", 18, 2), new ExifTag("GPSDestLatitudeRef", 19, 2), new ExifTag("GPSDestLatitude", 20, 5), new ExifTag("GPSDestLongitudeRef", 21, 2), new ExifTag("GPSDestLongitude", 22, 5), new ExifTag("GPSDestBearingRef", 23, 2), new ExifTag("GPSDestBearing", 24, 5), new ExifTag("GPSDestDistanceRef", 25, 2), new ExifTag("GPSDestDistance", 26, 5), new ExifTag("GPSProcessingMethod", 27, 7), new ExifTag("GPSAreaInformation", 28, 7), new ExifTag("GPSDateStamp", 29, 2), new ExifTag("GPSDifferential", 30, 3), new ExifTag("GPSHPositioningError", 31, 5)};
        f37524a0 = exifTagArr3;
        ExifTag[] exifTagArr4 = {new ExifTag("InteroperabilityIndex", 1, 2)};
        f37525b0 = exifTagArr4;
        ExifTag[] exifTagArr5 = {new ExifTag("NewSubfileType", 254, 4), new ExifTag("SubfileType", 255, 4), new ExifTag("ThumbnailImageWidth", 256, 3, 4), new ExifTag("ThumbnailImageLength", 257, 3, 4), new ExifTag("BitsPerSample", 258, 3), new ExifTag("Compression", 259, 3), new ExifTag("PhotometricInterpretation", 262, 3), new ExifTag("ImageDescription", 270, 2), new ExifTag("Make", 271, 2), new ExifTag("Model", 272, 2), new ExifTag("StripOffsets", FloatWebTemplateView.FLOAT_MINI_CARD, 3, 4), new ExifTag("ThumbnailOrientation", 274, 3), new ExifTag("SamplesPerPixel", 277, 3), new ExifTag("RowsPerStrip", 278, 3, 4), new ExifTag("StripByteCounts", 279, 3, 4), new ExifTag("XResolution", 282, 5), new ExifTag("YResolution", 283, 5), new ExifTag("PlanarConfiguration", 284, 3), new ExifTag("ResolutionUnit", 296, 3), new ExifTag("TransferFunction", 301, 3), new ExifTag("Software", 305, 2), new ExifTag("DateTime", 306, 2), new ExifTag("Artist", 315, 2), new ExifTag("WhitePoint", 318, 5), new ExifTag("PrimaryChromaticities", 319, 5), new ExifTag("SubIFDPointer", 330, 4), new ExifTag("JPEGInterchangeFormat", 513, 4), new ExifTag("JPEGInterchangeFormatLength", IronSourceConstants.INIT_COMPLETE, 4), new ExifTag("YCbCrCoefficients", 529, 5), new ExifTag("YCbCrSubSampling", IronSourceError.ERROR_AD_UNIT_CAPPED, 3), new ExifTag("YCbCrPositioning", 531, 3), new ExifTag("ReferenceBlackWhite", 532, 5), new ExifTag("Copyright", 33432, 2), new ExifTag("ExifIFDPointer", 34665, 4), new ExifTag("GPSInfoIFDPointer", 34853, 4), new ExifTag("DNGVersion", 50706, 1), new ExifTag("DefaultCropSize", 50720, 3, 4)};
        f37526c0 = exifTagArr5;
        f37527d0 = new ExifTag("StripOffsets", FloatWebTemplateView.FLOAT_MINI_CARD, 3);
        ExifTag[] exifTagArr6 = {new ExifTag("ThumbnailImage", 256, 7), new ExifTag("CameraSettingsIFDPointer", 8224, 4), new ExifTag("ImageProcessingIFDPointer", 8256, 4)};
        f37528e0 = exifTagArr6;
        ExifTag[] exifTagArr7 = {new ExifTag("PreviewImageStart", 257, 4), new ExifTag("PreviewImageLength", 258, 4)};
        f37529f0 = exifTagArr7;
        ExifTag[] exifTagArr8 = {new ExifTag("AspectFrame", 4371, 3)};
        f37530g0 = exifTagArr8;
        ExifTag[] exifTagArr9 = {new ExifTag("ColorSpace", 55, 3)};
        f37531h0 = exifTagArr9;
        ExifTag[][] exifTagArr10 = {exifTagArr, exifTagArr2, exifTagArr3, exifTagArr4, exifTagArr5, exifTagArr, exifTagArr6, exifTagArr7, exifTagArr8, exifTagArr9};
        f37532i0 = exifTagArr10;
        f37533j0 = new ExifTag[]{new ExifTag("SubIFDPointer", 330, 4), new ExifTag("ExifIFDPointer", 34665, 4), new ExifTag("GPSInfoIFDPointer", 34853, 4), new ExifTag("InteroperabilityIFDPointer", 40965, 4), new ExifTag("CameraSettingsIFDPointer", 8224, 1), new ExifTag("ImageProcessingIFDPointer", 8256, 1)};
        f37534k0 = new HashMap[exifTagArr10.length];
        f37535l0 = new HashMap[exifTagArr10.length];
        f37536m0 = new HashSet(Arrays.asList("FNumber", "DigitalZoomRatio", "ExposureTime", "SubjectDistance", "GPSTimeStamp"));
        f37537n0 = new HashMap();
        Charset charsetForName = Charset.forName(C16907C.ASCII_NAME);
        f37538o0 = charsetForName;
        f37539p0 = "Exif\u0000\u0000".getBytes(charsetForName);
        f37540q0 = "http://ns.adobe.com/xap/1.0/\u0000".getBytes(charsetForName);
        Locale locale = Locale.US;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy:MM:dd HH:mm:ss", locale);
        f37517T = simpleDateFormat;
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat(Word.DATE_YYYY_MM_DD_HH_MM_SS, locale);
        f37518U = simpleDateFormat2;
        simpleDateFormat2.setTimeZone(TimeZone.getTimeZone("UTC"));
        int i3 = 0;
        while (true) {
            ExifTag[][] exifTagArr11 = f37532i0;
            if (i3 >= exifTagArr11.length) {
                HashMap map = f37537n0;
                ExifTag[] exifTagArr12 = f37533j0;
                map.put(Integer.valueOf(exifTagArr12[0].f37584a), 5);
                map.put(Integer.valueOf(exifTagArr12[1].f37584a), 1);
                map.put(Integer.valueOf(exifTagArr12[2].f37584a), 2);
                map.put(Integer.valueOf(exifTagArr12[3].f37584a), 3);
                map.put(Integer.valueOf(exifTagArr12[4].f37584a), 7);
                map.put(Integer.valueOf(exifTagArr12[5].f37584a), 8);
                f37541r0 = Pattern.compile(".*[1-9].*");
                f37542s0 = Pattern.compile("^(\\d{2}):(\\d{2}):(\\d{2})$");
                f37543t0 = Pattern.compile("^(\\d{4}):(\\d{2}):(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
                f37545u0 = Pattern.compile("^(\\d{4})-(\\d{2})-(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
                return;
            }
            f37534k0[i3] = new HashMap();
            f37535l0[i3] = new HashMap();
            for (ExifTag exifTag : exifTagArr11[i3]) {
                f37534k0[i3].put(Integer.valueOf(exifTag.f37584a), exifTag);
                f37535l0[i3].put(exifTag.f37585b, exifTag);
            }
            i3++;
        }
    }

    public ExifInterface(InputStream inputStream) {
        this(inputStream, 0);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0062  */
    public ExifInterface(InputStream inputStream, int i3) {
        ExifTag[][] exifTagArr = f37532i0;
        this.f37556f = new HashMap[exifTagArr.length];
        this.f37557g = new HashSet(exifTagArr.length);
        this.f37558h = ByteOrder.BIG_ENDIAN;
        if (inputStream == null) {
            throw new NullPointerException("inputStream cannot be null");
        }
        this.f37551a = null;
        if (i3 == 1) {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream, f37539p0.length);
            if (!m30712s(bufferedInputStream)) {
                Log.w("ExifInterface", "Given data does not follow the structure of an Exif-only data.");
                return;
            }
            this.f37555e = true;
            this.f37553c = null;
            this.f37552b = null;
            inputStream = bufferedInputStream;
        } else if (inputStream instanceof AssetManager.AssetInputStream) {
            this.f37553c = (AssetManager.AssetInputStream) inputStream;
            this.f37552b = null;
        } else if (inputStream instanceof FileInputStream) {
            FileInputStream fileInputStream = (FileInputStream) inputStream;
            if (m30680A(fileInputStream.getFD())) {
                this.f37553c = null;
                this.f37552b = fileInputStream.getFD();
            } else {
                this.f37553c = null;
                this.f37552b = null;
            }
        } else {
            this.f37553c = null;
            this.f37552b = null;
        }
        m30684E(inputStream);
    }

    public ExifInterface(String str) throws Throwable {
        ExifTag[][] exifTagArr = f37532i0;
        this.f37556f = new HashMap[exifTagArr.length];
        this.f37557g = new HashSet(exifTagArr.length);
        this.f37558h = ByteOrder.BIG_ENDIAN;
        if (str == null) {
            throw new NullPointerException("filename cannot be null");
        }
        m30711r(str);
    }

    /* JADX INFO: renamed from: A */
    private static boolean m30680A(FileDescriptor fileDescriptor) {
        try {
            ExifInterfaceUtils.Api21Impl.m30746c(fileDescriptor, 0L, OsConstants.SEEK_CUR);
            return true;
        } catch (Exception unused) {
            if (!f37544u) {
                return false;
            }
            Log.d("ExifInterface", "The file descriptor for the given input is not seekable");
            return false;
        }
    }

    /* JADX INFO: renamed from: B */
    private boolean m30681B(HashMap map) {
        ExifAttribute exifAttribute;
        int iM30736i;
        ExifAttribute exifAttribute2 = (ExifAttribute) map.get("BitsPerSample");
        if (exifAttribute2 != null) {
            int[] iArr = (int[]) exifAttribute2.m30738k(this.f37558h);
            int[] iArr2 = f37548x;
            if (Arrays.equals(iArr2, iArr)) {
                return true;
            }
            if (this.f37554d == 3 && (exifAttribute = (ExifAttribute) map.get("PhotometricInterpretation")) != null && (((iM30736i = exifAttribute.m30736i(this.f37558h)) == 1 && Arrays.equals(iArr, f37550z)) || (iM30736i == 6 && Arrays.equals(iArr, iArr2)))) {
                return true;
            }
        }
        if (!f37544u) {
            return false;
        }
        Log.d("ExifInterface", "Unsupported data type value");
        return false;
    }

    /* JADX INFO: renamed from: C */
    private boolean m30682C(HashMap map) {
        ExifAttribute exifAttribute = (ExifAttribute) map.get("ImageLength");
        ExifAttribute exifAttribute2 = (ExifAttribute) map.get("ImageWidth");
        if (exifAttribute == null || exifAttribute2 == null) {
            return false;
        }
        return exifAttribute.m30736i(this.f37558h) <= 512 && exifAttribute2.m30736i(this.f37558h) <= 512;
    }

    /* JADX INFO: renamed from: D */
    private boolean m30683D(byte[] bArr) {
        int i3 = 0;
        while (true) {
            byte[] bArr2 = f37508K;
            if (i3 >= bArr2.length) {
                int i4 = 0;
                while (true) {
                    byte[] bArr3 = f37509L;
                    if (i4 >= bArr3.length) {
                        return true;
                    }
                    if (bArr[f37508K.length + i4 + 4] != bArr3[i4]) {
                        return false;
                    }
                    i4++;
                }
            } else {
                if (bArr[i3] != bArr2[i3]) {
                    return false;
                }
                i3++;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:49:0x009f A[Catch: all -> 0x0015, TRY_LEAVE, TryCatch #0 {all -> 0x0015, blocks: (B:4:0x0004, B:6:0x0009, B:13:0x001e, B:15:0x0022, B:16:0x0030, B:18:0x0038, B:20:0x0041, B:31:0x0061, B:21:0x0045, B:23:0x004b, B:26:0x0052, B:29:0x005a, B:30:0x005e, B:32:0x006b, B:34:0x0075, B:37:0x007d, B:40:0x0085, B:43:0x008d, B:47:0x009b, B:49:0x009f), top: B:60:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:63:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: E */
    private void m30684E(InputStream inputStream) {
        boolean z2;
        if (inputStream == null) {
            throw new NullPointerException("inputstream shouldn't be null");
        }
        for (int i3 = 0; i3 < f37532i0.length; i3++) {
            try {
                try {
                    this.f37556f[i3] = new HashMap();
                } catch (Throwable th) {
                    m30697a();
                    if (f37544u) {
                        m30686G();
                    }
                    throw th;
                }
            } catch (IOException e3) {
                e = e3;
                z2 = f37544u;
                if (z2) {
                    Log.w("ExifInterface", "Invalid image: ExifInterface got an unsupported image format file(ExifInterface supports JPEG and some RAW image formats only) or a corrupted JPEG file to ExifInterface.", e);
                }
                m30697a();
                if (!z2) {
                    return;
                }
            } catch (UnsupportedOperationException e4) {
                e = e4;
                z2 = f37544u;
                if (z2) {
                    Log.w("ExifInterface", "Invalid image: ExifInterface got an unsupported image format file(ExifInterface supports JPEG and some RAW image formats only) or a corrupted JPEG file to ExifInterface.", e);
                }
                m30697a();
                if (!z2) {
                    return;
                }
            }
        }
        if (!this.f37555e) {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream, 5000);
            this.f37554d = m30701g(bufferedInputStream);
            inputStream = bufferedInputStream;
        }
        if (m30693N(this.f37554d)) {
            SeekableByteOrderedDataInputStream seekableByteOrderedDataInputStream = new SeekableByteOrderedDataInputStream(inputStream);
            if (this.f37555e) {
                m30707n(seekableByteOrderedDataInputStream);
            } else {
                int i4 = this.f37554d;
                if (i4 == 12) {
                    m30699e(seekableByteOrderedDataInputStream);
                } else if (i4 == 7) {
                    m30702h(seekableByteOrderedDataInputStream);
                } else if (i4 == 10) {
                    m30706m(seekableByteOrderedDataInputStream);
                } else {
                    m30705k(seekableByteOrderedDataInputStream);
                }
            }
            seekableByteOrderedDataInputStream.seek(this.f37566p);
            m30692M(seekableByteOrderedDataInputStream);
        } else {
            ByteOrderedDataInputStream byteOrderedDataInputStream = new ByteOrderedDataInputStream(inputStream);
            int i5 = this.f37554d;
            if (i5 == 4) {
                m30700f(byteOrderedDataInputStream, 0, 0);
            } else if (i5 == 13) {
                m30703i(byteOrderedDataInputStream);
            } else if (i5 == 9) {
                m30704j(byteOrderedDataInputStream);
            } else if (i5 == 14) {
                m30708o(byteOrderedDataInputStream);
            }
        }
        m30697a();
        if (!f37544u) {
            return;
        }
        m30686G();
    }

    /* JADX INFO: renamed from: F */
    private void m30685F(ByteOrderedDataInputStream byteOrderedDataInputStream) throws IOException {
        ByteOrder byteOrderM30687H = m30687H(byteOrderedDataInputStream);
        this.f37558h = byteOrderM30687H;
        byteOrderedDataInputStream.m30726d(byteOrderM30687H);
        int unsignedShort = byteOrderedDataInputStream.readUnsignedShort();
        int i3 = this.f37554d;
        if (i3 != 7 && i3 != 10 && unsignedShort != 42) {
            throw new IOException("Invalid start code: " + Integer.toHexString(unsignedShort));
        }
        int i4 = byteOrderedDataInputStream.readInt();
        if (i4 < 8) {
            throw new IOException("Invalid first Ifd offset: " + i4);
        }
        int i5 = i4 - 8;
        if (i5 > 0) {
            byteOrderedDataInputStream.m30727e(i5);
        }
    }

    /* JADX INFO: renamed from: G */
    private void m30686G() {
        for (int i3 = 0; i3 < this.f37556f.length; i3++) {
            Log.d("ExifInterface", "The size of tag group[" + i3 + "]: " + this.f37556f[i3].size());
            for (Map.Entry entry : this.f37556f[i3].entrySet()) {
                ExifAttribute exifAttribute = (ExifAttribute) entry.getValue();
                Log.d("ExifInterface", "tagName: " + ((String) entry.getKey()) + ", tagType: " + exifAttribute.toString() + ", tagValue: '" + exifAttribute.m30737j(this.f37558h) + "'");
            }
        }
    }

    /* JADX INFO: renamed from: H */
    private ByteOrder m30687H(ByteOrderedDataInputStream byteOrderedDataInputStream) throws IOException {
        short s2 = byteOrderedDataInputStream.readShort();
        if (s2 == 18761) {
            if (f37544u) {
                Log.d("ExifInterface", "readExifSegment: Byte Align II");
            }
            return ByteOrder.LITTLE_ENDIAN;
        }
        if (s2 == 19789) {
            if (f37544u) {
                Log.d("ExifInterface", "readExifSegment: Byte Align MM");
            }
            return ByteOrder.BIG_ENDIAN;
        }
        throw new IOException("Invalid byte order: " + Integer.toHexString(s2));
    }

    /* JADX INFO: renamed from: I */
    private void m30688I(byte[] bArr, int i3) throws IOException {
        SeekableByteOrderedDataInputStream seekableByteOrderedDataInputStream = new SeekableByteOrderedDataInputStream(bArr);
        m30685F(seekableByteOrderedDataInputStream);
        m30689J(seekableByteOrderedDataInputStream, i3);
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0291 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:104:0x0293  */
    /* JADX WARN: Code duplicated, block: B:106:0x02aa  */
    /* JADX WARN: Code duplicated, block: B:109:0x02ce  */
    /* JADX WARN: Code duplicated, block: B:111:0x0301  */
    /* JADX WARN: Code duplicated, block: B:112:0x0305  */
    /* JADX WARN: Code duplicated, block: B:115:0x0310  */
    /* JADX WARN: Code duplicated, block: B:117:0x031a  */
    /* JADX WARN: Code duplicated, block: B:126:0x0346  */
    /* JADX WARN: Code duplicated, block: B:45:0x0137  */
    /* JADX WARN: Code duplicated, block: B:48:0x013f  */
    /* JADX WARN: Code duplicated, block: B:50:0x0145  */
    /* JADX WARN: Code duplicated, block: B:52:0x014b  */
    /* JADX WARN: Code duplicated, block: B:53:0x0162  */
    /* JADX WARN: Code duplicated, block: B:56:0x0169  */
    /* JADX WARN: Code duplicated, block: B:58:0x0173  */
    /* JADX WARN: Code duplicated, block: B:59:0x0175  */
    /* JADX WARN: Code duplicated, block: B:60:0x0178  */
    /* JADX WARN: Code duplicated, block: B:62:0x017b  */
    /* JADX WARN: Code duplicated, block: B:66:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:69:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:70:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:73:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:75:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:77:0x01ff A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:78:0x0201  */
    /* JADX WARN: Code duplicated, block: B:80:0x0205  */
    /* JADX WARN: Code duplicated, block: B:85:0x0212  */
    /* JADX WARN: Code duplicated, block: B:86:0x0217  */
    /* JADX WARN: Code duplicated, block: B:87:0x021c  */
    /* JADX WARN: Code duplicated, block: B:89:0x0223  */
    /* JADX WARN: Code duplicated, block: B:90:0x023c  */
    /* JADX WARN: Code duplicated, block: B:93:0x0246  */
    /* JADX WARN: Instruction removed from duplicated block: B:104:0x0293, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:106:0x02aa, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:52:0x014b, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:69:0x01d4, please report this as an issue */
    /* JADX INFO: renamed from: J */
    private void m30689J(SeekableByteOrderedDataInputStream seekableByteOrderedDataInputStream, int i3) throws IOException {
        short s2;
        long j3;
        boolean z2;
        Integer num;
        String str;
        long j4;
        int unsignedShort;
        long jM30725c;
        String str2;
        int i4;
        int i5 = 5;
        char c3 = 0;
        this.f37557g.add(Integer.valueOf(seekableByteOrderedDataInputStream.m30724b()));
        short s3 = seekableByteOrderedDataInputStream.readShort();
        String str3 = "ExifInterface";
        if (f37544u) {
            Log.d("ExifInterface", "numberOfDirectoryEntry: " + ((int) s3));
        }
        if (s3 <= 0) {
            return;
        }
        short s4 = 0;
        while (s4 < s3) {
            int unsignedShort2 = seekableByteOrderedDataInputStream.readUnsignedShort();
            int unsignedShort3 = seekableByteOrderedDataInputStream.readUnsignedShort();
            int i6 = seekableByteOrderedDataInputStream.readInt();
            long jM30724b = ((long) seekableByteOrderedDataInputStream.m30724b()) + 4;
            ExifTag exifTag = (ExifTag) f37534k0[i3].get(Integer.valueOf(unsignedShort2));
            boolean z3 = f37544u;
            if (z3) {
                Integer numValueOf = Integer.valueOf(i3);
                Integer numValueOf2 = Integer.valueOf(unsignedShort2);
                String str4 = exifTag != null ? exifTag.f37585b : null;
                Integer numValueOf3 = Integer.valueOf(unsignedShort3);
                Integer numValueOf4 = Integer.valueOf(i6);
                Object[] objArr = new Object[i5];
                objArr[c3] = numValueOf;
                objArr[1] = numValueOf2;
                objArr[2] = str4;
                objArr[3] = numValueOf3;
                objArr[4] = numValueOf4;
                Log.d(str3, String.format("ifdType: %d, tagNumber: %d, tagName: %s, dataFormat: %d, numberOfComponents: %d", objArr));
            }
            if (exifTag != null) {
                if (unsignedShort3 > 0) {
                    int[] iArr = f37520W;
                    if (unsignedShort3 < iArr.length) {
                        if (exifTag.m30739a(unsignedShort3)) {
                            if (unsignedShort3 == 7) {
                                unsignedShort3 = exifTag.f37586c;
                            }
                            s2 = s4;
                            j3 = ((long) i6) * ((long) iArr[unsignedShort3]);
                            if (j3 < 0 || j3 > 2147483647L) {
                                if (z3) {
                                    Log.d(str3, "Skip the tag entry since the number of components is invalid: " + i6);
                                }
                                z2 = false;
                            } else {
                                z2 = true;
                            }
                        } else if (z3) {
                            Log.d(str3, "Skip the tag entry since data format (" + f37519V[unsignedShort3] + ") is unexpected for tag: " + exifTag.f37585b);
                        }
                    }
                    if (z2) {
                        if (j3 > 4) {
                            i4 = seekableByteOrderedDataInputStream.readInt();
                            if (z3) {
                                Log.d(str3, "seek to data offset: " + i4);
                            }
                            if (this.f37554d == 7) {
                                if ("MakerNote".equals(exifTag.f37585b)) {
                                    this.f37567q = i4;
                                } else if (i3 != 6 && "ThumbnailImage".equals(exifTag.f37585b)) {
                                    this.f37568r = i4;
                                    this.f37569s = i6;
                                    ExifAttribute exifAttributeM30733f = ExifAttribute.m30733f(6, this.f37558h);
                                    ExifAttribute exifAttributeM30729b = ExifAttribute.m30729b(this.f37568r, this.f37558h);
                                    ExifAttribute exifAttributeM30729b2 = ExifAttribute.m30729b(this.f37569s, this.f37558h);
                                    this.f37556f[4].put("Compression", exifAttributeM30733f);
                                    this.f37556f[4].put("JPEGInterchangeFormat", exifAttributeM30729b);
                                    this.f37556f[4].put("JPEGInterchangeFormatLength", exifAttributeM30729b2);
                                }
                            }
                            seekableByteOrderedDataInputStream.seek(i4);
                        } else {
                            jM30724b = jM30724b;
                            str3 = str3;
                        }
                        num = (Integer) f37537n0.get(Integer.valueOf(unsignedShort2));
                        if (z3) {
                            str = str3;
                            Log.d(str, "nextIfdType: " + num + " byteCount: " + j3);
                        } else {
                            str = str3;
                        }
                        if (num != null) {
                            if (unsignedShort3 != 3) {
                                if (unsignedShort3 == 4) {
                                    jM30725c = seekableByteOrderedDataInputStream.m30725c();
                                } else if (unsignedShort3 == 8) {
                                    unsignedShort = seekableByteOrderedDataInputStream.readShort();
                                } else if (unsignedShort3 != 9 || unsignedShort3 == 13) {
                                    unsignedShort = seekableByteOrderedDataInputStream.readInt();
                                } else {
                                    jM30725c = -1;
                                }
                                if (z3) {
                                    Log.d(str, String.format("Offset: %d, tagName: %s", Long.valueOf(jM30725c), exifTag.f37585b));
                                }
                                if (jM30725c > 0 || (seekableByteOrderedDataInputStream.m30723a() != -1 && jM30725c >= seekableByteOrderedDataInputStream.m30723a())) {
                                    if (z3) {
                                        str2 = "Skip jump into the IFD since its offset is invalid: " + jM30725c;
                                        if (seekableByteOrderedDataInputStream.m30723a() != -1) {
                                            str2 = str2 + " (total length: " + seekableByteOrderedDataInputStream.m30723a() + ")";
                                        }
                                        Log.d(str, str2);
                                    }
                                } else if (!this.f37557g.contains(Integer.valueOf((int) jM30725c))) {
                                    seekableByteOrderedDataInputStream.seek(jM30725c);
                                    m30689J(seekableByteOrderedDataInputStream, num.intValue());
                                } else if (z3) {
                                    Log.d(str, "Skip jump into the IFD since it has already been read: IfdType " + num + " (at " + jM30725c + ")");
                                }
                                seekableByteOrderedDataInputStream.seek(jM30724b);
                            } else {
                                unsignedShort = seekableByteOrderedDataInputStream.readUnsignedShort();
                            }
                            jM30725c = unsignedShort;
                            if (z3) {
                                Log.d(str, String.format("Offset: %d, tagName: %s", Long.valueOf(jM30725c), exifTag.f37585b));
                            }
                            if (jM30725c > 0) {
                                if (z3) {
                                    str2 = "Skip jump into the IFD since its offset is invalid: " + jM30725c;
                                    if (seekableByteOrderedDataInputStream.m30723a() != -1) {
                                        str2 = str2 + " (total length: " + seekableByteOrderedDataInputStream.m30723a() + ")";
                                    }
                                    Log.d(str, str2);
                                }
                            } else if (z3) {
                                str2 = "Skip jump into the IFD since its offset is invalid: " + jM30725c;
                                if (seekableByteOrderedDataInputStream.m30723a() != -1) {
                                    str2 = str2 + " (total length: " + seekableByteOrderedDataInputStream.m30723a() + ")";
                                }
                                Log.d(str, str2);
                            }
                            seekableByteOrderedDataInputStream.seek(jM30724b);
                        } else {
                            j4 = jM30724b;
                            int iM30724b = seekableByteOrderedDataInputStream.m30724b() + this.f37566p;
                            byte[] bArr = new byte[(int) j3];
                            seekableByteOrderedDataInputStream.readFully(bArr);
                            ExifAttribute exifAttribute = new ExifAttribute(unsignedShort3, i6, iM30724b, bArr);
                            this.f37556f[i3].put(exifTag.f37585b, exifAttribute);
                            if ("DNGVersion".equals(exifTag.f37585b)) {
                                this.f37554d = 3;
                            }
                            if (((!"Make".equals(exifTag.f37585b) || "Model".equals(exifTag.f37585b)) && exifAttribute.m30737j(this.f37558h).contains("PENTAX")) || ("Compression".equals(exifTag.f37585b) && exifAttribute.m30736i(this.f37558h) == 65535)) {
                                this.f37554d = 8;
                            }
                            if (seekableByteOrderedDataInputStream.m30724b() != j4) {
                                seekableByteOrderedDataInputStream.seek(j4);
                            }
                        }
                        s4 = (short) (s2 + 1);
                        str3 = str;
                        s3 = s3;
                        i5 = 5;
                        c3 = 0;
                    } else {
                        seekableByteOrderedDataInputStream.seek(jM30724b);
                        str = str3;
                    }
                    s4 = (short) (s2 + 1);
                    str3 = str;
                    s3 = s3;
                    i5 = 5;
                    c3 = 0;
                }
                s2 = s4;
                if (z3) {
                    Log.d(str3, "Skip the tag entry since data format is invalid: " + unsignedShort3);
                }
                z2 = false;
                j3 = 0;
                if (z2) {
                    seekableByteOrderedDataInputStream.seek(jM30724b);
                    str = str3;
                } else {
                    if (j3 > 4) {
                        i4 = seekableByteOrderedDataInputStream.readInt();
                        if (z3) {
                            Log.d(str3, "seek to data offset: " + i4);
                        }
                        if (this.f37554d == 7) {
                            if ("MakerNote".equals(exifTag.f37585b)) {
                                this.f37567q = i4;
                            } else if (i3 != 6) {
                            }
                        }
                        seekableByteOrderedDataInputStream.seek(i4);
                    } else {
                        jM30724b = jM30724b;
                        str3 = str3;
                    }
                    num = (Integer) f37537n0.get(Integer.valueOf(unsignedShort2));
                    if (z3) {
                        str = str3;
                        Log.d(str, "nextIfdType: " + num + " byteCount: " + j3);
                    } else {
                        str = str3;
                    }
                    if (num != null) {
                        if (unsignedShort3 != 3) {
                            if (unsignedShort3 == 4) {
                                jM30725c = seekableByteOrderedDataInputStream.m30725c();
                            } else if (unsignedShort3 == 8) {
                                if (unsignedShort3 != 9) {
                                }
                                unsignedShort = seekableByteOrderedDataInputStream.readInt();
                            } else {
                                unsignedShort = seekableByteOrderedDataInputStream.readShort();
                            }
                            if (z3) {
                                Log.d(str, String.format("Offset: %d, tagName: %s", Long.valueOf(jM30725c), exifTag.f37585b));
                            }
                            if (jM30725c > 0) {
                                if (z3) {
                                    str2 = "Skip jump into the IFD since its offset is invalid: " + jM30725c;
                                    if (seekableByteOrderedDataInputStream.m30723a() != -1) {
                                        str2 = str2 + " (total length: " + seekableByteOrderedDataInputStream.m30723a() + ")";
                                    }
                                    Log.d(str, str2);
                                }
                            } else if (z3) {
                                str2 = "Skip jump into the IFD since its offset is invalid: " + jM30725c;
                                if (seekableByteOrderedDataInputStream.m30723a() != -1) {
                                    str2 = str2 + " (total length: " + seekableByteOrderedDataInputStream.m30723a() + ")";
                                }
                                Log.d(str, str2);
                            }
                            seekableByteOrderedDataInputStream.seek(jM30724b);
                        } else {
                            unsignedShort = seekableByteOrderedDataInputStream.readUnsignedShort();
                        }
                        jM30725c = unsignedShort;
                        if (z3) {
                            Log.d(str, String.format("Offset: %d, tagName: %s", Long.valueOf(jM30725c), exifTag.f37585b));
                        }
                        if (jM30725c > 0) {
                            if (z3) {
                                str2 = "Skip jump into the IFD since its offset is invalid: " + jM30725c;
                                if (seekableByteOrderedDataInputStream.m30723a() != -1) {
                                    str2 = str2 + " (total length: " + seekableByteOrderedDataInputStream.m30723a() + ")";
                                }
                                Log.d(str, str2);
                            }
                        } else if (z3) {
                            str2 = "Skip jump into the IFD since its offset is invalid: " + jM30725c;
                            if (seekableByteOrderedDataInputStream.m30723a() != -1) {
                                str2 = str2 + " (total length: " + seekableByteOrderedDataInputStream.m30723a() + ")";
                            }
                            Log.d(str, str2);
                        }
                        seekableByteOrderedDataInputStream.seek(jM30724b);
                    } else {
                        j4 = jM30724b;
                        int iM30724b2 = seekableByteOrderedDataInputStream.m30724b() + this.f37566p;
                        byte[] bArr2 = new byte[(int) j3];
                        seekableByteOrderedDataInputStream.readFully(bArr2);
                        ExifAttribute exifAttribute2 = new ExifAttribute(unsignedShort3, i6, iM30724b2, bArr2);
                        this.f37556f[i3].put(exifTag.f37585b, exifAttribute2);
                        if ("DNGVersion".equals(exifTag.f37585b)) {
                            this.f37554d = 3;
                        }
                        if (!"Make".equals(exifTag.f37585b)) {
                        }
                        this.f37554d = 8;
                        if (seekableByteOrderedDataInputStream.m30724b() != j4) {
                            seekableByteOrderedDataInputStream.seek(j4);
                        }
                    }
                    s4 = (short) (s2 + 1);
                    str3 = str;
                    s3 = s3;
                    i5 = 5;
                    c3 = 0;
                }
                s4 = (short) (s2 + 1);
                str3 = str;
                s3 = s3;
                i5 = 5;
                c3 = 0;
            } else if (z3) {
                Log.d(str3, "Skip the tag entry since tag number is not defined: " + unsignedShort2);
            }
            s2 = s4;
            z2 = false;
            j3 = 0;
            if (z2) {
                seekableByteOrderedDataInputStream.seek(jM30724b);
                str = str3;
            } else {
                if (j3 > 4) {
                    i4 = seekableByteOrderedDataInputStream.readInt();
                    if (z3) {
                        Log.d(str3, "seek to data offset: " + i4);
                    }
                    if (this.f37554d == 7) {
                        if ("MakerNote".equals(exifTag.f37585b)) {
                            this.f37567q = i4;
                        } else if (i3 != 6) {
                        }
                    }
                    seekableByteOrderedDataInputStream.seek(i4);
                } else {
                    jM30724b = jM30724b;
                    str3 = str3;
                }
                num = (Integer) f37537n0.get(Integer.valueOf(unsignedShort2));
                if (z3) {
                    str = str3;
                    Log.d(str, "nextIfdType: " + num + " byteCount: " + j3);
                } else {
                    str = str3;
                }
                if (num != null) {
                    if (unsignedShort3 != 3) {
                        if (unsignedShort3 == 4) {
                            jM30725c = seekableByteOrderedDataInputStream.m30725c();
                        } else if (unsignedShort3 == 8) {
                            if (unsignedShort3 != 9) {
                            }
                            unsignedShort = seekableByteOrderedDataInputStream.readInt();
                        } else {
                            unsignedShort = seekableByteOrderedDataInputStream.readShort();
                        }
                        if (z3) {
                            Log.d(str, String.format("Offset: %d, tagName: %s", Long.valueOf(jM30725c), exifTag.f37585b));
                        }
                        if (jM30725c > 0) {
                            if (z3) {
                                str2 = "Skip jump into the IFD since its offset is invalid: " + jM30725c;
                                if (seekableByteOrderedDataInputStream.m30723a() != -1) {
                                    str2 = str2 + " (total length: " + seekableByteOrderedDataInputStream.m30723a() + ")";
                                }
                                Log.d(str, str2);
                            }
                        } else if (z3) {
                            str2 = "Skip jump into the IFD since its offset is invalid: " + jM30725c;
                            if (seekableByteOrderedDataInputStream.m30723a() != -1) {
                                str2 = str2 + " (total length: " + seekableByteOrderedDataInputStream.m30723a() + ")";
                            }
                            Log.d(str, str2);
                        }
                        seekableByteOrderedDataInputStream.seek(jM30724b);
                    } else {
                        unsignedShort = seekableByteOrderedDataInputStream.readUnsignedShort();
                    }
                    jM30725c = unsignedShort;
                    if (z3) {
                        Log.d(str, String.format("Offset: %d, tagName: %s", Long.valueOf(jM30725c), exifTag.f37585b));
                    }
                    if (jM30725c > 0) {
                        if (z3) {
                            str2 = "Skip jump into the IFD since its offset is invalid: " + jM30725c;
                            if (seekableByteOrderedDataInputStream.m30723a() != -1) {
                                str2 = str2 + " (total length: " + seekableByteOrderedDataInputStream.m30723a() + ")";
                            }
                            Log.d(str, str2);
                        }
                    } else if (z3) {
                        str2 = "Skip jump into the IFD since its offset is invalid: " + jM30725c;
                        if (seekableByteOrderedDataInputStream.m30723a() != -1) {
                            str2 = str2 + " (total length: " + seekableByteOrderedDataInputStream.m30723a() + ")";
                        }
                        Log.d(str, str2);
                    }
                    seekableByteOrderedDataInputStream.seek(jM30724b);
                } else {
                    j4 = jM30724b;
                    int iM30724b3 = seekableByteOrderedDataInputStream.m30724b() + this.f37566p;
                    byte[] bArr3 = new byte[(int) j3];
                    seekableByteOrderedDataInputStream.readFully(bArr3);
                    ExifAttribute exifAttribute3 = new ExifAttribute(unsignedShort3, i6, iM30724b3, bArr3);
                    this.f37556f[i3].put(exifTag.f37585b, exifAttribute3);
                    if ("DNGVersion".equals(exifTag.f37585b)) {
                        this.f37554d = 3;
                    }
                    if (!"Make".equals(exifTag.f37585b)) {
                    }
                    this.f37554d = 8;
                    if (seekableByteOrderedDataInputStream.m30724b() != j4) {
                        seekableByteOrderedDataInputStream.seek(j4);
                    }
                }
                s4 = (short) (s2 + 1);
                str3 = str;
                s3 = s3;
                i5 = 5;
                c3 = 0;
            }
            s4 = (short) (s2 + 1);
            str3 = str;
            s3 = s3;
            i5 = 5;
            c3 = 0;
        }
        String str5 = str3;
        int i7 = seekableByteOrderedDataInputStream.readInt();
        boolean z4 = f37544u;
        if (z4) {
            Log.d(str5, String.format("nextIfdOffset: %d", Integer.valueOf(i7)));
        }
        long j5 = i7;
        if (j5 <= 0) {
            if (z4) {
                Log.d(str5, "Stop reading file since a wrong offset may cause an infinite loop: " + i7);
                return;
            }
            return;
        }
        if (this.f37557g.contains(Integer.valueOf(i7))) {
            if (z4) {
                Log.d(str5, "Stop reading file since re-reading an IFD may cause an infinite loop: " + i7);
                return;
            }
            return;
        }
        seekableByteOrderedDataInputStream.seek(j5);
        if (this.f37556f[4].isEmpty()) {
            m30689J(seekableByteOrderedDataInputStream, 4);
        } else if (this.f37556f[5].isEmpty()) {
            m30689J(seekableByteOrderedDataInputStream, 5);
        }
    }

    /* JADX INFO: renamed from: K */
    private void m30690K(int i3, String str, String str2) {
        if (this.f37556f[i3].isEmpty() || this.f37556f[i3].get(str) == null) {
            return;
        }
        HashMap map = this.f37556f[i3];
        map.put(str2, map.get(str));
        this.f37556f[i3].remove(str);
    }

    /* JADX INFO: renamed from: L */
    private void m30691L(SeekableByteOrderedDataInputStream seekableByteOrderedDataInputStream, int i3) throws Throwable {
        ExifAttribute exifAttribute = (ExifAttribute) this.f37556f[i3].get("ImageLength");
        ExifAttribute exifAttribute2 = (ExifAttribute) this.f37556f[i3].get("ImageWidth");
        if (exifAttribute == null || exifAttribute2 == null) {
            ExifAttribute exifAttribute3 = (ExifAttribute) this.f37556f[i3].get("JPEGInterchangeFormat");
            ExifAttribute exifAttribute4 = (ExifAttribute) this.f37556f[i3].get("JPEGInterchangeFormatLength");
            if (exifAttribute3 == null || exifAttribute4 == null) {
                return;
            }
            int iM30736i = exifAttribute3.m30736i(this.f37558h);
            int iM30736i2 = exifAttribute3.m30736i(this.f37558h);
            seekableByteOrderedDataInputStream.seek(iM30736i);
            byte[] bArr = new byte[iM30736i2];
            seekableByteOrderedDataInputStream.readFully(bArr);
            m30700f(new ByteOrderedDataInputStream(bArr), iM30736i, i3);
        }
    }

    /* JADX INFO: renamed from: M */
    private void m30692M(ByteOrderedDataInputStream byteOrderedDataInputStream) throws Throwable {
        HashMap map = this.f37556f[4];
        ExifAttribute exifAttribute = (ExifAttribute) map.get("Compression");
        if (exifAttribute == null) {
            this.f37565o = 6;
            m30709p(byteOrderedDataInputStream, map);
            return;
        }
        int iM30736i = exifAttribute.m30736i(this.f37558h);
        this.f37565o = iM30736i;
        if (iM30736i != 1) {
            if (iM30736i == 6) {
                m30709p(byteOrderedDataInputStream, map);
                return;
            } else if (iM30736i != 7) {
                return;
            }
        }
        if (m30681B(map)) {
            m30710q(byteOrderedDataInputStream, map);
        }
    }

    /* JADX INFO: renamed from: N */
    private static boolean m30693N(int i3) {
        return (i3 == 4 || i3 == 9 || i3 == 13 || i3 == 14) ? false : true;
    }

    /* JADX INFO: renamed from: O */
    private void m30694O(int i3, int i4) throws Throwable {
        if (this.f37556f[i3].isEmpty() || this.f37556f[i4].isEmpty()) {
            if (f37544u) {
                Log.d("ExifInterface", "Cannot perform swap since only one image data exists");
                return;
            }
            return;
        }
        ExifAttribute exifAttribute = (ExifAttribute) this.f37556f[i3].get("ImageLength");
        ExifAttribute exifAttribute2 = (ExifAttribute) this.f37556f[i3].get("ImageWidth");
        ExifAttribute exifAttribute3 = (ExifAttribute) this.f37556f[i4].get("ImageLength");
        ExifAttribute exifAttribute4 = (ExifAttribute) this.f37556f[i4].get("ImageWidth");
        if (exifAttribute == null || exifAttribute2 == null) {
            if (f37544u) {
                Log.d("ExifInterface", "First image does not contain valid size information");
                return;
            }
            return;
        }
        if (exifAttribute3 == null || exifAttribute4 == null) {
            if (f37544u) {
                Log.d("ExifInterface", "Second image does not contain valid size information");
                return;
            }
            return;
        }
        int iM30736i = exifAttribute.m30736i(this.f37558h);
        int iM30736i2 = exifAttribute2.m30736i(this.f37558h);
        int iM30736i3 = exifAttribute3.m30736i(this.f37558h);
        int iM30736i4 = exifAttribute4.m30736i(this.f37558h);
        if (iM30736i >= iM30736i3 || iM30736i2 >= iM30736i4) {
            return;
        }
        HashMap[] mapArr = this.f37556f;
        HashMap map = mapArr[i3];
        mapArr[i3] = mapArr[i4];
        mapArr[i4] = map;
    }

    /* JADX INFO: renamed from: P */
    private void m30695P(SeekableByteOrderedDataInputStream seekableByteOrderedDataInputStream, int i3) throws Throwable {
        ExifAttribute exifAttributeM30733f;
        ExifAttribute exifAttributeM30733f2;
        ExifAttribute exifAttribute = (ExifAttribute) this.f37556f[i3].get("DefaultCropSize");
        ExifAttribute exifAttribute2 = (ExifAttribute) this.f37556f[i3].get("SensorTopBorder");
        ExifAttribute exifAttribute3 = (ExifAttribute) this.f37556f[i3].get("SensorLeftBorder");
        ExifAttribute exifAttribute4 = (ExifAttribute) this.f37556f[i3].get("SensorBottomBorder");
        ExifAttribute exifAttribute5 = (ExifAttribute) this.f37556f[i3].get("SensorRightBorder");
        if (exifAttribute == null) {
            if (exifAttribute2 == null || exifAttribute3 == null || exifAttribute4 == null || exifAttribute5 == null) {
                m30691L(seekableByteOrderedDataInputStream, i3);
                return;
            }
            int iM30736i = exifAttribute2.m30736i(this.f37558h);
            int iM30736i2 = exifAttribute4.m30736i(this.f37558h);
            int iM30736i3 = exifAttribute5.m30736i(this.f37558h);
            int iM30736i4 = exifAttribute3.m30736i(this.f37558h);
            if (iM30736i2 <= iM30736i || iM30736i3 <= iM30736i4) {
                return;
            }
            ExifAttribute exifAttributeM30733f3 = ExifAttribute.m30733f(iM30736i2 - iM30736i, this.f37558h);
            ExifAttribute exifAttributeM30733f4 = ExifAttribute.m30733f(iM30736i3 - iM30736i4, this.f37558h);
            this.f37556f[i3].put("ImageLength", exifAttributeM30733f3);
            this.f37556f[i3].put("ImageWidth", exifAttributeM30733f4);
            return;
        }
        if (exifAttribute.f37580a == 5) {
            Rational[] rationalArr = (Rational[]) exifAttribute.m30738k(this.f37558h);
            if (rationalArr == null || rationalArr.length != 2) {
                Log.w("ExifInterface", "Invalid crop size values. cropSize=" + Arrays.toString(rationalArr));
                return;
            }
            exifAttributeM30733f = ExifAttribute.m30731d(rationalArr[0], this.f37558h);
            exifAttributeM30733f2 = ExifAttribute.m30731d(rationalArr[1], this.f37558h);
        } else {
            int[] iArr = (int[]) exifAttribute.m30738k(this.f37558h);
            if (iArr == null || iArr.length != 2) {
                Log.w("ExifInterface", "Invalid crop size values. cropSize=" + Arrays.toString(iArr));
                return;
            }
            exifAttributeM30733f = ExifAttribute.m30733f(iArr[0], this.f37558h);
            exifAttributeM30733f2 = ExifAttribute.m30733f(iArr[1], this.f37558h);
        }
        this.f37556f[i3].put("ImageWidth", exifAttributeM30733f);
        this.f37556f[i3].put("ImageLength", exifAttributeM30733f2);
    }

    /* JADX INFO: renamed from: Q */
    private void m30696Q() throws Throwable {
        m30694O(0, 5);
        m30694O(0, 4);
        m30694O(5, 4);
        ExifAttribute exifAttribute = (ExifAttribute) this.f37556f[1].get("PixelXDimension");
        ExifAttribute exifAttribute2 = (ExifAttribute) this.f37556f[1].get("PixelYDimension");
        if (exifAttribute != null && exifAttribute2 != null) {
            this.f37556f[0].put("ImageWidth", exifAttribute);
            this.f37556f[0].put("ImageLength", exifAttribute2);
        }
        if (this.f37556f[4].isEmpty() && m30682C(this.f37556f[5])) {
            HashMap[] mapArr = this.f37556f;
            mapArr[4] = mapArr[5];
            mapArr[5] = new HashMap();
        }
        if (!m30682C(this.f37556f[4])) {
            Log.d("ExifInterface", "No image meets the size requirements of a thumbnail image.");
        }
        m30690K(0, "ThumbnailOrientation", "Orientation");
        m30690K(0, "ThumbnailImageLength", "ImageLength");
        m30690K(0, "ThumbnailImageWidth", "ImageWidth");
        m30690K(5, "ThumbnailOrientation", "Orientation");
        m30690K(5, "ThumbnailImageLength", "ImageLength");
        m30690K(5, "ThumbnailImageWidth", "ImageWidth");
        m30690K(4, "Orientation", "ThumbnailOrientation");
        m30690K(4, "ImageLength", "ThumbnailImageLength");
        m30690K(4, "ImageWidth", "ThumbnailImageWidth");
    }

    /* JADX INFO: renamed from: a */
    private void m30697a() {
        String strM30719b = m30719b("DateTimeOriginal");
        if (strM30719b != null && m30719b("DateTime") == null) {
            this.f37556f[0].put("DateTime", ExifAttribute.m30728a(strM30719b));
        }
        if (m30719b("ImageWidth") == null) {
            this.f37556f[0].put("ImageWidth", ExifAttribute.m30729b(0L, this.f37558h));
        }
        if (m30719b("ImageLength") == null) {
            this.f37556f[0].put("ImageLength", ExifAttribute.m30729b(0L, this.f37558h));
        }
        if (m30719b("Orientation") == null) {
            this.f37556f[0].put("Orientation", ExifAttribute.m30729b(0L, this.f37558h));
        }
        if (m30719b("LightSource") == null) {
            this.f37556f[1].put("LightSource", ExifAttribute.m30729b(0L, this.f37558h));
        }
    }

    /* JADX INFO: renamed from: d */
    private ExifAttribute m30698d(String str) {
        if (str == null) {
            throw new NullPointerException("tag shouldn't be null");
        }
        if ("ISOSpeedRatings".equals(str)) {
            if (f37544u) {
                Log.d("ExifInterface", "getExifAttribute: Replacing TAG_ISO_SPEED_RATINGS with TAG_PHOTOGRAPHIC_SENSITIVITY.");
            }
            str = "PhotographicSensitivity";
        }
        for (int i3 = 0; i3 < f37532i0.length; i3++) {
            ExifAttribute exifAttribute = (ExifAttribute) this.f37556f[i3].get(str);
            if (exifAttribute != null) {
                return exifAttribute;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    private void m30699e(final SeekableByteOrderedDataInputStream seekableByteOrderedDataInputStream) throws IOException {
        String strExtractMetadata;
        String strExtractMetadata2;
        String strExtractMetadata3;
        int i3;
        if (Build.VERSION.SDK_INT < 28) {
            throw new UnsupportedOperationException("Reading EXIF from HEIF files is supported from SDK 28 and above");
        }
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            try {
                ExifInterfaceUtils.Api23Impl.m30747a(mediaMetadataRetriever, new MediaDataSource() { // from class: androidx.exifinterface.media.ExifInterface.1

                    /* JADX INFO: renamed from: b */
                    long f37571b;

                    @Override // java.io.Closeable, java.lang.AutoCloseable
                    public void close() {
                    }

                    @Override // android.media.MediaDataSource
                    public long getSize() {
                        return -1L;
                    }

                    @Override // android.media.MediaDataSource
                    public int readAt(long j3, byte[] bArr, int i4, int i5) {
                        if (i5 == 0) {
                            return 0;
                        }
                        if (j3 < 0) {
                            return -1;
                        }
                        try {
                            long j4 = this.f37571b;
                            if (j4 != j3) {
                                if (j4 >= 0 && j3 >= j4 + ((long) seekableByteOrderedDataInputStream.available())) {
                                    return -1;
                                }
                                seekableByteOrderedDataInputStream.seek(j3);
                                this.f37571b = j3;
                            }
                            if (i5 > seekableByteOrderedDataInputStream.available()) {
                                i5 = seekableByteOrderedDataInputStream.available();
                            }
                            int i6 = seekableByteOrderedDataInputStream.read(bArr, i4, i5);
                            if (i6 >= 0) {
                                this.f37571b += (long) i6;
                                return i6;
                            }
                        } catch (IOException unused) {
                        }
                        this.f37571b = -1L;
                        return -1;
                    }
                });
                String strExtractMetadata4 = mediaMetadataRetriever.extractMetadata(33);
                String strExtractMetadata5 = mediaMetadataRetriever.extractMetadata(34);
                String strExtractMetadata6 = mediaMetadataRetriever.extractMetadata(26);
                String strExtractMetadata7 = mediaMetadataRetriever.extractMetadata(17);
                if ("yes".equals(strExtractMetadata6)) {
                    strExtractMetadata = mediaMetadataRetriever.extractMetadata(29);
                    strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(30);
                    strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(31);
                } else if ("yes".equals(strExtractMetadata7)) {
                    strExtractMetadata = mediaMetadataRetriever.extractMetadata(18);
                    strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(19);
                    strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(24);
                } else {
                    strExtractMetadata = null;
                    strExtractMetadata2 = null;
                    strExtractMetadata3 = null;
                }
                if (strExtractMetadata != null) {
                    this.f37556f[0].put("ImageWidth", ExifAttribute.m30733f(Integer.parseInt(strExtractMetadata), this.f37558h));
                }
                if (strExtractMetadata2 != null) {
                    this.f37556f[0].put("ImageLength", ExifAttribute.m30733f(Integer.parseInt(strExtractMetadata2), this.f37558h));
                }
                if (strExtractMetadata3 != null) {
                    int i4 = Integer.parseInt(strExtractMetadata3);
                    if (i4 == 90) {
                        i3 = 6;
                    } else if (i4 != 180) {
                        i3 = i4 != 270 ? 1 : 8;
                    } else {
                        i3 = 3;
                    }
                    this.f37556f[0].put("Orientation", ExifAttribute.m30733f(i3, this.f37558h));
                }
                if (strExtractMetadata4 != null && strExtractMetadata5 != null) {
                    int i5 = Integer.parseInt(strExtractMetadata4);
                    int i6 = Integer.parseInt(strExtractMetadata5);
                    if (i6 <= 6) {
                        throw new IOException("Invalid exif length");
                    }
                    seekableByteOrderedDataInputStream.seek(i5);
                    byte[] bArr = new byte[6];
                    seekableByteOrderedDataInputStream.readFully(bArr);
                    int i7 = i5 + 6;
                    int i8 = i6 - 6;
                    if (!Arrays.equals(bArr, f37539p0)) {
                        throw new IOException("Invalid identifier");
                    }
                    byte[] bArr2 = new byte[i8];
                    seekableByteOrderedDataInputStream.readFully(bArr2);
                    this.f37566p = i7;
                    m30688I(bArr2, 0);
                }
                if (f37544u) {
                    Log.d("ExifInterface", "Heif meta: " + strExtractMetadata + "x" + strExtractMetadata2 + ", rotation " + strExtractMetadata3);
                }
                mediaMetadataRetriever.release();
            } catch (RuntimeException unused) {
                throw new UnsupportedOperationException("Failed to read EXIF from HEIF file. Given stream is either malformed or unsupported.");
            }
        } catch (Throwable th) {
            mediaMetadataRetriever.release();
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:59:0x0170 A[LOOP:0: B:10:0x0037->B:59:0x0170, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:76:0x0177 A[SYNTHETIC] */
    /* JADX INFO: renamed from: f */
    private void m30700f(ByteOrderedDataInputStream byteOrderedDataInputStream, int i3, int i4) throws Throwable {
        if (f37544u) {
            Log.d("ExifInterface", "getJpegAttributes starting with: " + byteOrderedDataInputStream);
        }
        byteOrderedDataInputStream.m30726d(ByteOrder.BIG_ENDIAN);
        byte b3 = byteOrderedDataInputStream.readByte();
        byte b4 = -1;
        if (b3 != -1) {
            throw new IOException("Invalid marker: " + Integer.toHexString(b3 & 255));
        }
        if (byteOrderedDataInputStream.readByte() != -40) {
            throw new IOException("Invalid marker: " + Integer.toHexString(b3 & 255));
        }
        int i5 = 2;
        while (true) {
            byte b5 = byteOrderedDataInputStream.readByte();
            if (b5 != b4) {
                throw new IOException("Invalid marker:" + Integer.toHexString(b5 & 255));
            }
            byte b6 = byteOrderedDataInputStream.readByte();
            boolean z2 = f37544u;
            if (z2) {
                Log.d("ExifInterface", "Found JPEG segment indicator: " + Integer.toHexString(b6 & 255));
            }
            if (b6 == -39 || b6 == -38) {
                byteOrderedDataInputStream.m30726d(this.f37558h);
                return;
            }
            int unsignedShort = byteOrderedDataInputStream.readUnsignedShort();
            int i6 = unsignedShort - 2;
            int i7 = i5 + 4;
            if (z2) {
                Log.d("ExifInterface", "JPEG segment: " + Integer.toHexString(b6 & 255) + " (length: " + unsignedShort + ")");
            }
            String str = "Invalid length";
            if (i6 < 0) {
                throw new IOException("Invalid length");
            }
            if (b6 != -31) {
                if (b6 != -2) {
                    switch (b6) {
                        case -64:
                        case -63:
                        case -62:
                        case -61:
                            break;
                        default:
                            switch (b6) {
                                case -59:
                                case -58:
                                case -57:
                                    break;
                                default:
                                    switch (b6) {
                                        case -55:
                                        case -54:
                                        case -53:
                                            break;
                                        default:
                                            switch (b6) {
                                                case -51:
                                                case -50:
                                                case -49:
                                                    break;
                                                default:
                                                    str = "Invalid length";
                                                    break;
                                            }
                                            break;
                                    }
                                    break;
                            }
                            break;
                    }
                    byteOrderedDataInputStream.m30727e(1);
                    this.f37556f[i4].put(i4 != 4 ? "ImageLength" : "ThumbnailImageLength", ExifAttribute.m30729b(byteOrderedDataInputStream.readUnsignedShort(), this.f37558h));
                    this.f37556f[i4].put(i4 != 4 ? "ImageWidth" : "ThumbnailImageWidth", ExifAttribute.m30729b(byteOrderedDataInputStream.readUnsignedShort(), this.f37558h));
                    i6 = unsignedShort - 7;
                    str = "Invalid length";
                } else {
                    byte[] bArr = new byte[i6];
                    byteOrderedDataInputStream.readFully(bArr);
                    if (m30719b("UserComment") == null) {
                        this.f37556f[1].put("UserComment", ExifAttribute.m30728a(new String(bArr, f37538o0)));
                    }
                    str = "Invalid length";
                }
                if (i6 >= 0) {
                    throw new IOException(str);
                }
                byteOrderedDataInputStream.m30727e(i6);
                i5 = i7 + i6;
                b4 = -1;
            } else {
                byte[] bArr2 = new byte[i6];
                byteOrderedDataInputStream.readFully(bArr2);
                int i8 = i7 + i6;
                byte[] bArr3 = f37539p0;
                if (ExifInterfaceUtils.m30743c(bArr2, bArr3)) {
                    byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr2, bArr3.length, i6);
                    this.f37566p = i3 + i7 + bArr3.length;
                    m30688I(bArrCopyOfRange, i4);
                    m30692M(new ByteOrderedDataInputStream(bArrCopyOfRange));
                } else {
                    byte[] bArr4 = f37540q0;
                    if (ExifInterfaceUtils.m30743c(bArr2, bArr4)) {
                        int length = i7 + bArr4.length;
                        byte[] bArrCopyOfRange2 = Arrays.copyOfRange(bArr2, bArr4.length, i6);
                        if (m30719b("Xmp") == null) {
                            this.f37556f[0].put("Xmp", new ExifAttribute(1, bArrCopyOfRange2.length, length, bArrCopyOfRange2));
                            this.f37570t = true;
                        }
                    }
                    i7 = i8;
                }
                i7 = i8;
            }
            i6 = 0;
            if (i6 >= 0) {
                throw new IOException(str);
            }
            byteOrderedDataInputStream.m30727e(i6);
            i5 = i7 + i6;
            b4 = -1;
        }
    }

    /* JADX INFO: renamed from: g */
    private int m30701g(BufferedInputStream bufferedInputStream) throws IOException {
        bufferedInputStream.mark(5000);
        byte[] bArr = new byte[5000];
        bufferedInputStream.read(bArr);
        bufferedInputStream.reset();
        if (m30714v(bArr)) {
            return 4;
        }
        if (m30717y(bArr)) {
            return 9;
        }
        if (m30713u(bArr)) {
            return 12;
        }
        if (m30715w(bArr)) {
            return 7;
        }
        if (m30718z(bArr)) {
            return 10;
        }
        if (m30716x(bArr)) {
            return 13;
        }
        return m30683D(bArr) ? 14 : 0;
    }

    /* JADX INFO: renamed from: h */
    private void m30702h(SeekableByteOrderedDataInputStream seekableByteOrderedDataInputStream) throws Throwable {
        int i3;
        int i4;
        m30705k(seekableByteOrderedDataInputStream);
        ExifAttribute exifAttribute = (ExifAttribute) this.f37556f[1].get("MakerNote");
        if (exifAttribute != null) {
            SeekableByteOrderedDataInputStream seekableByteOrderedDataInputStream2 = new SeekableByteOrderedDataInputStream(exifAttribute.f37583d);
            seekableByteOrderedDataInputStream2.m30726d(this.f37558h);
            byte[] bArr = f37502E;
            byte[] bArr2 = new byte[bArr.length];
            seekableByteOrderedDataInputStream2.readFully(bArr2);
            seekableByteOrderedDataInputStream2.seek(0L);
            byte[] bArr3 = f37503F;
            byte[] bArr4 = new byte[bArr3.length];
            seekableByteOrderedDataInputStream2.readFully(bArr4);
            if (Arrays.equals(bArr2, bArr)) {
                seekableByteOrderedDataInputStream2.seek(8L);
            } else if (Arrays.equals(bArr4, bArr3)) {
                seekableByteOrderedDataInputStream2.seek(12L);
            }
            m30689J(seekableByteOrderedDataInputStream2, 6);
            ExifAttribute exifAttribute2 = (ExifAttribute) this.f37556f[7].get("PreviewImageStart");
            ExifAttribute exifAttribute3 = (ExifAttribute) this.f37556f[7].get("PreviewImageLength");
            if (exifAttribute2 != null && exifAttribute3 != null) {
                this.f37556f[5].put("JPEGInterchangeFormat", exifAttribute2);
                this.f37556f[5].put("JPEGInterchangeFormatLength", exifAttribute3);
            }
            ExifAttribute exifAttribute4 = (ExifAttribute) this.f37556f[8].get("AspectFrame");
            if (exifAttribute4 != null) {
                int[] iArr = (int[]) exifAttribute4.m30738k(this.f37558h);
                if (iArr == null || iArr.length != 4) {
                    Log.w("ExifInterface", "Invalid aspect frame values. frame=" + Arrays.toString(iArr));
                    return;
                }
                int i5 = iArr[2];
                int i6 = iArr[0];
                if (i5 <= i6 || (i3 = iArr[3]) <= (i4 = iArr[1])) {
                    return;
                }
                int i7 = (i5 - i6) + 1;
                int i8 = (i3 - i4) + 1;
                if (i7 < i8) {
                    int i9 = i7 + i8;
                    i8 = i9 - i8;
                    i7 = i9 - i8;
                }
                ExifAttribute exifAttributeM30733f = ExifAttribute.m30733f(i7, this.f37558h);
                ExifAttribute exifAttributeM30733f2 = ExifAttribute.m30733f(i8, this.f37558h);
                this.f37556f[0].put("ImageWidth", exifAttributeM30733f);
                this.f37556f[0].put("ImageLength", exifAttributeM30733f2);
            }
        }
    }

    /* JADX INFO: renamed from: i */
    private void m30703i(ByteOrderedDataInputStream byteOrderedDataInputStream) throws Throwable {
        if (f37544u) {
            Log.d("ExifInterface", "getPngAttributes starting with: " + byteOrderedDataInputStream);
        }
        byteOrderedDataInputStream.m30726d(ByteOrder.BIG_ENDIAN);
        byte[] bArr = f37504G;
        byteOrderedDataInputStream.m30727e(bArr.length);
        int length = bArr.length;
        while (true) {
            try {
                int i3 = byteOrderedDataInputStream.readInt();
                byte[] bArr2 = new byte[4];
                byteOrderedDataInputStream.readFully(bArr2);
                int i4 = length + 8;
                if (i4 == 16 && !Arrays.equals(bArr2, f37506I)) {
                    throw new IOException("Encountered invalid PNG file--IHDR chunk should appearas the first chunk");
                }
                if (Arrays.equals(bArr2, f37507J)) {
                    return;
                }
                if (Arrays.equals(bArr2, f37505H)) {
                    byte[] bArr3 = new byte[i3];
                    byteOrderedDataInputStream.readFully(bArr3);
                    int i5 = byteOrderedDataInputStream.readInt();
                    CRC32 crc32 = new CRC32();
                    crc32.update(bArr2);
                    crc32.update(bArr3);
                    if (((int) crc32.getValue()) == i5) {
                        this.f37566p = i4;
                        m30688I(bArr3, 0);
                        m30696Q();
                        m30692M(new ByteOrderedDataInputStream(bArr3));
                        return;
                    }
                    throw new IOException("Encountered invalid CRC value for PNG-EXIF chunk.\n recorded CRC value: " + i5 + ", calculated CRC value: " + crc32.getValue());
                }
                int i6 = i3 + 4;
                byteOrderedDataInputStream.m30727e(i6);
                length = i4 + i6;
            } catch (EOFException unused) {
                throw new IOException("Encountered corrupt PNG file.");
            }
        }
    }

    /* JADX INFO: renamed from: j */
    private void m30704j(ByteOrderedDataInputStream byteOrderedDataInputStream) throws Throwable {
        boolean z2 = f37544u;
        if (z2) {
            Log.d("ExifInterface", "getRafAttributes starting with: " + byteOrderedDataInputStream);
        }
        byteOrderedDataInputStream.m30727e(84);
        byte[] bArr = new byte[4];
        byte[] bArr2 = new byte[4];
        byte[] bArr3 = new byte[4];
        byteOrderedDataInputStream.readFully(bArr);
        byteOrderedDataInputStream.readFully(bArr2);
        byteOrderedDataInputStream.readFully(bArr3);
        int i3 = ByteBuffer.wrap(bArr).getInt();
        int i4 = ByteBuffer.wrap(bArr2).getInt();
        int i5 = ByteBuffer.wrap(bArr3).getInt();
        byte[] bArr4 = new byte[i4];
        byteOrderedDataInputStream.m30727e(i3 - byteOrderedDataInputStream.m30724b());
        byteOrderedDataInputStream.readFully(bArr4);
        m30700f(new ByteOrderedDataInputStream(bArr4), i3, 5);
        byteOrderedDataInputStream.m30727e(i5 - byteOrderedDataInputStream.m30724b());
        byteOrderedDataInputStream.m30726d(ByteOrder.BIG_ENDIAN);
        int i6 = byteOrderedDataInputStream.readInt();
        if (z2) {
            Log.d("ExifInterface", "numberOfDirectoryEntry: " + i6);
        }
        for (int i7 = 0; i7 < i6; i7++) {
            int unsignedShort = byteOrderedDataInputStream.readUnsignedShort();
            int unsignedShort2 = byteOrderedDataInputStream.readUnsignedShort();
            if (unsignedShort == f37527d0.f37584a) {
                short s2 = byteOrderedDataInputStream.readShort();
                short s3 = byteOrderedDataInputStream.readShort();
                ExifAttribute exifAttributeM30733f = ExifAttribute.m30733f(s2, this.f37558h);
                ExifAttribute exifAttributeM30733f2 = ExifAttribute.m30733f(s3, this.f37558h);
                this.f37556f[0].put("ImageLength", exifAttributeM30733f);
                this.f37556f[0].put("ImageWidth", exifAttributeM30733f2);
                if (f37544u) {
                    Log.d("ExifInterface", "Updated to length: " + ((int) s2) + ", width: " + ((int) s3));
                    return;
                }
                return;
            }
            byteOrderedDataInputStream.m30727e(unsignedShort2);
        }
    }

    /* JADX INFO: renamed from: k */
    private void m30705k(SeekableByteOrderedDataInputStream seekableByteOrderedDataInputStream) throws Throwable {
        ExifAttribute exifAttribute;
        m30685F(seekableByteOrderedDataInputStream);
        m30689J(seekableByteOrderedDataInputStream, 0);
        m30695P(seekableByteOrderedDataInputStream, 0);
        m30695P(seekableByteOrderedDataInputStream, 5);
        m30695P(seekableByteOrderedDataInputStream, 4);
        m30696Q();
        if (this.f37554d != 8 || (exifAttribute = (ExifAttribute) this.f37556f[1].get("MakerNote")) == null) {
            return;
        }
        SeekableByteOrderedDataInputStream seekableByteOrderedDataInputStream2 = new SeekableByteOrderedDataInputStream(exifAttribute.f37583d);
        seekableByteOrderedDataInputStream2.m30726d(this.f37558h);
        seekableByteOrderedDataInputStream2.m30727e(6);
        m30689J(seekableByteOrderedDataInputStream2, 9);
        ExifAttribute exifAttribute2 = (ExifAttribute) this.f37556f[9].get("ColorSpace");
        if (exifAttribute2 != null) {
            this.f37556f[1].put("ColorSpace", exifAttribute2);
        }
    }

    /* JADX INFO: renamed from: m */
    private void m30706m(SeekableByteOrderedDataInputStream seekableByteOrderedDataInputStream) throws Throwable {
        if (f37544u) {
            Log.d("ExifInterface", "getRw2Attributes starting with: " + seekableByteOrderedDataInputStream);
        }
        m30705k(seekableByteOrderedDataInputStream);
        ExifAttribute exifAttribute = (ExifAttribute) this.f37556f[0].get("JpgFromRaw");
        if (exifAttribute != null) {
            m30700f(new ByteOrderedDataInputStream(exifAttribute.f37583d), (int) exifAttribute.f37582c, 5);
        }
        ExifAttribute exifAttribute2 = (ExifAttribute) this.f37556f[0].get("ISO");
        ExifAttribute exifAttribute3 = (ExifAttribute) this.f37556f[1].get("PhotographicSensitivity");
        if (exifAttribute2 == null || exifAttribute3 != null) {
            return;
        }
        this.f37556f[1].put("PhotographicSensitivity", exifAttribute2);
    }

    /* JADX INFO: renamed from: n */
    private void m30707n(SeekableByteOrderedDataInputStream seekableByteOrderedDataInputStream) throws IOException {
        byte[] bArr = f37539p0;
        seekableByteOrderedDataInputStream.m30727e(bArr.length);
        byte[] bArr2 = new byte[seekableByteOrderedDataInputStream.available()];
        seekableByteOrderedDataInputStream.readFully(bArr2);
        this.f37566p = bArr.length;
        m30688I(bArr2, 0);
    }

    /* JADX INFO: renamed from: o */
    private void m30708o(ByteOrderedDataInputStream byteOrderedDataInputStream) throws Throwable {
        if (f37544u) {
            Log.d("ExifInterface", "getWebpAttributes starting with: " + byteOrderedDataInputStream);
        }
        byteOrderedDataInputStream.m30726d(ByteOrder.LITTLE_ENDIAN);
        byteOrderedDataInputStream.m30727e(f37508K.length);
        int i3 = byteOrderedDataInputStream.readInt() + 8;
        byte[] bArr = f37509L;
        byteOrderedDataInputStream.m30727e(bArr.length);
        int length = bArr.length + 8;
        while (true) {
            try {
                byte[] bArr2 = new byte[4];
                byteOrderedDataInputStream.readFully(bArr2);
                int i4 = byteOrderedDataInputStream.readInt();
                int i5 = length + 8;
                if (Arrays.equals(f37510M, bArr2)) {
                    byte[] bArr3 = new byte[i4];
                    byteOrderedDataInputStream.readFully(bArr3);
                    this.f37566p = i5;
                    m30688I(bArr3, 0);
                    m30692M(new ByteOrderedDataInputStream(bArr3));
                    return;
                }
                if (i4 % 2 == 1) {
                    i4++;
                }
                length = i5 + i4;
                if (length == i3) {
                    return;
                }
                if (length > i3) {
                    throw new IOException("Encountered WebP file with invalid chunk size");
                }
                byteOrderedDataInputStream.m30727e(i4);
            } catch (EOFException unused) {
                throw new IOException("Encountered corrupt WebP file.");
            }
        }
    }

    /* JADX INFO: renamed from: p */
    private void m30709p(ByteOrderedDataInputStream byteOrderedDataInputStream, HashMap map) throws Throwable {
        ExifAttribute exifAttribute = (ExifAttribute) map.get("JPEGInterchangeFormat");
        ExifAttribute exifAttribute2 = (ExifAttribute) map.get("JPEGInterchangeFormatLength");
        if (exifAttribute == null || exifAttribute2 == null) {
            return;
        }
        int iM30736i = exifAttribute.m30736i(this.f37558h);
        int iM30736i2 = exifAttribute2.m30736i(this.f37558h);
        if (this.f37554d == 7) {
            iM30736i += this.f37567q;
        }
        if (iM30736i > 0 && iM30736i2 > 0) {
            this.f37559i = true;
            if (this.f37551a == null && this.f37553c == null && this.f37552b == null) {
                byte[] bArr = new byte[iM30736i2];
                byteOrderedDataInputStream.m30727e(iM30736i);
                byteOrderedDataInputStream.readFully(bArr);
                this.f37564n = bArr;
            }
            this.f37562l = iM30736i;
            this.f37563m = iM30736i2;
        }
        if (f37544u) {
            Log.d("ExifInterface", "Setting thumbnail attributes with offset: " + iM30736i + ", length: " + iM30736i2);
        }
    }

    /* JADX INFO: renamed from: q */
    private void m30710q(ByteOrderedDataInputStream byteOrderedDataInputStream, HashMap map) throws IOException {
        int i3;
        ExifAttribute exifAttribute = (ExifAttribute) map.get("StripOffsets");
        ExifAttribute exifAttribute2 = (ExifAttribute) map.get("StripByteCounts");
        if (exifAttribute == null || exifAttribute2 == null) {
            return;
        }
        long[] jArrM30742b = ExifInterfaceUtils.m30742b(exifAttribute.m30738k(this.f37558h));
        long[] jArrM30742b2 = ExifInterfaceUtils.m30742b(exifAttribute2.m30738k(this.f37558h));
        if (jArrM30742b == null || jArrM30742b.length == 0) {
            Log.w("ExifInterface", "stripOffsets should not be null or have zero length.");
            return;
        }
        if (jArrM30742b2 == null || jArrM30742b2.length == 0) {
            Log.w("ExifInterface", "stripByteCounts should not be null or have zero length.");
            return;
        }
        if (jArrM30742b.length != jArrM30742b2.length) {
            Log.w("ExifInterface", "stripOffsets and stripByteCounts should have same length.");
            return;
        }
        long j3 = 0;
        for (long j4 : jArrM30742b2) {
            j3 += j4;
        }
        int i4 = (int) j3;
        byte[] bArr = new byte[i4];
        this.f37561k = true;
        this.f37560j = true;
        this.f37559i = true;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        while (i5 < jArrM30742b.length) {
            int i8 = (int) jArrM30742b[i5];
            byte[] bArr2 = bArr;
            int i9 = (int) jArrM30742b2[i5];
            if (i5 < jArrM30742b.length - 1) {
                i3 = i4;
                if (i8 + i9 != jArrM30742b[i5 + 1]) {
                    this.f37561k = false;
                }
            } else {
                i3 = i4;
            }
            int i10 = i8 - i6;
            if (i10 < 0) {
                Log.d("ExifInterface", "Invalid strip offset value");
                return;
            }
            try {
                byteOrderedDataInputStream.m30727e(i10);
                int i11 = i6 + i10;
                byte[] bArr3 = new byte[i9];
                try {
                    byteOrderedDataInputStream.readFully(bArr3);
                    i6 = i11 + i9;
                    System.arraycopy(bArr3, 0, bArr2, i7, i9);
                    i7 += i9;
                    i5++;
                    bArr = bArr2;
                    i4 = i3;
                } catch (EOFException unused) {
                    Log.d("ExifInterface", "Failed to read " + i9 + " bytes.");
                    return;
                }
            } catch (EOFException unused2) {
                Log.d("ExifInterface", "Failed to skip " + i10 + " bytes.");
                return;
            }
        }
        int i12 = i4;
        this.f37564n = bArr;
        if (this.f37561k) {
            this.f37562l = (int) jArrM30742b[0];
            this.f37563m = i12;
        }
    }

    /* JADX INFO: renamed from: r */
    private void m30711r(String str) throws Throwable {
        if (str == null) {
            throw new NullPointerException("filename cannot be null");
        }
        FileInputStream fileInputStream = null;
        this.f37553c = null;
        this.f37551a = str;
        try {
            FileInputStream fileInputStream2 = new FileInputStream(str);
            try {
                if (m30680A(fileInputStream2.getFD())) {
                    this.f37552b = fileInputStream2.getFD();
                } else {
                    this.f37552b = null;
                }
                m30684E(fileInputStream2);
                ExifInterfaceUtils.m30741a(fileInputStream2);
            } catch (Throwable th) {
                th = th;
                fileInputStream = fileInputStream2;
                ExifInterfaceUtils.m30741a(fileInputStream);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX INFO: renamed from: s */
    private static boolean m30712s(BufferedInputStream bufferedInputStream) throws IOException {
        byte[] bArr = f37539p0;
        bufferedInputStream.mark(bArr.length);
        byte[] bArr2 = new byte[bArr.length];
        bufferedInputStream.read(bArr2);
        bufferedInputStream.reset();
        int i3 = 0;
        while (true) {
            byte[] bArr3 = f37539p0;
            if (i3 >= bArr3.length) {
                return true;
            }
            if (bArr2[i3] != bArr3[i3]) {
                return false;
            }
            i3++;
        }
    }

    /* JADX INFO: renamed from: u */
    private boolean m30713u(byte[] bArr) throws Throwable {
        long j3;
        ByteOrderedDataInputStream byteOrderedDataInputStream = null;
        try {
            try {
                ByteOrderedDataInputStream byteOrderedDataInputStream2 = new ByteOrderedDataInputStream(bArr);
                try {
                    long length = byteOrderedDataInputStream2.readInt();
                    byte[] bArr2 = new byte[4];
                    byteOrderedDataInputStream2.readFully(bArr2);
                    if (!Arrays.equals(bArr2, f37499B)) {
                        byteOrderedDataInputStream2.close();
                        return false;
                    }
                    if (length == 1) {
                        length = byteOrderedDataInputStream2.readLong();
                        j3 = 16;
                        if (length < 16) {
                            byteOrderedDataInputStream2.close();
                            return false;
                        }
                    } else {
                        j3 = 8;
                    }
                    if (length > bArr.length) {
                        length = bArr.length;
                    }
                    long j4 = length - j3;
                    if (j4 < 8) {
                        byteOrderedDataInputStream2.close();
                        return false;
                    }
                    byte[] bArr3 = new byte[4];
                    boolean z2 = false;
                    boolean z3 = false;
                    for (long j5 = 0; j5 < j4 / 4; j5++) {
                        try {
                            byteOrderedDataInputStream2.readFully(bArr3);
                            if (j5 != 1) {
                                if (Arrays.equals(bArr3, f37500C)) {
                                    z2 = true;
                                } else if (Arrays.equals(bArr3, f37501D)) {
                                    z3 = true;
                                }
                                if (z2 && z3) {
                                    byteOrderedDataInputStream2.close();
                                    return true;
                                }
                            }
                        } catch (EOFException unused) {
                            byteOrderedDataInputStream2.close();
                            return false;
                        }
                    }
                    byteOrderedDataInputStream2.close();
                } catch (Exception e3) {
                    e = e3;
                    byteOrderedDataInputStream = byteOrderedDataInputStream2;
                    if (f37544u) {
                        Log.d("ExifInterface", "Exception parsing HEIF file type box.", e);
                    }
                    if (byteOrderedDataInputStream != null) {
                        byteOrderedDataInputStream.close();
                    }
                } catch (Throwable th) {
                    th = th;
                    byteOrderedDataInputStream = byteOrderedDataInputStream2;
                    if (byteOrderedDataInputStream != null) {
                        byteOrderedDataInputStream.close();
                    }
                    throw th;
                }
            } catch (Exception e4) {
                e = e4;
            }
            return false;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX INFO: renamed from: v */
    private static boolean m30714v(byte[] bArr) {
        int i3 = 0;
        while (true) {
            byte[] bArr2 = f37498A;
            if (i3 >= bArr2.length) {
                return true;
            }
            if (bArr[i3] != bArr2[i3]) {
                return false;
            }
            i3++;
        }
    }

    /* JADX INFO: renamed from: w */
    private boolean m30715w(byte[] bArr) throws Throwable {
        ByteOrderedDataInputStream byteOrderedDataInputStream = null;
        try {
            ByteOrderedDataInputStream byteOrderedDataInputStream2 = new ByteOrderedDataInputStream(bArr);
            try {
                ByteOrder byteOrderM30687H = m30687H(byteOrderedDataInputStream2);
                this.f37558h = byteOrderM30687H;
                byteOrderedDataInputStream2.m30726d(byteOrderM30687H);
                short s2 = byteOrderedDataInputStream2.readShort();
                boolean z2 = s2 == 20306 || s2 == 21330;
                byteOrderedDataInputStream2.close();
                return z2;
            } catch (Exception unused) {
                byteOrderedDataInputStream = byteOrderedDataInputStream2;
                if (byteOrderedDataInputStream != null) {
                    byteOrderedDataInputStream.close();
                }
                return false;
            } catch (Throwable th) {
                th = th;
                byteOrderedDataInputStream = byteOrderedDataInputStream2;
                if (byteOrderedDataInputStream != null) {
                    byteOrderedDataInputStream.close();
                }
                throw th;
            }
        } catch (Exception unused2) {
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX INFO: renamed from: x */
    private boolean m30716x(byte[] bArr) {
        int i3 = 0;
        while (true) {
            byte[] bArr2 = f37504G;
            if (i3 >= bArr2.length) {
                return true;
            }
            if (bArr[i3] != bArr2[i3]) {
                return false;
            }
            i3++;
        }
    }

    /* JADX INFO: renamed from: y */
    private boolean m30717y(byte[] bArr) {
        byte[] bytes = "FUJIFILMCCD-RAW".getBytes(Charset.defaultCharset());
        for (int i3 = 0; i3 < bytes.length; i3++) {
            if (bArr[i3] != bytes[i3]) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: z */
    private boolean m30718z(byte[] bArr) throws Throwable {
        ByteOrderedDataInputStream byteOrderedDataInputStream = null;
        try {
            ByteOrderedDataInputStream byteOrderedDataInputStream2 = new ByteOrderedDataInputStream(bArr);
            try {
                ByteOrder byteOrderM30687H = m30687H(byteOrderedDataInputStream2);
                this.f37558h = byteOrderM30687H;
                byteOrderedDataInputStream2.m30726d(byteOrderM30687H);
                boolean z2 = byteOrderedDataInputStream2.readShort() == 85;
                byteOrderedDataInputStream2.close();
                return z2;
            } catch (Exception unused) {
                byteOrderedDataInputStream = byteOrderedDataInputStream2;
                if (byteOrderedDataInputStream != null) {
                    byteOrderedDataInputStream.close();
                }
                return false;
            } catch (Throwable th) {
                th = th;
                byteOrderedDataInputStream = byteOrderedDataInputStream2;
                if (byteOrderedDataInputStream != null) {
                    byteOrderedDataInputStream.close();
                }
                throw th;
            }
        } catch (Exception unused2) {
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX INFO: renamed from: b */
    public String m30719b(String str) {
        if (str == null) {
            throw new NullPointerException("tag shouldn't be null");
        }
        ExifAttribute exifAttributeM30698d = m30698d(str);
        if (exifAttributeM30698d != null) {
            if (!f37536m0.contains(str)) {
                return exifAttributeM30698d.m30737j(this.f37558h);
            }
            if (str.equals("GPSTimeStamp")) {
                int i3 = exifAttributeM30698d.f37580a;
                if (i3 != 5 && i3 != 10) {
                    Log.w("ExifInterface", "GPS Timestamp format is not rational. format=" + exifAttributeM30698d.f37580a);
                    return null;
                }
                Rational[] rationalArr = (Rational[]) exifAttributeM30698d.m30738k(this.f37558h);
                if (rationalArr == null || rationalArr.length != 3) {
                    Log.w("ExifInterface", "Invalid GPS Timestamp array. array=" + Arrays.toString(rationalArr));
                    return null;
                }
                Rational rational = rationalArr[0];
                Integer numValueOf = Integer.valueOf((int) (rational.f37588a / rational.f37589b));
                Rational rational2 = rationalArr[1];
                Integer numValueOf2 = Integer.valueOf((int) (rational2.f37588a / rational2.f37589b));
                Rational rational3 = rationalArr[2];
                return String.format("%02d:%02d:%02d", numValueOf, numValueOf2, Integer.valueOf((int) (rational3.f37588a / rational3.f37589b)));
            }
            try {
                return Double.toString(exifAttributeM30698d.m30735h(this.f37558h));
            } catch (NumberFormatException unused) {
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public int m30720c(String str, int i3) {
        if (str == null) {
            throw new NullPointerException("tag shouldn't be null");
        }
        ExifAttribute exifAttributeM30698d = m30698d(str);
        if (exifAttributeM30698d == null) {
            return i3;
        }
        try {
            return exifAttributeM30698d.m30736i(this.f37558h);
        } catch (NumberFormatException unused) {
            return i3;
        }
    }

    /* JADX INFO: renamed from: l */
    public int m30721l() {
        switch (m30720c("Orientation", 1)) {
            case 3:
            case 4:
                return 180;
            case 5:
            case 8:
                return 270;
            case 6:
            case 7:
                return 90;
            default:
                return 0;
        }
    }

    /* JADX INFO: renamed from: t */
    public boolean m30722t() {
        int iM30720c = m30720c("Orientation", 1);
        return iM30720c == 2 || iM30720c == 7 || iM30720c == 4 || iM30720c == 5;
    }
}
