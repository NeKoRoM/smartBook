package com.google.android.exoplayer2.extractor.jpeg;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.PositionHolder;
import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.extractor.mp4.Mp4Extractor;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.mp4.MotionPhotoMetadata;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: loaded from: classes14.dex */
@Deprecated
public final class JpegExtractor implements Extractor {

    /* JADX INFO: renamed from: b */
    private ExtractorOutput f75472b;

    /* JADX INFO: renamed from: c */
    private int f75473c;

    /* JADX INFO: renamed from: d */
    private int f75474d;

    /* JADX INFO: renamed from: e */
    private int f75475e;

    /* JADX INFO: renamed from: g */
    private MotionPhotoMetadata f75477g;

    /* JADX INFO: renamed from: h */
    private ExtractorInput f75478h;

    /* JADX INFO: renamed from: i */
    private StartOffsetExtractorInput f75479i;

    /* JADX INFO: renamed from: j */
    private Mp4Extractor f75480j;

    /* JADX INFO: renamed from: a */
    private final ParsableByteArray f75471a = new ParsableByteArray(6);

    /* JADX INFO: renamed from: f */
    private long f75476f = -1;

    /* JADX INFO: renamed from: a */
    private void m69497a(ExtractorInput extractorInput) {
        this.f75471a.m73849Q(2);
        extractorInput.peekFully(this.f75471a.m73858e(), 0, 2);
        extractorInput.advancePeekPosition(this.f75471a.m73846N() - 2);
    }

    /* JADX INFO: renamed from: b */
    private void m69498b() {
        m69500g(new Metadata.Entry[0]);
        ((ExtractorOutput) Assertions.m73586e(this.f75472b)).endTracks();
        this.f75472b.mo69328e(new SeekMap.Unseekable(C16907C.TIME_UNSET));
        this.f75473c = 6;
    }

    /* JADX INFO: renamed from: f */
    private static MotionPhotoMetadata m69499f(String str, long j3) {
        MotionPhotoDescription motionPhotoDescriptionM69509a;
        if (j3 == -1 || (motionPhotoDescriptionM69509a = XmpMotionPhotoDescriptionParser.m69509a(str)) == null) {
            return null;
        }
        return motionPhotoDescriptionM69509a.m69507a(j3);
    }

    /* JADX INFO: renamed from: g */
    private void m69500g(Metadata.Entry... entryArr) {
        ((ExtractorOutput) Assertions.m73586e(this.f75472b)).track(1024, 4).mo69332d(new Format.Builder().m67614M("image/jpeg").m67627Z(new Metadata(entryArr)).m67608G());
    }

    /* JADX INFO: renamed from: h */
    private int m69501h(ExtractorInput extractorInput) {
        this.f75471a.m73849Q(2);
        extractorInput.peekFully(this.f75471a.m73858e(), 0, 2);
        return this.f75471a.m73846N();
    }

    /* JADX INFO: renamed from: i */
    private void m69502i(ExtractorInput extractorInput) {
        this.f75471a.m73849Q(2);
        extractorInput.readFully(this.f75471a.m73858e(), 0, 2);
        int iM73846N = this.f75471a.m73846N();
        this.f75474d = iM73846N;
        if (iM73846N == 65498) {
            if (this.f75476f != -1) {
                this.f75473c = 4;
                return;
            } else {
                m69498b();
                return;
            }
        }
        if ((iM73846N < 65488 || iM73846N > 65497) && iM73846N != 65281) {
            this.f75473c = 1;
        }
    }

    /* JADX INFO: renamed from: j */
    private void m69503j(ExtractorInput extractorInput) {
        String strM73834B;
        if (this.f75474d == 65505) {
            ParsableByteArray parsableByteArray = new ParsableByteArray(this.f75475e);
            extractorInput.readFully(parsableByteArray.m73858e(), 0, this.f75475e);
            if (this.f75477g == null && "http://ns.adobe.com/xap/1.0/".equals(parsableByteArray.m73834B()) && (strM73834B = parsableByteArray.m73834B()) != null) {
                MotionPhotoMetadata motionPhotoMetadataM69499f = m69499f(strM73834B, extractorInput.getLength());
                this.f75477g = motionPhotoMetadataM69499f;
                if (motionPhotoMetadataM69499f != null) {
                    this.f75476f = motionPhotoMetadataM69499f.f76643f;
                }
            }
        } else {
            extractorInput.skipFully(this.f75475e);
        }
        this.f75473c = 0;
    }

