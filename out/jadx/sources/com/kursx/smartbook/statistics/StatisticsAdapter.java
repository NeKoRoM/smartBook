package com.kursx.smartbook.statistics;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.p504lifecycle.LifecycleOwnerKt;
import androidx.recyclerview.widget.RecyclerView;
import com.afollestad.materialdialogs.MaterialDialog;
import com.json.C13832nb;
import com.json.C14170v8;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.kursx.smartbook.p211db.repository.ReadingTimeRepository;
import com.kursx.smartbook.p211db.table.BookEntity;
import com.kursx.smartbook.p211db.table.BookStatisticsEntity;
import com.kursx.smartbook.shared.DateTime;
import com.kursx.smartbook.shared.DialogBuilder;
import com.kursx.smartbook.shared.FirebaseRemoteConfig;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import com.kursx.smartbook.shared.routing.Router;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.ArrayList;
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
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes14.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0013\b\u0007\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001+B7\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0016\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ#\u0010\u0013\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J#\u0010\u001a\u001a\u00020\u00192\n\u0010\u0017\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR2\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010 \u001a\u0004\b\u001c\u0010!\"\u0004\b\"\u0010#R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0013\u0010$\u001a\u0004\b%\u0010&R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*¨\u0006,"}, m150671d2 = {"Lcom/kursx/smartbook/statistics/StatisticsAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/kursx/smartbook/statistics/StatisticsAdapter$Holder;", "Lcom/kursx/smartbook/statistics/StatisticsActivity;", "activity", "Ljava/util/ArrayList;", "Lcom/kursx/smartbook/db/table/BookStatisticsEntity;", "Lkotlin/collections/ArrayList;", "statistics", "Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;", "remoteConfig", "Lcom/kursx/smartbook/shared/routing/Router;", "router", "<init>", "(Lcom/kursx/smartbook/statistics/StatisticsActivity;Ljava/util/ArrayList;Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;Lcom/kursx/smartbook/shared/routing/Router;)V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "l", "(Landroid/view/ViewGroup;I)Lcom/kursx/smartbook/statistics/StatisticsAdapter$Holder;", "getItemCount", "()I", "holder", C14170v8.h.f104147L, "", CampaignEx.JSON_KEY_AD_K, "(Lcom/kursx/smartbook/statistics/StatisticsAdapter$Holder;I)V", "j", "Lcom/kursx/smartbook/statistics/StatisticsActivity;", "h", "()Lcom/kursx/smartbook/statistics/StatisticsActivity;", "Ljava/util/ArrayList;", "()Ljava/util/ArrayList;", "setStatistics", "(Ljava/util/ArrayList;)V", "Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;", "getRemoteConfig", "()Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;", "m", "Lcom/kursx/smartbook/shared/routing/Router;", "i", "()Lcom/kursx/smartbook/shared/routing/Router;", "Holder", "statistics_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class StatisticsAdapter extends RecyclerView.Adapter<Holder> {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final StatisticsActivity activity;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private ArrayList statistics;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final FirebaseRemoteConfig remoteConfig;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final Router router;

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\n\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0007\u0010\tR\u0017\u0010\r\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u000b\u0010\b\u001a\u0004\b\f\u0010\tR\u0017\u0010\u000f\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u000e\u0010\b\u001a\u0004\b\u000b\u0010\t¨\u0006\u0010"}, m150671d2 = {"Lcom/kursx/smartbook/statistics/StatisticsAdapter$Holder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/View;", "itemView", "<init>", "(Lcom/kursx/smartbook/statistics/StatisticsAdapter;Landroid/view/View;)V", "Landroid/widget/TextView;", "l", "Landroid/widget/TextView;", "()Landroid/widget/TextView;", "speed", "m", CampaignEx.JSON_KEY_AD_K, "name", C13832nb.f102296q, "time", "statistics_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public final class Holder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: l, reason: from kotlin metadata */
        private final TextView speed;

        /* JADX INFO: renamed from: m, reason: from kotlin metadata */
        private final TextView name;

        /* JADX INFO: renamed from: n, reason: from kotlin metadata */
        private final TextView time;

        /* JADX INFO: renamed from: o */
        final /* synthetic */ StatisticsAdapter f118643o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Holder(final StatisticsAdapter statisticsAdapter, View itemView) {
            super(itemView);
            Intrinsics.m151744j(itemView, "itemView");
            this.f118643o = statisticsAdapter;
            View viewFindViewById = itemView.findViewById(R.id.f118575c);
            Intrinsics.m151743i(viewFindViewById, "findViewById(...)");
            this.speed = (TextView) viewFindViewById;
            View viewFindViewById2 = itemView.findViewById(R.id.f118574b);
            Intrinsics.m151743i(viewFindViewById2, "findViewById(...)");
            this.name = (TextView) viewFindViewById2;
            View viewFindViewById3 = itemView.findViewById(R.id.f118576d);
            Intrinsics.m151743i(viewFindViewById3, "findViewById(...)");
            this.time = (TextView) viewFindViewById3;
            itemView.setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.statistics.p
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    StatisticsAdapter.Holder.m109184i(this.f118754b, statisticsAdapter, view);
                }
            });
            itemView.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.kursx.smartbook.statistics.q
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    return StatisticsAdapter.Holder.m109185j(this.f118756b, statisticsAdapter, view);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: i */
        public static final void m109184i(Holder holder, StatisticsAdapter statisticsAdapter, View view) {
            Integer numM108801v = ViewExtensionsKt.m108801v(holder);
            if (numM108801v != null) {
                BuildersKt__Builders_commonKt.m158294d(LifecycleOwnerKt.m31350a(statisticsAdapter.getActivity()), null, null, new StatisticsAdapter$Holder$1$1(statisticsAdapter, numM108801v.intValue(), null), 3, null);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: j */
        public static final boolean m109185j(Holder holder, final StatisticsAdapter statisticsAdapter, View view) {
            Integer numM108801v = ViewExtensionsKt.m108801v(holder);
            if (numM108801v != null) {
                final int iIntValue = numM108801v.intValue();
                MaterialDialog.m43401q(MaterialDialog.m43403v(MaterialDialog.m43405y(DialogBuilder.f117290a.m108233d(statisticsAdapter.getActivity()), null, "Reset?", 1, null), Integer.valueOf(android.R.string.ok), null, new Function1() { // from class: com.kursx.smartbook.statistics.s
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return StatisticsAdapter.Holder.m109186n(statisticsAdapter, iIntValue, (MaterialDialog) obj);
                    }
                }, 2, null), Integer.valueOf(com.kursx.smartbook.shared.R.string.f117621S), null, null, 6, null).show();
            }
            return true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: n */
        public static final Unit m109186n(StatisticsAdapter statisticsAdapter, int i3, MaterialDialog it) {
            Intrinsics.m151744j(it, "it");
            BuildersKt__Builders_commonKt.m158294d(LifecycleOwnerKt.m31350a(statisticsAdapter.getActivity()), null, null, new StatisticsAdapter$Holder$2$1$1(statisticsAdapter, i3, null), 3, null);
            return Unit.f175455a;
        }

        /* JADX INFO: renamed from: k, reason: from getter */
        public final TextView getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: l, reason: from getter */
        public final TextView getSpeed() {
            return this.speed;
        }

        /* JADX INFO: renamed from: m, reason: from getter */
        public final TextView getTime() {
            return this.time;
        }
    }

    /* JADX INFO: renamed from: com.kursx.smartbook.statistics.StatisticsAdapter$onBindViewHolder$1 */
    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.kursx.smartbook.statistics.StatisticsAdapter$onBindViewHolder$1", m151441f = "StatisticsAdapter.kt", m151442l = {45, IronSourceConstants.SET_NETWORK_DATA}, m151443m = "invokeSuspend")
    static final class C157111 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        Object f118650l;

        /* JADX INFO: renamed from: m */
        Object f118651m;

        /* JADX INFO: renamed from: n */
        int f118652n;

        /* JADX INFO: renamed from: p */
        final /* synthetic */ int f118654p;

        /* JADX INFO: renamed from: q */
        final /* synthetic */ Holder f118655q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C157111(int i3, Holder holder, Continuation continuation) {
            super(2, continuation);
            this.f118654p = i3;
            this.f118655q = holder;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return StatisticsAdapter.this.new C157111(this.f118654p, this.f118655q, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C157111) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            DateTime dateTime;
            BookEntity bookEntity;
            TextView textView;
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f118652n;
            if (i3 != 0) {
                if (i3 == 1) {
                    dateTime = (DateTime) this.f118651m;
                    bookEntity = (BookEntity) this.f118650l;
                    ResultKt.m150695b(obj);
                } else {
                    if (i3 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    textView = (TextView) this.f118650l;
                    ResultKt.m150695b(obj);
                }
                textView.setText(String.valueOf(((Number) obj).intValue()));
                return Unit.f175455a;
            }
            ResultKt.m150695b(obj);
            BookEntity bookEntityMo101436b = StatisticsAdapter.this.getActivity().m109152N0().getBooksDao().mo101436b(((BookStatisticsEntity) StatisticsAdapter.this.getStatistics().get(this.f118654p)).getFileName());
            if (bookEntityMo101436b != null) {
                dateTime = DateTime.f117260a;
                BookStatisticsEntity bookStatisticsEntity = (BookStatisticsEntity) StatisticsAdapter.this.getStatistics().get(this.f118654p);
                ReadingTimeRepository readingTimeRepositoryM109155P0 = StatisticsAdapter.this.getActivity().m109155P0();
                this.f118650l = bookEntityMo101436b;
                this.f118651m = dateTime;
                this.f118652n = 1;
                Object objM101723b = bookStatisticsEntity.m101723b(readingTimeRepositoryM109155P0, this);
                if (objM101723b == objF) {
                    return objF;
                }
                bookEntity = bookEntityMo101436b;
                obj = objM101723b;
            }
            return Unit.f175455a;
            String strM108203c = dateTime.m108203c(((Number) obj).longValue() * 1000);
            TextView name = this.f118655q.getName();
            String string = ViewExtensionsKt.m108792m(this.f118655q).getString(com.kursx.smartbook.shared.R.string.f117907x2);
            Intrinsics.m151743i(string, "getString(...)");
            name.setText(bookEntity.m101709n(string));
            TextView time = this.f118655q.getTime();
            if (strM108203c.length() == 7) {
                strM108203c = "  " + strM108203c;
            }
            time.setText(strM108203c);
            TextView speed = this.f118655q.getSpeed();
            BookStatisticsEntity bookStatisticsEntity2 = (BookStatisticsEntity) StatisticsAdapter.this.getStatistics().get(this.f118654p);
            ReadingTimeRepository readingTimeRepositoryM109155P1 = StatisticsAdapter.this.getActivity().m109155P0();
            this.f118650l = speed;
            this.f118651m = null;
            this.f118652n = 2;
            Object objM101733l = bookStatisticsEntity2.m101733l(readingTimeRepositoryM109155P1, this);
            if (objM101733l == objF) {
                return objF;
            }
            textView = speed;
            obj = objM101733l;
            textView.setText(String.valueOf(((Number) obj).intValue()));
            return Unit.f175455a;
        }
    }

    public StatisticsAdapter(StatisticsActivity activity, ArrayList statistics, FirebaseRemoteConfig remoteConfig, Router router) {
        Intrinsics.m151744j(activity, "activity");
        Intrinsics.m151744j(statistics, "statistics");
        Intrinsics.m151744j(remoteConfig, "remoteConfig");
        Intrinsics.m151744j(router, "router");
        this.activity = activity;
        this.statistics = statistics;
        this.remoteConfig = remoteConfig;
        this.router = router;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.statistics.size();
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final StatisticsActivity getActivity() {
        return this.activity;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final Router getRouter() {
        return this.router;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final ArrayList getStatistics() {
        return this.statistics;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(Holder holder, int position) {
        Intrinsics.m151744j(holder, "holder");
        BuildersKt__Builders_commonKt.m158294d(LifecycleOwnerKt.m31350a(this.activity), null, null, new C157111(position, holder, null), 3, null);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public Holder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.m151744j(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.f118589a, parent, false);
        Intrinsics.m151743i(viewInflate, "inflate(...)");
        return new Holder(this, viewInflate);
    }
}
