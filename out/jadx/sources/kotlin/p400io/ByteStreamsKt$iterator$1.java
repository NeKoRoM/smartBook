package kotlin.p400io;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.collections.ByteIterator;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000&\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0011\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nR\"\u0010\t\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\"\u0010\u0017\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0007\"\u0004\b\u0015\u0010\u0016R\"\u0010\u001b\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0013\u001a\u0004\b\u0019\u0010\u0007\"\u0004\b\u001a\u0010\u0016¨\u0006\u001c"}, m150671d2 = {"kotlin/io/ByteStreamsKt$iterator$1", "Lkotlin/collections/ByteIterator;", "", "a", "()V", "", "hasNext", "()Z", "", "nextByte", "()B", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "I", "getNextByte", "()I", "setNextByte", "(I)V", "c", "Z", "getNextPrepared", "setNextPrepared", "(Z)V", "nextPrepared", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "getFinished", "setFinished", "finished", "kotlin-stdlib"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
public final class ByteStreamsKt$iterator$1 extends ByteIterator {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private int nextByte;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private boolean nextPrepared;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private boolean finished;

    /* JADX INFO: renamed from: f */
    final /* synthetic */ BufferedInputStream f175747f;

    /* JADX INFO: renamed from: a */
    private final void m151480a() throws IOException {
        if (this.nextPrepared || this.finished) {
            return;
        }
        int i3 = this.f175747f.read();
        this.nextByte = i3;
        this.nextPrepared = true;
        this.finished = i3 == -1;
    }

    @Override // java.util.Iterator
    public boolean hasNext() throws IOException {
        m151480a();
        return !this.finished;
    }

    @Override // kotlin.collections.ByteIterator
    public byte nextByte() throws IOException {
        m151480a();
        if (this.finished) {
            throw new NoSuchElementException("Input stream is over.");
        }
        byte b3 = (byte) this.nextByte;
        this.nextPrepared = false;
        return b3;
    }
}
