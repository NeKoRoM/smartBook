package androidx.media3.common.text;

import androidx.media3.common.util.UnstableApi;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes9.dex */
@UnstableApi
public final class TextEmphasisSpan implements LanguageFeatureSpan {

    /* JADX INFO: renamed from: a */
    public int f39830a;

    /* JADX INFO: renamed from: b */
    public int f39831b;

    /* JADX INFO: renamed from: c */
    public final int f39832c;

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface MarkFill {
    }

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface MarkShape {
    }

    public TextEmphasisSpan(int i3, int i4, int i5) {
        this.f39830a = i3;
        this.f39831b = i4;
        this.f39832c = i5;
    }
}
