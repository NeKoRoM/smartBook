package com.kursx.smartbook.p211db.repository;

import android.database.sqlite.SQLiteDatatypeMismatchException;
import com.kursx.smartbook.database.dao.NotificationDao;
import com.kursx.smartbook.p211db.table.NotificationEntity;
import com.kursx.smartbook.shared.LoggerKt;
import com.kursx.smartbook.shared.extensions.ExtensionsKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import tables.Notification;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\"\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0006H\u0086@¢\u0006\u0004\b\n\u0010\u000bJ\u0018\u0010\u000e\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\fH\u0086@¢\u0006\u0004\b\u000e\u0010\u000fJ\u0016\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\f0\u0010H\u0086@¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u00100\u0013¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0016¨\u0006\u0017"}, m150671d2 = {"Lcom/kursx/smartbook/db/repository/NotificationsRepository;", "", "Lcom/kursx/smartbook/database/dao/NotificationDao;", "notificationDao", "<init>", "(Lcom/kursx/smartbook/database/dao/NotificationDao;)V", "", "description", "link", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/kursx/smartbook/db/table/NotificationEntity;", "notificationEntity", "c", "(Lcom/kursx/smartbook/db/table/NotificationEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "a", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlinx/coroutines/flow/Flow;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Lkotlinx/coroutines/flow/Flow;", "Lcom/kursx/smartbook/database/dao/NotificationDao;", "db_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class NotificationsRepository {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final NotificationDao notificationDao;

    public NotificationsRepository(NotificationDao notificationDao) {
        Intrinsics.m151744j(notificationDao, "notificationDao");
        this.notificationDao = notificationDao;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public final Object m101589a(Continuation continuation) {
        NotificationsRepository$all$1 notificationsRepository$all$1;
        if (continuation instanceof NotificationsRepository$all$1) {
            notificationsRepository$all$1 = (NotificationsRepository$all$1) continuation;
            int i3 = notificationsRepository$all$1.f108021n;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                notificationsRepository$all$1.f108021n = i3 - Integer.MIN_VALUE;
            } else {
                notificationsRepository$all$1 = new NotificationsRepository$all$1(this, continuation);
            }
        } else {
            notificationsRepository$all$1 = new NotificationsRepository$all$1(this, continuation);
        }
        Object objMo101180b = notificationsRepository$all$1.f108019l;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = notificationsRepository$all$1.f108021n;
        if (i4 == 0) {
            ResultKt.m150695b(objMo101180b);
            NotificationDao notificationDao = this.notificationDao;
            notificationsRepository$all$1.f108021n = 1;
            objMo101180b = notificationDao.mo101180b(notificationsRepository$all$1);
            if (objMo101180b == objF) {
                return objF;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(objMo101180b);
        }
        Iterable<Notification> iterable = (Iterable) objMo101180b;
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(iterable, 10));
        for (Notification notification : iterable) {
            NotificationEntity notificationEntity = new NotificationEntity(notification.getTitle(), notification.getDescription(), notification.getImage(), notification.getLink(), notification.getReceive_date());
            notificationEntity.setId((int) notification.get_id());
            arrayList.add(notificationEntity);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: b */
    public final Flow m101590b() {
        final Flow flowMo101181c = this.notificationDao.mo101181c();
        return new Flow<List<? extends NotificationEntity>>() { // from class: com.kursx.smartbook.db.repository.NotificationsRepository$allFlow$$inlined$map$1

            /* JADX INFO: renamed from: com.kursx.smartbook.db.repository.NotificationsRepository$allFlow$$inlined$map$1$2 */
            /* JADX INFO: loaded from: classes7.dex */
            @Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
            @SourceDebugExtension
            public static final class C145722<T> implements FlowCollector {

                /* JADX INFO: renamed from: b */
                final /* synthetic */ FlowCollector f108023b;

                /* JADX INFO: renamed from: com.kursx.smartbook.db.repository.NotificationsRepository$allFlow$$inlined$map$1$2$1, reason: invalid class name */
                /* JADX INFO: loaded from: classes14.dex */
                @Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
                @DebugMetadata(m151440c = "com.kursx.smartbook.db.repository.NotificationsRepository$allFlow$$inlined$map$1$2", m151441f = "NotificationsRepository.kt", m151442l = {50}, m151443m = "emit")
                public static final class AnonymousClass1 extends ContinuationImpl {

                    /* JADX INFO: renamed from: l */
                    /* synthetic */ Object f108024l;

                    /* JADX INFO: renamed from: m */
                    int f108025m;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.f108024l = obj;
                        this.f108025m |= Integer.MIN_VALUE;
                        return C145722.this.emit(null, this);
                    }
                }

                public C145722(FlowCollector flowCollector) {
                    this.f108023b = flowCollector;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    AnonymousClass1 anonymousClass1;
                    if (continuation instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) continuation;
                        int i3 = anonymousClass1.f108025m;
                        if ((i3 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f108025m = i3 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(continuation);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(continuation);
                    }
                    Object obj2 = anonymousClass1.f108024l;
                    Object objF = IntrinsicsKt.m151432f();
                    int i4 = anonymousClass1.f108025m;
                    if (i4 == 0) {
                        ResultKt.m150695b(obj2);
                        FlowCollector flowCollector = this.f108023b;
                        List<Notification> list = (List) obj;
                        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(list, 10));
                        for (Notification notification : list) {
                            NotificationEntity notificationEntity = new NotificationEntity(notification.getTitle(), notification.getDescription(), notification.getImage(), notification.getLink(), notification.getReceive_date());
                            notificationEntity.setId((int) notification.get_id());
                            arrayList.add(notificationEntity);
                        }
                        anonymousClass1.f108025m = 1;
                        if (flowCollector.emit(arrayList, anonymousClass1) == objF) {
                            return objF;
                        }
                    } else {
                        if (i4 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.m150695b(obj2);
                    }
                    return Unit.f175455a;
                }
            }

            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector flowCollector, Continuation continuation) {
                Object objCollect = flowMo101181c.collect(new C145722(flowCollector), continuation);
                return objCollect == IntrinsicsKt.m151432f() ? objCollect : Unit.f175455a;
            }
        };
    }

    /* JADX INFO: renamed from: c */
    public final Object m101591c(NotificationEntity notificationEntity, Continuation continuation) {
        Object objMo101179a = this.notificationDao.mo101179a(notificationEntity.getId(), continuation);
        return objMo101179a == IntrinsicsKt.m151432f() ? objMo101179a : Unit.f175455a;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: d */
    public final Object m101592d(String str, String str2, Continuation continuation) {
        NotificationsRepository$insert$1 notificationsRepository$insert$1;
        if (continuation instanceof NotificationsRepository$insert$1) {
            notificationsRepository$insert$1 = (NotificationsRepository$insert$1) continuation;
            int i3 = notificationsRepository$insert$1.f108031p;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                notificationsRepository$insert$1.f108031p = i3 - Integer.MIN_VALUE;
            } else {
                notificationsRepository$insert$1 = new NotificationsRepository$insert$1(this, continuation);
            }
        } else {
            notificationsRepository$insert$1 = new NotificationsRepository$insert$1(this, continuation);
        }
        NotificationsRepository$insert$1 notificationsRepository$insert$2 = notificationsRepository$insert$1;
        Object obj = notificationsRepository$insert$2.f108029n;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = notificationsRepository$insert$2.f108031p;
        try {
            if (i4 == 0) {
                ResultKt.m150695b(obj);
                NotificationDao notificationDao = this.notificationDao;
                String strM108731c = ExtensionsKt.m108731c(new Date());
                notificationsRepository$insert$2.f108027l = str;
                notificationsRepository$insert$2.f108028m = str2;
                notificationsRepository$insert$2.f108031p = 1;
                Object objMo101182d = notificationDao.mo101182d(null, str, null, str2, strM108731c, notificationsRepository$insert$2);
                str = objMo101182d;
                if (objMo101182d == objF) {
                    return objF;
                }
            } else {
                if (i4 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str2 = (String) notificationsRepository$insert$2.f108028m;
                String str3 = (String) notificationsRepository$insert$2.f108027l;
                ResultKt.m150695b(obj);
                str = str3;
            }
        } catch (SQLiteDatatypeMismatchException e3) {
            LoggerKt.m108355b(e3, str + " " + str2 + " " + ExtensionsKt.m108731c(new Date()));
        }
        return Unit.f175455a;
    }
}
