package com.kursx.smartbook.database.repository;

import com.kursx.smartbook.database.dao.NotTranslatableDao;
import com.kursx.smartbook.entities.Direction;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u001c\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J(\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\f\u0010\rJ(\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\u000f\u0010\rJ4\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00060\u00122\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\u00102\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\u0013\u0010\u0014J.\u0010\u0016\u001a\u00020\u00152\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\u00102\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\u0016\u0010\u0014J&\u0010\u0017\u001a\u00020\u000b2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\u00102\u0006\u0010\t\u001a\u00020\bH\u0086@¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0019¨\u0006\u001a"}, m150671d2 = {"Lcom/kursx/smartbook/database/repository/NotTranslatableRepository;", "", "Lcom/kursx/smartbook/database/dao/NotTranslatableDao;", "notTranslatableDao", "<init>", "(Lcom/kursx/smartbook/database/dao/NotTranslatableDao;)V", "", "text", "Lcom/kursx/smartbook/entities/Direction;", "direction", "translator", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Ljava/lang/String;Lcom/kursx/smartbook/entities/Direction;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "e", "", "words", "", "c", "(Ljava/lang/Iterable;Lcom/kursx/smartbook/entities/Direction;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/Iterable;Lcom/kursx/smartbook/entities/Direction;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/kursx/smartbook/database/dao/NotTranslatableDao;", "database_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class NotTranslatableRepository {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final NotTranslatableDao notTranslatableDao;

    public NotTranslatableRepository(NotTranslatableDao notTranslatableDao) {
        Intrinsics.m151744j(notTranslatableDao, "notTranslatableDao");
        this.notTranslatableDao = notTranslatableDao;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:36:0x00c4 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x00c2 -> B:37:0x00c5). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: a */
    public final java.lang.Object m101307a(java.lang.Iterable r10, com.kursx.smartbook.entities.Direction r11, java.lang.String r12, kotlin.coroutines.Continuation r13) {
        /*
            Method dump skipped, instruction units count: 238
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kursx.smartbook.database.repository.NotTranslatableRepository.m101307a(java.lang.Iterable, com.kursx.smartbook.entities.Direction, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00af  */
    /* JADX WARN: Code duplicated, block: B:38:0x00cd A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:39:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x00ce -> B:40:0x00cf). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: b */
    public final java.lang.Object m101308b(java.lang.Iterable r10, com.kursx.smartbook.entities.Direction r11, kotlin.coroutines.Continuation r12) {
        /*
            Method dump skipped, instruction units count: 248
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kursx.smartbook.database.repository.NotTranslatableRepository.m101308b(java.lang.Iterable, com.kursx.smartbook.entities.Direction, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:36:0x00d8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:37:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x00d9 -> B:38:0x00da). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: c */
    public final java.lang.Object m101309c(java.lang.Iterable r10, com.kursx.smartbook.entities.Direction r11, java.lang.String r12, kotlin.coroutines.Continuation r13) {
        /*
            Method dump skipped, instruction units count: 266
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kursx.smartbook.database.repository.NotTranslatableRepository.m101309c(java.lang.Iterable, com.kursx.smartbook.entities.Direction, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: renamed from: d */
    public final Object m101310d(String str, Direction direction, String str2, Continuation continuation) {
        Object objMo101177e = this.notTranslatableDao.mo101177e(str, str2, direction.getValue(), continuation);
        return objMo101177e == IntrinsicsKt.m151432f() ? objMo101177e : Unit.f175455a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: e */
    public final Object m101311e(String str, Direction direction, String str2, Continuation continuation) {
        NotTranslatableRepository$isNotTranslatable$1 notTranslatableRepository$isNotTranslatable$1;
        if (continuation instanceof NotTranslatableRepository$isNotTranslatable$1) {
            notTranslatableRepository$isNotTranslatable$1 = (NotTranslatableRepository$isNotTranslatable$1) continuation;
            int i3 = notTranslatableRepository$isNotTranslatable$1.f107581n;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                notTranslatableRepository$isNotTranslatable$1.f107581n = i3 - Integer.MIN_VALUE;
            } else {
                notTranslatableRepository$isNotTranslatable$1 = new NotTranslatableRepository$isNotTranslatable$1(this, continuation);
            }
        } else {
            notTranslatableRepository$isNotTranslatable$1 = new NotTranslatableRepository$isNotTranslatable$1(this, continuation);
        }
        Object objMo101173a = notTranslatableRepository$isNotTranslatable$1.f107579l;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = notTranslatableRepository$isNotTranslatable$1.f107581n;
        if (i4 == 0) {
            ResultKt.m150695b(objMo101173a);
            NotTranslatableDao notTranslatableDao = this.notTranslatableDao;
            String value = direction.getValue();
            notTranslatableRepository$isNotTranslatable$1.f107581n = 1;
            objMo101173a = notTranslatableDao.mo101173a(str, value, str2, notTranslatableRepository$isNotTranslatable$1);
            if (objMo101173a == objF) {
                return objF;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(objMo101173a);
        }
        return Boxing.m151433a(((Number) objMo101173a).intValue() > 0);
    }
}
