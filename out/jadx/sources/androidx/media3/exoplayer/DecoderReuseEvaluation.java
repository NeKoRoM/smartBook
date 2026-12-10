package androidx.media3.exoplayer;

import androidx.media3.common.Format;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.UnstableApi;
import com.json.mediationsdk.logger.IronSourceError;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes8.dex */
@UnstableApi
public final class DecoderReuseEvaluation {

    /* JADX INFO: renamed from: a */
    public final String f40409a;

    /* JADX INFO: renamed from: b */
    public final Format f40410b;

    /* JADX INFO: renamed from: c */
    public final Format f40411c;

    /* JADX INFO: renamed from: d */
    public final int f40412d;

    /* JADX INFO: renamed from: e */
    public final int f40413e;

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface DecoderDiscardReasons {
    }

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface DecoderReuseResult {
    }

    public DecoderReuseEvaluation(String str, Format format, Format format2, int i3, int i4) {
        Assertions.m32640a(i3 == 0 || i4 == 0);
        this.f40409a = Assertions.m32643d(str);
        this.f40410b = (Format) Assertions.m32644e(format);
        this.f40411c = (Format) Assertions.m32644e(format2);
        this.f40412d = i3;
        this.f40413e = i4;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || DecoderReuseEvaluation.class != obj.getClass()) {
            return false;
        }
        DecoderReuseEvaluation decoderReuseEvaluation = (DecoderReuseEvaluation) obj;
        return this.f40412d == decoderReuseEvaluation.f40412d && this.f40413e == decoderReuseEvaluation.f40413e && this.f40409a.equals(decoderReuseEvaluation.f40409a) && this.f40410b.equals(decoderReuseEvaluation.f40410b) && this.f40411c.equals(decoderReuseEvaluation.f40411c);
    }

    public int hashCode() {
        return ((((((((IronSourceError.ERROR_NON_EXISTENT_INSTANCE + this.f40412d) * 31) + this.f40413e) * 31) + this.f40409a.hashCode()) * 31) + this.f40410b.hashCode()) * 31) + this.f40411c.hashCode();
    }
}
