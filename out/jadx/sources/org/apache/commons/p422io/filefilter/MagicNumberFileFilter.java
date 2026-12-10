package org.apache.commons.p422io.filefilter;

import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.charset.Charset;
import java.nio.file.FileVisitResult;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.Arrays;
import org.apache.commons.p422io.RandomAccessFileMode;
import org.apache.commons.p422io.RandomAccessFiles;

/* JADX INFO: loaded from: classes6.dex */
public class MagicNumberFileFilter extends AbstractFileFilter implements Serializable {

    /* JADX INFO: renamed from: d */
    private final byte[] f184786d;

    /* JADX INFO: renamed from: f */
    private final long f184787f;

    @Override // org.apache.commons.p422io.filefilter.AbstractFileFilter, org.apache.commons.p422io.filefilter.IOFileFilter, org.apache.commons.p422io.file.PathFilter
    /* JADX INFO: renamed from: a */
    public FileVisitResult mo162369a(Path path, BasicFileAttributes basicFileAttributes) {
        if (path != null && Files.isRegularFile(path, new LinkOption[0]) && Files.isReadable(path)) {
            try {
                FileChannel fileChannelOpen = FileChannel.open(path, new OpenOption[0]);
                try {
                    ByteBuffer byteBufferAllocate = ByteBuffer.allocate(this.f184786d.length);
                    fileChannelOpen.position(this.f184787f);
                    int i3 = fileChannelOpen.read(byteBufferAllocate);
                    byte[] bArr = this.f184786d;
                    if (i3 != bArr.length) {
                        FileVisitResult fileVisitResult = FileVisitResult.TERMINATE;
                        fileChannelOpen.close();
                        return fileVisitResult;
                    }
                    FileVisitResult fileVisitResultM162444k = m162444k(Arrays.equals(bArr, byteBufferAllocate.array()));
                    fileChannelOpen.close();
                    return fileVisitResultM162444k;
                } catch (Throwable th) {
                    if (fileChannelOpen != null) {
                        try {
                            fileChannelOpen.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                    }
                    throw th;
                }
            } catch (IOException unused) {
            }
        }
        return FileVisitResult.TERMINATE;
    }

    @Override // org.apache.commons.p422io.filefilter.AbstractFileFilter, org.apache.commons.p422io.filefilter.IOFileFilter, java.io.FileFilter
    public boolean accept(File file) {
        if (file == null || !file.isFile() || !file.canRead()) {
            return false;
        }
        try {
            RandomAccessFile randomAccessFileM162281b = RandomAccessFileMode.READ_ONLY.m162281b(file);
            try {
                byte[] bArr = this.f184786d;
                boolean zEquals = Arrays.equals(bArr, RandomAccessFiles.m162282a(randomAccessFileM162281b, this.f184787f, bArr.length));
                if (randomAccessFileM162281b != null) {
                    randomAccessFileM162281b.close();
                }
                return zEquals;
            } catch (Throwable th) {
                if (randomAccessFileM162281b != null) {
                    try {
                        randomAccessFileM162281b.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        } catch (IOException unused) {
            return false;
        }
    }

    @Override // org.apache.commons.p422io.filefilter.AbstractFileFilter
    public String toString() {
        return super.toString() + "(" + new String(this.f184786d, Charset.defaultCharset()) + StringUtils.COMMA + this.f184787f + ")";
    }
}
