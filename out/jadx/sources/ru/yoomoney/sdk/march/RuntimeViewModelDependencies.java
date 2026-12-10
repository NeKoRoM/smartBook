package ru.yoomoney.sdk.march;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0001\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0003*\u00020\u0001*\b\b\u0002\u0010\u0004*\u00020\u00012\u00020\u0001Bp\u0012\"\u0010\u0007\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0005\u0012\"\u0010\t\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0005\u0012\u001c\u0010\u000b\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00010\nø\u0001\u0000¢\u0006\u0004\b\f\u0010\rR6\u0010\u0007\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00058\u0006ø\u0001\u0000¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R6\u0010\t\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00058\u0006ø\u0001\u0000¢\u0006\f\n\u0004\b\u0010\u0010\u000f\u001a\u0004\b\u000e\u0010\u0011R0\u0010\u000b\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00010\n8\u0006ø\u0001\u0000¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0015"}, m150671d2 = {"Lru/yoomoney/sdk/march/RuntimeViewModelDependencies;", "", "STATE", "ACTION", "EFFECT", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "showState", "", "showEffect", "Lkotlin/Function1;", "source", "<init>", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;)V", "a", "Lkotlin/jvm/functions/Function2;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Lkotlin/jvm/functions/Function2;", "c", "Lkotlin/jvm/functions/Function1;", "()Lkotlin/jvm/functions/Function1;", "march_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class RuntimeViewModelDependencies<STATE, ACTION, EFFECT> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Function2 showState;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Function2 showEffect;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Function1 source;

    public RuntimeViewModelDependencies(Function2 showState, Function2 showEffect, Function1 source) {
        Intrinsics.m151744j(showState, "showState");
        Intrinsics.m151744j(showEffect, "showEffect");
        Intrinsics.m151744j(source, "source");
        this.showState = showState;
        this.showEffect = showEffect;
        this.source = source;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Function2 getShowEffect() {
        return this.showEffect;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Function2 getShowState() {
        return this.showState;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final Function1 getSource() {
        return this.source;
    }
}
