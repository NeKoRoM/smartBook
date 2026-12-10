package com.fasterxml.jackson.core.p195io;

import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.PsExtractor;
import java.io.IOException;
import java.io.OutputStream;
import java.io.Writer;
import okio.Utf8;

/* JADX INFO: loaded from: classes10.dex */
public final class UTF8Writer extends Writer {

    /* JADX INFO: renamed from: b */
    private final IOContext f69684b;

    /* JADX INFO: renamed from: c */
    private OutputStream f69685c;

    /* JADX INFO: renamed from: d */
    private byte[] f69686d;

    /* JADX INFO: renamed from: f */
    private final int f69687f;

    /* JADX INFO: renamed from: g */
    private int f69688g;

    /* JADX INFO: renamed from: h */
    private int f69689h;

    public UTF8Writer(IOContext iOContext, OutputStream outputStream) {
        this.f69684b = iOContext;
        this.f69685c = outputStream;
        byte[] bArrM62263j = iOContext.m62263j();
        this.f69686d = bArrM62263j;
        this.f69687f = bArrM62263j.length - 4;
        this.f69688g = 0;
    }

    /* JADX INFO: renamed from: b */
    protected static void m62335b(int i3) throws IOException {
        throw new IOException(m62336c(i3));
    }

    /* JADX INFO: renamed from: c */
    protected static String m62336c(int i3) {
        if (i3 > 1114111) {
            return "Illegal character point (0x" + Integer.toHexString(i3) + ") to output; max is 0x10FFFF as per RFC 4627";
        }
        if (i3 < 55296) {
            return "Illegal character point (0x" + Integer.toHexString(i3) + ") to output";
        }
        if (i3 <= 56319) {
            return "Unmatched first part of surrogate pair (0x" + Integer.toHexString(i3) + ")";
        }
        return "Unmatched second part of surrogate pair (0x" + Integer.toHexString(i3) + ")";
    }

    /* JADX INFO: renamed from: a */
    protected int m62337a(int i3) throws IOException {
        int i4 = this.f69689h;
        this.f69689h = 0;
        if (i3 >= 56320 && i3 <= 57343) {
            return ((i4 - 55296) << 10) + 65536 + (i3 - Utf8.LOG_SURROGATE_HEADER);
        }
        throw new IOException("Broken surrogate pair: first char 0x" + Integer.toHexString(i4) + ", second 0x" + Integer.toHexString(i3) + "; illegal combination");
    }

    @Override // java.io.Writer, java.lang.Appendable
    public Writer append(char c3) throws IOException {
        write(c3);
        return this;
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        OutputStream outputStream = this.f69685c;
        if (outputStream != null) {
            int i3 = this.f69688g;
            if (i3 > 0) {
                outputStream.write(this.f69686d, 0, i3);
                this.f69688g = 0;
            }
            OutputStream outputStream2 = this.f69685c;
            this.f69685c = null;
            byte[] bArr = this.f69686d;
            if (bArr != null) {
                this.f69686d = null;
                this.f69684b.m62273t(bArr);
            }
            outputStream2.close();
            int i4 = this.f69689h;
            this.f69689h = 0;
            if (i4 > 0) {
                m62335b(i4);
            }
        }
    }

    @Override // java.io.Writer, java.io.Flushable
    public void flush() throws IOException {
        OutputStream outputStream = this.f69685c;
        if (outputStream != null) {
            int i3 = this.f69688g;
            if (i3 > 0) {
                outputStream.write(this.f69686d, 0, i3);
                this.f69688g = 0;
            }
            this.f69685c.flush();
        }
    }

