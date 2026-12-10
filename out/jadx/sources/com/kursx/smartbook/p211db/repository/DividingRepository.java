package com.kursx.smartbook.p211db.repository;

import com.kursx.smartbook.database.dao.DividingDao;
import com.kursx.smartbook.p211db.table.BookEntity;
import com.kursx.smartbook.p211db.table.Bookmark;
import com.kursx.smartbook.p211db.table.DividingEntity;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import tables.Dividing;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u001b\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ+\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\n¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001a\u001a\u00020\u00142\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0014H\u0086@¢\u0006\u0004\b\u001c\u0010\u001dJ\"\u0010\u001e\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0086@¢\u0006\u0004\b\u001e\u0010\u001fJ\"\u0010\"\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010!\u001a\u00020 H\u0086@¢\u0006\u0004\b\"\u0010#R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010&¨\u0006'"}, m150671d2 = {"Lcom/kursx/smartbook/db/repository/DividingRepository;", "", "Lkotlinx/coroutines/CoroutineScope;", "applicationScope", "Lcom/kursx/smartbook/database/dao/DividingDao;", "dao", "<init>", "(Lkotlinx/coroutines/CoroutineScope;Lcom/kursx/smartbook/database/dao/DividingDao;)V", "Ltables/Dividing;", "dividing", "Lcom/kursx/smartbook/db/table/DividingEntity;", "h", "(Ltables/Dividing;)Lcom/kursx/smartbook/db/table/DividingEntity;", "Lcom/kursx/smartbook/db/table/BookEntity;", "book", "Lcom/kursx/smartbook/db/table/Bookmark;", "bookmark", "", "", "indexes", "", "g", "(Lcom/kursx/smartbook/db/table/BookEntity;Lcom/kursx/smartbook/db/table/Bookmark;Ljava/util/List;)V", "dividingEntity", "c", "(Lcom/kursx/smartbook/db/table/DividingEntity;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/kursx/smartbook/db/table/BookEntity;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "e", "(Lcom/kursx/smartbook/db/table/BookEntity;Lcom/kursx/smartbook/db/table/Bookmark;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "chapter", "f", "(Lcom/kursx/smartbook/db/table/BookEntity;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Lkotlinx/coroutines/CoroutineScope;", "Lcom/kursx/smartbook/database/dao/DividingDao;", "db_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class DividingRepository {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final CoroutineScope applicationScope;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final DividingDao dao;

    public DividingRepository(CoroutineScope applicationScope, DividingDao dao) {
        Intrinsics.m151744j(applicationScope, "applicationScope");
        Intrinsics.m151744j(dao, "dao");
        this.applicationScope = applicationScope;
        this.dao = dao;
    }

    /* JADX INFO: renamed from: h */
    private final DividingEntity m101570h(Dividing dividing) {
        DividingEntity dividingEntity = new DividingEntity((int) dividing.getBook_id(), dividing.getChapter(), dividing.getIndexes(), dividing.getType() == 0 ? DividingEntity.Type.Paragraphs : DividingEntity.Type.Paragraphs);
        dividingEntity.setId((int) dividing.get_id());
        return dividingEntity;
    }

    /* JADX INFO: renamed from: b */
    public final void m101571b(BookEntity book) {
        Intrinsics.m151744j(book, "book");
        BuildersKt__Builders_commonKt.m158294d(this.applicationScope, null, null, new DividingRepository$delete$2(this, book, null), 3, null);
    }

    /* JADX INFO: renamed from: c */
    public final void m101572c(DividingEntity dividingEntity) {
        Intrinsics.m151744j(dividingEntity, "dividingEntity");
        BuildersKt__Builders_commonKt.m158294d(this.applicationScope, null, null, new DividingRepository$delete$1(this, dividingEntity, null), 3, null);
    }

    /* JADX INFO: renamed from: d */
    public final Object m101573d(Continuation continuation) {
        Object objMo101153d = this.dao.mo101153d(continuation);
        return objMo101153d == IntrinsicsKt.m151432f() ? objMo101153d : Unit.f175455a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: e */
    public final Object m101574e(BookEntity bookEntity, Bookmark bookmark, Continuation continuation) {
        DividingRepository$getBy$1 dividingRepository$getBy$1;
        DividingRepository dividingRepository;
        if (continuation instanceof DividingRepository$getBy$1) {
            dividingRepository$getBy$1 = (DividingRepository$getBy$1) continuation;
            int i3 = dividingRepository$getBy$1.f107985o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                dividingRepository$getBy$1.f107985o = i3 - Integer.MIN_VALUE;
            } else {
                dividingRepository$getBy$1 = new DividingRepository$getBy$1(this, continuation);
            }
        } else {
            dividingRepository$getBy$1 = new DividingRepository$getBy$1(this, continuation);
        }
        Object objMo101152c = dividingRepository$getBy$1.f107983m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = dividingRepository$getBy$1.f107985o;
        if (i4 == 0) {
            ResultKt.m150695b(objMo101152c);
            DividingDao dividingDao = this.dao;
            int id = bookEntity.getId();
            String chapterPath = bookmark.getChapterPath();
            int value = DividingEntity.Type.Paragraphs.getValue();
            dividingRepository$getBy$1.f107982l = this;
            dividingRepository$getBy$1.f107985o = 1;
            objMo101152c = dividingDao.mo101152c(id, chapterPath, value, dividingRepository$getBy$1);
            if (objMo101152c == objF) {
                return objF;
            }
            dividingRepository = this;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            dividingRepository = (DividingRepository) dividingRepository$getBy$1.f107982l;
            ResultKt.m150695b(objMo101152c);
        }
        Dividing dividing = (Dividing) objMo101152c;
        if (dividing != null) {
            return dividingRepository.m101570h(dividing);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: f */
    public final Object m101575f(BookEntity bookEntity, String str, Continuation continuation) {
        DividingRepository$getBy$3 dividingRepository$getBy$3;
        DividingRepository dividingRepository;
        if (continuation instanceof DividingRepository$getBy$3) {
            dividingRepository$getBy$3 = (DividingRepository$getBy$3) continuation;
            int i3 = dividingRepository$getBy$3.f107989o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                dividingRepository$getBy$3.f107989o = i3 - Integer.MIN_VALUE;
            } else {
                dividingRepository$getBy$3 = new DividingRepository$getBy$3(this, continuation);
            }
        } else {
            dividingRepository$getBy$3 = new DividingRepository$getBy$3(this, continuation);
        }
        Object objMo101152c = dividingRepository$getBy$3.f107987m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = dividingRepository$getBy$3.f107989o;
        if (i4 == 0) {
            ResultKt.m150695b(objMo101152c);
            DividingDao dividingDao = this.dao;
            int id = bookEntity.getId();
            int value = DividingEntity.Type.Paragraphs.getValue();
            dividingRepository$getBy$3.f107986l = this;
            dividingRepository$getBy$3.f107989o = 1;
            objMo101152c = dividingDao.mo101152c(id, str, value, dividingRepository$getBy$3);
            if (objMo101152c == objF) {
                return objF;
            }
            dividingRepository = this;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            dividingRepository = (DividingRepository) dividingRepository$getBy$3.f107986l;
            ResultKt.m150695b(objMo101152c);
        }
        Dividing dividing = (Dividing) objMo101152c;
        if (dividing != null) {
            return dividingRepository.m101570h(dividing);
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    public final void m101576g(BookEntity book, Bookmark bookmark, List indexes) {
        Intrinsics.m151744j(book, "book");
        Intrinsics.m151744j(bookmark, "bookmark");
        Intrinsics.m151744j(indexes, "indexes");
        if (indexes.isEmpty()) {
            return;
        }
        BuildersKt__Builders_commonKt.m158294d(this.applicationScope, null, null, new DividingRepository$insert$1(this, book, bookmark, indexes, null), 3, null);
    }
}
