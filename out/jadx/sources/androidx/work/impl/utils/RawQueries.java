package androidx.work.impl.utils;

import androidx.sqlite.p010db.SimpleSQLiteQuery;
import androidx.sqlite.p010db.SupportSQLiteQuery;
import androidx.work.WorkInfo;
import androidx.work.WorkQuery;
import androidx.work.impl.model.WorkTypeConverters;
import com.kursx.smartbook.p211db.model.Word;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a#\u0010\n\u001a\u00020\t2\n\u0010\u0006\u001a\u00060\u0004j\u0002`\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m150671d2 = {"Landroidx/work/WorkQuery;", "Landroidx/sqlite/db/SupportSQLiteQuery;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/work/WorkQuery;)Landroidx/sqlite/db/SupportSQLiteQuery;", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "builder", "", "count", "", "a", "(Ljava/lang/StringBuilder;I)V", "work-runtime_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@JvmName
@SourceDebugExtension
public final class RawQueries {
    /* JADX INFO: renamed from: a */
    private static final void m42491a(StringBuilder sb, int i3) {
        if (i3 <= 0) {
            return;
        }
        ArrayList arrayList = new ArrayList(i3);
        for (int i4 = 0; i4 < i3; i4++) {
            arrayList.add("?");
        }
        sb.append(CollectionsKt.m151091E0(arrayList, StringUtils.COMMA, null, null, 0, null, null, 62, null));
    }

    /* JADX INFO: renamed from: b */
    public static final SupportSQLiteQuery m42492b(WorkQuery workQuery) {
        Intrinsics.m151744j(workQuery, "<this>");
        ArrayList arrayList = new ArrayList();
        StringBuilder sb = new StringBuilder("SELECT * FROM workspec");
        List states = workQuery.m41949b();
        Intrinsics.m151743i(states, "states");
        String str = " AND";
        String str2 = " WHERE";
        if (!states.isEmpty()) {
            List states2 = workQuery.m41949b();
            Intrinsics.m151743i(states2, "states");
            List<WorkInfo.State> list = states2;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.m151055y(list, 10));
            for (WorkInfo.State state : list) {
                Intrinsics.m151741g(state);
                arrayList2.add(Integer.valueOf(WorkTypeConverters.m42426j(state)));
            }
            sb.append(" WHERE state IN (");
            m42491a(sb, arrayList2.size());
            sb.append(")");
            arrayList.addAll(arrayList2);
            str2 = " AND";
        }
        List ids = workQuery.m41948a();
        Intrinsics.m151743i(ids, "ids");
        if (!ids.isEmpty()) {
            List ids2 = workQuery.m41948a();
            Intrinsics.m151743i(ids2, "ids");
            List list2 = ids2;
            ArrayList arrayList3 = new ArrayList(CollectionsKt.m151055y(list2, 10));
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                arrayList3.add(((UUID) it.next()).toString());
            }
            sb.append(str2 + " id IN (");
            m42491a(sb, workQuery.m41948a().size());
            sb.append(")");
            arrayList.addAll(arrayList3);
            str2 = " AND";
        }
        List tags = workQuery.m41950c();
        Intrinsics.m151743i(tags, "tags");
        if (tags.isEmpty()) {
            str = str2;
        } else {
            sb.append(str2 + " id IN (SELECT work_spec_id FROM worktag WHERE tag IN (");
            m42491a(sb, workQuery.m41950c().size());
            sb.append("))");
            List tags2 = workQuery.m41950c();
            Intrinsics.m151743i(tags2, "tags");
            arrayList.addAll(tags2);
        }
        List uniqueWorkNames = workQuery.m41951d();
        Intrinsics.m151743i(uniqueWorkNames, "uniqueWorkNames");
        if (!uniqueWorkNames.isEmpty()) {
            sb.append(str + " id IN (SELECT work_spec_id FROM workname WHERE name IN (");
            m42491a(sb, workQuery.m41951d().size());
            sb.append("))");
            List uniqueWorkNames2 = workQuery.m41951d();
            Intrinsics.m151743i(uniqueWorkNames2, "uniqueWorkNames");
            arrayList.addAll(uniqueWorkNames2);
        }
        sb.append(Word.TAGS_SPLITTER);
        String string = sb.toString();
        Intrinsics.m151743i(string, "builder.toString()");
        return new SimpleSQLiteQuery(string, arrayList.toArray(new Object[0]));
    }
}
