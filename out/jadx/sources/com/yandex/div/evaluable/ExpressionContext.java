package com.yandex.div.evaluable;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087@\u0018\u00002\u00020\u0001B\u0012\u0012\u0006\u0010\u0003\u001a\u00020\u0002ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\u0088\u0001\u0003\u0092\u0001\u00020\u0002ø\u0001\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0013"}, m150671d2 = {"Lcom/yandex/div/evaluable/ExpressionContext;", "", "Lcom/yandex/div/evaluable/Evaluable;", "evaluable", "a", "(Lcom/yandex/div/evaluable/Evaluable;)Lcom/yandex/div/evaluable/Evaluable;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lcom/yandex/div/evaluable/Evaluable;)Ljava/lang/String;", "", "c", "(Lcom/yandex/div/evaluable/Evaluable;)I", "other", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/yandex/div/evaluable/Evaluable;Ljava/lang/Object;)Z", "Lcom/yandex/div/evaluable/Evaluable;", "getEvaluable", "()Lcom/yandex/div/evaluable/Evaluable;", "div-evaluable"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@JvmInline
public final class ExpressionContext {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Evaluable evaluable;

    /* JADX INFO: renamed from: a */
    public static Evaluable m122922a(Evaluable evaluable) {
        Intrinsics.m151744j(evaluable, "evaluable");
        return evaluable;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m122923b(Evaluable evaluable, Object obj) {
        return (obj instanceof ExpressionContext) && Intrinsics.m151739e(evaluable, ((ExpressionContext) obj).getEvaluable());
    }

    /* JADX INFO: renamed from: c */
    public static int m122924c(Evaluable evaluable) {
        return evaluable.hashCode();
    }

    /* JADX INFO: renamed from: d */
    public static String m122925d(Evaluable evaluable) {
        return "ExpressionContext(evaluable=" + evaluable + ')';
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final /* synthetic */ Evaluable getEvaluable() {
        return this.evaluable;
    }

    public boolean equals(Object obj) {
        return m122923b(this.evaluable, obj);
    }

    public int hashCode() {
        return m122924c(this.evaluable);
    }

    public String toString() {
        return m122925d(this.evaluable);
    }
}
