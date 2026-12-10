package com.arkivanov.mvikotlin.core.p039rx;

import com.arkivanov.mvikotlin.core.utils.Lock;
import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0000\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\u00020\u0002B\u001b\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00028\u0000¢\u0006\u0004\b\u000b\u0010\fR \u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00040\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\rR\u0014\u0010\u0010\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u000fR\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u00118\bX\u0088\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0018\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, m150671d2 = {"Lcom/arkivanov/mvikotlin/core/rx/Serializer;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", "Lkotlin/Function1;", "", "onValue", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "a", "()V", "value", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/Object;)V", "Lkotlin/jvm/functions/Function1;", "Lcom/arkivanov/mvikotlin/core/utils/Lock;", "Lcom/arkivanov/mvikotlin/core/utils/Lock;", "lock", "Lkotlin/collections/ArrayDeque;", "c", "Lkotlin/collections/ArrayDeque;", "queue", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Z", "isDraining", "mvikotlin_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
@SourceDebugExtension
public final class Serializer<T> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Function1 onValue;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Lock lock;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final ArrayDeque queue;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private boolean isDraining;

    public Serializer(Function1 onValue) {
        Intrinsics.m151744j(onValue, "onValue");
        this.onValue = onValue;
        this.lock = new Lock();
        this.queue = new ArrayDeque();
    }

    /* JADX INFO: renamed from: a */
    private final void m55217a() {
        Object objRemoveFirst;
        while (true) {
            synchronized (this.lock) {
                if (this.queue.isEmpty()) {
                    this.isDraining = false;
                    return;
                }
                objRemoveFirst = this.queue.removeFirst();
            }
            this.onValue.invoke(objRemoveFirst);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m55218b(Object value) {
        synchronized (this.lock) {
            this.queue.addLast(value);
            if (this.isDraining) {
                return;
            }
            this.isDraining = true;
            Unit unit = Unit.f175455a;
            m55217a();
        }
    }
}
