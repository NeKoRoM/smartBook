package com.arkivanov.decompose.extensions.compose.stack.animation.predictiveback;

import com.arkivanov.decompose.Child;
import com.arkivanov.essenty.backhandler.BackEvent;
import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\t\u001a\u00020\b\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00052\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0005H\n¢\u0006\u0004\b\t\u0010\n"}, m150671d2 = {"", "C", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lcom/arkivanov/essenty/backhandler/BackEvent;", "initialBackEvent", "Lcom/arkivanov/decompose/Child$Created;", "<anonymous parameter 1>", "<anonymous parameter 2>", "Lcom/arkivanov/decompose/extensions/compose/stack/animation/predictiveback/PredictiveBackAnimatable;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/arkivanov/essenty/backhandler/BackEvent;Lcom/arkivanov/decompose/Child$Created;Lcom/arkivanov/decompose/Child$Created;)Lcom/arkivanov/decompose/extensions/compose/stack/animation/predictiveback/PredictiveBackAnimatable;"}, m150672k = 3, m150673mv = {1, 9, 0})
final class PredictiveBackAnimationKt$predictiveBackAnimation$1 extends Lambda implements Function3 {

    /* JADX INFO: renamed from: g */
    public static final PredictiveBackAnimationKt$predictiveBackAnimation$1 f61487g = new PredictiveBackAnimationKt$predictiveBackAnimation$1();

    PredictiveBackAnimationKt$predictiveBackAnimation$1() {
        super(3);
    }

    @Override // kotlin.jvm.functions.Function3
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final PredictiveBackAnimatable invoke(BackEvent initialBackEvent, Child.Created created, Child.Created created2) {
        Intrinsics.m151744j(initialBackEvent, "initialBackEvent");
        Intrinsics.m151744j(created, "<anonymous parameter 1>");
        Intrinsics.m151744j(created2, "<anonymous parameter 2>");
        return MaterialPredictiveBackAnimatableKt.m54836b(initialBackEvent, null, 2, null);
    }
}
