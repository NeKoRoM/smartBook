package com.google.android.exoplayer2.extractor.flac;

import com.google.android.exoplayer2.extractor.AbstractC9864a;
import com.google.android.exoplayer2.extractor.BinarySearchSeeker;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.FlacFrameReader;
import com.google.android.exoplayer2.extractor.FlacStreamMetadata;
import java.util.Objects;

/* JADX INFO: loaded from: classes11.dex */
@Deprecated
final class FlacBinarySearchSeeker extends BinarySearchSeeker {

    /* JADX INFO: loaded from: classes14.dex */
    private static final class FlacTimestampSeeker implements BinarySearchSeeker.TimestampSeeker {

        /* JADX INFO: renamed from: a */
        private final FlacStreamMetadata f75421a;

        /* JADX INFO: renamed from: b */
        private final int f75422b;

        /* JADX INFO: renamed from: c */
        private final FlacFrameReader.SampleNumberHolder f75423c;

        private FlacTimestampSeeker(FlacStreamMetadata flacStreamMetadata, int i3) {
            this.f75421a = flacStreamMetadata;
            this.f75422b = i3;
            this.f75423c = new FlacFrameReader.SampleNumberHolder();
        }

        /* JADX INFO: renamed from: c */
        private long m69461c(ExtractorInput extractorInput) {
            while (extractorInput.getPeekPosition() < extractorInput.getLength() - 6 && !FlacFrameReader.m69350h(extractorInput, this.f75421a, this.f75422b, this.f75423c)) {
                extractorInput.advancePeekPosition(1);
            }
            if (extractorInput.getPeekPosition() < extractorInput.getLength() - 6) {
                return this.f75423c.f75288a;
            }
            extractorInput.advancePeekPosition((int) (extractorInput.getLength() - extractorInput.getPeekPosition()));
            return this.f75421a.f75301j;
        }

        @Override // com.google.android.exoplayer2.extractor.BinarySearchSeeker.TimestampSeeker
        /* JADX INFO: renamed from: a */
        public /* synthetic */ void mo69302a() {
            AbstractC9864a.m69401a(this);
        }

        @Override // com.google.android.exoplayer2.extractor.BinarySearchSeeker.TimestampSeeker
        /* JADX INFO: renamed from: b */
        public BinarySearchSeeker.TimestampSearchResult mo69303b(ExtractorInput extractorInput, long j3) {
            long position = extractorInput.getPosition();
            long jM69461c = m69461c(extractorInput);
            long peekPosition = extractorInput.getPeekPosition();
            extractorInput.advancePeekPosition(Math.max(6, this.f75421a.f75294c));
            long jM69461c2 = m69461c(extractorInput);
            long peekPosition2 = extractorInput.getPeekPosition();
            if (jM69461c > j3 || jM69461c2 <= j3) {
                return jM69461c2 <= j3 ? BinarySearchSeeker.TimestampSearchResult.m69301f(jM69461c2, peekPosition2) : BinarySearchSeeker.TimestampSearchResult.m69299d(jM69461c, position);
            }
            return BinarySearchSeeker.TimestampSearchResult.m69300e(peekPosition);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlacBinarySearchSeeker(final FlacStreamMetadata flacStreamMetadata, int i3, long j3, long j4) {
        super(new BinarySearchSeeker.SeekTimestampConverter() { // from class: com.google.android.exoplayer2.extractor.flac.a
            @Override // com.google.android.exoplayer2.extractor.BinarySearchSeeker.SeekTimestampConverter
            /* JADX INFO: renamed from: a */
            public final long mo69279a(long j5) {
                return flacStreamMetadata.m69373i(j5);
            }
        }, new FlacTimestampSeeker(flacStreamMetadata, i3), flacStreamMetadata.m69370f(), 0L, flacStreamMetadata.f75301j, j3, j4, flacStreamMetadata.m69369d(), Math.max(6, flacStreamMetadata.f75294c));
        Objects.requireNonNull(flacStreamMetadata);
    }
}
