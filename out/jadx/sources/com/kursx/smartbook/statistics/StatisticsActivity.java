package com.kursx.smartbook.statistics;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.FrameLayout;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.p504lifecycle.LifecycleOwnerKt;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.view.result.ActivityResult;
import androidx.view.result.ActivityResultCallback;
import androidx.view.result.ActivityResultLauncher;
import androidx.view.result.contract.ActivityResultContracts;
import com.google.android.gms.auth.api.signin.GoogleSignIn;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.games.Games;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.json.C13832nb;
import com.kursx.smartbook.auth.GoogleAuth;
import com.kursx.smartbook.common.files.FilesManager;
import com.kursx.smartbook.database.repository.KnownWordsRepository;
import com.kursx.smartbook.known.words.KnownWordsFragment;
import com.kursx.smartbook.p211db.DatabaseHelper;
import com.kursx.smartbook.p211db.repository.BookStatisticsRepository;
import com.kursx.smartbook.p211db.repository.ReadingTimeRepository;
import com.kursx.smartbook.shared.FirebaseRemoteConfig;
import com.kursx.smartbook.shared.SoftKeysPanel;
import com.kursx.smartbook.shared.extensions.ActivityExtensionsKt;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import com.kursx.smartbook.shared.routing.Router;
import com.kursx.smartbook.shared.view.DropDown;
import com.kursx.smartbook.statistics.usecase.SendTimeStatisticsToGooglePlay;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import dagger.hilt.android.AndroidEntryPoint;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import lecho.lib.hellocharts.view.LineChartView;

