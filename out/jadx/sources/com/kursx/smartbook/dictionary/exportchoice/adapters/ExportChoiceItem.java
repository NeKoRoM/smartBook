package com.kursx.smartbook.dictionary.exportchoice.adapters;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p012b.AbstractC3742q;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ4\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001d\u0010\u000e¨\u0006\u001f"}, m150671d2 = {"Lcom/kursx/smartbook/dictionary/exportchoice/adapters/ExportChoiceItem;", "", "", "id", "", "Lcom/kursx/smartbook/dictionary/exportchoice/adapters/ExportChoiceWordItem;", "items", "", "header", "<init>", "(JLjava/util/List;Ljava/lang/String;)V", "a", "(JLjava/util/List;Ljava/lang/String;)Lcom/kursx/smartbook/dictionary/exportchoice/adapters/ExportChoiceItem;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "J", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()J", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/util/List;", "e", "()Ljava/util/List;", "c", "Ljava/lang/String;", "dictionary_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final /* data */ class ExportChoiceItem {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final long id;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final List items;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    private final String header;

    public ExportChoiceItem(long j3, List items, String header) {
        Intrinsics.m151744j(items, "items");
        Intrinsics.m151744j(header, "header");
        this.id = j3;
        this.items = items;
        this.header = header;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ ExportChoiceItem m102388b(ExportChoiceItem exportChoiceItem, long j3, List list, String str, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            j3 = exportChoiceItem.id;
        }
        if ((i3 & 2) != 0) {
            list = exportChoiceItem.items;
        }
        if ((i3 & 4) != 0) {
            str = exportChoiceItem.header;
        }
        return exportChoiceItem.m102389a(j3, list, str);
    }

    /* JADX INFO: renamed from: a */
    public final ExportChoiceItem m102389a(long id, List items, String header) {
        Intrinsics.m151744j(items, "items");
        Intrinsics.m151744j(header, "header");
        return new ExportChoiceItem(id, items, header);
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getHeader() {
        return this.header;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final long getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final List getItems() {
        return this.items;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExportChoiceItem)) {
            return false;
        }
        ExportChoiceItem exportChoiceItem = (ExportChoiceItem) other;
        return this.id == exportChoiceItem.id && Intrinsics.m151739e(this.items, exportChoiceItem.items) && Intrinsics.m151739e(this.header, exportChoiceItem.header);
    }

    public int hashCode() {
        return (((AbstractC3742q.m42684a(this.id) * 31) + this.items.hashCode()) * 31) + this.header.hashCode();
    }

    public String toString() {
        return "ExportChoiceItem(id=" + this.id + ", items=" + this.items + ", header=" + this.header + ")";
    }
}
