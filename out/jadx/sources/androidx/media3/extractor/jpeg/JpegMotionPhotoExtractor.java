package androidx.media3.extractor.jpeg;

import androidx.media3.common.Format;
import androidx.media3.common.Metadata;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.extractor.AbstractC3080d;
import androidx.media3.extractor.Extractor;
import androidx.media3.extractor.ExtractorInput;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.PositionHolder;
import androidx.media3.extractor.SeekMap;
import androidx.media3.extractor.metadata.mp4.MotionPhotoMetadata;
import androidx.media3.extractor.mp4.Mp4Extractor;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: loaded from: classes4.dex */
@UnstableApi
final class JpegMotionPhotoExtractor implements Extractor {

    /* JADX INFO: renamed from: b */
    private ExtractorOutput f44254b;

    /* JADX INFO: renamed from: c */
    private int f44255c;

    /* JADX INFO: renamed from: d */
    private int f44256d;

    /* JADX INFO: renamed from: e */
    private int f44257e;

    /* JADX INFO: renamed from: g */
    private MotionPhotoMetadata f44259g;

    /* JADX INFO: renamed from: h */
    private ExtractorInput f44260h;

    /* JADX INFO: renamed from: i */
    private StartOffsetExtractorInput f44261i;

    /* JADX INFO: renamed from: j */
    private Mp4Extractor f44262j;

    /* JADX INFO: renamed from: a */
    private final ParsableByteArray f44253a = new ParsableByteArray(6);

    /* JADX INFO: renamed from: f */
    private long f44258f = -1;

    /* JADX INFO: renamed from: a */
    private void m37448a(ExtractorInput extractorInput) {
        this.f44253a.m32848Q(2);
        extractorInput.peekFully(this.f44253a.m32857e(), 0, 2);
        extractorInput.advancePeekPosition(this.f44253a.m32845N() - 2);
    }

    /* JADX INFO: renamed from: f */
    private void m37449f() {
        m37451h(new Metadata.Entry[0]);
        ((ExtractorOutput) Assertions.m32644e(this.f44254b)).endTracks();
        this.f44254b.mo35208c(new SeekMap.Unseekable(C16907C.TIME_UNSET));
        this.f44255c = 6;
    }

    /* JADX INFO: renamed from: g */
    private static MotionPhotoMetadata m37450g(String str, long j3) {
        MotionPhotoDescription motionPhotoDescriptionM37460a;
        if (j3 == -1 || (motionPhotoDescriptionM37460a = XmpMotionPhotoDescriptionParser.m37460a(str)) == null) {
            return null;
        }
        return motionPhotoDescriptionM37460a.m37458a(j3);
    }

    /* JADX INFO: renamed from: h */
    private void m37451h(Metadata.Entry... entryArr) {
        ((ExtractorOutput) Assertions.m32644e(this.f44254b)).track(1024, 4).mo35223d(new Format.Builder().m31888N("image/jpeg").m31902b0(new Metadata(entryArr)).m31882H());
    }

    /* JADX INFO: renamed from: i */
    private int m37452i(ExtractorInput extractorInput) {
        this.f44253a.m32848Q(2);
        extractorInput.peekFully(this.f44253a.m32857e(), 0, 2);
        return this.f44253a.m32845N();
    }

    /* JADX INFO: renamed from: j */
    private void m37453j(ExtractorInput extractorInput) {
        this.f44253a.m32848Q(2);
        extractorInput.readFully(this.f44253a.m32857e(), 0, 2);
        int iM32845N = this.f44253a.m32845N();
        this.f44256d = iM32845N;
        if (iM32845N == 65498) {
            if (this.f44258f != -1) {
                this.f44255c = 4;
                return;
            } else {
                m37449f();
                return;
            }
        }
        if ((iM32845N < 65488 || iM32845N > 65497) && iM32845N != 65281) {
            this.f44255c = 1;
        }
    }

    /* JADX INFO: renamed from: k */
    private void m37454k(ExtractorInput extractorInput) {
        String strM32833B;
        if (this.f44256d == 65505) {
            ParsableByteArray parsableByteArray = new ParsableByteArray(this.f44257e);
            extractorInput.readFully(parsableByteArray.m32857e(), 0, this.f44257e);
            if (this.f44259g == null && "http://ns.adobe.com/xap/1.0/".equals(parsableByteArray.m32833B()) && (strM32833B = parsableByteArray.m32833B()) != null) {
                MotionPhotoMetadata motionPhotoMetadataM37450g = m37450g(strM32833B, extractorInput.getLength());
                this.f44259g = motionPhotoMetadataM37450g;
                if (motionPhotoMetadataM37450g != null) {
                    this.f44258f = motionPhotoMetadataM37450g.f44359f;
                }
            }
        } else {
            extractorInput.skipFully(this.f44257e);
        }
        this.f44255c = 0;
    }