    @Override // java.io.Writer
    public void write(int i3) throws IOException {
        int i4;
        if (this.f69689h > 0) {
            i3 = m62337a(i3);
        } else if (i3 >= 55296 && i3 <= 57343) {
            if (i3 > 56319) {
                m62335b(i3);
            }
            this.f69689h = i3;
            return;
        }
        int i5 = this.f69688g;
        if (i5 >= this.f69687f) {
            this.f69685c.write(this.f69686d, 0, i5);
            this.f69688g = 0;
        }
        if (i3 < 128) {
            byte[] bArr = this.f69686d;
            int i6 = this.f69688g;
            this.f69688g = i6 + 1;
            bArr[i6] = (byte) i3;
            return;
        }
        int i7 = this.f69688g;
        if (i3 < 2048) {
            byte[] bArr2 = this.f69686d;
            int i8 = i7 + 1;
            bArr2[i7] = (byte) ((i3 >> 6) | PsExtractor.AUDIO_STREAM);
            i4 = i7 + 2;
            bArr2[i8] = (byte) ((i3 & 63) | 128);
        } else if (i3 <= 65535) {
            byte[] bArr3 = this.f69686d;
            bArr3[i7] = (byte) ((i3 >> 12) | 224);
            int i9 = i7 + 2;
            bArr3[i7 + 1] = (byte) (((i3 >> 6) & 63) | 128);
            i4 = i7 + 3;
            bArr3[i9] = (byte) ((i3 & 63) | 128);
        } else {
            if (i3 > 1114111) {
                m62335b(i3);
            }
            byte[] bArr4 = this.f69686d;
            bArr4[i7] = (byte) ((i3 >> 18) | PsExtractor.VIDEO_STREAM_MASK);
            bArr4[i7 + 1] = (byte) (((i3 >> 12) & 63) | 128);
            int i10 = i7 + 3;
            bArr4[i7 + 2] = (byte) (((i3 >> 6) & 63) | 128);
            i4 = i7 + 4;
            bArr4[i10] = (byte) ((i3 & 63) | 128);
        }
        this.f69688g = i4;
    }

    @Override // java.io.Writer
    public void write(String str) throws IOException {
        write(str, 0, str.length());
    }

    @Override // java.io.Writer
    public void write(String str, int i3, int i4) throws IOException {
        if (i4 < 2) {
            if (i4 == 1) {
                write(str.charAt(i3));
                return;
            }
            return;
        }
        if (this.f69689h > 0) {
            i4--;
            write(m62337a(str.charAt(i3)));
            i3++;
        }
        int i5 = this.f69688g;
        byte[] bArr = this.f69686d;
        int i6 = this.f69687f;
        int i7 = i4 + i3;
        while (i3 < i7) {
            if (i5 >= i6) {
                this.f69685c.write(bArr, 0, i5);
                i5 = 0;
            }
            int i8 = i3 + 1;
            char cCharAt = str.charAt(i3);
            if (cCharAt < 128) {
                int i9 = i5 + 1;
                bArr[i5] = (byte) cCharAt;
                int i10 = i7 - i8;
                int i11 = i6 - i9;
                if (i10 > i11) {
                    i10 = i11;
                }
                int i12 = i10 + i8;
                while (true) {
                    i3 = i8;
                    i5 = i9;
                    if (i3 >= i12) {
                        continue;
                    } else {
                        i8 = i3 + 1;
                        cCharAt = str.charAt(i3);
                        if (cCharAt < 128) {
                            i9 = i5 + 1;
                            bArr[i5] = (byte) cCharAt;
                        }
                    }
                }
            }
            if (cCharAt < 2048) {
                int i13 = i5 + 1;
                bArr[i5] = (byte) ((cCharAt >> 6) | PsExtractor.AUDIO_STREAM);
                i5 += 2;
                bArr[i13] = (byte) ((cCharAt & '?') | 128);
            } else if (cCharAt < 55296 || cCharAt > 57343) {
                bArr[i5] = (byte) ((cCharAt >> '\f') | 224);
                int i14 = i5 + 2;
                bArr[i5 + 1] = (byte) (((cCharAt >> 6) & 63) | 128);
                i5 += 3;
                bArr[i14] = (byte) ((cCharAt & '?') | 128);
            } else {
                if (cCharAt > 56319) {
                    this.f69688g = i5;
                    m62335b(cCharAt);
                }
                this.f69689h = cCharAt;
                if (i8 >= i7) {
                    break;
                }
                i3 = i8 + 1;
                int iM62337a = m62337a(str.charAt(i8));
                if (iM62337a > 1114111) {
                    this.f69688g = i5;
                    m62335b(iM62337a);
                }
                bArr[i5] = (byte) ((iM62337a >> 18) | PsExtractor.VIDEO_STREAM_MASK);
                bArr[i5 + 1] = (byte) (((iM62337a >> 12) & 63) | 128);
                int i15 = i5 + 3;
                bArr[i5 + 2] = (byte) (((iM62337a >> 6) & 63) | 128);
                i5 += 4;
                bArr[i15] = (byte) ((iM62337a & 63) | 128);
            }
            i3 = i8;
        }
        this.f69688g = i5;
    }

