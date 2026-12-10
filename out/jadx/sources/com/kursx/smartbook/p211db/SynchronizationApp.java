package com.kursx.smartbook.p211db;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\bj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, m150671d2 = {"Lcom/kursx/smartbook/db/SynchronizationApp;", "", "", "id", "<init>", "(Ljava/lang/String;II)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "I", "()I", "c", "Companion", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "f", "g", "h", "db_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public enum SynchronizationApp {
    SmartBook(0),
    ReWord(1),
    SmartDictionary(2),
    Anki(3);


    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final int id;

    /* JADX INFO: renamed from: j */
    private static final /* synthetic */ EnumEntries f107757j = EnumEntriesKt.m151454a(m101396a());

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: loaded from: classes13.dex */
    @Metadata(m150670d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m150671d2 = {"Lcom/kursx/smartbook/db/SynchronizationApp$Companion;", "", "<init>", "()V", "", "id", "Lcom/kursx/smartbook/db/SynchronizationApp;", "a", "(I)Lcom/kursx/smartbook/db/SynchronizationApp;", "db_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    @SourceDebugExtension
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final SynchronizationApp m101398a(int id) {
            for (SynchronizationApp synchronizationApp : SynchronizationApp.values()) {
                if (synchronizationApp.getId() == id) {
                    Intrinsics.m151741g(synchronizationApp);
                    return synchronizationApp;
                }
            }
            synchronizationApp = null;
            Intrinsics.m151741g(synchronizationApp);
            return synchronizationApp;
        }
    }

    SynchronizationApp(int i3) {
        this.id = i3;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getId() {
        return this.id;
    }
}