    /* JADX INFO: renamed from: k */
    private void m69504k(ExtractorInput extractorInput) {
        this.f75471a.m73849Q(2);
        extractorInput.readFully(this.f75471a.m73858e(), 0, 2);
        this.f75475e = this.f75471a.m73846N() - 2;
        this.f75473c = 2;
    }

    /* JADX INFO: renamed from: l */
    private void m69505l(ExtractorInput extractorInput) {
        if (!extractorInput.peekFully(this.f75471a.m73858e(), 0, 1, true)) {
            m69498b();
            return;
        }
        extractorInput.resetPeekPosition();
        if (this.f75480j == null) {
            this.f75480j = new Mp4Extractor();
        }
        StartOffsetExtractorInput startOffsetExtractorInput = new StartOffsetExtractorInput(extractorInput, this.f75476f);
        this.f75479i = startOffsetExtractorInput;
        if (!this.f75480j.mo69336d(startOffsetExtractorInput)) {
            m69498b();
        } else {
            this.f75480j.mo69335c(new StartOffsetExtractorOutput(this.f75476f, (ExtractorOutput) Assertions.m73586e(this.f75472b)));
            m69506m();
        }
    }

    /* JADX INFO: renamed from: m */
    private void m69506m() {
        m69500g((Metadata.Entry) Assertions.m73586e(this.f75477g));
        this.f75473c = 5;
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* JADX INFO: renamed from: c */
    public void mo69335c(ExtractorOutput extractorOutput) {
        this.f75472b = extractorOutput;
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* JADX INFO: renamed from: d */
    public boolean mo69336d(ExtractorInput extractorInput) {
        if (m69501h(extractorInput) != 65496) {
            return false;
        }
        int iM69501h = m69501h(extractorInput);
        this.f75474d = iM69501h;
        if (iM69501h == 65504) {
            m69497a(extractorInput);
            this.f75474d = m69501h(extractorInput);
        }
        if (this.f75474d != 65505) {
            return false;
        }
        extractorInput.advancePeekPosition(2);
        this.f75471a.m73849Q(6);
        extractorInput.peekFully(this.f75471a.m73858e(), 0, 6);
        return this.f75471a.m73842J() == 1165519206 && this.f75471a.m73846N() == 0;
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* JADX INFO: renamed from: e */
    public int mo69337e(ExtractorInput extractorInput, PositionHolder positionHolder) {
        int i3 = this.f75473c;
        if (i3 == 0) {
            m69502i(extractorInput);
            return 0;
        }
        if (i3 == 1) {
            m69504k(extractorInput);
            return 0;
        }
        if (i3 == 2) {
            m69503j(extractorInput);
            return 0;
        }
        if (i3 == 4) {
            long position = extractorInput.getPosition();
            long j3 = this.f75476f;
            if (position != j3) {
                positionHolder.f75315a = j3;
                return 1;
            }
            m69505l(extractorInput);
            return 0;
        }
        if (i3 != 5) {
            if (i3 == 6) {
                return -1;
            }
            throw new IllegalStateException();
        }
        if (this.f75479i == null || extractorInput != this.f75478h) {
            this.f75478h = extractorInput;
            this.f75479i = new StartOffsetExtractorInput(extractorInput, this.f75476f);
        }
        int iMo69337e = ((Mp4Extractor) Assertions.m73586e(this.f75480j)).mo69337e(this.f75479i, positionHolder);
        if (iMo69337e == 1) {
            positionHolder.f75315a += this.f75476f;
        }
        return iMo69337e;
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public void release() {
        Mp4Extractor mp4Extractor = this.f75480j;
        if (mp4Extractor != null) {
            mp4Extractor.release();
        }
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public void seek(long j3, long j4) {
        if (j3 == 0) {
            this.f75473c = 0;
            this.f75480j = null;
        } else if (this.f75473c == 5) {
            ((Mp4Extractor) Assertions.m73586e(this.f75480j)).seek(j3, j4);
        }
    }
}
