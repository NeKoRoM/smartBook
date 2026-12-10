package com.yandex.div.core.view2.animations;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.div.json.expressions.ExpressionResolver;
import com.yandex.div2.DivData;
import com.yandex.div2.DivState;
import com.yandex.div2.DivTransitionSelector;
import com.yandex.div2.DivTransitionTrigger;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0004\u0010\u0003\u001a\u0019\u0010\u0007\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a\u0019\u0010\t\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0000¢\u0006\u0004\b\t\u0010\b\u001a\u0019\u0010\n\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0000¢\u0006\u0004\b\n\u0010\b\u001a\u001b\u0010\u000e\u001a\u00020\u0001*\u00020\u000b2\u0006\u0010\r\u001a\u00020\fH\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u001b\u0010\u0011\u001a\u00020\u0001*\u00020\u00102\u0006\u0010\r\u001a\u00020\fH\u0000¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m150671d2 = {"Lcom/yandex/div2/DivTransitionSelector;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/yandex/div2/DivTransitionSelector;)Z", "e", "", "Lcom/yandex/div2/DivTransitionTrigger;", "c", "(Ljava/util/List;)Z", "f", "g", "Lcom/yandex/div2/DivData;", "Lcom/yandex/div/json/expressions/ExpressionResolver;", "resolver", "a", "(Lcom/yandex/div2/DivData;Lcom/yandex/div/json/expressions/ExpressionResolver;)Z", "Lcom/yandex/div2/DivState;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lcom/yandex/div2/DivState;Lcom/yandex/div/json/expressions/ExpressionResolver;)Z", "div_release"}, m150672k = 2, m150673mv = {1, 5, 1}, m150675xi = 48)
public final class DivTransitionsKt {

    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 5, 1}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f132734a;

        static {
            int[] iArr = new int[DivTransitionSelector.values().length];
            try {
                iArr[DivTransitionSelector.DATA_CHANGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DivTransitionSelector.ANY_CHANGE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[DivTransitionSelector.STATE_CHANGE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f132734a = iArr;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final boolean m121246a(DivData divData, ExpressionResolver resolver) {
        Intrinsics.m151744j(divData, "<this>");
        Intrinsics.m151744j(resolver, "resolver");
        return m121247b((DivTransitionSelector) divData.transitionAnimationSelector.mo124184c(resolver));
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m121247b(DivTransitionSelector divTransitionSelector) {
        Intrinsics.m151744j(divTransitionSelector, "<this>");
        int i3 = WhenMappings.f132734a[divTransitionSelector.ordinal()];
        return i3 == 1 || i3 == 2;
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m121248c(List list) {
        Intrinsics.m151744j(list, "<this>");
        return list.contains(DivTransitionTrigger.DATA_CHANGE);
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m121249d(DivState divState, ExpressionResolver resolver) {
        Intrinsics.m151744j(divState, "<this>");
        Intrinsics.m151744j(resolver, "resolver");
        return m121250e((DivTransitionSelector) divState.transitionAnimationSelector.mo124184c(resolver));
    }

    /* JADX INFO: renamed from: e */
    public static final boolean m121250e(DivTransitionSelector divTransitionSelector) {
        Intrinsics.m151744j(divTransitionSelector, "<this>");
        int i3 = WhenMappings.f132734a[divTransitionSelector.ordinal()];
        return i3 == 2 || i3 == 3;
    }

    /* JADX INFO: renamed from: f */
    public static final boolean m121251f(List list) {
        Intrinsics.m151744j(list, "<this>");
        return list.contains(DivTransitionTrigger.STATE_CHANGE);
    }

    /* JADX INFO: renamed from: g */
    public static final boolean m121252g(List list) {
        Intrinsics.m151744j(list, "<this>");
        return list.contains(DivTransitionTrigger.VISIBILITY_CHANGE);
    }
}
