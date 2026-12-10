package com.kursx.smartbook.book.text;

import com.kursx.smartbook.book.text.dto.ChapterCountsDto;
import com.kursx.smartbook.common.files.FilesManager;
import com.kursx.smartbook.p211db.table.BookEntity;
import com.kursx.smartbook.shared.model.SbParagraph;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ.\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\u000e0\rj\b\u0012\u0004\u0012\u00020\u000e`\u000f2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0086@¢\u0006\u0004\b\u0010\u0010\u0011J4\u0010\u0018\u001a\u00020\u00152\"\u0010\u0017\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0013\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u0012H\u0096@¢\u0006\u0004\b\u0018\u0010\u0019J&\u0010\u001c\u001a\u00020\u001b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u001a\u001a\u00020\u000bH\u0096@¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001eR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u001f¨\u0006 "}, m150671d2 = {"Lcom/kursx/smartbook/book/text/TxtBookTextProvider;", "Lcom/kursx/smartbook/book/text/BookTextProvider;", "Lcom/kursx/smartbook/db/table/BookEntity;", "bookEntity", "Lcom/kursx/smartbook/common/files/FilesManager;", "filesManager", "", "parseTranslation", "<init>", "(Lcom/kursx/smartbook/db/table/BookEntity;Lcom/kursx/smartbook/common/files/FilesManager;Z)V", "", "", "chaptersPath", "Ljava/util/ArrayList;", "Lcom/kursx/smartbook/shared/model/SbParagraph;", "Lkotlin/collections/ArrayList;", "i", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/Function2;", "", "Lkotlin/coroutines/Continuation;", "", "", "callback", "c", "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "bookmark", "Lcom/kursx/smartbook/book/text/dto/ChapterCountsDto;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/util/List;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/kursx/smartbook/common/files/FilesManager;", "Z", "book-text_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class TxtBookTextProvider extends BookTextProvider {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final FilesManager filesManager;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final boolean parseTranslation;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TxtBookTextProvider(BookEntity bookEntity, FilesManager filesManager, boolean z2) {
        super(bookEntity);
        Intrinsics.m151744j(bookEntity, "bookEntity");
        Intrinsics.m151744j(filesManager, "filesManager");
        this.filesManager = filesManager;
        this.parseTranslation = z2;
    }

    public /* synthetic */ TxtBookTextProvider(BookEntity bookEntity, FilesManager filesManager, boolean z2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(bookEntity, filesManager, (i3 & 4) != 0 ? false : z2);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.kursx.smartbook.book.text.BookTextProvider
    /* JADX INFO: renamed from: b */
    public Object mo100294b(List list, int i3, Continuation continuation) {
        TxtBookTextProvider$chapterCounts$1 txtBookTextProvider$chapterCounts$1;
        TxtBookTextProvider txtBookTextProvider;
        Ref.IntRef intRef;
        Ref.IntRef intRef2;
        if (continuation instanceof TxtBookTextProvider$chapterCounts$1) {
            txtBookTextProvider$chapterCounts$1 = (TxtBookTextProvider$chapterCounts$1) continuation;
            int i4 = txtBookTextProvider$chapterCounts$1.f106044r;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                txtBookTextProvider$chapterCounts$1.f106044r = i4 - Integer.MIN_VALUE;
            } else {
                txtBookTextProvider$chapterCounts$1 = new TxtBookTextProvider$chapterCounts$1(this, continuation);
            }
        } else {
            txtBookTextProvider$chapterCounts$1 = new TxtBookTextProvider$chapterCounts$1(this, continuation);
        }
        Object obj = txtBookTextProvider$chapterCounts$1.f106042p;
        Object objF = IntrinsicsKt.m151432f();
        int i5 = txtBookTextProvider$chapterCounts$1.f106044r;
        if (i5 == 0) {
            ResultKt.m150695b(obj);
            Ref.IntRef intRef3 = new Ref.IntRef();
            Ref.IntRef intRef4 = new Ref.IntRef();
            txtBookTextProvider$chapterCounts$1.f106038l = this;
            txtBookTextProvider$chapterCounts$1.f106039m = intRef3;
            txtBookTextProvider$chapterCounts$1.f106040n = intRef4;
            txtBookTextProvider$chapterCounts$1.f106041o = i3;
            txtBookTextProvider$chapterCounts$1.f106044r = 1;
            Object objM100360i = m100360i(list, txtBookTextProvider$chapterCounts$1);
            if (objM100360i == objF) {
                return objF;
            }
            txtBookTextProvider = this;
            intRef = intRef3;
            obj = objM100360i;
            intRef2 = intRef4;
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i3 = txtBookTextProvider$chapterCounts$1.f106041o;
            intRef2 = (Ref.IntRef) txtBookTextProvider$chapterCounts$1.f106040n;
            intRef = (Ref.IntRef) txtBookTextProvider$chapterCounts$1.f106039m;
            txtBookTextProvider = (TxtBookTextProvider) txtBookTextProvider$chapterCounts$1.f106038l;
            ResultKt.m150695b(obj);
        }
        ArrayList arrayList = (ArrayList) obj;
        int i6 = 0;
        for (Object obj2 : arrayList) {
            int i7 = i6 + 1;
            if (i6 < 0) {
                CollectionsKt.m151052x();
            }
            SbParagraph sbParagraph = (SbParagraph) obj2;
            if (i3 == 0 || i6 <= i3) {
                intRef.f175967b += txtBookTextProvider.m100297e(sbParagraph.m108882a());
                intRef2.f175967b += sbParagraph.m108882a().length();
            }
            i6 = i7;
        }
        return new ChapterCountsDto(intRef.f175967b, intRef2.f175967b, arrayList.size());
    }

    /* JADX WARN: Code duplicated, block: B:19:0x007c  */
    /* JADX WARN: Code duplicated, block: B:21:0x00a3 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:22:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:26:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:34:0x00d6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:? A[LOOP:0: B:24:0x00b3->B:36:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // com.kursx.smartbook.book.text.BookTextProvider
    /* JADX INFO: renamed from: c */
    public java.lang.Object mo100295c(kotlin.jvm.functions.Function2 r11, kotlin.coroutines.Continuation r12) {
        /*
            Method dump skipped, instruction units count: 221
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kursx.smartbook.book.text.TxtBookTextProvider.mo100295c(kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: renamed from: i */
    public final Object m100360i(List list, Continuation continuation) {
        return BuildersKt.m158288g(Dispatchers.m158454b(), new TxtBookTextProvider$getParagraphs$2(this, list, null), continuation);
    }
}
