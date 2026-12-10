package com.kursx.smartbook.home.p216vm.mapper;

import com.kursx.smartbook.home.adapter.HomeAdapterItem;
import com.kursx.smartbook.p211db.table.NotificationEntity;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u001b\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\n\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bR \u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\f¨\u0006\r"}, m150671d2 = {"Lcom/kursx/smartbook/home/vm/mapper/NotificationItemMapper;", "Lkotlin/Function1;", "Lcom/kursx/smartbook/db/table/NotificationEntity;", "Lcom/kursx/smartbook/home/adapter/HomeAdapterItem$Notification;", "Lcom/kursx/smartbook/home/vm/HomeViewModelEvent;", "", "onEvent", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "notificationEntity", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/kursx/smartbook/db/table/NotificationEntity;)Lcom/kursx/smartbook/home/adapter/HomeAdapterItem$Notification;", "Lkotlin/jvm/functions/Function1;", "home_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class NotificationItemMapper implements Function1<NotificationEntity, HomeAdapterItem.Notification> {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Function1 onEvent;

    public NotificationItemMapper(Function1 onEvent) {
        Intrinsics.m151744j(onEvent, "onEvent");
        this.onEvent = onEvent;
    }

    @Override // kotlin.jvm.functions.Function1
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public HomeAdapterItem.Notification invoke(NotificationEntity notificationEntity) {
        Intrinsics.m151744j(notificationEntity, "notificationEntity");
        return new HomeAdapterItem.Notification(notificationEntity, this.onEvent);
    }
}
