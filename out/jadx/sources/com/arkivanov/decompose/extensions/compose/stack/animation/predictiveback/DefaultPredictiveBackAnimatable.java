package com.arkivanov.decompose.extensions.compose.stack.animation.predictiveback;

import androidx.compose.animation.core.Animatable;
import androidx.compose.p005ui.Modifier;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.app.NotificationCompat;
import com.arkivanov.decompose.ExperimentalDecomposeApi;
import com.arkivanov.essenty.backhandler.BackEvent;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes10.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0001\u0018\u00002\u00020\u0001J\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0004H\u0096@¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0004H\u0096@¢\u0006\u0004\b\t\u0010\bRD\u0010\u0013\u001a2\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u00110\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0012RD\u0010\u0014\u001a2\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u00110\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0012R \u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00160\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0017R+\u0010 \u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u000f8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u0014\u0010#\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\"R\u0014\u0010$\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\"¨\u0006%"}, m150671d2 = {"Lcom/arkivanov/decompose/extensions/compose/stack/animation/predictiveback/DefaultPredictiveBackAnimatable;", "Lcom/arkivanov/decompose/extensions/compose/stack/animation/predictiveback/PredictiveBackAnimatable;", "Lcom/arkivanov/essenty/backhandler/BackEvent;", NotificationCompat.CATEGORY_EVENT, "", "a", "(Lcom/arkivanov/essenty/backhandler/BackEvent;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "c", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", NotificationCompat.CATEGORY_PROGRESS, "Lcom/arkivanov/essenty/backhandler/BackEvent$SwipeEdge;", "edge", "Landroidx/compose/ui/Modifier;", "Lkotlin/jvm/functions/Function2;", "getExitModifier", "getEnterModifier", "Landroidx/compose/animation/core/Animatable;", "Landroidx/compose/animation/core/AnimationVector1D;", "Landroidx/compose/animation/core/Animatable;", "progressAnimatable", "<set-?>", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Landroidx/compose/runtime/MutableState;", "f", "()Lcom/arkivanov/essenty/backhandler/BackEvent$SwipeEdge;", "g", "(Lcom/arkivanov/essenty/backhandler/BackEvent$SwipeEdge;)V", "swipeEdge", "e", "()Landroidx/compose/ui/Modifier;", "exitModifier", "enterModifier", "extensions-compose_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
@ExperimentalDecomposeApi
@SourceDebugExtension
public final class DefaultPredictiveBackAnimatable implements PredictiveBackAnimatable {

    /* JADX INFO: renamed from: e */
    public static final int f61401e = Animatable.f4765m;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Function2 getExitModifier;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Function2 getEnterModifier;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Animatable progressAnimatable;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final MutableState swipeEdge;

    /* JADX INFO: renamed from: f */
    private final BackEvent.SwipeEdge m54792f() {
        return (BackEvent.SwipeEdge) this.swipeEdge.getValue();
    }

    /* JADX INFO: renamed from: g */
    private final void m54793g(BackEvent.SwipeEdge swipeEdge) {
        this.swipeEdge.setValue(swipeEdge);
    }

    @Override // com.arkivanov.decompose.extensions.compose.stack.animation.predictiveback.PredictiveBackAnimatable
    /* JADX INFO: renamed from: a */
    public Object mo54767a(BackEvent backEvent, Continuation continuation) {
        m54793g(backEvent.getSwipeEdge());
        Object objM3196t = this.progressAnimatable.m3196t(Boxing.m151436d(backEvent.getProgress()), continuation);
        return objM3196t == IntrinsicsKt.m151432f() ? objM3196t : Unit.f175455a;
    }

    @Override // com.arkivanov.decompose.extensions.compose.stack.animation.predictiveback.PredictiveBackAnimatable
    /* JADX INFO: renamed from: b */
    public Object mo54768b(Continuation continuation) {
        Object objM3181f = Animatable.m3181f(this.progressAnimatable, Boxing.m151436d(0.0f), null, null, null, continuation, 14, null);
        return objM3181f == IntrinsicsKt.m151432f() ? objM3181f : Unit.f175455a;
    }

    @Override // com.arkivanov.decompose.extensions.compose.stack.animation.predictiveback.PredictiveBackAnimatable
    /* JADX INFO: renamed from: c */
    public Object mo54769c(Continuation continuation) {
        Object objM3181f = Animatable.m3181f(this.progressAnimatable, Boxing.m151436d(1.0f), null, null, null, continuation, 14, null);
        return objM3181f == IntrinsicsKt.m151432f() ? objM3181f : Unit.f175455a;
    }

    @Override // com.arkivanov.decompose.extensions.compose.stack.animation.predictiveback.PredictiveBackAnimatable
    /* JADX INFO: renamed from: d */
    public Modifier mo54770d() {
        return (Modifier) this.getEnterModifier.invoke(this.progressAnimatable.m3192m(), m54792f());
    }

    @Override // com.arkivanov.decompose.extensions.compose.stack.animation.predictiveback.PredictiveBackAnimatable
    /* JADX INFO: renamed from: e */
    public Modifier mo54771e() {
        return (Modifier) this.getExitModifier.invoke(this.progressAnimatable.m3192m(), m54792f());
    }
}
