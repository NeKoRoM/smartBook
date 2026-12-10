package org.jetbrains.compose.resources.vector;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001:\u0001\nB\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\u000b"}, m150671d2 = {"Lorg/jetbrains/compose/resources/vector/BuildContext;", "", "<init>", "()V", "", "Lorg/jetbrains/compose/resources/vector/BuildContext$Group;", "a", "Ljava/util/List;", "()Ljava/util/List;", "currentGroups", "Group", "library_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
final class BuildContext {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final List currentGroups = new ArrayList();

    /* JADX INFO: loaded from: classes14.dex */
    @Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m150671d2 = {"Lorg/jetbrains/compose/resources/vector/BuildContext$Group;", "", "<init>", "(Ljava/lang/String;I)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "library_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
    public enum Group {
        Real,
        Virtual;


        /* JADX INFO: renamed from: f */
        private static final /* synthetic */ EnumEntries f186243f = EnumEntriesKt.m151454a(m163770a());
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final List getCurrentGroups() {
        return this.currentGroups;
    }
}
