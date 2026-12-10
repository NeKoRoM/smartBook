package androidx.media3.common;

import android.view.Surface;
import androidx.media3.common.util.UnstableApi;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
@UnstableApi
public interface VideoFrameProcessor {

    public interface Factory {
    }

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface InputType {
    }

    public interface Listener {
    }

    /* JADX INFO: renamed from: a */
    Surface m32498a();

    /* JADX INFO: renamed from: b */
    void m32499b(SurfaceInfo surfaceInfo);

    /* JADX INFO: renamed from: c */
    void m32500c(long j3);

    /* JADX INFO: renamed from: d */
    boolean m32501d();

    /* JADX INFO: renamed from: e */
    int m32502e();

    /* JADX INFO: renamed from: f */
    void m32503f(int i3, List list, FrameInfo frameInfo);

    void flush();

    void release();
}
