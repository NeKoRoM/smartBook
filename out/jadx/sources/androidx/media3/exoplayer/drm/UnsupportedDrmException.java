package androidx.media3.exoplayer.drm;

import androidx.media3.common.util.UnstableApi;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes11.dex */
@UnstableApi
public final class UnsupportedDrmException extends Exception {

    /* JADX INFO: renamed from: b */
    public final int f41643b;

    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface Reason {
    }

    public UnsupportedDrmException(int i3) {
        this.f41643b = i3;
    }

    public UnsupportedDrmException(int i3, Exception exc) {
        super(exc);
        this.f41643b = i3;
    }
}
