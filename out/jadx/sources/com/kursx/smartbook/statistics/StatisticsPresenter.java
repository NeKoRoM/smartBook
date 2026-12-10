package com.kursx.smartbook.statistics;

import android.content.Context;
import android.view.View;
import android.widget.AdapterView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.fragment.app.FragmentActivity;
import androidx.p504lifecycle.LifecycleCoroutineScope;
import androidx.p504lifecycle.LifecycleOwnerKt;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.kursx.smartbook.p211db.dao.BooksDao;
import com.kursx.smartbook.p211db.repository.BookStatisticsRepository;
import com.kursx.smartbook.p211db.repository.ReadingTimeRepository;
import com.kursx.smartbook.p211db.table.BookStatisticsEntity;
import com.kursx.smartbook.shared.DateTime;
import com.kursx.smartbook.shared.DisplayManager;
import com.kursx.smartbook.shared.extensions.ExtensionsKt;
import com.kursx.smartbook.shared.interfaces.OnItemSelectedListener;
import com.kursx.smartbook.shared.mvp.BasePresenter;
import com.kursx.smartbook.shared.mvp.MvpView;
import com.kursx.smartbook.shared.view.DropDown;
import com.kursx.smartbook.statistics.StatisticsMvpView;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import dagger.hilt.android.scopes.ActivityScoped;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import lecho.lib.hellocharts.model.Axis;
import lecho.lib.hellocharts.model.AxisValue;
import lecho.lib.hellocharts.model.Line;
import lecho.lib.hellocharts.model.LineChartData;
import lecho.lib.hellocharts.model.PointValue;
import lecho.lib.hellocharts.model.Viewport;
import lecho.lib.hellocharts.view.LineChartView;

