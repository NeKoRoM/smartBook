package com.google.android.exoplayer2.source;

import android.net.Uri;
import com.google.android.exoplayer2.extractor.DefaultExtractorInput;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.ExtractorsFactory;
import com.google.android.exoplayer2.extractor.PositionHolder;
import com.google.android.exoplayer2.extractor.mp3.Mp3Extractor;
import com.google.android.exoplayer2.upstream.DataReader;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import java.io.EOFException;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
@Deprecated
public final class BundledExtractorsAdapter implements ProgressiveMediaExtractor {

    /* JADX INFO: renamed from: a */
    private final ExtractorsFactory f76886a;

    /* JADX INFO: renamed from: b */
    private Extractor f76887b;

    /* JADX INFO: renamed from: c */
    private ExtractorInput f76888c;

    public BundledExtractorsAdapter(ExtractorsFactory extractorsFactory) {
        this.f76886a = extractorsFactory;
    }

    @Override // com.google.android.exoplayer2.source.ProgressiveMediaExtractor
    /* JADX INFO: renamed from: a */
    public long mo70668a() {
        ExtractorInput extractorInput = this.f76888c;
        if (extractorInput != null) {
            return extractorInput.getPosition();
        }
        return -1L;
    }

    @Override // com.google.android.exoplayer2.source.ProgressiveMediaExtractor
    /* JADX INFO: renamed from: b */
    public void mo70669b() {
        Extractor extractor = this.f76887b;
        if (extractor instanceof Mp3Extractor) {
            ((Mp3Extractor) extractor).m69603i();
        }
    }

    @Override // com.google.android.exoplayer2.source.ProgressiveMediaExtractor
    /* JADX INFO: renamed from: c */
    public int mo70670c(PositionHolder positionHolder) {
        return ((Extractor) Assertions.m73586e(this.f76887b)).mo69337e((ExtractorInput) Assertions.m73586e(this.f76888c), positionHolder);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0048  */
    @Override // com.google.android.exoplayer2.source.ProgressiveMediaExtractor
    /* JADX INFO: renamed from: d */
    public void mo70671d(DataReader dataReader, Uri uri, Map map, long j3, long j4, ExtractorOutput extractorOutput) throws UnrecognizedInputFormatException {
        DefaultExtractorInput defaultExtractorInput = new DefaultExtractorInput(dataReader, j3, j4);
        this.f76888c = defaultExtractorInput;
        if (this.f76887b != null) {
            return;
        }
        Extractor[] extractorArrMo69324a = this.f76886a.mo69324a(uri, map);
        if (extractorArrMo69324a.length == 1) {
            this.f76887b = extractorArrMo69324a[0];
        } else {
            for (Extractor extractor : extractorArrMo69324a) {
                try {
                    if (extractor.mo69336d(defaultExtractorInput)) {
                        this.f76887b = extractor;
                        Assertions.m73588g(true);
                        defaultExtractorInput.resetPeekPosition();
                        break;
                    } else {
                        boolean z2 = this.f76887b != null || defaultExtractorInput.getPosition() == j3;
                        Assertions.m73588g(z2);
                        defaultExtractorInput.resetPeekPosition();
                    }
                } catch (EOFException unused) {
                    if (this.f76887b != null || defaultExtractorInput.getPosition() == j3) {
                    }
                } catch (Throwable th) {
                    Assertions.m73588g(this.f76887b != null || defaultExtractorInput.getPosition() == j3);
                    defaultExtractorInput.resetPeekPosition();
                    throw th;
                }
                Assertions.m73588g(z2);
                defaultExtractorInput.resetPeekPosition();
            }
            if (this.f76887b == null) {
                throw new UnrecognizedInputFormatException("None of the available extractors (" + Util.m73981M(extractorArrMo69324a) + ") could read the stream.", (Uri) Assertions.m73586e(uri));
            }
        }
        this.f76887b.mo69335c(extractorOutput);
    }

    @Override // com.google.android.exoplayer2.source.ProgressiveMediaExtractor
    public void release() {
        Extractor extractor = this.f76887b;
        if (extractor != null) {
            extractor.release();
            this.f76887b = null;
        }
        this.f76888c = null;
    }

    @Override // com.google.android.exoplayer2.source.ProgressiveMediaExtractor
    public void seek(long j3, long j4) {
        ((Extractor) Assertions.m73586e(this.f76887b)).seek(j3, j4);
    }
}
