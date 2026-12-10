package androidx.media3.extractor.text;

import androidx.media3.common.util.Consumer;
import com.google.common.collect.ImmutableList;
import java.util.Objects;

/* JADX INFO: renamed from: androidx.media3.extractor.text.d */
/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class AbstractC3139d {
    /* JADX INFO: renamed from: a */
    public static void m38022a(SubtitleParser subtitleParser, byte[] bArr, SubtitleParser.OutputOptions outputOptions, Consumer consumer) {
        subtitleParser.mo37916a(bArr, 0, bArr.length, outputOptions, consumer);
    }

    /* JADX INFO: renamed from: b */
    public static Subtitle m38023b(SubtitleParser subtitleParser, byte[] bArr, int i3, int i4) {
        final ImmutableList.Builder builderM80202o = ImmutableList.m80202o();
        SubtitleParser.OutputOptions outputOptions = SubtitleParser.OutputOptions.f44850c;
        Objects.requireNonNull(builderM80202o);
        subtitleParser.mo37916a(bArr, i3, i4, outputOptions, new Consumer() { // from class: androidx.media3.extractor.text.c
            @Override // androidx.media3.common.util.Consumer
            public final void accept(Object obj) {
                builderM80202o.mo80186a((CuesWithTiming) obj);
            }
        });
        return new CuesWithTimingSubtitle(builderM80202o.m80218m());
    }

    /* JADX INFO: renamed from: c */
    public static void m38024c(SubtitleParser subtitleParser) {
    }
}
