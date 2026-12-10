package com.kursx.smartbook.p211db;

import android.database.Cursor;
import androidx.core.app.NotificationCompat;
import com.kursx.smartbook.shared.extensions.ExtensionsKt;
import com.mbridge.msdk.foundation.download.database.DownloadModel;
import java.io.Closeable;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.p400io.CloseableKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.db.NewDBImport$migrateBookStatistics$2", m151441f = "NewDBImport.kt", m151442l = {78}, m151443m = "invokeSuspend")
final class NewDBImport$migrateBookStatistics$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {

    /* JADX INFO: renamed from: l */
    Object f107687l;

    /* JADX INFO: renamed from: m */
    int f107688m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ NewDBImport f107689n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    NewDBImport$migrateBookStatistics$2(NewDBImport newDBImport, Continuation continuation) {
        super(2, continuation);
        this.f107689n = newDBImport;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new NewDBImport$migrateBookStatistics$2(this.f107689n, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((NewDBImport$migrateBookStatistics$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v9 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM108741m;
        Object objF = IntrinsicsKt.m151432f();
        ?? r2 = this.f107688m;
        try {
            if (r2 == 0) {
                ResultKt.m150695b(obj);
                Cursor cursorRawQuery = this.f107689n.getReadableDatabase().rawQuery("SELECT * FROM book_statistics", null);
                NewDBImport newDBImport = this.f107689n;
                int columnIndex = cursorRawQuery.getColumnIndex(DownloadModel.FILE_NAME);
                int columnIndex2 = cursorRawQuery.getColumnIndex("time");
                int columnIndex3 = cursorRawQuery.getColumnIndex("read_words");
                int columnIndex4 = cursorRawQuery.getColumnIndex(NotificationCompat.CATEGORY_PROGRESS);
                int columnIndex5 = cursorRawQuery.getColumnIndex("grade");
                int columnIndex6 = cursorRawQuery.getColumnIndex("clicks");
                int columnIndex7 = cursorRawQuery.getColumnIndex("finished");
                int columnIndex8 = cursorRawQuery.getColumnIndex("sent");
                Intrinsics.m151741g(cursorRawQuery);
                NewDBImport$migrateBookStatistics$2$1$1 newDBImport$migrateBookStatistics$2$1$1 = new NewDBImport$migrateBookStatistics$2$1$1(newDBImport, columnIndex, columnIndex2, columnIndex3, columnIndex4, columnIndex5, columnIndex6, columnIndex7, columnIndex8, null);
                this.f107687l = cursorRawQuery;
                this.f107688m = 1;
                objM108741m = ExtensionsKt.m108741m(cursorRawQuery, newDBImport$migrateBookStatistics$2$1$1, this);
                r2 = cursorRawQuery;
                if (objM108741m == objF) {
                    return objF;
                }
            } else {
                if (r2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Closeable closeable = (Closeable) this.f107687l;
                ResultKt.m150695b(obj);
                objM108741m = obj;
                r2 = closeable;
            }
            CloseableKt.m151481a(r2, null);
            return "";
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.m151481a(r2, th);
                throw th2;
            }
        }
    }
}