/* JADX INFO: loaded from: classes14.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u00032\b\u0012\u0004\u0012\u00028\u00000\u0004:\u00014B+\b\u0007\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u001e\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0082@¢\u0006\u0004\b\u0013\u0010\u0014J\u001e\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u0016\u001a\u00020\u0015H\u0082@¢\u0006\u0004\b\u0017\u0010\u0018J\u0016\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0082@¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010 \u001a\u00020\u001b2\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b \u0010!J\u001b\u0010#\u001a\u00020\u001b2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011¢\u0006\u0004\b#\u0010$R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u00100\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u00103\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102¨\u00065"}, m150671d2 = {"Lcom/kursx/smartbook/statistics/StatisticsPresenter;", "Lcom/kursx/smartbook/statistics/StatisticsMvpView;", "V", "Lcom/kursx/smartbook/shared/mvp/BasePresenter;", "Lcom/kursx/smartbook/statistics/StatisticsMvpPresenter;", "Landroid/content/Context;", "context", "Lcom/kursx/smartbook/db/repository/ReadingTimeRepository;", "readingTimeRepository", "Lcom/kursx/smartbook/db/dao/BooksDao;", "booksDao", "Lcom/kursx/smartbook/db/repository/BookStatisticsRepository;", "bookStatisticsRepository", "<init>", "(Landroid/content/Context;Lcom/kursx/smartbook/db/repository/ReadingTimeRepository;Lcom/kursx/smartbook/db/dao/BooksDao;Lcom/kursx/smartbook/db/repository/BookStatisticsRepository;)V", "", "current", "", "Lcom/kursx/smartbook/statistics/StatisticsPresenter$Point;", "M", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "year", "N", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "L", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "onCreate", "()V", "Lcom/kursx/smartbook/shared/view/DropDown;", "spinner", "m", "(Lcom/kursx/smartbook/shared/view/DropDown;)V", "values", "K", "(Ljava/util/List;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroid/content/Context;", "c", "Lcom/kursx/smartbook/db/repository/ReadingTimeRepository;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/kursx/smartbook/db/dao/BooksDao;", "e", "Lcom/kursx/smartbook/db/repository/BookStatisticsRepository;", "Landroidx/lifecycle/LifecycleCoroutineScope;", "f", "Landroidx/lifecycle/LifecycleCoroutineScope;", "activityScope", "g", "I", "currentPosition", "Point", "statistics_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@ActivityScoped
@SourceDebugExtension
public final class StatisticsPresenter<V extends StatisticsMvpView> extends BasePresenter<V> implements StatisticsMvpPresenter<V> {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final ReadingTimeRepository readingTimeRepository;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final BooksDao booksDao;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final BookStatisticsRepository bookStatisticsRepository;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final LifecycleCoroutineScope activityScope;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private int currentPosition;

    /* JADX INFO: loaded from: classes12.dex */
    @StabilityInferred
    @Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\t\u0010\u000b¨\u0006\f"}, m150671d2 = {"Lcom/kursx/smartbook/statistics/StatisticsPresenter$Point;", "Llecho/lib/hellocharts/model/PointValue;", "", "x", "y", "", "name", "<init>", "(FFLjava/lang/String;)V", "h", "Ljava/lang/String;", "()Ljava/lang/String;", "statistics_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class Point extends PointValue {

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        private final String name;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Point(float f3, float f4, String name) {
            super(f3, f4);
            Intrinsics.m151744j(name, "name");
            this.name = name;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final String getName() {
            return this.name;
        }
    }

    /* JADX INFO: renamed from: com.kursx.smartbook.statistics.StatisticsPresenter$onCreate$1 */
    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.kursx.smartbook.statistics.StatisticsPresenter$onCreate$1", m151441f = "StatisticsPresenter.kt", m151442l = {42}, m151443m = "invokeSuspend")
    static final class C157121 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        Object f118700l;

        /* JADX INFO: renamed from: m */
        int f118701m;

        C157121(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new C157121(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C157121) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            StatisticsPresenter statisticsPresenter;
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f118701m;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                StatisticsPresenter statisticsPresenter2 = StatisticsPresenter.this;
                this.f118700l = statisticsPresenter2;
                this.f118701m = 1;
                Object objM109202M = statisticsPresenter2.m109202M(true, this);
                if (objM109202M == objF) {
                    return objF;
                }
                statisticsPresenter = statisticsPresenter2;
                obj = objM109202M;
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                statisticsPresenter = (StatisticsPresenter) this.f118700l;
                ResultKt.m150695b(obj);
            }
            statisticsPresenter.m109209K((List) obj);
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: com.kursx.smartbook.statistics.StatisticsPresenter$onCreate$2 */
    /* JADX INFO: loaded from: classes7.dex */
    @Metadata(m150670d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u00012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003H\n"}, m150671d2 = {"<anonymous>", "", "it", "Lkotlin/Function1;", "", ""}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.kursx.smartbook.statistics.StatisticsPresenter$onCreate$2", m151441f = "StatisticsPresenter.kt", m151442l = {46, 50, 50, IronSourceConstants.REGISTER_TRIGGER_SUCCESS}, m151443m = "invokeSuspend")
    static final class C157132 extends SuspendLambda implements Function2<Function1<? super Integer, ? extends Unit>, Continuation<? super String>, Object> {

        /* JADX INFO: renamed from: l */
        int f118703l;

        /* JADX INFO: renamed from: m */
        int f118704m;

        /* JADX INFO: renamed from: n */
        Object f118705n;

        /* JADX INFO: renamed from: o */
        Object f118706o;

        /* JADX INFO: renamed from: p */
        int f118707p;

        C157132(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new C157132(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Function1 function1, Continuation continuation) {
            return ((C157132) create(function1, continuation)).invokeSuspend(Unit.f175455a);
        }

        /* JADX WARN: Code duplicated, block: B:20:0x0070  */
        /* JADX WARN: Code duplicated, block: B:22:0x008c A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:23:0x008d  */
        /* JADX WARN: Code duplicated, block: B:26:0x0099  */
        /* JADX WARN: Code duplicated, block: B:30:0x00b5 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:33:0x00be  */
        /* JADX WARN: Code duplicated, block: B:35:0x00da A[RETURN] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x0097 -> B:37:0x00e2). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x009d -> B:37:0x00e2). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x00bc -> B:37:0x00e2). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x00d8 -> B:36:0x00db). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            /*
                Method dump skipped, instruction units count: 243
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.kursx.smartbook.statistics.StatisticsPresenter.C157132.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.kursx.smartbook.statistics.StatisticsPresenter$onCreate$4 */
    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(m150670d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u00012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003H\n"}, m150671d2 = {"<anonymous>", "", "it", "Lkotlin/Function1;", "", ""}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.kursx.smartbook.statistics.StatisticsPresenter$onCreate$4", m151441f = "StatisticsPresenter.kt", m151442l = {66}, m151443m = "invokeSuspend")
    static final class C157144 extends SuspendLambda implements Function2<Function1<? super Integer, ? extends Unit>, Continuation<? super String>, Object> {

        /* JADX INFO: renamed from: l */
        int f118709l;

        C157144(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new C157144(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Function1 function1, Continuation continuation) {
            return ((C157144) create(function1, continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f118709l;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                ReadingTimeRepository readingTimeRepository = StatisticsPresenter.this.readingTimeRepository;
                this.f118709l = 1;
                obj = readingTimeRepository.mo101596b(this);
                if (obj == objF) {
                    return objF;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
            return obj;
        }
    }

    /* JADX INFO: renamed from: com.kursx.smartbook.statistics.StatisticsPresenter$onCreate$6 */
    /* JADX INFO: loaded from: classes.dex */
    @Metadata(m150670d1 = {"\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\n"}, m150671d2 = {"<anonymous>", "Ljava/util/ArrayList;", "Lcom/kursx/smartbook/db/table/BookStatisticsEntity;", "it", "Lkotlin/Function1;", "", ""}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.kursx.smartbook.statistics.StatisticsPresenter$onCreate$6", m151441f = "StatisticsPresenter.kt", m151442l = {IronSourceConstants.TEST_SUITE_OPENED_SUCCESSFULLY}, m151443m = "invokeSuspend")
    static final class C157156 extends SuspendLambda implements Function2<Function1<? super Integer, ? extends Unit>, Continuation<? super ArrayList<BookStatisticsEntity>>, Object> {

        /* JADX INFO: renamed from: l */
        int f118711l;

        C157156(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new C157156(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Function1 function1, Continuation continuation) {
            return ((C157156) create(function1, continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f118711l;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                BookStatisticsRepository bookStatisticsRepository = StatisticsPresenter.this.bookStatisticsRepository;
                this.f118711l = 1;
                obj = bookStatisticsRepository.m101555h(this);
                if (obj == objF) {
                    return objF;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
            ArrayList arrayListM108742n = ExtensionsKt.m108742n((Collection) obj);
            Iterator it = new ArrayList(arrayListM108742n).iterator();
            Intrinsics.m151743i(it, "iterator(...)");
            while (it.hasNext()) {
                BookStatisticsEntity bookStatisticsEntity = (BookStatisticsEntity) it.next();
                if (StatisticsPresenter.this.booksDao.mo101436b(bookStatisticsEntity.getFileName()) == null) {
                    arrayListM108742n.remove(bookStatisticsEntity);
                }
            }
            return arrayListM108742n;
        }
    }

    public StatisticsPresenter(Context context, ReadingTimeRepository readingTimeRepository, BooksDao booksDao, BookStatisticsRepository bookStatisticsRepository) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(readingTimeRepository, "readingTimeRepository");
        Intrinsics.m151744j(booksDao, "booksDao");
        Intrinsics.m151744j(bookStatisticsRepository, "bookStatisticsRepository");
        this.context = context;
        this.readingTimeRepository = readingTimeRepository;
        this.booksDao = booksDao;
        this.bookStatisticsRepository = bookStatisticsRepository;
        Intrinsics.m151742h(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        this.activityScope = LifecycleOwnerKt.m31350a((FragmentActivity) context);
        this.currentPosition = Calendar.getInstance().get(2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:41:0x0128  */
    /* JADX WARN: Code duplicated, block: B:43:0x0132 A[LOOP:1: B:40:0x0126->B:43:0x0132, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:76:0x0137 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x00cd -> B:28:0x00d2). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: L */
    public final java.lang.Object m109201L(kotlin.coroutines.Continuation r20) {
        /*
            Method dump skipped, instruction units count: 480
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kursx.smartbook.statistics.StatisticsPresenter.m109201L(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:39:0x013d  */
    /* JADX WARN: Code duplicated, block: B:41:0x0149 A[LOOP:1: B:38:0x013b->B:41:0x0149, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:58:0x0150 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x00f9 -> B:33:0x00fb). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: M */
    public final java.lang.Object m109202M(boolean r19, kotlin.coroutines.Continuation r20) {
        /*
            Method dump skipped, instruction units count: 441
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kursx.smartbook.statistics.StatisticsPresenter.m109202M(boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:30:0x00db  */
    /* JADX WARN: Code duplicated, block: B:32:0x00e3 A[LOOP:1: B:29:0x00d9->B:32:0x00e3, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:48:0x00f0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:49:0x00e6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x00a1 -> B:24:0x00a4). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: N */
    public final java.lang.Object m109203N(int r16, kotlin.coroutines.Continuation r17) {
        /*
            Method dump skipped, instruction units count: 319
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kursx.smartbook.statistics.StatisticsPresenter.m109203N(int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: O */
    public static final Unit m109204O(StatisticsMvpView statisticsMvpView, String speed) {
        Intrinsics.m151744j(speed, "speed");
        statisticsMvpView.mo109161i(R.id.f118577e, speed);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: P */
    public static final Unit m109205P(StatisticsMvpView statisticsMvpView, String time) {
        Intrinsics.m151744j(time, "time");
        statisticsMvpView.mo109161i(R.id.f118580h, time);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Q */
    public static final Unit m109206Q(StatisticsMvpView statisticsMvpView, ArrayList statistics) {
        Intrinsics.m151744j(statistics, "statistics");
        statisticsMvpView.mo109153O(statistics);
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: K */
    public final void m109209K(List values) {
        Intrinsics.m151744j(values, "values");
        StatisticsMvpView statisticsMvpView = (StatisticsMvpView) mo108887s();
        int iMo109163x = statisticsMvpView.mo109163x();
        LineChartView lineChartView = new LineChartView(this.context);
        Axis axis = new Axis();
        Axis axis2 = new Axis();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = values.iterator();
        float fM161006d = 0.0f;
        float fM161006d2 = 0.0f;
        while (it.hasNext()) {
            Point point = (Point) it.next();
            fM161006d2 += point.m161006d();
            if (fM161006d < point.m161006d()) {
                fM161006d = point.m161006d();
            }
            AxisValue axisValue = new AxisValue(point.m161005c());
            axisValue.m160917c(point.getName());
            arrayList2.add(axisValue);
        }
        float f3 = fM161006d * 1.1f;
        long j3 = 1000;
        statisticsMvpView.mo109161i(R.id.f118586n, DateTime.f117260a.m108203c(((long) fM161006d2) * j3));
        ArrayList arrayList3 = new ArrayList();
        Line line = new Line(values);
        line.m160972t(iMo109163x);
        line.m160973u(true);
        line.m160974v(true);
        line.m160975w(false);
        arrayList3.add(line);
        LineChartData lineChartData = new LineChartData(arrayList3);
        int i3 = 0;
        while (i3 < 10) {
            AxisValue axisValue2 = new AxisValue((i3 * f3) / 10);
            float f4 = f3;
            axisValue2.m160917c(DateTime.f117260a.m108204d(((((long) f4) * j3) * ((long) i3)) / ((long) 10)));
            arrayList.add(axisValue2);
            i3++;
            lineChartView = lineChartView;
            j3 = j3;
            f3 = f4;
        }
        float f5 = f3;
        LineChartView lineChartView2 = lineChartView;
        axis2.m160912o(iMo109163x);
        axis2.m160911n(true);
        axis2.m160914q(arrayList);
        axis.m160914q(arrayList2);
        axis.m160913p(iMo109163x);
        axis.m160912o(iMo109163x);
        axis2.m160913p(iMo109163x);
        lineChartData.mo160896l(axis);
        lineChartData.mo160897m(axis2);
        lineChartData.m160982q(Float.NEGATIVE_INFINITY);
        lineChartView2.setLineChartData(lineChartData);
        lineChartView2.setZoomEnabled(true);
        lineChartView2.setScrollEnabled(true);
        lineChartView2.setInteractive(true);
        lineChartView2.setHorizontalScrollBarEnabled(true);
        lineChartView2.setViewportCalculationEnabled(false);
        lineChartView2.setValueSelectionEnabled(true);
        lineChartView2.setBackgroundColor(-1);
        lineChartView2.setPadding(DisplayManager.f117298a.m108239a(((double) (DateTime.f117260a.m108204d(j3 * ((long) f5)).length() - 2)) * 5.0d), 0, 0, 0);
        lineChartView2.setBackgroundColor(statisticsMvpView.mo109162w());
        Viewport viewport = new Viewport(lineChartView2.getMaximumViewport());
        viewport.f183306f = 0.0f;
        viewport.f183304c = f5 + 1.0f;
        viewport.f183303b = 0.0f;
        viewport.f183305d = values.size();
        lineChartView2.setMaximumViewport(viewport);
        lineChartView2.setCurrentViewport(viewport);
        statisticsMvpView.mo109150E(lineChartView2);
    }

    @Override // com.kursx.smartbook.statistics.StatisticsMvpPresenter
    /* JADX INFO: renamed from: m */
    public void mo109190m(final DropDown spinner) {
        Intrinsics.m151744j(spinner, "spinner");
        spinner.setSelection(this.currentPosition);
        spinner.setOnItemSelectedListener(new OnItemSelectedListener() { // from class: com.kursx.smartbook.statistics.StatisticsPresenter$initSpinner$1
            @Override // com.kursx.smartbook.shared.interfaces.OnItemSelectedListener, android.widget.AdapterView.OnItemSelectedListener
            public void onItemSelected(AdapterView parent, View view, int position, long id) {
                Intrinsics.m151744j(parent, "parent");
                BuildersKt__Builders_commonKt.m158294d(this.f118694b.activityScope, null, null, new StatisticsPresenter$initSpinner$1$onItemSelected$1(this.f118694b, position, spinner, null), 3, null);
            }
        });
    }

    @Override // com.kursx.smartbook.statistics.StatisticsMvpPresenter
    public void onCreate() {
        final StatisticsMvpView statisticsMvpView = (StatisticsMvpView) mo108887s();
        BuildersKt__Builders_commonKt.m158294d(this.activityScope, null, null, new C157121(null), 3, null);
        MvpView.DefaultImpls.m108891d(statisticsMvpView, new C157132(null), new Function1() { // from class: com.kursx.smartbook.statistics.t
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return StatisticsPresenter.m109204O(statisticsMvpView, (String) obj);
            }
        }, false, 4, null);
        MvpView.DefaultImpls.m108891d(statisticsMvpView, new C157144(null), new Function1() { // from class: com.kursx.smartbook.statistics.u
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return StatisticsPresenter.m109205P(statisticsMvpView, (String) obj);
            }
        }, false, 4, null);
        MvpView.DefaultImpls.m108891d(statisticsMvpView, new C157156(null), new Function1() { // from class: com.kursx.smartbook.statistics.v
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return StatisticsPresenter.m109206Q(statisticsMvpView, (ArrayList) obj);
            }
        }, false, 4, null);
    }
}
