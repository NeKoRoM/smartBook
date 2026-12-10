package com.arkivanov.decompose.extensions.compose.stack.animation.predictiveback;

import androidx.compose.p005ui.Modifier;
import androidx.core.app.NotificationCompat;
import com.arkivanov.decompose.ExperimentalDecomposeApi;
import com.arkivanov.essenty.backhandler.BackEvent;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\bg\u0018\u00002\u00020\u0001J\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H¦@¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0004H¦@¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0004H¦@¢\u0006\u0004\b\t\u0010\bR\u0014\u0010\r\u001a\u00020\n8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u000f\u001a\u00020\n8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\f¨\u0006\u0010"}, m150671d2 = {"Lcom/arkivanov/decompose/extensions/compose/stack/animation/predictiveback/PredictiveBackAnimatable;", "", "Lcom/arkivanov/essenty/backhandler/BackEvent;", NotificationCompat.CATEGORY_EVENT, "", "a", "(Lcom/arkivanov/essenty/backhandler/BackEvent;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "c", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/compose/ui/Modifier;", "e", "()Landroidx/compose/ui/Modifier;", "exitModifier", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "enterModifier", "extensions-compose_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
@ExperimentalDecomposeApi
public interface PredictiveBackAnimatable {
    /* JADX INFO: renamed from: a */
    Object mo54767a(BackEvent backEvent, Continuation continuation);

    /* JADX INFO: renamed from: b */
    Object mo54768b(Continuation continuation);

    /* JADX INFO: renamed from: c */
    Object mo54769c(Continuation continuation);

    /* JADX INFO: renamed from: d */
    Modifier mo54770d();

    /* JADX INFO: renamed from: e */
    Modifier mo54771e();
}
