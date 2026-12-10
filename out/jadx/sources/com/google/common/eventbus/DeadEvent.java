package com.google.common.eventbus;

import androidx.core.app.NotificationCompat;
import com.google.common.base.MoreObjects;

/* JADX INFO: loaded from: classes7.dex */
@ElementTypesAreNonnullByDefault
public class DeadEvent {

    /* JADX INFO: renamed from: a */
    private final Object f87500a;

    /* JADX INFO: renamed from: b */
    private final Object f87501b;

    public String toString() {
        return MoreObjects.m79259c(this).m79269d("source", this.f87500a).m79269d(NotificationCompat.CATEGORY_EVENT, this.f87501b).toString();
    }
}
