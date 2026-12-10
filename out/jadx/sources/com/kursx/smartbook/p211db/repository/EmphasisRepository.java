package com.kursx.smartbook.p211db.repository;

import com.json.C13371cr;
import com.kursx.smartbook.database.dao.EmphasisDao;
import com.kursx.smartbook.p211db.table.EmphasisEntity;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import tables.Emphasis;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u001b\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000e\u001a\u00020\rH\u0086@¢\u0006\u0004\b\u000f\u0010\u0010J\u0018\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\rH\u0086@¢\u0006\u0004\b\u0012\u0010\u0010J\u0018\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\rH\u0086@¢\u0006\u0004\b\u0014\u0010\u0010J\u0016\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\n0\u0015H\u0086@¢\u0006\u0004\b\u0016\u0010\u0017J7\u0010\u001b\u001a\u00020\u00132\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\r2\u0018\u0010\u001a\u001a\u0014\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00130\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ \u0010\u001e\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\rH\u0086@¢\u0006\u0004\b\u001e\u0010\u001fJ\u0018\u0010 \u001a\u00020\u00132\u0006\u0010\t\u001a\u00020\nH\u0086@¢\u0006\u0004\b \u0010!R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\"R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010#¨\u0006$"}, m150671d2 = {"Lcom/kursx/smartbook/db/repository/EmphasisRepository;", "", "Lkotlinx/coroutines/CoroutineScope;", "applicationScope", "Lcom/kursx/smartbook/database/dao/EmphasisDao;", "emphasisDao", "<init>", "(Lkotlinx/coroutines/CoroutineScope;Lcom/kursx/smartbook/database/dao/EmphasisDao;)V", "Ltables/Emphasis;", "emphasis", "Lcom/kursx/smartbook/db/table/EmphasisEntity;", "g", "(Ltables/Emphasis;)Lcom/kursx/smartbook/db/table/EmphasisEntity;", "", "hash", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "a", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "", "e", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", C13371cr.f99728n, "Lkotlin/Function2;", "addEmphasisCallback", "c", "(Lcom/kursx/smartbook/db/table/EmphasisEntity;Ljava/lang/String;Lkotlin/jvm/functions/Function2;)V", "result", "h", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "f", "(Lcom/kursx/smartbook/db/table/EmphasisEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlinx/coroutines/CoroutineScope;", "Lcom/kursx/smartbook/database/dao/EmphasisDao;", "db_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class EmphasisRepository {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final CoroutineScope applicationScope;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final EmphasisDao emphasisDao;

    public EmphasisRepository(CoroutineScope applicationScope, EmphasisDao emphasisDao) {
        Intrinsics.m151744j(applicationScope, "applicationScope");
        Intrinsics.m151744j(emphasisDao, "emphasisDao");
        this.applicationScope = applicationScope;
        this.emphasisDao = emphasisDao;
    }

    /* JADX INFO: renamed from: g */
    private final EmphasisEntity m101579g(Emphasis emphasis) {
        EmphasisEntity emphasisEntity = new EmphasisEntity(emphasis.getHash(), emphasis.getResponse());
        emphasisEntity.m101773c((int) emphasis.get_id());
        return emphasisEntity;
    }

    /* JADX INFO: renamed from: a */
    public final Object m101580a(String str, Continuation continuation) {
        return this.emphasisDao.mo101157c(str, continuation);
    }

    /* JADX INFO: renamed from: b */
    public final Object m101581b(String str, Continuation continuation) {
        Object objMo101156b = this.emphasisDao.mo101156b(str, continuation);
        return objMo101156b == IntrinsicsKt.m151432f() ? objMo101156b : Unit.f175455a;
    }

    /* JADX INFO: renamed from: c */
    public final void m101582c(EmphasisEntity emphasis, String response, Function2 addEmphasisCallback) {
        Intrinsics.m151744j(emphasis, "emphasis");
        Intrinsics.m151744j(response, "response");
        Intrinsics.m151744j(addEmphasisCallback, "addEmphasisCallback");
        BuildersKt__Builders_commonKt.m158294d(this.applicationScope, Dispatchers.m158454b(), null, new EmphasisRepository$edit$1(addEmphasisCallback, emphasis, response, this, null), 2, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: d */
    public final Object m101583d(String str, Continuation continuation) {
        EmphasisRepository$get$1 emphasisRepository$get$1;
        EmphasisRepository emphasisRepository;
        if (continuation instanceof EmphasisRepository$get$1) {
            emphasisRepository$get$1 = (EmphasisRepository$get$1) continuation;
            int i3 = emphasisRepository$get$1.f108007o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                emphasisRepository$get$1.f108007o = i3 - Integer.MIN_VALUE;
            } else {
                emphasisRepository$get$1 = new EmphasisRepository$get$1(this, continuation);
            }
        } else {
            emphasisRepository$get$1 = new EmphasisRepository$get$1(this, continuation);
        }
        Object objMo101160f = emphasisRepository$get$1.f108005m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = emphasisRepository$get$1.f108007o;
        if (i4 == 0) {
            ResultKt.m150695b(objMo101160f);
            EmphasisDao emphasisDao = this.emphasisDao;
            emphasisRepository$get$1.f108004l = this;
            emphasisRepository$get$1.f108007o = 1;
            objMo101160f = emphasisDao.mo101160f(str, emphasisRepository$get$1);
            if (objMo101160f == objF) {
                return objF;
            }
            emphasisRepository = this;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            emphasisRepository = (EmphasisRepository) emphasisRepository$get$1.f108004l;
            ResultKt.m150695b(objMo101160f);
        }
        Emphasis emphasis = (Emphasis) objMo101160f;
        if (emphasis != null) {
            return emphasisRepository.m101579g(emphasis);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: e */
    public final Object m101584e(Continuation continuation) {
        EmphasisRepository$getForEditing$1 emphasisRepository$getForEditing$1;
        EmphasisRepository emphasisRepository;
        if (continuation instanceof EmphasisRepository$getForEditing$1) {
            emphasisRepository$getForEditing$1 = (EmphasisRepository$getForEditing$1) continuation;
            int i3 = emphasisRepository$getForEditing$1.f108011o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                emphasisRepository$getForEditing$1.f108011o = i3 - Integer.MIN_VALUE;
            } else {
                emphasisRepository$getForEditing$1 = new EmphasisRepository$getForEditing$1(this, continuation);
            }
        } else {
            emphasisRepository$getForEditing$1 = new EmphasisRepository$getForEditing$1(this, continuation);
        }
        Object objMo101161g = emphasisRepository$getForEditing$1.f108009m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = emphasisRepository$getForEditing$1.f108011o;
        if (i4 == 0) {
            ResultKt.m150695b(objMo101161g);
            EmphasisDao emphasisDao = this.emphasisDao;
            emphasisRepository$getForEditing$1.f108008l = this;
            emphasisRepository$getForEditing$1.f108011o = 1;
            objMo101161g = emphasisDao.mo101161g(emphasisRepository$getForEditing$1);
            if (objMo101161g == objF) {
                return objF;
            }
            emphasisRepository = this;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            emphasisRepository = (EmphasisRepository) emphasisRepository$getForEditing$1.f108008l;
            ResultKt.m150695b(objMo101161g);
        }
        Iterable iterable = (Iterable) objMo101161g;
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(iterable, 10));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(emphasisRepository.m101579g((Emphasis) it.next()));
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: f */
    public final Object m101585f(EmphasisEntity emphasisEntity, Continuation continuation) {
        EmphasisRepository$insert$1 emphasisRepository$insert$1;
        if (continuation instanceof EmphasisRepository$insert$1) {
            emphasisRepository$insert$1 = (EmphasisRepository$insert$1) continuation;
            int i3 = emphasisRepository$insert$1.f108015o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                emphasisRepository$insert$1.f108015o = i3 - Integer.MIN_VALUE;
            } else {
                emphasisRepository$insert$1 = new EmphasisRepository$insert$1(this, continuation);
            }
        } else {
            emphasisRepository$insert$1 = new EmphasisRepository$insert$1(this, continuation);
        }
        Object objMo101159e = emphasisRepository$insert$1.f108013m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = emphasisRepository$insert$1.f108015o;
        if (i4 == 0) {
            ResultKt.m150695b(objMo101159e);
            EmphasisDao emphasisDao = this.emphasisDao;
            String hash = emphasisEntity.getHash();
            String response = emphasisEntity.getResponse();
            emphasisRepository$insert$1.f108012l = emphasisEntity;
            emphasisRepository$insert$1.f108015o = 1;
            objMo101159e = emphasisDao.mo101159e(hash, response, emphasisRepository$insert$1);
            if (objMo101159e == objF) {
                return objF;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            emphasisEntity = (EmphasisEntity) emphasisRepository$insert$1.f108012l;
            ResultKt.m150695b(objMo101159e);
        }
        emphasisEntity.m101773c((int) ((Number) objMo101159e).longValue());
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: h */
    public final Object m101586h(String str, String str2, Continuation continuation) {
        Object objMo101158d = this.emphasisDao.mo101158d(str, str2, continuation);
        return objMo101158d == IntrinsicsKt.m151432f() ? objMo101158d : Unit.f175455a;
    }
}
