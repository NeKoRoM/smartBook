package org.apache.commons.p422io.input;

import java.io.Closeable;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.nio.channels.SeekableByteChannel;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import org.apache.commons.p422io.Charsets;
import org.apache.commons.p422io.FileSystem;
import org.apache.commons.p422io.StandardLineSeparator;
import org.apache.commons.p422io.build.AbstractStreamBuilder;

/* JADX INFO: loaded from: classes3.dex */
public class ReversedLinesFileReader implements Closeable {

    /* JADX INFO: renamed from: l */
    private static final int f184994l = FileSystem.m162196d().m162200c();

    /* JADX INFO: renamed from: b */
    private final int f184995b;

    /* JADX INFO: renamed from: c */
    private final Charset f184996c;

    /* JADX INFO: renamed from: d */
    private final SeekableByteChannel f184997d;

    /* JADX INFO: renamed from: f */
    private final long f184998f;

    /* JADX INFO: renamed from: g */
    private final long f184999g;

    /* JADX INFO: renamed from: h */
    private final byte[][] f185000h;

    /* JADX INFO: renamed from: i */
    private final int f185001i;

    /* JADX INFO: renamed from: j */
    private final int f185002j;

    /* JADX INFO: renamed from: k */
    private FilePart f185003k;

    /* JADX INFO: loaded from: classes2.dex */
    public static class Builder extends AbstractStreamBuilder<ReversedLinesFileReader, Builder> {
        @Override // org.apache.commons.p422io.function.IOSupplier
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public ReversedLinesFileReader get() {
            return new ReversedLinesFileReader(m162315p(), m162309j(), m162311l());
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    private final class FilePart {

        /* JADX INFO: renamed from: a */
        private final long f185004a;

        /* JADX INFO: renamed from: b */
        private final byte[] f185005b;

        /* JADX INFO: renamed from: c */
        private byte[] f185006c;

        /* JADX INFO: renamed from: d */
        private int f185007d;

        private FilePart(long j3, int i3, byte[] bArr) throws IOException {
            this.f185004a = j3;
            byte[] bArr2 = new byte[(bArr != null ? bArr.length : 0) + i3];
            this.f185005b = bArr2;
            long j4 = (j3 - 1) * ((long) ReversedLinesFileReader.this.f184995b);
            if (j3 > 0) {
                ReversedLinesFileReader.this.f184997d.position(j4);
                if (ReversedLinesFileReader.this.f184997d.read(ByteBuffer.wrap(bArr2, 0, i3)) != i3) {
                    throw new IllegalStateException("Count of requested bytes and actually read bytes don't match");
                }
            }
            if (bArr != null) {
                System.arraycopy(bArr, 0, bArr2, i3, bArr.length);
            }
            this.f185007d = bArr2.length - 1;
            this.f185006c = null;
        }
    }

    public ReversedLinesFileReader(Path path, int i3, Charset charset) throws IOException {
        int i4;
        this.f184995b = i3;
        Charset charsetM162179a = Charsets.m162179a(charset);
        this.f184996c = charsetM162179a;
        if (charsetM162179a.newEncoder().maxBytesPerChar() == 1.0f || charsetM162179a == StandardCharsets.UTF_8 || charsetM162179a == Charset.forName("Shift_JIS") || charsetM162179a == Charset.forName("windows-31j") || charsetM162179a == Charset.forName("x-windows-949") || charsetM162179a == Charset.forName("gbk") || charsetM162179a == Charset.forName("x-windows-950")) {
            this.f185002j = 1;
        } else {
            if (charsetM162179a != StandardCharsets.UTF_16BE && charsetM162179a != StandardCharsets.UTF_16LE) {
                if (charsetM162179a == StandardCharsets.UTF_16) {
                    throw new UnsupportedEncodingException("For UTF-16, you need to specify the byte order (use UTF-16BE or UTF-16LE)");
                }
                throw new UnsupportedEncodingException("Encoding " + charset + " is not supported yet (feel free to submit a patch)");
            }
            this.f185002j = 2;
        }
        byte[][] bArr = {StandardLineSeparator.CRLF.m162284b(charsetM162179a), StandardLineSeparator.LF.m162284b(charsetM162179a), StandardLineSeparator.CR.m162284b(charsetM162179a)};
        this.f185000h = bArr;
        this.f185001i = bArr[0].length;
        SeekableByteChannel seekableByteChannelNewByteChannel = Files.newByteChannel(path, StandardOpenOption.READ);
        this.f184997d = seekableByteChannelNewByteChannel;
        long size = seekableByteChannelNewByteChannel.size();
        this.f184998f = size;
        long j3 = i3;
        int i5 = (int) (size % j3);
        if (i5 <= 0) {
            this.f184999g = size / j3;
            i4 = size > 0 ? i3 : i4;
            this.f185003k = new FilePart(this.f184999g, i4, null);
        }
        this.f184999g = (size / j3) + 1;
        i4 = i5;
        this.f185003k = new FilePart(this.f184999g, i4, null);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f184997d.close();
    }
}
