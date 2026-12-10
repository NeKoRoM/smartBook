package com.kursx.smartbook.server;

import androidx.fragment.app.FragmentActivity;
import com.kursx.smartbook.p211db.table.BookEntity;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ \u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH¦@¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m150671d2 = {"Lcom/kursx/smartbook/server/EmphasisM;", "", "Landroidx/fragment/app/FragmentActivity;", "activity", "Lcom/kursx/smartbook/db/table/BookEntity;", "bookEntity", "", "a", "(Landroidx/fragment/app/FragmentActivity;Lcom/kursx/smartbook/db/table/BookEntity;)V", "", "from", "", "catchExceptions", "Lcom/kursx/smartbook/db/table/EmphasisEntity;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "server_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public interface EmphasisM {
    /* JADX INFO: renamed from: a */
    void mo104212a(FragmentActivity activity, BookEntity bookEntity);

    /* JADX INFO: renamed from: b */
    Object mo104213b(String str, boolean z2, Continuation continuation);
}
