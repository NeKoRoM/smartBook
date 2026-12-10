package androidx.media3.extractor.text.pgs;

import android.graphics.Bitmap;
import androidx.media3.common.text.Cue;
import androidx.media3.common.util.Consumer;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import androidx.media3.extractor.text.AbstractC3139d;
import androidx.media3.extractor.text.CuesWithTiming;
import androidx.media3.extractor.text.Subtitle;
import androidx.media3.extractor.text.SubtitleParser;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.zip.Inflater;

/* JADX INFO: loaded from: classes3.dex */
@UnstableApi
public final class PgsParser implements SubtitleParser {

    /* JADX INFO: renamed from: a */
    private final ParsableByteArray f45027a = new ParsableByteArray();

    /* JADX INFO: renamed from: b */
    private final ParsableByteArray f45028b = new ParsableByteArray();

    /* JADX INFO: renamed from: c */
    private final CueBuilder f45029c = new CueBuilder();

    /* JADX INFO: renamed from: d */
    private Inflater f45030d;

    /* JADX INFO: loaded from: classes8.dex */
    private static final class CueBuilder {

        /* JADX INFO: renamed from: a */
        private final ParsableByteArray f45031a = new ParsableByteArray();

        /* JADX INFO: renamed from: b */
        private final int[] f45032b = new int[256];

        /* JADX INFO: renamed from: c */
        private boolean f45033c;

        /* JADX INFO: renamed from: d */
        private int f45034d;

        /* JADX INFO: renamed from: e */
        private int f45035e;

        /* JADX INFO: renamed from: f */
        private int f45036f;

        /* JADX INFO: renamed from: g */
        private int f45037g;

        /* JADX INFO: renamed from: h */
        private int f45038h;

