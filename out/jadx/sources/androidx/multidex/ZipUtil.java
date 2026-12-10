package androidx.multidex;

import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.zip.CRC32;
import java.util.zip.ZipException;
import okhttp3.internal.http2.Http2;

/* JADX INFO: loaded from: classes3.dex */
final class ZipUtil {

    static class CentralDirectory {

        /* JADX INFO: renamed from: a */
        long f45634a;

        /* JADX INFO: renamed from: b */
        long f45635b;

        CentralDirectory() {
        }
    }

    /* JADX INFO: renamed from: a */
    static long m38496a(RandomAccessFile randomAccessFile, CentralDirectory centralDirectory) throws IOException {
        CRC32 crc32 = new CRC32();
        long j3 = centralDirectory.f45635b;
        randomAccessFile.seek(centralDirectory.f45634a);
        int iMin = (int) Math.min(16384L, j3);
        byte[] bArr = new byte[Http2.INITIAL_MAX_FRAME_SIZE];
        int i3 = randomAccessFile.read(bArr, 0, iMin);
        while (i3 != -1) {
            crc32.update(bArr, 0, i3);
            j3 -= (long) i3;
            if (j3 == 0) {
                break;
            }
            i3 = randomAccessFile.read(bArr, 0, (int) Math.min(16384L, j3));
        }
        return crc32.getValue();
    }

    /* JADX INFO: renamed from: b */
    static CentralDirectory m38497b(RandomAccessFile randomAccessFile) throws IOException {
        long length = randomAccessFile.length();
        long j3 = length - 22;
        if (j3 < 0) {
            throw new ZipException("File too short to be a zip file: " + randomAccessFile.length());
        }
        long j4 = length - 65558;
        long j5 = j4 >= 0 ? j4 : 0L;
        int iReverseBytes = Integer.reverseBytes(101010256);
        do {
            randomAccessFile.seek(j3);
            if (randomAccessFile.readInt() == iReverseBytes) {
                randomAccessFile.skipBytes(2);
                randomAccessFile.skipBytes(2);
                randomAccessFile.skipBytes(2);
                randomAccessFile.skipBytes(2);
                CentralDirectory centralDirectory = new CentralDirectory();
                centralDirectory.f45635b = ((long) Integer.reverseBytes(randomAccessFile.readInt())) & 4294967295L;
                centralDirectory.f45634a = ((long) Integer.reverseBytes(randomAccessFile.readInt())) & 4294967295L;
                return centralDirectory;
            }
            j3--;
        } while (j3 >= j5);
        throw new ZipException("End Of Central Directory signature not found");
    }

    /* JADX INFO: renamed from: c */
    static long m38498c(File file) throws IOException {
        RandomAccessFile randomAccessFile = new RandomAccessFile(file, "r");
        try {
            return m38496a(randomAccessFile, m38497b(randomAccessFile));
        } finally {
            randomAccessFile.close();
        }
    }
}