    /* JADX INFO: renamed from: l */
    private void m37455l(ExtractorInput extractorInput) {
        this.f44253a.m32848Q(2);
        extractorInput.readFully(this.f44253a.m32857e(), 0, 2);
        this.f44257e = this.f44253a.m32845N() - 2;
        this.f44255c = 2;
    }

    /* JADX INFO: renamed from: m */
    private void m37456m(ExtractorInput extractorInput) {
        if (!extractorInput.peekFully(this.f44253a.m32857e(), 0, 1, true)) {
            m37449f();
            return;
        }
        extractorInput.resetPeekPosition();
        if (this.f44262j == null) {
            this.f44262j = new Mp4Extractor(8);
        }
        StartOffsetExtractorInput startOffsetExtractorInput = new StartOffsetExtractorInput(extractorInput, this.f44258f);
        this.f44261i = startOffsetExtractorInput;
        if (!this.f44262j.mo35244d(startOffsetExtractorInput)) {
            m37449f();
        } else {
            this.f44262j.mo35245e(new StartOffsetExtractorOutput(this.f44258f, (ExtractorOutput) Assertions.m32644e(this.f44254b)));
            m37457n();
        }
    }

    /* JADX INFO: renamed from: n */
    private void m37457n() {
        m37451h((Metadata.Entry) Assertions.m32644e(this.f44259g));
        this.f44255c = 5;
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: b */
    public /* synthetic */ Extractor mo35242b() {
        return AbstractC3080d.m37406a(this);
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: c */
    public int mo35243c(ExtractorInput extractorInput, PositionHolder positionHolder) {
        int i3 = this.f44255c;
        if (i3 == 0) {
            m37453j(extractorInput);
            return 0;
        }
        if (i3 == 1) {
            m37455l(extractorInput);
            return 0;
        }
        if (i3 == 2) {
            m37454k(extractorInput);
            return 0;
        }
        if (i3 == 4) {
            long position = extractorInput.getPosition();
            long j3 = this.f44258f;
            if (position != j3) {
                positionHolder.f44084a = j3;
                return 1;
            }
            m37456m(extractorInput);
            return 0;
        }
        if (i3 != 5) {
            if (i3 == 6) {
                return -1;
            }
            throw new IllegalStateException();
        }
        if (this.f44261i == null || extractorInput != this.f44260h) {
            this.f44260h = extractorInput;
            this.f44261i = new StartOffsetExtractorInput(extractorInput, this.f44258f);
        }
        int iMo35243c = ((Mp4Extractor) Assertions.m32644e(this.f44262j)).mo35243c(this.f44261i, positionHolder);
        if (iMo35243c == 1) {
            positionHolder.f44084a += this.f44258f;
        }
        return iMo35243c;
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: d */
    public boolean mo35244d(ExtractorInput extractorInput) {
        if (m37452i(extractorInput) != 65496) {
            return false;
        }
        int iM37452i = m37452i(extractorInput);
        this.f44256d = iM37452i;
        if (iM37452i == 65504) {
            m37448a(extractorInput);
            this.f44256d = m37452i(extractorInput);
        }
        if (this.f44256d != 65505) {
            return false;
        }
        extractorInput.advancePeekPosition(2);
        this.f44253a.m32848Q(6);
        extractorInput.peekFully(this.f44253a.m32857e(), 0, 6);
        return this.f44253a.m32841J() == 1165519206 && this.f44253a.m32845N() == 0;
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: e */
    public void mo35245e(ExtractorOutput extractorOutput) {
        this.f44254b = extractorOutput;
    }

    @Override // androidx.media3.extractor.Extractor
    public void release() {
        Mp4Extractor mp4Extractor = this.f44262j;
        if (mp4Extractor != null) {
            mp4Extractor.release();
        }
    }

    @Override // androidx.media3.extractor.Extractor
    public void seek(long j3, long j4) {
        if (j3 == 0) {
            this.f44255c = 0;
            this.f44262j = null;
        } else if (this.f44255c == 5) {
            ((Mp4Extractor) Assertions.m32644e(this.f44262j)).seek(j3, j4);
        }
    }
}