/* JADX INFO: loaded from: classes10.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000È\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\n\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\n\u0010\tJ\u0019\u0010\r\u001a\u00020\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0013\u001a\u00020\u00072\b\b\u0001\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J'\u0010\u0019\u001a\u00020\u00072\u0016\u0010\u0018\u001a\u0012\u0012\u0004\u0012\u00020\u00160\u0015j\b\u0012\u0004\u0012\u00020\u0016`\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u000fH\u0016¢\u0006\u0004\b!\u0010 R\u0016\u0010%\u001a\u00020\"8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b#\u0010$R\u0016\u0010)\u001a\u00020&8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b'\u0010(R\u0016\u0010-\u001a\u00020*8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b+\u0010,R\"\u00105\u001a\u00020.8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\"\u0010=\u001a\u0002068\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R(\u0010E\u001a\b\u0012\u0004\u0012\u00020\u00020>8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR\"\u0010M\u001a\u00020F8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bG\u0010H\u001a\u0004\bI\u0010J\"\u0004\bK\u0010LR\"\u0010U\u001a\u00020N8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010R\"\u0004\bS\u0010TR\"\u0010]\u001a\u00020V8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bW\u0010X\u001a\u0004\bY\u0010Z\"\u0004\b[\u0010\\R\"\u0010e\u001a\u00020^8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b_\u0010`\u001a\u0004\ba\u0010b\"\u0004\bc\u0010dR\"\u0010m\u001a\u00020f8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bg\u0010h\u001a\u0004\bi\u0010j\"\u0004\bk\u0010lR\"\u0010u\u001a\u00020n8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bo\u0010p\u001a\u0004\bq\u0010r\"\u0004\bs\u0010tR\u001b\u0010{\u001a\u00020v8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bw\u0010x\u001a\u0004\by\u0010zR%\u0010\u0082\u0001\u001a\u00020|8\u0006@\u0006X\u0087.¢\u0006\u0014\n\u0004\b!\u0010}\u001a\u0004\b~\u0010\u007f\"\u0006\b\u0080\u0001\u0010\u0081\u0001R(\u0010\u0087\u0001\u001a\u0014\u0012\u000f\u0012\r \u0085\u0001*\u0005\u0018\u00010\u0084\u00010\u0084\u00010\u0083\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u001f\u0010\u0086\u0001R)\u0010\u0089\u0001\u001a\u0014\u0012\u000f\u0012\r \u0085\u0001*\u0005\u0018\u00010\u0084\u00010\u0084\u00010\u0083\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0088\u0001\u0010\u0086\u0001¨\u0006\u008a\u0001"}, m150671d2 = {"Lcom/kursx/smartbook/statistics/StatisticsActivity;", "Lcom/kursx/smartbook/shared/BaseActivity;", "Lcom/kursx/smartbook/statistics/StatisticsMvpView;", "<init>", "()V", "Lcom/google/android/gms/auth/api/signin/GoogleSignInAccount;", "account", "", "g1", "(Lcom/google/android/gms/auth/api/signin/GoogleSignInAccount;)V", "c1", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "", "resId", "", "value", "i", "(ILjava/lang/String;)V", "Ljava/util/ArrayList;", "Lcom/kursx/smartbook/db/table/BookStatisticsEntity;", "Lkotlin/collections/ArrayList;", "statistics", "O", "(Ljava/util/ArrayList;)V", "Llecho/lib/hellocharts/view/LineChartView;", "chart", "E", "(Llecho/lib/hellocharts/view/LineChartView;)V", "x", "()I", "w", "Landroid/widget/FrameLayout;", "j", "Landroid/widget/FrameLayout;", "chartLayout", "Lcom/kursx/smartbook/shared/view/DropDown;", CampaignEx.JSON_KEY_AD_K, "Lcom/kursx/smartbook/shared/view/DropDown;", "dropDown", "Landroidx/recyclerview/widget/RecyclerView;", "l", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "Lcom/kursx/smartbook/db/DatabaseHelper;", "m", "Lcom/kursx/smartbook/db/DatabaseHelper;", "N0", "()Lcom/kursx/smartbook/db/DatabaseHelper;", "setDbHelper", "(Lcom/kursx/smartbook/db/DatabaseHelper;)V", "dbHelper", "Lcom/kursx/smartbook/database/repository/KnownWordsRepository;", C13832nb.f102296q, "Lcom/kursx/smartbook/database/repository/KnownWordsRepository;", "R0", "()Lcom/kursx/smartbook/database/repository/KnownWordsRepository;", "setRepository", "(Lcom/kursx/smartbook/database/repository/KnownWordsRepository;)V", "repository", "Lcom/kursx/smartbook/statistics/StatisticsMvpPresenter;", "o", "Lcom/kursx/smartbook/statistics/StatisticsMvpPresenter;", "O0", "()Lcom/kursx/smartbook/statistics/StatisticsMvpPresenter;", "setPresenter", "(Lcom/kursx/smartbook/statistics/StatisticsMvpPresenter;)V", "presenter", "Lcom/kursx/smartbook/common/files/FilesManager;", TtmlNode.TAG_P, "Lcom/kursx/smartbook/common/files/FilesManager;", "getFilesManager", "()Lcom/kursx/smartbook/common/files/FilesManager;", "setFilesManager", "(Lcom/kursx/smartbook/common/files/FilesManager;)V", "filesManager", "Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;", CampaignEx.JSON_KEY_AD_Q, "Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;", "Q0", "()Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;", "setRemoteConfig", "(Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;)V", "remoteConfig", "Lcom/kursx/smartbook/db/repository/ReadingTimeRepository;", "r", "Lcom/kursx/smartbook/db/repository/ReadingTimeRepository;", "P0", "()Lcom/kursx/smartbook/db/repository/ReadingTimeRepository;", "setReadingTimeRepository", "(Lcom/kursx/smartbook/db/repository/ReadingTimeRepository;)V", "readingTimeRepository", "Lcom/kursx/smartbook/db/repository/BookStatisticsRepository;", "s", "Lcom/kursx/smartbook/db/repository/BookStatisticsRepository;", "M0", "()Lcom/kursx/smartbook/db/repository/BookStatisticsRepository;", "setBookStatisticsRepository", "(Lcom/kursx/smartbook/db/repository/BookStatisticsRepository;)V", "bookStatisticsRepository", "Lcom/kursx/smartbook/shared/routing/Router;", "t", "Lcom/kursx/smartbook/shared/routing/Router;", "S0", "()Lcom/kursx/smartbook/shared/routing/Router;", "setRouter", "(Lcom/kursx/smartbook/shared/routing/Router;)V", "router", "Lcom/kursx/smartbook/statistics/StatisticsViewModel$Factory;", "u", "Lcom/kursx/smartbook/statistics/StatisticsViewModel$Factory;", "V0", "()Lcom/kursx/smartbook/statistics/StatisticsViewModel$Factory;", "setViewModelFactory", "(Lcom/kursx/smartbook/statistics/StatisticsViewModel$Factory;)V", "viewModelFactory", "Lcom/kursx/smartbook/statistics/StatisticsViewModel;", "v", "Lkotlin/Lazy;", "U0", "()Lcom/kursx/smartbook/statistics/StatisticsViewModel;", "viewModel", "Lcom/kursx/smartbook/statistics/usecase/SendTimeStatisticsToGooglePlay;", "Lcom/kursx/smartbook/statistics/usecase/SendTimeStatisticsToGooglePlay;", "T0", "()Lcom/kursx/smartbook/statistics/usecase/SendTimeStatisticsToGooglePlay;", "setSendTimeStatisticsToGooglePlay", "(Lcom/kursx/smartbook/statistics/usecase/SendTimeStatisticsToGooglePlay;)V", "sendTimeStatisticsToGooglePlay", "Landroidx/activity/result/ActivityResultLauncher;", "Landroidx/activity/result/IntentSenderRequest;", "kotlin.jvm.PlatformType", "Landroidx/activity/result/ActivityResultLauncher;", "leaderBoardLauncher", "y", "achievementsLauncher", "statistics_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@AndroidEntryPoint
@SourceDebugExtension
public final class StatisticsActivity extends Hilt_StatisticsActivity implements StatisticsMvpView {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private FrameLayout chartLayout;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private DropDown dropDown;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private RecyclerView recyclerView;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public DatabaseHelper dbHelper;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public KnownWordsRepository repository;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public StatisticsMvpPresenter presenter;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public FilesManager filesManager;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public FirebaseRemoteConfig remoteConfig;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public ReadingTimeRepository readingTimeRepository;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public BookStatisticsRepository bookStatisticsRepository;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public Router router;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public StatisticsViewModel.Factory viewModelFactory;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    private final Lazy viewModel = LazyKt.m150666b(new Function0() { // from class: com.kursx.smartbook.statistics.j
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return StatisticsActivity.m109142k1(this.f118748b);
        }
    });

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public SendTimeStatisticsToGooglePlay sendTimeStatisticsToGooglePlay;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    private final ActivityResultLauncher leaderBoardLauncher;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    private final ActivityResultLauncher achievementsLauncher;

    /* JADX INFO: renamed from: com.kursx.smartbook.statistics.StatisticsActivity$onCreate$2 */
    /* JADX INFO: loaded from: classes13.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.kursx.smartbook.statistics.StatisticsActivity$onCreate$2", m151441f = "StatisticsActivity.kt", m151442l = {TsExtractor.TS_STREAM_TYPE_DTS}, m151443m = "invokeSuspend")
    static final class C157072 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        int f118622l;

        C157072(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return StatisticsActivity.this.new C157072(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C157072) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f118622l;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                StatisticsViewModel statisticsViewModelM109127U0 = StatisticsActivity.this.m109127U0();
                this.f118622l = 1;
                obj = statisticsViewModelM109127U0.m109216g(this);
                if (obj == objF) {
                    return objF;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
            List<UsersTopViewState> list = (List) obj;
            if (list != null) {
                StatisticsActivity statisticsActivity = StatisticsActivity.this;
                FrameLayout frameLayout = (FrameLayout) statisticsActivity.findViewById(R.id.f118588p);
                UsersTopView usersTopView = new UsersTopView(statisticsActivity, null, 0, 6, null);
                usersTopView.setState(list);
                frameLayout.addView(usersTopView);
            }
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: com.kursx.smartbook.statistics.StatisticsActivity$onCreate$3 */
    /* JADX INFO: loaded from: classes7.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.kursx.smartbook.statistics.StatisticsActivity$onCreate$3", m151441f = "StatisticsActivity.kt", m151442l = {153}, m151443m = "invokeSuspend")
    static final class C157083 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        Object f118624l;

        /* JADX INFO: renamed from: m */
        Object f118625m;

        /* JADX INFO: renamed from: n */
        Object f118626n;

        /* JADX INFO: renamed from: o */
        int f118627o;

        /* JADX INFO: renamed from: p */
        int f118628p;

        C157083(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return StatisticsActivity.this.new C157083(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C157083) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Spinner spinner;
            int i3;
            Collection collection;
            Context context;
            Object objF = IntrinsicsKt.m151432f();
            int i4 = this.f118628p;
            DropDown dropDown = null;
            if (i4 == 0) {
                ResultKt.m150695b(obj);
                DropDown dropDown2 = StatisticsActivity.this.dropDown;
                if (dropDown2 == null) {
                    Intrinsics.m151734B("dropDown");
                    dropDown2 = null;
                }
                spinner = dropDown2.getSpinner();
                StatisticsActivity statisticsActivity = StatisticsActivity.this;
                int i5 = com.kursx.smartbook.shared.R.layout.f117453l;
                String[] stringArray = statisticsActivity.getResources().getStringArray(com.kursx.smartbook.shared.R.array.f117413b);
                Intrinsics.m151743i(stringArray, "getStringArray(...)");
                List listM1 = ArraysKt.m150989m1(stringArray, Calendar.getInstance().get(2) + 1);
                ReadingTimeRepository readingTimeRepositoryM109155P0 = StatisticsActivity.this.m109155P0();
                this.f118624l = spinner;
                this.f118625m = statisticsActivity;
                this.f118626n = listM1;
                this.f118627o = i5;
                this.f118628p = 1;
                Object objMo101602h = readingTimeRepositoryM109155P0.mo101602h(this);
                if (objMo101602h == objF) {
                    return objF;
                }
                i3 = i5;
                collection = listM1;
                context = statisticsActivity;
                obj = objMo101602h;
            } else {
                if (i4 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i3 = this.f118627o;
                collection = (Collection) this.f118626n;
                context = (Context) this.f118625m;
                spinner = (Spinner) this.f118624l;
                ResultKt.m150695b(obj);
            }
            spinner.setAdapter((SpinnerAdapter) new ArrayAdapter(context, i3, CollectionsKt.m151107U0(CollectionsKt.m151106T0(collection, (Iterable) obj), StatisticsActivity.this.getString(com.kursx.smartbook.shared.R.string.f117715c1))));
            StatisticsMvpPresenter statisticsMvpPresenterM109154O0 = StatisticsActivity.this.m109154O0();
            DropDown dropDown3 = StatisticsActivity.this.dropDown;
            if (dropDown3 == null) {
                Intrinsics.m151734B("dropDown");
            } else {
                dropDown = dropDown3;
            }
            statisticsMvpPresenterM109154O0.mo109190m(dropDown);
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: com.kursx.smartbook.statistics.StatisticsActivity$onCreate$5 */
    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.kursx.smartbook.statistics.StatisticsActivity$onCreate$5", m151441f = "StatisticsActivity.kt", m151442l = {171}, m151443m = "invokeSuspend")
    @SourceDebugExtension
    static final class C157095 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        Object f118630l;

        /* JADX INFO: renamed from: m */
        int f118631m;

        /* JADX INFO: renamed from: n */
        int f118632n;

        C157095(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return StatisticsActivity.this.new C157095(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C157095) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            int i3;
            AppCompatActivity appCompatActivity;
            String string;
            Object objF = IntrinsicsKt.m151432f();
            int i4 = this.f118632n;
            if (i4 == 0) {
                ResultKt.m150695b(obj);
                StatisticsActivity statisticsActivity = StatisticsActivity.this;
                int i5 = R.id.f118583k;
                KnownWordsRepository knownWordsRepositoryM109157R0 = statisticsActivity.m109157R0();
                this.f118630l = statisticsActivity;
                this.f118631m = i5;
                this.f118632n = 1;
                Object objMo101289a = knownWordsRepositoryM109157R0.mo101289a(this);
                if (objMo101289a == objF) {
                    return objF;
                }
                i3 = i5;
                obj = objMo101289a;
                appCompatActivity = statisticsActivity;
            } else {
                if (i4 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i3 = this.f118631m;
                AppCompatActivity appCompatActivity2 = (AppCompatActivity) this.f118630l;
                ResultKt.m150695b(obj);
                appCompatActivity = appCompatActivity2;
            }
            if (((Number) obj).intValue() <= 0) {
                obj = null;
            }
            Integer num = (Integer) obj;
            if (num == null || (string = num.toString()) == null) {
                string = "";
            }
            ViewExtensionsKt.m108771D(appCompatActivity, i3, string);
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: com.kursx.smartbook.statistics.StatisticsActivity$onCreate$7 */
    /* JADX INFO: loaded from: classes12.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.kursx.smartbook.statistics.StatisticsActivity$onCreate$7", m151441f = "StatisticsActivity.kt", m151442l = {183}, m151443m = "invokeSuspend")
    static final class C157107 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        int f118634l;

        C157107(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return StatisticsActivity.this.new C157107(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C157107) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f118634l;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                SendTimeStatisticsToGooglePlay sendTimeStatisticsToGooglePlayM109159T0 = StatisticsActivity.this.m109159T0();
                StatisticsActivity statisticsActivity = StatisticsActivity.this;
                this.f118634l = 1;
                if (sendTimeStatisticsToGooglePlayM109159T0.invoke(statisticsActivity, this) == objF) {
                    return objF;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
            return Unit.f175455a;
        }
    }

    public StatisticsActivity() {
        ActivityResultLauncher activityResultLauncherRegisterForActivityResult = registerForActivityResult(new ActivityResultContracts.StartIntentSenderForResult(), new ActivityResultCallback() { // from class: com.kursx.smartbook.statistics.k
            @Override // androidx.view.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                StatisticsActivity.m109128W0(this.f118749b, (ActivityResult) obj);
            }
        });
        Intrinsics.m151743i(activityResultLauncherRegisterForActivityResult, "registerForActivityResult(...)");
        this.leaderBoardLauncher = activityResultLauncherRegisterForActivityResult;
        ActivityResultLauncher activityResultLauncherRegisterForActivityResult2 = registerForActivityResult(new ActivityResultContracts.StartIntentSenderForResult(), new ActivityResultCallback() { // from class: com.kursx.smartbook.statistics.l
            @Override // androidx.view.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                StatisticsActivity.m109125K0(this.f118750b, (ActivityResult) obj);
            }
        });
        Intrinsics.m151743i(activityResultLauncherRegisterForActivityResult2, "registerForActivityResult(...)");
        this.achievementsLauncher = activityResultLauncherRegisterForActivityResult2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: K0 */
    public static final void m109125K0(final StatisticsActivity statisticsActivity, ActivityResult activityResult) {
        final GoogleSignInAccount lastSignedInAccount;
        if (activityResult.m410d() != -1 || (lastSignedInAccount = GoogleSignIn.getLastSignedInAccount(statisticsActivity)) == null) {
            return;
        }
        statisticsActivity.mo102095j(new StatisticsActivity$achievementsLauncher$1$1$1(statisticsActivity, null), new Function1() { // from class: com.kursx.smartbook.statistics.e
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return StatisticsActivity.m109126L0(this.f118741b, lastSignedInAccount, (Unit) obj);
            }
        }, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: L0 */
    public static final Unit m109126L0(StatisticsActivity statisticsActivity, GoogleSignInAccount googleSignInAccount, Unit it) {
        Intrinsics.m151744j(it, "it");
        statisticsActivity.m109134c1(googleSignInAccount);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: U0 */
    public final StatisticsViewModel m109127U0() {
        return (StatisticsViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: W0 */
    public static final void m109128W0(final StatisticsActivity statisticsActivity, ActivityResult activityResult) {
        final GoogleSignInAccount lastSignedInAccount;
        if (activityResult.m410d() != -1 || (lastSignedInAccount = GoogleSignIn.getLastSignedInAccount(statisticsActivity)) == null) {
            return;
        }
        statisticsActivity.mo102095j(new StatisticsActivity$leaderBoardLauncher$1$1$1(statisticsActivity, null), new Function1() { // from class: com.kursx.smartbook.statistics.f
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return StatisticsActivity.m109129X0(this.f118743b, lastSignedInAccount, (Unit) obj);
            }
        }, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: X0 */
    public static final Unit m109129X0(StatisticsActivity statisticsActivity, GoogleSignInAccount googleSignInAccount, Unit it) {
        Intrinsics.m151744j(it, "it");
        statisticsActivity.m109138g1(googleSignInAccount);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Y0 */
    public static final Unit m109130Y0(StatisticsActivity statisticsActivity, View it) {
        Intrinsics.m151744j(it, "it");
        statisticsActivity.setTitle(com.kursx.smartbook.shared.R.string.f117882u4);
        FragmentManager supportFragmentManager = statisticsActivity.getSupportFragmentManager();
        Intrinsics.m151743i(supportFragmentManager, "getSupportFragmentManager(...)");
        FragmentTransaction fragmentTransactionM31024q = supportFragmentManager.m31024q();
        Intrinsics.m151743i(fragmentTransactionM31024q, "beginTransaction()");
        fragmentTransactionM31024q.m31132b(R.id.f118579g, KnownWordsFragment.INSTANCE.m103709a(null, true));
        fragmentTransactionM31024q.mo30758j();
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Z0 */
    public static final Unit m109131Z0(StatisticsActivity statisticsActivity, View it) {
        Intrinsics.m151744j(it, "it");
        GoogleSignInAccount lastSignedInAccount = GoogleSignIn.getLastSignedInAccount(statisticsActivity);
        if (lastSignedInAccount != null) {
            statisticsActivity.m109138g1(lastSignedInAccount);
        } else {
            GoogleAuth.f105764a.m100134e(statisticsActivity, statisticsActivity.leaderBoardLauncher);
        }
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a1 */
    public static final boolean m109132a1(StatisticsActivity statisticsActivity, MenuItem it) {
        Intrinsics.m151744j(it, "it");
        GoogleSignInAccount lastSignedInAccount = GoogleSignIn.getLastSignedInAccount(statisticsActivity);
        if (lastSignedInAccount != null) {
            statisticsActivity.m109134c1(lastSignedInAccount);
            return true;
        }
        GoogleAuth.f105764a.m100134e(statisticsActivity, statisticsActivity.achievementsLauncher);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b1 */
    public static final void m109133b1(StatisticsActivity statisticsActivity, View view) {
        statisticsActivity.mo100492j0();
    }

    /* JADX INFO: renamed from: c1 */
    private final void m109134c1(GoogleSignInAccount account) {
        Task<Intent> achievementsIntent = Games.getAchievementsClient((Activity) this, account).getAchievementsIntent();
        final Function1 function1 = new Function1() { // from class: com.kursx.smartbook.statistics.m
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return StatisticsActivity.m109135d1(this.f118751b, (Intent) obj);
            }
        };
        achievementsIntent.addOnSuccessListener(new OnSuccessListener() { // from class: com.kursx.smartbook.statistics.n
            @Override // com.google.android.gms.tasks.OnSuccessListener
            public final void onSuccess(Object obj) {
                StatisticsActivity.m109136e1(function1, obj);
            }
        }).addOnFailureListener(new OnFailureListener() { // from class: com.kursx.smartbook.statistics.o
            @Override // com.google.android.gms.tasks.OnFailureListener
            public final void onFailure(Exception exc) {
                StatisticsActivity.m109137f1(this.f118753a, exc);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d1 */
    public static final Unit m109135d1(StatisticsActivity statisticsActivity, Intent intent) {
        statisticsActivity.startActivityForResult(intent, 0);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e1 */
    public static final void m109136e1(Function1 function1, Object obj) {
        function1.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f1 */
    public static final void m109137f1(StatisticsActivity statisticsActivity, Exception e3) {
        Intrinsics.m151744j(e3, "e");
        String message = e3.getMessage();
        if (message == null) {
            message = e3.getClass().getSimpleName();
        }
        Intrinsics.m151741g(message);
        statisticsActivity.mo102099r(message);
        e3.printStackTrace();
    }

    /* JADX INFO: renamed from: g1 */
    private final void m109138g1(GoogleSignInAccount account) {
        Task<Intent> leaderboardIntent = Games.getLeaderboardsClient((Activity) this, account).getLeaderboardIntent(getString(R.string.f118601k));
        final Function1 function1 = new Function1() { // from class: com.kursx.smartbook.statistics.b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return StatisticsActivity.m109139h1(this.f118736b, (Intent) obj);
            }
        };
        leaderboardIntent.addOnSuccessListener(new OnSuccessListener() { // from class: com.kursx.smartbook.statistics.c
            @Override // com.google.android.gms.tasks.OnSuccessListener
            public final void onSuccess(Object obj) {
                StatisticsActivity.m109140i1(function1, obj);
            }
        }).addOnFailureListener(new OnFailureListener() { // from class: com.kursx.smartbook.statistics.d
            @Override // com.google.android.gms.tasks.OnFailureListener
            public final void onFailure(Exception exc) {
                StatisticsActivity.m109141j1(this.f118738a, exc);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h1 */
    public static final Unit m109139h1(StatisticsActivity statisticsActivity, Intent intent) {
        statisticsActivity.startActivityForResult(intent, 0);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i1 */
    public static final void m109140i1(Function1 function1, Object obj) {
        function1.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j1 */
    public static final void m109141j1(StatisticsActivity statisticsActivity, Exception e3) {
        Intrinsics.m151744j(e3, "e");
        String message = e3.getMessage();
        if (message == null) {
            message = e3.getClass().getSimpleName();
        }
        Intrinsics.m151741g(message);
        statisticsActivity.mo102099r(message);
        e3.printStackTrace();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k1 */
    public static final StatisticsViewModel m109142k1(StatisticsActivity statisticsActivity) {
        return statisticsActivity.m109160V0().mo99548a();
    }

    @Override // com.kursx.smartbook.statistics.StatisticsMvpView
    /* JADX INFO: renamed from: E */
    public void mo109150E(LineChartView chart) {
        Intrinsics.m151744j(chart, "chart");
        FrameLayout frameLayout = this.chartLayout;
        FrameLayout frameLayout2 = null;
        if (frameLayout == null) {
            Intrinsics.m151734B("chartLayout");
            frameLayout = null;
        }
        frameLayout.removeAllViews();
        FrameLayout frameLayout3 = this.chartLayout;
        if (frameLayout3 == null) {
            Intrinsics.m151734B("chartLayout");
        } else {
            frameLayout2 = frameLayout3;
        }
        frameLayout2.addView(chart);
    }

    /* JADX INFO: renamed from: M0 */
    public final BookStatisticsRepository m109151M0() {
        BookStatisticsRepository bookStatisticsRepository = this.bookStatisticsRepository;
        if (bookStatisticsRepository != null) {
            return bookStatisticsRepository;
        }
        Intrinsics.m151734B("bookStatisticsRepository");
        return null;
    }

    /* JADX INFO: renamed from: N0 */
    public final DatabaseHelper m109152N0() {
        DatabaseHelper databaseHelper = this.dbHelper;
        if (databaseHelper != null) {
            return databaseHelper;
        }
        Intrinsics.m151734B("dbHelper");
        return null;
    }

    @Override // com.kursx.smartbook.statistics.StatisticsMvpView
    /* JADX INFO: renamed from: O */
    public void mo109153O(ArrayList statistics) {
        Intrinsics.m151744j(statistics, "statistics");
        RecyclerView recyclerView = this.recyclerView;
        if (recyclerView == null) {
            Intrinsics.m151734B("recyclerView");
            recyclerView = null;
        }
        recyclerView.setAdapter(new StatisticsAdapter(this, new ArrayList(statistics), m109156Q0(), m109158S0()));
    }

    /* JADX INFO: renamed from: O0 */
    public final StatisticsMvpPresenter m109154O0() {
        StatisticsMvpPresenter statisticsMvpPresenter = this.presenter;
        if (statisticsMvpPresenter != null) {
            return statisticsMvpPresenter;
        }
        Intrinsics.m151734B("presenter");
        return null;
    }

    /* JADX INFO: renamed from: P0 */
    public final ReadingTimeRepository m109155P0() {
        ReadingTimeRepository readingTimeRepository = this.readingTimeRepository;
        if (readingTimeRepository != null) {
            return readingTimeRepository;
        }
        Intrinsics.m151734B("readingTimeRepository");
        return null;
    }

    /* JADX INFO: renamed from: Q0 */
    public final FirebaseRemoteConfig m109156Q0() {
        FirebaseRemoteConfig firebaseRemoteConfig = this.remoteConfig;
        if (firebaseRemoteConfig != null) {
            return firebaseRemoteConfig;
        }
        Intrinsics.m151734B("remoteConfig");
        return null;
    }

    /* JADX INFO: renamed from: R0 */
    public final KnownWordsRepository m109157R0() {
        KnownWordsRepository knownWordsRepository = this.repository;
        if (knownWordsRepository != null) {
            return knownWordsRepository;
        }
        Intrinsics.m151734B("repository");
        return null;
    }

    /* JADX INFO: renamed from: S0 */
    public final Router m109158S0() {
        Router router = this.router;
        if (router != null) {
            return router;
        }
        Intrinsics.m151734B("router");
        return null;
    }

    /* JADX INFO: renamed from: T0 */
    public final SendTimeStatisticsToGooglePlay m109159T0() {
        SendTimeStatisticsToGooglePlay sendTimeStatisticsToGooglePlay = this.sendTimeStatisticsToGooglePlay;
        if (sendTimeStatisticsToGooglePlay != null) {
            return sendTimeStatisticsToGooglePlay;
        }
        Intrinsics.m151734B("sendTimeStatisticsToGooglePlay");
        return null;
    }

    /* JADX INFO: renamed from: V0 */
    public final StatisticsViewModel.Factory m109160V0() {
        StatisticsViewModel.Factory factory = this.viewModelFactory;
        if (factory != null) {
            return factory;
        }
        Intrinsics.m151734B("viewModelFactory");
        return null;
    }

    @Override // com.kursx.smartbook.statistics.StatisticsMvpView
    /* JADX INFO: renamed from: i */
    public void mo109161i(int resId, String value) {
        Intrinsics.m151744j(value, "value");
        ViewExtensionsKt.m108771D(this, resId, value);
    }

    @Override // com.kursx.smartbook.statistics.Hilt_StatisticsActivity, com.kursx.smartbook.shared.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.f118590b);
        setTitle(com.kursx.smartbook.shared.R.string.f117893v6);
        SoftKeysPanel.f117961a.m108477m(this, ActivityExtensionsKt.m108698e(this, com.kursx.smartbook.shared.R.id.f117434r));
        Toolbar toolbar = (Toolbar) findViewById(R.id.f118587o);
        toolbar.setTitle(com.kursx.smartbook.shared.R.string.f117893v6);
        toolbar.getMenu().findItem(R.id.f118573a).setOnMenuItemClickListener(new MenuItem.OnMenuItemClickListener() { // from class: com.kursx.smartbook.statistics.a
            @Override // android.view.MenuItem.OnMenuItemClickListener
            public final boolean onMenuItemClick(MenuItem menuItem) {
                return StatisticsActivity.m109132a1(this.f118735a, menuItem);
            }
        });
        toolbar.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.statistics.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                StatisticsActivity.m109133b1(this.f118745b, view);
            }
        });
        m109154O0().mo108886l(this);
        this.chartLayout = (FrameLayout) findViewById(R.id.f118578f);
        this.dropDown = (DropDown) findViewById(R.id.f118585m);
        this.recyclerView = (RecyclerView) findViewById(R.id.f118584l);
        BuildersKt__Builders_commonKt.m158294d(LifecycleOwnerKt.m31350a(this), null, null, new C157072(null), 3, null);
        BuildersKt__Builders_commonKt.m158294d(LifecycleOwnerKt.m31350a(this), null, null, new C157083(null), 3, null);
        RecyclerView recyclerView = this.recyclerView;
        if (recyclerView == null) {
            Intrinsics.m151734B("recyclerView");
            recyclerView = null;
        }
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        m109154O0().onCreate();
        ActivityExtensionsKt.m108700g(this, R.id.f118581i, new Function1() { // from class: com.kursx.smartbook.statistics.h
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return StatisticsActivity.m109130Y0(this.f118746b, (View) obj);
            }
        });
        BuildersKt__Builders_commonKt.m158294d(LifecycleOwnerKt.m31350a(this), null, null, new C157095(null), 3, null);
        ActivityExtensionsKt.m108700g(this, R.id.f118582j, new Function1() { // from class: com.kursx.smartbook.statistics.i
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return StatisticsActivity.m109131Z0(this.f118747b, (View) obj);
            }
        });
        BuildersKt__Builders_commonKt.m158294d(LifecycleOwnerKt.m31350a(this), null, null, new C157107(null), 3, null);
    }

    @Override // com.kursx.smartbook.statistics.StatisticsMvpView
    /* JADX INFO: renamed from: w */
    public int mo109162w() {
        return ContextCompat.getColor(this, com.kursx.smartbook.res.R.color.f114190b);
    }

    @Override // com.kursx.smartbook.statistics.StatisticsMvpView
    /* JADX INFO: renamed from: x */
    public int mo109163x() {
        return ContextCompat.getColor(this, com.kursx.smartbook.res.R.color.f114183H);
    }
}
