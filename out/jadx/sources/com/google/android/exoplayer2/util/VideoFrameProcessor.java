package com.google.android.exoplayer2.util;

import android.content.Context;
import android.view.Surface;
import com.google.android.exoplayer2.video.ColorInfo;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public interface VideoFrameProcessor {

    public interface Factory {
        /* JADX INFO: renamed from: a */
        VideoFrameProcessor m74078a(Context context, List list, DebugViewProvider debugViewProvider, ColorInfo colorInfo, ColorInfo colorInfo2, boolean z2, Executor executor, Listener listener);
    }

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface InputType {
    }

    public interface Listener {
    }

    /* JADX INFO: renamed from: a */
    Surface m74071a();

    /* JADX INFO: renamed from: b */
    void m74072b(int i3);

    /* JADX INFO: renamed from: c */
    void m74073c(long j3);

    /* JADX INFO: renamed from: d */
    void m74074d();

    /* JADX INFO: renamed from: e */
    int m74075e();

    /* JADX INFO: renamed from: f */
    void m74076f(SurfaceInfo surfaceInfo);

    void flush();

    /* JADX INFO: renamed from: g */
    void m74077g(FrameInfo frameInfo);

    void release();
}
