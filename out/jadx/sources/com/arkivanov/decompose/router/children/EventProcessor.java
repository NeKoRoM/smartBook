package com.arkivanov.decompose.router.children;

import androidx.core.app.NotificationCompat;
import com.arkivanov.decompose.mainthread.CheckMainThreadKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u0000*\n\b\u0000\u0010\u0002 \u0000*\u00020\u00012\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001b\u0010\b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0004\b\b\u0010\tR$\u0010\r\u001a\u0012\u0012\u0004\u0012\u00028\u00000\nj\b\u0012\u0004\u0012\u00028\u0000`\u000b8\bX\u0088\u0004¢\u0006\u0006\n\u0004\b\b\u0010\fR.\u0010\u0011\u001a\u001a\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0004\u0012\u00028\u0000\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u000e8\b@\bX\u0088\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, m150671d2 = {"Lcom/arkivanov/decompose/router/children/EventProcessor;", "", "E", "<init>", "()V", "Lcom/arkivanov/decompose/router/children/NavEvent;", NotificationCompat.CATEGORY_EVENT, "", "a", "(Lcom/arkivanov/decompose/router/children/NavEvent;)V", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "Ljava/util/ArrayList;", "pendingEvents", "Lcom/arkivanov/decompose/router/children/Holder;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/arkivanov/decompose/router/children/Holder;", "holder", "decompose_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
@SourceDebugExtension
final class EventProcessor<E> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final ArrayList pendingEvents = new ArrayList();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private Holder holder;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public final void m54930a(NavEvent event) {
        Intrinsics.m151744j(event, "event");
        CheckMainThreadKt.m54885a();
        if (event instanceof NavEvent.Event) {
            Holder holder = this.holder;
            if (holder == null) {
                this.pendingEvents.add(((NavEvent.Event) event).getAndroidx.core.app.NotificationCompat.CATEGORY_EVENT java.lang.String());
                return;
            } else {
                if (holder != null) {
                    holder.m54934c(((NavEvent.Event) event).getAndroidx.core.app.NotificationCompat.CATEGORY_EVENT java.lang.String());
                    return;
                }
                return;
            }
        }
        if (event instanceof NavEvent.Back) {
            Holder holder2 = this.holder;
            if (holder2 != null) {
                holder2.m54932a();
                return;
            }
            return;
        }
        if (event instanceof NavEvent.Init) {
            NavEvent.Init init = (NavEvent.Init) event;
            this.holder = init.getHolder();
            ArrayList arrayList = this.pendingEvents;
            Holder holder3 = init.getHolder();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                holder3.m54934c(it.next());
            }
            this.pendingEvents.clear();
        }
    }
}
