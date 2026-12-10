package com.arkivanov.decompose.router.children;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u0000*\n\b\u0000\u0010\u0002 \u0001*\u00020\u00012\u00020\u0001:\u0001\nR\u0014\u0010\u0005\u001a\u00028\u00008&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00068&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\u000b"}, m150671d2 = {"Lcom/arkivanov/decompose/router/children/ChildNavState;", "", "C", "a", "()Ljava/lang/Object;", "configuration", "Lcom/arkivanov/decompose/router/children/ChildNavState$Status;", "getStatus", "()Lcom/arkivanov/decompose/router/children/ChildNavState$Status;", "status", "Status", "decompose_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
public interface ChildNavState<C> {

    /* JADX INFO: loaded from: classes.dex */
    @Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, m150671d2 = {"Lcom/arkivanov/decompose/router/children/ChildNavState$Status;", "", "<init>", "(Ljava/lang/String;I)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "f", "decompose_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
    public enum Status {
        DESTROYED,
        CREATED,
        STARTED,
        RESUMED;


        /* JADX INFO: renamed from: h */
        private static final /* synthetic */ EnumEntries f61529h = EnumEntriesKt.m151454a(m54899a());
    }

    /* JADX INFO: renamed from: a */
    Object mo54898a();

    Status getStatus();
}
