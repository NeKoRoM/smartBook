package kotlin.p400io;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import okio.Segment;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0003\u001a#\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0013\u0010\t\u001a\u00020\b*\u00020\u0000H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m150671d2 = {"Ljava/io/InputStream;", "Ljava/io/OutputStream;", "out", "", "bufferSize", "", "a", "(Ljava/io/InputStream;Ljava/io/OutputStream;I)J", "", "c", "(Ljava/io/InputStream;)[B", "kotlin-stdlib"}, m150672k = 2, m150673mv = {1, 9, 0}, m150675xi = 48)
@JvmName
public final class ByteStreamsKt {
    /* JADX INFO: renamed from: a */
    public static final long m151477a(InputStream inputStream, OutputStream out, int i3) throws IOException {
        Intrinsics.m151744j(inputStream, "<this>");
        Intrinsics.m151744j(out, "out");
        byte[] bArr = new byte[i3];
        int i4 = inputStream.read(bArr);
        long j3 = 0;
        while (i4 >= 0) {
            out.write(bArr, 0, i4);
            j3 += (long) i4;
            i4 = inputStream.read(bArr);
        }
        return j3;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ long m151478b(InputStream inputStream, OutputStream outputStream, int i3, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            i3 = Segment.SIZE;
        }
        return m151477a(inputStream, outputStream, i3);
    }

    /* JADX INFO: renamed from: c */
    public static final byte[] m151479c(InputStream inputStream) {
        Intrinsics.m151744j(inputStream, "<this>");
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(Math.max(Segment.SIZE, inputStream.available()));
        m151478b(inputStream, byteArrayOutputStream, 0, 2, null);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        Intrinsics.m151743i(byteArray, "toByteArray(...)");
        return byteArray;
    }
}
