package com.kursx.smartbook.server;

import com.json.C14170v8;
import com.kursx.smartbook.entities.Direction;
import com.kursx.smartbook.entities.Translator;
import com.kursx.smartbook.p211db.table.BookEntity;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.io.File;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\f\bf\u0018\u00002\u00020\u0001JJ\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\u0010\t\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\u0007H¦@¢\u0006\u0004\b\f\u0010\rJ3\u0010\u0013\u001a\u00020\u00122\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u000eH&¢\u0006\u0004\b\u0013\u0010\u0014J%\u0010\u0018\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0016\u001a\u00020\u00152\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0007H&¢\u0006\u0004\b\u0018\u0010\u0019J;\u0010\u001f\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u001a2\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u001d0\u001cH&¢\u0006\u0004\b\u001f\u0010 J?\u0010\"\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\u0010\t\u001a\u0004\u0018\u00010\u0007H&¢\u0006\u0004\b\"\u0010#J+\u0010$\u001a\u00020\u001d2\u0006\u0010\u001b\u001a\u00020\u001a2\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u001d0\u001cH&¢\u0006\u0004\b$\u0010%J\u0019\u0010'\u001a\u0004\u0018\u00010\u00152\u0006\u0010&\u001a\u00020\u0007H&¢\u0006\u0004\b'\u0010(¨\u0006)"}, m150671d2 = {"Lcom/kursx/smartbook/server/Server;", "", "Lcom/kursx/smartbook/entities/Translator;", "translator", "Lcom/kursx/smartbook/entities/Direction;", "direction", "", "", "text", "book", "context", "Lcom/kursx/smartbook/server/ServerTranslation;", "e", "(Lcom/kursx/smartbook/entities/Translator;Lcom/kursx/smartbook/entities/Direction;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "time", "clicks", "words", "", "g", "(Ljava/lang/String;IILjava/lang/Integer;)Z", "Lcom/kursx/smartbook/db/table/BookEntity;", "bookEntity", "type", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/kursx/smartbook/db/table/BookEntity;Ljava/lang/String;)Ljava/lang/Boolean;", "Ljava/io/File;", C14170v8.h.f104164b, "Lkotlin/Function1;", "", "downloadHandler", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lcom/kursx/smartbook/db/table/BookEntity;Ljava/lang/String;Ljava/io/File;Lkotlin/jvm/functions/Function1;)Z", "wordsList", "a", "(Lcom/kursx/smartbook/entities/Translator;Lcom/kursx/smartbook/entities/Direction;Ljava/util/List;Ljava/lang/String;)Ljava/util/List;", "f", "(Ljava/io/File;Lkotlin/jvm/functions/Function1;)V", "hash", "c", "(Ljava/lang/String;)Lcom/kursx/smartbook/db/table/BookEntity;", "server_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public interface Server {

    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class DefaultImpls {
        /* JADX INFO: renamed from: a */
        public static /* synthetic */ Boolean m106080a(Server server, BookEntity bookEntity, String str, int i3, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: checkParallelTranslation");
            }
            if ((i3 & 2) != 0) {
                str = null;
            }
            return server.mo106074b(bookEntity, str);
        }
    }

    /* JADX INFO: renamed from: a */
    List mo106073a(Translator translator, Direction direction, List wordsList, String book);

    /* JADX INFO: renamed from: b */
    Boolean mo106074b(BookEntity bookEntity, String type);

    /* JADX INFO: renamed from: c */
    BookEntity mo106075c(String hash);

    /* JADX INFO: renamed from: d */
    boolean mo106076d(BookEntity bookEntity, String type, File file, Function1 downloadHandler);

    /* JADX INFO: renamed from: e */
    Object mo106077e(Translator translator, Direction direction, List list, String str, String str2, Continuation continuation);

    /* JADX INFO: renamed from: f */
    void mo106078f(File file, Function1 downloadHandler);

    /* JADX INFO: renamed from: g */
    boolean mo106079g(String book, int time, int clicks, Integer words);
}
