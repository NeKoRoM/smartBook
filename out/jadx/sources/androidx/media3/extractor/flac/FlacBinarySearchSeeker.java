package androidx.media3.extractor.flac;

import androidx.media3.extractor.AbstractC3075a;
import androidx.media3.extractor.BinarySearchSeeker;
import androidx.media3.extractor.ExtractorInput;
import androidx.media3.extractor.FlacFrameReader;
import androidx.media3.extractor.FlacStreamMetadata;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
final class FlacBinarySearchSeeker extends BinarySearchSeeker {

    /* JADX INFO: loaded from: classes14.dex */
    private static final class FlacTimestampSeeker implements BinarySearchSeeker.TimestampSeeker {

        /* JADX INFO: renamed from: a */
        private final FlacStreamMetadata f44200a;

        /* JADX INFO: renamed from: b */
        private final int f44201b;

        /* JADX INFO: renamed from: c */
        private final FlacFrameReader.SampleNumberHolder f44202c;

        private FlacTimestampSeeker(FlacStreamMetadata flacStreamMetadata, int i3) {
            this.f44200a = flacStreamMetadata;
            this.f44201b = i3;
            this.f44202c = new FlacFrameReader.SampleNumberHolder();
        }

        /* JADX INFO: renamed from: c */
        private long m37409c(ExtractorInput extractorInput) {
            while (extractorInput.getPeekPosition() < extractorInput.getLength() - 6 && !FlacFrameReader.m37267h(extractorInput, this.f44200a, this.f44201b, this.f44202c)) {
                extractorInput.advancePeekPosition(1);
            }
            if (extractorInput.getPeekPosition() < extractorInput.getLength() - 6) {
                return this.f44202c.f44031a;
            }
            extractorInput.advancePeekPosition((int) (extractorInput.getLength() - extractorInput.getPeekPosition()));
            return this.f44200a.f44044j;
        }

        @Override // androidx.media3.extractor.BinarySearchSeeker.TimestampSeeker
        /* JADX INFO: renamed from: a */
        public /* synthetic */ void mo37221a() {
            AbstractC3075a.m37350a(this);
        }

        @Override // androidx.media3.extractor.BinarySearchSeeker.TimestampSeeker
        /* JADX INFO: renamed from: b */
        public BinarySearchSeeker.TimestampSearchResult mo37222b(ExtractorInput extractorInput, long j3) {
            long position = extractorInput.getPosition();
            long jM37409c = m37409c(extractorInput);
            long peekPosition = extractorInput.getPeekPosition();
            extractorInput.advancePeekPosition(Math.max(6, this.f44200a.f44037c));
            long jM37409c2 = m37409c(extractorInput);
            long peekPosition2 = extractorInput.getPeekPosition();
            if (jM37409c > j3 || jM37409c2 <= j3) {
                return jM37409c2 <= j3 ? BinarySearchSeeker.TimestampSearchResult.m37220f(jM37409c2, peekPosition2) : BinarySearchSeeker.TimestampSearchResult.m37218d(jM37409c, position);
            }
            return BinarySearchSeeker.TimestampSearchResult.m37219e(peekPosition);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlacBinarySearchSeeker(final FlacStreamMetadata flacStreamMetadata, int i3, long j3, long j4) {
        super(new BinarySearchSeeker.SeekTimestampConverter() { // from class: androidx.media3.extractor.flac.a
            @Override // androidx.media3.extractor.BinarySearchSeeker.SeekTimestampConverter
            /* JADX INFO: renamed from: a */
            public final long mo37198a(long j5) {
                return flacStreamMetadata.m37290i(j5);
            }
        }, new FlacTimestampSeeker(flacStreamMetadata, i3), flacStreamMetadata.m37287f(), 0L, flacStreamMetadata.f44044j, j3, j4, flacStreamMetadata.m37286d(), Math.max(6, flacStreamMetadata.f44037c));
        Objects.requireNonNull(flacStreamMetadata);
    }
}
