package androidx.media3.exoplayer;

import androidx.media3.common.util.UnstableApi;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes11.dex */
@UnstableApi
public final class ExoTimeoutException extends RuntimeException {

    /* JADX INFO: renamed from: b */
    public final int f40667b;

    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface TimeoutOperation {
    }

    public ExoTimeoutException(int i3) {
        super(m33830a(i3));
        this.f40667b = i3;
    }

    /* JADX INFO: renamed from: a */
    private static String m33830a(int i3) {
        if (i3 == 1) {
            return "Player release timed out.";
        }
        if (i3 != 2) {
            return i3 != 3 ? "Undefined timeout." : "Detaching surface timed out.";
        }
        return "Setting foreground mode timed out.";
    }
}