        /* JADX INFO: renamed from: i */
        private int f45039i;

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: e */
        public void m38049e(ParsableByteArray parsableByteArray, int i3) {
            int iM32842K;
            if (i3 < 4) {
                return;
            }
            parsableByteArray.m32853V(3);
            int i4 = i3 - 4;
            if ((parsableByteArray.m32839H() & 128) != 0) {
                if (i4 < 7 || (iM32842K = parsableByteArray.m32842K()) < 4) {
                    return;
                }
                this.f45038h = parsableByteArray.m32845N();
                this.f45039i = parsableByteArray.m32845N();
                this.f45031a.m32848Q(iM32842K - 4);
                i4 = i3 - 11;
            }
            int iM32858f = this.f45031a.m32858f();
            int iM32859g = this.f45031a.m32859g();
            if (iM32858f >= iM32859g || i4 <= 0) {
                return;
            }
            int iMin = Math.min(i4, iM32859g - iM32858f);
            parsableByteArray.m32863l(this.f45031a.m32857e(), iM32858f, iMin);
            this.f45031a.m32852U(iM32858f + iMin);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: f */
        public void m38050f(ParsableByteArray parsableByteArray, int i3) {
            if (i3 < 19) {
                return;
            }
            this.f45034d = parsableByteArray.m32845N();
            this.f45035e = parsableByteArray.m32845N();
            parsableByteArray.m32853V(11);
            this.f45036f = parsableByteArray.m32845N();
            this.f45037g = parsableByteArray.m32845N();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: g */
        public void m38051g(ParsableByteArray parsableByteArray, int i3) {
            if (i3 % 5 != 2) {
                return;
            }
            parsableByteArray.m32853V(2);
            Arrays.fill(this.f45032b, 0);
            int i4 = i3 / 5;
            for (int i5 = 0; i5 < i4; i5++) {
                int iM32839H = parsableByteArray.m32839H();
                int iM32839H2 = parsableByteArray.m32839H();
                int iM32839H3 = parsableByteArray.m32839H();
                int iM32839H4 = parsableByteArray.m32839H();
                double d3 = iM32839H2;
                double d4 = iM32839H3 - 128;
                double d5 = iM32839H4 - 128;
                this.f45032b[iM32839H] = (Util.m33020p((int) ((d3 - (0.34414d * d5)) - (d4 * 0.71414d)), 0, 255) << 8) | (parsableByteArray.m32839H() << 24) | (Util.m33020p((int) ((1.402d * d4) + d3), 0, 255) << 16) | Util.m33020p((int) (d3 + (d5 * 1.772d)), 0, 255);
            }
            this.f45033c = true;
        }

        /* JADX INFO: renamed from: d */
        public Cue m38052d() {
            int iM32839H;
            if (this.f45034d == 0 || this.f45035e == 0 || this.f45038h == 0 || this.f45039i == 0 || this.f45031a.m32859g() == 0 || this.f45031a.m32858f() != this.f45031a.m32859g() || !this.f45033c) {
                return null;
            }
            this.f45031a.m32852U(0);
            int i3 = this.f45038h * this.f45039i;
            int[] iArr = new int[i3];
            int i4 = 0;
            while (i4 < i3) {
                int iM32839H2 = this.f45031a.m32839H();
                if (iM32839H2 != 0) {
                    iM32839H = i4 + 1;
                    iArr[i4] = this.f45032b[iM32839H2];
                } else {
                    int iM32839H3 = this.f45031a.m32839H();
                    if (iM32839H3 != 0) {
                        iM32839H = ((iM32839H3 & 64) == 0 ? iM32839H3 & 63 : ((iM32839H3 & 63) << 8) | this.f45031a.m32839H()) + i4;
                        Arrays.fill(iArr, i4, iM32839H, (iM32839H3 & 128) == 0 ? 0 : this.f45032b[this.f45031a.m32839H()]);
                    }
                }
                i4 = iM32839H;
            }
            return new Cue.Builder().m32622f(Bitmap.createBitmap(iArr, this.f45038h, this.f45039i, Bitmap.Config.ARGB_8888)).m32627k(this.f45036f / this.f45034d).m32628l(0).m32624h(this.f45037g / this.f45035e, 0).m32625i(0).m32630n(this.f45038h / this.f45034d).m32623g(this.f45039i / this.f45035e).m32617a();
        }

        /* JADX INFO: renamed from: h */
        public void m38053h() {
            this.f45034d = 0;
            this.f45035e = 0;
            this.f45036f = 0;
            this.f45037g = 0;
            this.f45038h = 0;
            this.f45039i = 0;
            this.f45031a.m32848Q(0);
            this.f45033c = false;
        }
    }

    /* JADX INFO: renamed from: d */
    private void m38044d(ParsableByteArray parsableByteArray) {
        if (parsableByteArray.m32854a() <= 0 || parsableByteArray.m32861j() != 120) {
            return;
        }
        if (this.f45030d == null) {
            this.f45030d = new Inflater();
        }
        if (Util.m33027s0(parsableByteArray, this.f45028b, this.f45030d)) {
            parsableByteArray.m32850S(this.f45028b.m32857e(), this.f45028b.m32859g());
        }
    }

    /* JADX INFO: renamed from: e */
    private static Cue m38045e(ParsableByteArray parsableByteArray, CueBuilder cueBuilder) {
        int iM32859g = parsableByteArray.m32859g();
        int iM32839H = parsableByteArray.m32839H();
        int iM32845N = parsableByteArray.m32845N();
        int iM32858f = parsableByteArray.m32858f() + iM32845N;
        Cue cueM38052d = null;
        if (iM32858f > iM32859g) {
            parsableByteArray.m32852U(iM32859g);
            return null;
        }
        if (iM32839H != 128) {
            switch (iM32839H) {
                case 20:
                    cueBuilder.m38051g(parsableByteArray, iM32845N);
                    break;
                case 21:
                    cueBuilder.m38049e(parsableByteArray, iM32845N);
                    break;
                case 22:
                    cueBuilder.m38050f(parsableByteArray, iM32845N);
                    break;
            }
        } else {
            cueM38052d = cueBuilder.m38052d();
            cueBuilder.m38053h();
        }
        parsableByteArray.m32852U(iM32858f);
        return cueM38052d;
    }

    @Override // androidx.media3.extractor.text.SubtitleParser
    /* JADX INFO: renamed from: a */
    public void mo37916a(byte[] bArr, int i3, int i4, SubtitleParser.OutputOptions outputOptions, Consumer consumer) {
        this.f45027a.m32850S(bArr, i4 + i3);
        this.f45027a.m32852U(i3);
        m38044d(this.f45027a);
        this.f45029c.m38053h();
        ArrayList arrayList = new ArrayList();
        while (this.f45027a.m32854a() >= 3) {
            Cue cueM38045e = m38045e(this.f45027a, this.f45029c);
            if (cueM38045e != null) {
                arrayList.add(cueM38045e);
            }
        }
        consumer.accept(new CuesWithTiming(arrayList, C16907C.TIME_UNSET, C16907C.TIME_UNSET));
    }

    @Override // androidx.media3.extractor.text.SubtitleParser
    /* JADX INFO: renamed from: b */
    public /* synthetic */ void mo37917b(byte[] bArr, SubtitleParser.OutputOptions outputOptions, Consumer consumer) {
        AbstractC3139d.m38022a(this, bArr, outputOptions, consumer);
    }

    @Override // androidx.media3.extractor.text.SubtitleParser
    /* JADX INFO: renamed from: c */
    public /* synthetic */ Subtitle mo37918c(byte[] bArr, int i3, int i4) {
        return AbstractC3139d.m38023b(this, bArr, i3, i4);
    }

    @Override // androidx.media3.extractor.text.SubtitleParser
    public /* synthetic */ void reset() {
        AbstractC3139d.m38024c(this);
    }
}
