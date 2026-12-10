package com.kursx.smartbook.p211db.table;

import com.kursx.smartbook.p211db.model.BaseEntity;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010 \n\u0002\b\b\u0018\u0000 \u001d2\u00020\u0001:\u0002\u001e\u001fB'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0010\u001a\u0004\b\u000b\u0010\u0012R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R!\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00020\u00188FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u000f\u0010\u001b¨\u0006 "}, m150671d2 = {"Lcom/kursx/smartbook/db/table/DividingEntity;", "Lcom/kursx/smartbook/db/model/BaseEntity;", "", "bookId", "", "chapter", "indexes", "Lcom/kursx/smartbook/db/table/DividingEntity$Type;", "type", "<init>", "(ILjava/lang/String;Ljava/lang/String;Lcom/kursx/smartbook/db/table/DividingEntity$Type;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "I", "getBookId", "()I", "c", "Ljava/lang/String;", "getChapter", "()Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "f", "Lcom/kursx/smartbook/db/table/DividingEntity$Type;", "getType", "()Lcom/kursx/smartbook/db/table/DividingEntity$Type;", "", "g", "Lkotlin/Lazy;", "()Ljava/util/List;", "indexesList", "h", "Type", "Companion", "db_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class DividingEntity extends BaseEntity {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final int bookId;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final String chapter;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final String indexes;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final Type type;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final Lazy indexesList;

    /* JADX INFO: loaded from: classes12.dex */
    @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\bj\u0002\b\t¨\u0006\n"}, m150671d2 = {"Lcom/kursx/smartbook/db/table/DividingEntity$Type;", "", "", "value", "<init>", "(Ljava/lang/String;II)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "I", "()I", "c", "db_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public enum Type {
        Paragraphs(0);


        /* JADX INFO: renamed from: f */
        private static final /* synthetic */ EnumEntries f108241f = EnumEntriesKt.m151454a(m101769a());

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final int value;

        Type(int i3) {
            this.value = i3;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final int getValue() {
            return this.value;
        }
    }

    public DividingEntity(int i3, String chapter, String indexes, Type type) {
        Intrinsics.m151744j(chapter, "chapter");
        Intrinsics.m151744j(indexes, "indexes");
        Intrinsics.m151744j(type, "type");
        this.bookId = i3;
        this.chapter = chapter;
        this.indexes = indexes;
        this.type = type;
        this.indexesList = LazyKt.m150666b(new Function0() { // from class: com.kursx.smartbook.db.table.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return DividingEntity.m101766d(this.f108269b);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final List m101766d(DividingEntity dividingEntity) {
        List listO0 = StringsKt.m157995O0(dividingEntity.indexes, new String[]{StringUtils.COMMA}, false, 0, 6, null);
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(listO0, 10));
        Iterator it = listO0.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(Integer.parseInt((String) it.next())));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getIndexes() {
        return this.indexes;
    }

    /* JADX INFO: renamed from: c */
    public final List m101768c() {
        return (List) this.indexesList.getValue();
    }
}
