package com.yandex.div.core.util;

import android.view.View;
import androidx.collection.SparseArrayCompat;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.div.R;
import com.yandex.div.internal.core.ExpressionSubscriber;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\" \u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0001*\u00020\u00008@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004\"\u0018\u0010\t\u001a\u00020\u0006*\u00020\u00008@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, m150671d2 = {"Landroid/view/View;", "", "Lcom/yandex/div/core/view2/Releasable;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroid/view/View;)Ljava/lang/Iterable;", "releasableList", "Lcom/yandex/div/internal/core/ExpressionSubscriber;", "a", "(Landroid/view/View;)Lcom/yandex/div/internal/core/ExpressionSubscriber;", "expressionSubscriber", "div_release"}, m150672k = 2, m150673mv = {1, 5, 1}, m150675xi = 48)
@SourceDebugExtension
public final class ReleasablesKt {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static final ExpressionSubscriber m120807a(View view) {
        Intrinsics.m151744j(view, "<this>");
        if (view instanceof ExpressionSubscriber) {
            return (ExpressionSubscriber) view;
        }
        Object tag = view.getTag(R.id.f131625l);
        SparseArrayCompat sparseArrayCompat = tag instanceof SparseArrayCompat ? (SparseArrayCompat) tag : null;
        if (sparseArrayCompat == null) {
            sparseArrayCompat = new SparseArrayCompat();
            view.setTag(R.id.f131625l, sparseArrayCompat);
        }
        Object objM2638e = sparseArrayCompat.m2638e(0);
        ExpressionSubscriber expressionSubscriber = objM2638e instanceof ExpressionSubscriber ? (ExpressionSubscriber) objM2638e : null;
        if (expressionSubscriber != null) {
            return expressionSubscriber;
        }
        ExpressionSubscriberImpl expressionSubscriberImpl = new ExpressionSubscriberImpl();
        sparseArrayCompat.m2645o(0, expressionSubscriberImpl);
        return expressionSubscriberImpl;
    }

    /* JADX INFO: renamed from: b */
    public static final Iterable m120808b(View view) {
        Intrinsics.m151744j(view, "<this>");
        Object tag = view.getTag(R.id.f131625l);
        SparseArrayCompat sparseArrayCompat = tag instanceof SparseArrayCompat ? (SparseArrayCompat) tag : null;
        if (sparseArrayCompat != null) {
            return SparseArraysKt.m120811a(sparseArrayCompat);
        }
        return null;
    }
}