    @Override // java.io.Writer
    public void write(char[] cArr) throws IOException {
        write(cArr, 0, cArr.length);
    }

    @Override // java.io.Writer
    public void write(char[] cArr, int i3, int i4) throws IOException {
        if (i4 < 2) {
            if (i4 == 1) {
                write(cArr[i3]);
                return;
            }
            return;
        }
        if (this.f69689h > 0) {
            i4--;
            write(m62337a(cArr[i3]));
            i3++;
        }
        int i5 = this.f69688g;
        byte[] bArr = this.f69686d;
        int i6 = this.f69687f;
        int i7 = i4 + i3;
        while (i3 < i7) {
            if (i5 >= i6) {
                this.f69685c.write(bArr, 0, i5);
                i5 = 0;
            }
            int i8 = i3 + 1;
            char c3 = cArr[i3];
            if (c3 < 128) {
                int i9 = i5 + 1;
                bArr[i5] = (byte) c3;
                int i10 = i7 - i8;
                int i11 = i6 - i9;
                if (i10 > i11) {
                    i10 = i11;
                }
                int i12 = i10 + i8;
                while (true) {
                    i3 = i8;
                    i5 = i9;
                    if (i3 >= i12) {
                        continue;
                    } else {
                        i8 = i3 + 1;
                        c3 = cArr[i3];
                        if (c3 < 128) {
                            i9 = i5 + 1;
                            bArr[i5] = (byte) c3;
                        }
                    }
                }
            }
            if (c3 < 2048) {
                int i13 = i5 + 1;
                bArr[i5] = (byte) ((c3 >> 6) | PsExtractor.AUDIO_STREAM);
                i5 += 2;
                bArr[i13] = (byte) ((c3 & '?') | 128);
            } else if (c3 < 55296 || c3 > 57343) {
                bArr[i5] = (byte) ((c3 >> '\f') | 224);
                int i14 = i5 + 2;
                bArr[i5 + 1] = (byte) (((c3 >> 6) & 63) | 128);
                i5 += 3;
                bArr[i14] = (byte) ((c3 & '?') | 128);
            } else {
                if (c3 > 56319) {
                    this.f69688g = i5;
                    m62335b(c3);
                }
                this.f69689h = c3;
                if (i8 >= i7) {
                    break;
                }
                i3 = i8 + 1;
                int iM62337a = m62337a(cArr[i8]);
                if (iM62337a > 1114111) {
                    this.f69688g = i5;
                    m62335b(iM62337a);
                }
                bArr[i5] = (byte) ((iM62337a >> 18) | PsExtractor.VIDEO_STREAM_MASK);
                bArr[i5 + 1] = (byte) (((iM62337a >> 12) & 63) | 128);
                int i15 = i5 + 3;
                bArr[i5 + 2] = (byte) (((iM62337a >> 6) & 63) | 128);
                i5 += 4;
                bArr[i15] = (byte) ((iM62337a & 63) | 128);
            }
            i3 = i8;
        }
        this.f69688g = i5;
    }
}
