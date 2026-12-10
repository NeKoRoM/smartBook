package com.google.android.exoplayer2.text;

import com.google.android.exoplayer2.util.Assertions;
import com.google.common.collect.ImmutableList;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
@Deprecated
public final class ExoplayerCuesDecoder implements SubtitleDecoder {

    /* JADX INFO: renamed from: a */
    private final CueDecoder f78807a = new CueDecoder();

    /* JADX INFO: renamed from: b */
    private final SubtitleInputBuffer f78808b = new SubtitleInputBuffer();

    /* JADX INFO: renamed from: c */
    private final Deque f78809c = new ArrayDeque();

    /* JADX INFO: renamed from: d */
    private int f78810d;

    /* JADX INFO: renamed from: e */
    private boolean f78811e;

    /* JADX INFO: loaded from: classes8.dex */
    private static final class SingleEventSubtitle implements Subtitle {

        /* JADX INFO: renamed from: b */
        private final long f78813b;

        /* JADX INFO: renamed from: c */
        private final ImmutableList f78814c;

        public SingleEventSubtitle(long j3, ImmutableList immutableList) {
            this.f78813b = j3;
            this.f78814c = immutableList;
        }

        @Override // com.google.android.exoplayer2.text.Subtitle
        public List getCues(long j3) {
            return j3 >= this.f78813b ? this.f78814c : ImmutableList.m80208z();
        }

        @Override // com.google.android.exoplayer2.text.Subtitle
        public long getEventTime(int i3) {
            Assertions.m73582a(i3 == 0);
            return this.f78813b;
        }

        @Override // com.google.android.exoplayer2.text.Subtitle
        public int getEventTimeCount() {
            return 1;
        }

        @Override // com.google.android.exoplayer2.text.Subtitle
        public int getNextEventTimeIndex(long j3) {
            return this.f78813b > j3 ? 0 : -1;
        }
    }

    public ExoplayerCuesDecoder() {
        for (int i3 = 0; i3 < 2; i3++) {
            this.f78809c.addFirst(new SubtitleOutputBuffer() { // from class: com.google.android.exoplayer2.text.ExoplayerCuesDecoder.1
                @Override // com.google.android.exoplayer2.decoder.DecoderOutputBuffer
                /* JADX INFO: renamed from: m */
                public void mo69066m() {
                    ExoplayerCuesDecoder.this.m72234e(this);
                }
            });
        }
        this.f78810d = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public void m72234e(SubtitleOutputBuffer subtitleOutputBuffer) {
        Assertions.m73588g(this.f78809c.size() < 2);
        Assertions.m73582a(!this.f78809c.contains(subtitleOutputBuffer));
        subtitleOutputBuffer.mo69043b();
        this.f78809c.addFirst(subtitleOutputBuffer);
    }

    @Override // com.google.android.exoplayer2.decoder.Decoder
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public SubtitleInputBuffer dequeueInputBuffer() {
        Assertions.m73588g(!this.f78811e);
        if (this.f78810d != 0) {
            return null;
        }
        this.f78810d = 1;
        return this.f78808b;
    }

    @Override // com.google.android.exoplayer2.decoder.Decoder
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public SubtitleOutputBuffer dequeueOutputBuffer() {
        Assertions.m73588g(!this.f78811e);
        if (this.f78810d != 2 || this.f78809c.isEmpty()) {
            return null;
        }
        SubtitleOutputBuffer subtitleOutputBuffer = (SubtitleOutputBuffer) this.f78809c.removeFirst();
        if (this.f78808b.m69048h()) {
            subtitleOutputBuffer.m69042a(4);
        } else {
            SubtitleInputBuffer subtitleInputBuffer = this.f78808b;
            subtitleOutputBuffer.m72250n(this.f78808b.f75034h, new SingleEventSubtitle(subtitleInputBuffer.f75034h, this.f78807a.m72228a(((ByteBuffer) Assertions.m73586e(subtitleInputBuffer.f75032f)).array())), 0L);
        }
        this.f78808b.mo69043b();
        this.f78810d = 0;
        return subtitleOutputBuffer;
    }

    @Override // com.google.android.exoplayer2.decoder.Decoder
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public void queueInputBuffer(SubtitleInputBuffer subtitleInputBuffer) {
        Assertions.m73588g(!this.f78811e);
        Assertions.m73588g(this.f78810d == 1);
        Assertions.m73582a(this.f78808b == subtitleInputBuffer);
        this.f78810d = 2;
    }

    @Override // com.google.android.exoplayer2.decoder.Decoder
    public void flush() {
        Assertions.m73588g(!this.f78811e);
        this.f78808b.mo69043b();
        this.f78810d = 0;
    }

    @Override // com.google.android.exoplayer2.decoder.Decoder
    public String getName() {
        return "ExoplayerCuesDecoder";
    }

    @Override // com.google.android.exoplayer2.decoder.Decoder
    public void release() {
        this.f78811e = true;
    }

    @Override // com.google.android.exoplayer2.text.SubtitleDecoder
    public void setPositionUs(long j3) {
    }
}
