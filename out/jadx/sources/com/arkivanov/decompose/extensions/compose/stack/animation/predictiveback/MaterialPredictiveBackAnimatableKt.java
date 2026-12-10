package com.arkivanov.decompose.extensions.compose.stack.animation.predictiveback;

import androidx.core.app.NotificationCompat;
import com.arkivanov.essenty.backhandler.BackEvent;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aS\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002:\b\u0002\u0010\n\u001a4\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0002H\u0007¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m150671d2 = {"Lcom/arkivanov/essenty/backhandler/BackEvent;", "initialBackEvent", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", NotificationCompat.CATEGORY_PROGRESS, "Lcom/arkivanov/essenty/backhandler/BackEvent$SwipeEdge;", "edge", "Landroidx/compose/ui/graphics/Shape;", "shape", "Lcom/arkivanov/decompose/extensions/compose/stack/animation/predictiveback/PredictiveBackAnimatable;", "a", "(Lcom/arkivanov/essenty/backhandler/BackEvent;Lkotlin/jvm/functions/Function2;)Lcom/arkivanov/decompose/extensions/compose/stack/animation/predictiveback/PredictiveBackAnimatable;", "extensions-compose_release"}, m150672k = 2, m150673mv = {1, 9, 0}, m150675xi = 48)
public final class MaterialPredictiveBackAnimatableKt {
    /* JADX INFO: renamed from: a */
    public static final PredictiveBackAnimatable m54835a(BackEvent initialBackEvent, Function2 function2) {
        Intrinsics.m151744j(initialBackEvent, "initialBackEvent");
        return new MaterialPredictiveBackAnimatable(initialBackEvent, function2);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ PredictiveBackAnimatable m54836b(BackEvent backEvent, Function2 function2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            function2 = null;
        }
        return m54835a(backEvent, function2);
    }
}
