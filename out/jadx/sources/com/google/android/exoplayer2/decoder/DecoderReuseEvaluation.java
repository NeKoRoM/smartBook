package com.google.android.exoplayer2.decoder;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.util.Assertions;
import com.json.mediationsdk.logger.IronSourceError;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes8.dex */
@Deprecated
public final class DecoderReuseEvaluation {

    /* JADX INFO: renamed from: a */
    public final String f75042a;

    /* JADX INFO: renamed from: b */
    public final Format f75043b;

    /* JADX INFO: renamed from: c */
    public final Format f75044c;

    /* JADX INFO: renamed from: d */
    public final int f75045d;

    /* JADX INFO: renamed from: e */
    public final int f75046e;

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
        Assertions.m73582a(i3 == 0 || i4 == 0);
        this.f75042a = Assertions.m73585d(str);
        this.f75043b = (Format) Assertions.m73586e(format);
        this.f75044c = (Format) Assertions.m73586e(format2);
        this.f75045d = i3;
        this.f75046e = i4;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || DecoderReuseEvaluation.class != obj.getClass()) {
            return false;
        }
        DecoderReuseEvaluation decoderReuseEvaluation = (DecoderReuseEvaluation) obj;
        return this.f75045d == decoderReuseEvaluation.f75045d && this.f75046e == decoderReuseEvaluation.f75046e && this.f75042a.equals(decoderReuseEvaluation.f75042a) && this.f75043b.equals(decoderReuseEvaluation.f75043b) && this.f75044c.equals(decoderReuseEvaluation.f75044c);
    }

    public int hashCode() {
        return ((((((((IronSourceError.ERROR_NON_EXISTENT_INSTANCE + this.f75045d) * 31) + this.f75046e) * 31) + this.f75042a.hashCode()) * 31) + this.f75043b.hashCode()) * 31) + this.f75044c.hashCode();
    }
}
