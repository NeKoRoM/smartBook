package com.kursx.smartbook.book.text;

import com.kursx.smartbook.common.StringUtil;
import com.kursx.smartbook.p211db.OutOfMemoryBookException;
import com.kursx.smartbook.p211db.table.BookEntity;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b&\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J4\u0010\u000b\u001a\u00020\t2\"\u0010\n\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006H¦@¢\u0006\u0004\b\u000b\u0010\fJ&\u0010\u0012\u001a\u00020\u00112\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u0010\u001a\u00020\u000eH¦@¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u0007¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m150671d2 = {"Lcom/kursx/smartbook/book/text/BookTextProvider;", "", "Lcom/kursx/smartbook/db/table/BookEntity;", "bookEntity", "<init>", "(Lcom/kursx/smartbook/db/table/BookEntity;)V", "Lkotlin/Function2;", "", "Lkotlin/coroutines/Continuation;", "", "callback", "c", "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "", "chaptersPath", "bookmark", "Lcom/kursx/smartbook/book/text/dto/ChapterCountsDto;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/util/List;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "line", "e", "(Ljava/lang/String;)I", "a", "Lcom/kursx/smartbook/db/table/BookEntity;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Lcom/kursx/smartbook/db/table/BookEntity;", "book-text_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public abstract class BookTextProvider {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final BookEntity bookEntity;

    public BookTextProvider(BookEntity bookEntity) {
        Intrinsics.m151744j(bookEntity, "bookEntity");
        this.bookEntity = bookEntity;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static final Unit m100293f(Ref.IntRef intRef, String word) {
        Intrinsics.m151744j(word, "word");
        if (StringUtil.f107087a.m101065h(word)) {
            intRef.f175967b++;
        }
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: b */
    public abstract Object mo100294b(List list, int i3, Continuation continuation);

    /* JADX INFO: renamed from: c */
    public abstract Object mo100295c(Function2 function2, Continuation continuation);

    /* JADX INFO: renamed from: d, reason: from getter */
    public final BookEntity getBookEntity() {
        return this.bookEntity;
    }

    /* JADX INFO: renamed from: e */
    public final int m100297e(String line) throws OutOfMemoryBookException {
        Intrinsics.m151744j(line, "line");
        final Ref.IntRef intRef = new Ref.IntRef();
        try {
            StringUtil.f107087a.m101070m(this.bookEntity.m101715t(), line, new Function1() { // from class: com.kursx.smartbook.book.text.a
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return BookTextProvider.m100293f(intRef, (String) obj);
                }
            });
            return intRef.f175967b;
        } catch (OutOfMemoryError e3) {
            throw new OutOfMemoryBookException(e3);
        }
    }
}
