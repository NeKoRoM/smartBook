package androidx.media3.exoplayer.source.mediaparser;

import android.annotation.SuppressLint;
import android.media.MediaParser;
import androidx.annotation.RequiresApi;
import androidx.media3.common.DataReader;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;

/* JADX INFO: loaded from: classes8.dex */
@RequiresApi
@SuppressLint({"Override"})
@UnstableApi
public final class InputReaderAdapterV30 implements MediaParser.SeekableInputReader {

    /* JADX INFO: renamed from: a */
    private DataReader f43077a;

    /* JADX INFO: renamed from: b */
    private long f43078b;

    /* JADX INFO: renamed from: c */
    private long f43079c;

    /* JADX INFO: renamed from: d */
    private long f43080d;

    /* JADX INFO: renamed from: a */
    public long m36369a() {
        long j3 = this.f43080d;
        this.f43080d = -1L;
        return j3;
    }

    /* JADX INFO: renamed from: b */
    public void m36370b(long j3) {
        this.f43079c = j3;
    }

    /* JADX INFO: renamed from: c */
    public void m36371c(DataReader dataReader, long j3) {
        this.f43077a = dataReader;
        this.f43078b = j3;
        this.f43080d = -1L;
    }

    @Override // android.media.MediaParser.InputReader
    public long getLength() {
        return this.f43078b;
    }

    @Override // android.media.MediaParser.InputReader
    public long getPosition() {
        return this.f43079c;
    }

    @Override // android.media.MediaParser.InputReader
    public int read(byte[] bArr, int i3, int i4) {
        int i5 = ((DataReader) Util.m32999i(this.f43077a)).read(bArr, i3, i4);
        this.f43079c += (long) i5;
        return i5;
    }

    @Override // android.media.MediaParser.SeekableInputReader
    public void seekToPosition(long j3) {
        this.f43080d = j3;
    }
}
