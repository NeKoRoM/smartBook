package com.kursx.smartbook.statistics;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.p504lifecycle.ViewModel;
import com.kursx.smartbook.shared.DateTime;
import com.kursx.smartbook.statistics.usecase.ReceiveTopData;
import dagger.assisted.AssistedFactory;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001:\u0001\fB\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006H\u0086@¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\r"}, m150671d2 = {"Lcom/kursx/smartbook/statistics/StatisticsViewModel;", "Landroidx/lifecycle/ViewModel;", "Lcom/kursx/smartbook/statistics/usecase/ReceiveTopData;", "receiveTopData", "<init>", "(Lcom/kursx/smartbook/statistics/usecase/ReceiveTopData;)V", "", "Lcom/kursx/smartbook/statistics/UsersTopViewState;", "g", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "c", "Lcom/kursx/smartbook/statistics/usecase/ReceiveTopData;", "Factory", "statistics_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class StatisticsViewModel extends ViewModel {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final ReceiveTopData receiveTopData;

    /* JADX INFO: loaded from: classes12.dex */
    @AssistedFactory
    @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m150671d2 = {"Lcom/kursx/smartbook/statistics/StatisticsViewModel$Factory;", "", "Lcom/kursx/smartbook/statistics/StatisticsViewModel;", "a", "()Lcom/kursx/smartbook/statistics/StatisticsViewModel;", "statistics_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public interface Factory {
        /* JADX INFO: renamed from: a */
        StatisticsViewModel mo99548a();
    }

    public StatisticsViewModel(ReceiveTopData receiveTopData) {
        Intrinsics.m151744j(receiveTopData, "receiveTopData");
        this.receiveTopData = receiveTopData;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: g */
    public final Object m109216g(Continuation continuation) {
        StatisticsViewModel$top$1 statisticsViewModel$top$1;
        Map results;
        List listH;
        List listD1;
        if (continuation instanceof StatisticsViewModel$top$1) {
            statisticsViewModel$top$1 = (StatisticsViewModel$top$1) continuation;
            int i3 = statisticsViewModel$top$1.f118720n;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                statisticsViewModel$top$1.f118720n = i3 - Integer.MIN_VALUE;
            } else {
                statisticsViewModel$top$1 = new StatisticsViewModel$top$1(this, continuation);
            }
        } else {
            statisticsViewModel$top$1 = new StatisticsViewModel$top$1(this, continuation);
        }
        Object objInvoke = statisticsViewModel$top$1.f118718l;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = statisticsViewModel$top$1.f118720n;
        if (i4 == 0) {
            ResultKt.m150695b(objInvoke);
            ReceiveTopData receiveTopData = this.receiveTopData;
            statisticsViewModel$top$1.f118720n = 1;
            objInvoke = receiveTopData.invoke(statisticsViewModel$top$1);
            if (objInvoke == objF) {
                return objF;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(objInvoke);
        }
        Object value = ((Result) objInvoke).getValue();
        ArrayList arrayList = null;
        if (Result.m150690g(value)) {
            value = null;
        }
        TopResponseDto topResponseDto = (TopResponseDto) value;
        if (topResponseDto != null && (results = topResponseDto.getResults()) != null && (listH = MapsKt.m151223H(results)) != null && (listD1 = CollectionsKt.m151116d1(listH, new Comparator() { // from class: com.kursx.smartbook.statistics.StatisticsViewModel$top$$inlined$sortedBy$1
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return ComparisonsKt.m151394d((String) ((Pair) obj).m150681e(), (String) ((Pair) obj2).m150681e());
            }
        })) != null) {
            List<Pair> list = listD1;
            arrayList = new ArrayList(CollectionsKt.m151055y(list, 10));
            for (Pair pair : list) {
                String str = new SimpleDateFormat("d MMM", Locale.US).format(DateTime.f117260a.m108210k((String) pair.m150681e()));
                Intrinsics.m151743i(str, "format(...)");
                arrayList.add(new UsersTopViewState(str, String.valueOf(((Number) pair.m150682f()).intValue())));
            }
        }
        return arrayList;
    }
}
