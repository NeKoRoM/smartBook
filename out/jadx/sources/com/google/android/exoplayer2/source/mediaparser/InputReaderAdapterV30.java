package com.google.android.exoplayer2.source.mediaparser;

import android.annotation.SuppressLint;
import android.media.MediaParser;
import androidx.annotation.RequiresApi;
import com.google.android.exoplayer2.upstream.DataReader;
import com.google.android.exoplayer2.util.Util;

/* JADX INFO: loaded from: classes4.dex */
@RequiresApi
@SuppressLint({"Override"})
@Deprecated
public final class InputReaderAdapterV30 implements MediaParser.SeekableInputReader {

    /* JADX INFO: renamed from: a */
    private DataReader f78184a;

    /* JADX INFO: renamed from: b */
    private long f78185b;

    /* JADX INFO: renamed from: c */
    private long f78186c;

    /* JADX INFO: renamed from: d */
    private long f78187d;

    /* JADX INFO: renamed from: a */
    public long m71775a() {
        long j3 = this.f78187d;
        this.f78187d = -1L;
        return j3;
    }

    /* JADX INFO: renamed from: b */
    public void m71776b(long j3) {
        this.f78186c = j3;
    }

    /* JADX INFO: renamed from: c */
    public void m71777c(DataReader dataReader, long j3) {
        this.f78184a = dataReader;
        this.f78185b = j3;
        this.f78187d = -1L;
    }

    @Override // android.media.MediaParser.InputReader
    public long getLength() {
        return this.f78185b;
    }

    @Override // android.media.MediaParser.InputReader
    public long getPosition() {
        return this.f78186c;
    }

    @Override // android.media.MediaParser.InputReader
    public int read(byte[] bArr, int i3, int i4) {
        int i5 = ((DataReader) Util.m74036j(this.f78184a)).read(bArr, i3, i4);
        this.f78186c += (long) i5;
        return i5;
    }

    @Override // android.media.MediaParser.SeekableInputReader
    public void seekToPosition(long j3) {
        this.f78187d = j3;
    }
}
