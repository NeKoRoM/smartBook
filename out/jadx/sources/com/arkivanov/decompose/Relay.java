package com.arkivanov.decompose;

import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Iterator;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0003\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u0015\u0010\b\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00028\u0000¢\u0006\u0004\b\b\u0010\tJ!\u0010\r\u001a\u00020\f2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00050\n¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0014R\u0016\u0010\u0018\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\u0017R(\u0010\u001b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00050\n0\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u001a¨\u0006\u001c"}, m150671d2 = {"Lcom/arkivanov/decompose/Relay;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", "<init>", "()V", "", "c", "value", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/Object;)V", "Lkotlin/Function1;", "observer", "Lcom/arkivanov/decompose/Cancellation;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lkotlin/jvm/functions/Function1;)Lcom/arkivanov/decompose/Cancellation;", "Lcom/arkivanov/decompose/Lock;", "a", "Lcom/arkivanov/decompose/Lock;", "lock", "Lkotlin/collections/ArrayDeque;", "Lkotlin/collections/ArrayDeque;", "queue", "", "Z", "isDraining", "", "Ljava/util/Set;", "observers", "decompose_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
@SourceDebugExtension
public final class Relay<T> {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private boolean isDraining;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Lock lock = new Lock();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final ArrayDeque queue = new ArrayDeque();

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private Set observers = SetsKt.m151242e();

    /* JADX INFO: renamed from: c */
    private final void m54629c() {
        Object objRemoveFirst;
        Set set;
        while (true) {
            synchronized (this.lock) {
                if (this.queue.isEmpty()) {
                    this.isDraining = false;
                    return;
                } else {
                    objRemoveFirst = this.queue.removeFirst();
                    set = this.observers;
                    Unit unit = Unit.f175455a;
                }
            }
            Iterator<T> it = set.iterator();
            while (it.hasNext()) {
                ((Function1) it.next()).invoke(objRemoveFirst);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static final void m54630e(Relay this$0, Function1 observer) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(observer, "$observer");
        synchronized (this$0.lock) {
            this$0.observers = SetsKt.m151248k(this$0.observers, observer);
            Unit unit = Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m54631b(Object value) {
        synchronized (this.lock) {
            this.queue.addLast(value);
            if (this.isDraining) {
                return;
            }
            this.isDraining = true;
            Unit unit = Unit.f175455a;
            m54629c();
        }
    }

    /* JADX INFO: renamed from: d */
    public final Cancellation m54632d(final Function1 observer) {
        Intrinsics.m151744j(observer, "observer");
        synchronized (this.lock) {
            this.observers = SetsKt.m151250m(this.observers, observer);
            Unit unit = Unit.f175455a;
        }
        return new Cancellation() { // from class: com.arkivanov.decompose.a
            @Override // com.arkivanov.decompose.Cancellation
            public final void cancel() {
                Relay.m54630e(this.f61157a, observer);
            }
        };
    }
}
