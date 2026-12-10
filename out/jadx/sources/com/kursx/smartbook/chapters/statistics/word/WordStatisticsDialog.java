package com.kursx.smartbook.chapters.statistics.word;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.ProgressBar;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentResultListener;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.p504lifecycle.LifecycleOwner;
import androidx.p504lifecycle.LifecycleOwnerKt;
import androidx.p504lifecycle.ViewModelProvider;
import androidx.p504lifecycle.ViewModelStore;
import androidx.p504lifecycle.viewmodel.CreationExtras;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import by.kirich1409.viewbindingdelegate.FragmentViewBindings;
import by.kirich1409.viewbindingdelegate.ViewBindingProperty;
import by.kirich1409.viewbindingdelegate.internal.UtilsKt;
import com.google.android.gms.drive.MetadataChangeSet;
import com.json.C13832nb;
import com.kursx.smartbook.chapters.R;
import com.kursx.smartbook.chapters.databinding.DialogWordStatisticsBinding;
import com.kursx.smartbook.colors.ColorPreferences;
import com.kursx.smartbook.common.ContextExtensionsKt;
import com.kursx.smartbook.common.UserDto;
import com.kursx.smartbook.common.files.FilesManager;
import com.kursx.smartbook.database.repository.KnownWordsRepository;
import com.kursx.smartbook.p211db.BookException;
import com.kursx.smartbook.p211db.DatabaseHelper;
import com.kursx.smartbook.p211db.table.BookEntity;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.shared.ABTesting;
import com.kursx.smartbook.shared.AnalyticsImpl;
import com.kursx.smartbook.shared.DateTime;
import com.kursx.smartbook.shared.EncrDataImpl;
import com.kursx.smartbook.shared.FirebaseRemoteConfig;
import com.kursx.smartbook.shared.LoggerKt;
import com.kursx.smartbook.shared.Product;
import com.kursx.smartbook.shared.Profile;
import com.kursx.smartbook.shared.PurchasesChecker;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import com.kursx.smartbook.shared.routing.Router;
import com.kursx.smartbook.words.count.BookWordsDto;
import com.kursx.smartbook.words.count.WordsCountViewModel;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import dagger.hilt.android.AndroidEntryPoint;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import javax.inject.Provider;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000Ê\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004H\u0082@¢\u0006\u0004\b\u0005\u0010\u0006J\u0018\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0082@¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\u000b\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0082@¢\u0006\u0004\b\u000b\u0010\nJ\u0010\u0010\f\u001a\u00020\u0004H\u0082@¢\u0006\u0004\b\f\u0010\u0006J\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\"\u0010\u001d\u001a\u00020\u00168\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\"\u0010%\u001a\u00020\u001e8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\"\u0010-\u001a\u00020&8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\"\u00105\u001a\u00020.8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\"\u0010=\u001a\u0002068\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\"\u0010E\u001a\u00020>8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR\"\u0010M\u001a\u00020F8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bG\u0010H\u001a\u0004\bI\u0010J\"\u0004\bK\u0010LR\"\u0010U\u001a\u00020N8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010R\"\u0004\bS\u0010TR\"\u0010]\u001a\u00020V8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bW\u0010X\u001a\u0004\bY\u0010Z\"\u0004\b[\u0010\\R\"\u0010e\u001a\u00020^8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b_\u0010`\u001a\u0004\ba\u0010b\"\u0004\bc\u0010dR(\u0010n\u001a\b\u0012\u0004\u0012\u00020g0f8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bh\u0010i\u001a\u0004\bj\u0010k\"\u0004\bl\u0010mR\"\u0010v\u001a\u00020o8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bp\u0010q\u001a\u0004\br\u0010s\"\u0004\bt\u0010uR\u001b\u0010|\u001a\u00020w8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bx\u0010y\u001a\u0004\bz\u0010{R\u001e\u0010\u0082\u0001\u001a\u00020}8BX\u0082\u0084\u0002¢\u0006\u000e\n\u0004\b~\u0010\u007f\u001a\u0006\b\u0080\u0001\u0010\u0081\u0001R!\u0010\u0087\u0001\u001a\n\u0012\u0005\u0012\u00030\u0084\u00010\u0083\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0085\u0001\u0010\u0086\u0001R-\u0010\u008d\u0001\u001a\u0016\u0012\u0005\u0012\u00030\u0089\u00010\u0088\u0001j\n\u0012\u0005\u0012\u00030\u0089\u0001`\u008a\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008b\u0001\u0010\u008c\u0001R\u001a\u0010\u0091\u0001\u001a\u00030\u008e\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u008f\u0001\u0010\u0090\u0001¨\u0006\u0092\u0001"}, m150671d2 = {"Lcom/kursx/smartbook/chapters/statistics/word/WordStatisticsDialog;", "Lcom/google/android/material/bottomsheet/BottomSheetDialogFragment;", "<init>", "()V", "", "r0", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/kursx/smartbook/words/count/BookWordsDto;", "bookWords", "s0", "(Lcom/kursx/smartbook/words/count/BookWordsDto;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "J0", "K0", "Lkotlinx/coroutines/Job;", "D0", "()Lkotlinx/coroutines/Job;", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lcom/kursx/smartbook/db/DatabaseHelper;", "h", "Lcom/kursx/smartbook/db/DatabaseHelper;", "x0", "()Lcom/kursx/smartbook/db/DatabaseHelper;", "setDbHelper", "(Lcom/kursx/smartbook/db/DatabaseHelper;)V", "dbHelper", "Lcom/kursx/smartbook/prefs/Preferences;", "i", "Lcom/kursx/smartbook/prefs/Preferences;", "z0", "()Lcom/kursx/smartbook/prefs/Preferences;", "setPrefs", "(Lcom/kursx/smartbook/prefs/Preferences;)V", "prefs", "Lcom/kursx/smartbook/common/files/FilesManager;", "j", "Lcom/kursx/smartbook/common/files/FilesManager;", "getFilesManager", "()Lcom/kursx/smartbook/common/files/FilesManager;", "setFilesManager", "(Lcom/kursx/smartbook/common/files/FilesManager;)V", "filesManager", "Lcom/kursx/smartbook/shared/AnalyticsImpl;", CampaignEx.JSON_KEY_AD_K, "Lcom/kursx/smartbook/shared/AnalyticsImpl;", "getAnalytics", "()Lcom/kursx/smartbook/shared/AnalyticsImpl;", "setAnalytics", "(Lcom/kursx/smartbook/shared/AnalyticsImpl;)V", "analytics", "Lcom/kursx/smartbook/shared/routing/Router;", "l", "Lcom/kursx/smartbook/shared/routing/Router;", "A0", "()Lcom/kursx/smartbook/shared/routing/Router;", "setRouter", "(Lcom/kursx/smartbook/shared/routing/Router;)V", "router", "Lcom/kursx/smartbook/shared/PurchasesChecker;", "m", "Lcom/kursx/smartbook/shared/PurchasesChecker;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Lcom/kursx/smartbook/shared/PurchasesChecker;", "setPurchasesChecker", "(Lcom/kursx/smartbook/shared/PurchasesChecker;)V", "purchasesChecker", "Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;", C13832nb.f102296q, "Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;", "getRemoteConfig", "()Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;", "setRemoteConfig", "(Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;)V", "remoteConfig", "Lcom/kursx/smartbook/shared/ABTesting;", "o", "Lcom/kursx/smartbook/shared/ABTesting;", "t0", "()Lcom/kursx/smartbook/shared/ABTesting;", "setAbTesting", "(Lcom/kursx/smartbook/shared/ABTesting;)V", "abTesting", "Lcom/kursx/smartbook/colors/ColorPreferences;", TtmlNode.TAG_P, "Lcom/kursx/smartbook/colors/ColorPreferences;", "w0", "()Lcom/kursx/smartbook/colors/ColorPreferences;", "setColorPreferences", "(Lcom/kursx/smartbook/colors/ColorPreferences;)V", "colorPreferences", "Lcom/kursx/smartbook/database/repository/KnownWordsRepository;", CampaignEx.JSON_KEY_AD_Q, "Lcom/kursx/smartbook/database/repository/KnownWordsRepository;", "y0", "()Lcom/kursx/smartbook/database/repository/KnownWordsRepository;", "setKnownWordsRepository", "(Lcom/kursx/smartbook/database/repository/KnownWordsRepository;)V", "knownWordsRepository", "Ljavax/inject/Provider;", "Lcom/kursx/smartbook/cards/WordCardManagerButtonControllerImpl;", "r", "Ljavax/inject/Provider;", "B0", "()Ljavax/inject/Provider;", "setWordCardManagerButtonController", "(Ljavax/inject/Provider;)V", "wordCardManagerButtonController", "Lcom/kursx/smartbook/chapters/statistics/word/WordStatisticAdapter;", "s", "Lcom/kursx/smartbook/chapters/statistics/word/WordStatisticAdapter;", "u0", "()Lcom/kursx/smartbook/chapters/statistics/word/WordStatisticAdapter;", "L0", "(Lcom/kursx/smartbook/chapters/statistics/word/WordStatisticAdapter;)V", "adapter", "Lcom/kursx/smartbook/words/count/WordsCountViewModel;", "t", "Lkotlin/Lazy;", "C0", "()Lcom/kursx/smartbook/words/count/WordsCountViewModel;", "wordsCountViewModel", "Lcom/kursx/smartbook/chapters/databinding/DialogWordStatisticsBinding;", "u", "Lby/kirich1409/viewbindingdelegate/ViewBindingProperty;", "v0", "()Lcom/kursx/smartbook/chapters/databinding/DialogWordStatisticsBinding;", "binding", "", "Lcom/kursx/smartbook/chapters/statistics/word/WordItem;", "v", "Ljava/util/List;", "items", "Ljava/util/HashSet;", "", "Lkotlin/collections/HashSet;", "w", "Ljava/util/HashSet;", "knownWords", "Lcom/kursx/smartbook/db/table/BookEntity;", "x", "Lcom/kursx/smartbook/db/table/BookEntity;", "bookEntity", "chapters_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@AndroidEntryPoint
@SourceDebugExtension
public final class WordStatisticsDialog extends Hilt_WordStatisticsDialog {

    /* JADX INFO: renamed from: y */
    static final /* synthetic */ KProperty[] f106948y = {Reflection.m151775j(new PropertyReference1Impl(WordStatisticsDialog.class, "binding", "getBinding()Lcom/kursx/smartbook/chapters/databinding/DialogWordStatisticsBinding;", 0))};

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public DatabaseHelper dbHelper;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public Preferences prefs;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public FilesManager filesManager;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public AnalyticsImpl analytics;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public Router router;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public PurchasesChecker purchasesChecker;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public FirebaseRemoteConfig remoteConfig;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public ABTesting abTesting;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public ColorPreferences colorPreferences;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public KnownWordsRepository knownWordsRepository;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public Provider wordCardManagerButtonController;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public WordStatisticAdapter adapter;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private final Lazy wordsCountViewModel;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    private final ViewBindingProperty binding;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    private List items;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    private HashSet knownWords;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    private BookEntity bookEntity;

    /* JADX INFO: renamed from: com.kursx.smartbook.chapters.statistics.word.WordStatisticsDialog$onViewCreated$4 */
    /* JADX INFO: loaded from: classes12.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.kursx.smartbook.chapters.statistics.word.WordStatisticsDialog$onViewCreated$4", m151441f = "WordStatisticsDialog.kt", m151442l = {123, MetadataChangeSet.CUSTOM_PROPERTY_SIZE_LIMIT_BYTES, 125, 128, TsExtractor.TS_STREAM_TYPE_HDMV_DTS}, m151443m = "invokeSuspend")
    static final class C145254 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        Object f106980l;

        /* JADX INFO: renamed from: m */
        int f106981m;

        /* JADX INFO: renamed from: n */
        private /* synthetic */ Object f106982n;

        C145254(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C145254 c145254 = WordStatisticsDialog.this.new C145254(continuation);
            c145254.f106982n = obj;
            return c145254;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C145254) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        /* JADX WARN: Code duplicated, block: B:39:0x00a7 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:40:0x00a8  */
        /* JADX WARN: Code duplicated, block: B:46:0x00c2  */
        /* JADX WARN: Code duplicated, block: B:48:0x00d1 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:49:0x00d2  */
        /* JADX WARN: Code duplicated, block: B:52:0x00df A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:53:0x00e0  */
        /* JADX WARN: Code duplicated, block: B:55:0x00ff  */
        /* JADX WARN: Code duplicated, block: B:57:0x0105  */
        /* JADX WARN: Code duplicated, block: B:59:0x0115  */
        /* JADX WARN: Code duplicated, block: B:60:0x0129  */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v0, types: [int] */
        /* JADX WARN: Type inference failed for: r1v1 */
        /* JADX WARN: Type inference failed for: r1v15 */
        /* JADX WARN: Type inference failed for: r1v16 */
        /* JADX WARN: Type inference failed for: r1v2 */
        /* JADX WARN: Type inference failed for: r1v25 */
        /* JADX WARN: Type inference failed for: r1v26 */
        /* JADX WARN: Type inference failed for: r1v27 */
        /* JADX WARN: Type inference failed for: r1v3 */
        /* JADX WARN: Type inference failed for: r1v4, types: [kotlinx.coroutines.CoroutineScope] */
        /* JADX WARN: Type inference failed for: r6v0 */
        /* JADX WARN: Type inference failed for: r6v1 */
        /* JADX WARN: Type inference failed for: r6v12 */
        /* JADX WARN: Type inference failed for: r6v13 */
        /* JADX WARN: Type inference failed for: r6v7, types: [java.lang.Object] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM150685b;
            ?? r2;
            WordStatisticsDialog wordStatisticsDialog;
            Throwable thM150688e;
            BookWordsDto bookWordsDto;
            WordStatisticsDialog wordStatisticsDialog2;
            WordStatisticsDialog wordStatisticsDialog3;
            CoroutineScope coroutineScope;
            WordStatisticsDialog wordStatisticsDialog4;
            Object objF = IntrinsicsKt.m151432f();
            ?? r3 = this.f106981m;
            ?? r6 = 1;
            try {
                try {
                    if (r3 != 0) {
                        if (r3 == 1) {
                            wordStatisticsDialog4 = (WordStatisticsDialog) this.f106980l;
                            CoroutineScope coroutineScope2 = (CoroutineScope) this.f106982n;
                            ResultKt.m150695b(obj);
                            coroutineScope = coroutineScope2;
                        } else {
                            if (r3 == 2) {
                                wordStatisticsDialog4 = (WordStatisticsDialog) this.f106980l;
                                CoroutineScope coroutineScope3 = (CoroutineScope) this.f106982n;
                                ResultKt.m150695b(obj);
                                r6 = coroutineScope3;
                                WordsCountViewModel wordsCountViewModelM100929C0 = wordStatisticsDialog4.m100929C0();
                                this.f106982n = r6;
                                this.f106980l = null;
                                this.f106981m = 3;
                                obj = wordsCountViewModelM100929C0.m111207p(this);
                                if (obj == objF) {
                                    return objF;
                                }
                                r3 = r6;
                                objM150685b = Result.m150685b((BookWordsDto) obj);
                                r2 = r3;
                                wordStatisticsDialog = WordStatisticsDialog.this;
                                thM150688e = Result.m150688e(objM150685b);
                                if (thM150688e == null) {
                                    bookWordsDto = (BookWordsDto) objM150685b;
                                    this.f106982n = wordStatisticsDialog;
                                    this.f106980l = bookWordsDto;
                                    this.f106981m = 4;
                                    if (wordStatisticsDialog.m100957s0(bookWordsDto, this) == objF) {
                                        return objF;
                                    }
                                    wordStatisticsDialog2 = wordStatisticsDialog;
                                    this.f106982n = wordStatisticsDialog2;
                                    this.f106980l = null;
                                    this.f106981m = 5;
                                    if (wordStatisticsDialog2.m100936J0(bookWordsDto, this) == objF) {
                                        return objF;
                                    }
                                    wordStatisticsDialog3 = wordStatisticsDialog2;
                                } else if (CoroutineScopeKt.m158415i(r2)) {
                                    ProgressBar progress = wordStatisticsDialog.m100958v0().f106837m;
                                    Intrinsics.m151743i(progress, "progress");
                                    ViewExtensionsKt.m108795p(progress);
                                    if (thM150688e instanceof BookException) {
                                        Context contextRequireContext = wordStatisticsDialog.requireContext();
                                        Intrinsics.m151743i(contextRequireContext, "requireContext(...)");
                                        ContextExtensionsKt.m101034f(contextRequireContext, ((BookException) thM150688e).getErrorMessage(), 0, 2, null);
                                    } else {
                                        LoggerKt.m108356c(thM150688e, null, 2, null);
                                    }
                                }
                                return Unit.f175455a;
                            }
                            if (r3 == 3) {
                                CoroutineScope coroutineScope4 = (CoroutineScope) this.f106982n;
                                ResultKt.m150695b(obj);
                                r3 = coroutineScope4;
                                objM150685b = Result.m150685b((BookWordsDto) obj);
                                r2 = r3;
                                wordStatisticsDialog = WordStatisticsDialog.this;
                                thM150688e = Result.m150688e(objM150685b);
                                if (thM150688e == null) {
                                    bookWordsDto = (BookWordsDto) objM150685b;
                                    this.f106982n = wordStatisticsDialog;
                                    this.f106980l = bookWordsDto;
                                    this.f106981m = 4;
                                    if (wordStatisticsDialog.m100957s0(bookWordsDto, this) == objF) {
                                        return objF;
                                    }
                                    wordStatisticsDialog2 = wordStatisticsDialog;
                                    this.f106982n = wordStatisticsDialog2;
                                    this.f106980l = null;
                                    this.f106981m = 5;
                                    if (wordStatisticsDialog2.m100936J0(bookWordsDto, this) == objF) {
                                        return objF;
                                    }
                                    wordStatisticsDialog3 = wordStatisticsDialog2;
                                } else if (CoroutineScopeKt.m158415i(r2)) {
                                    ProgressBar progress2 = wordStatisticsDialog.m100958v0().f106837m;
                                    Intrinsics.m151743i(progress2, "progress");
                                    ViewExtensionsKt.m108795p(progress2);
                                    if (thM150688e instanceof BookException) {
                                        Context contextRequireContext2 = wordStatisticsDialog.requireContext();
                                        Intrinsics.m151743i(contextRequireContext2, "requireContext(...)");
                                        ContextExtensionsKt.m101034f(contextRequireContext2, ((BookException) thM150688e).getErrorMessage(), 0, 2, null);
                                    } else {
                                        LoggerKt.m108356c(thM150688e, null, 2, null);
                                    }
                                }
                                return Unit.f175455a;
                            }
                            if (r3 == 4) {
                                bookWordsDto = (BookWordsDto) this.f106980l;
                                wordStatisticsDialog2 = (WordStatisticsDialog) this.f106982n;
                                ResultKt.m150695b(obj);
                                this.f106982n = wordStatisticsDialog2;
                                this.f106980l = null;
                                this.f106981m = 5;
                                if (wordStatisticsDialog2.m100936J0(bookWordsDto, this) == objF) {
                                    return objF;
                                }
                                wordStatisticsDialog3 = wordStatisticsDialog2;
                            } else {
                                if (r3 != 5) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                wordStatisticsDialog3 = (WordStatisticsDialog) this.f106982n;
                                ResultKt.m150695b(obj);
                            }
                        }
                        ProgressBar progress3 = wordStatisticsDialog3.m100958v0().f106837m;
                        Intrinsics.m151743i(progress3, "progress");
                        ViewExtensionsKt.m108795p(progress3);
                        ConstraintLayout filter = wordStatisticsDialog3.m100958v0().f106827c;
                        Intrinsics.m151743i(filter, "filter");
                        ViewExtensionsKt.m108797r(filter);
                        wordStatisticsDialog3.m100930D0();
                        return Unit.f175455a;
                    }
                    ResultKt.m150695b(obj);
                    CoroutineScope coroutineScope5 = (CoroutineScope) this.f106982n;
                    WordStatisticsDialog wordStatisticsDialog5 = WordStatisticsDialog.this;
                    Result.Companion companion = Result.INSTANCE;
                    this.f106982n = coroutineScope5;
                    this.f106980l = wordStatisticsDialog5;
                    this.f106981m = 1;
                    if (wordStatisticsDialog5.m100956r0(this) == objF) {
                        return objF;
                    }
                    coroutineScope = coroutineScope5;
                    wordStatisticsDialog4 = wordStatisticsDialog5;
                    WordsCountViewModel wordsCountViewModelM100929C1 = wordStatisticsDialog4.m100929C0();
                    BookEntity bookEntity = wordStatisticsDialog4.bookEntity;
                    if (bookEntity == null) {
                        Intrinsics.m151734B("bookEntity");
                        bookEntity = null;
                    }
                    this.f106982n = coroutineScope;
                    this.f106980l = wordStatisticsDialog4;
                    this.f106981m = 2;
                    r6 = coroutineScope;
                    if (wordsCountViewModelM100929C1.m111205l(bookEntity, this) == objF) {
                        return objF;
                    }
                    WordsCountViewModel wordsCountViewModelM100929C2 = wordStatisticsDialog4.m100929C0();
                    this.f106982n = r6;
                    this.f106980l = null;
                    this.f106981m = 3;
                    obj = wordsCountViewModelM100929C2.m111207p(this);
                    if (obj == objF) {
                        return objF;
                    }
                    r3 = r6;
                    objM150685b = Result.m150685b((BookWordsDto) obj);
                    r2 = r3;
                    wordStatisticsDialog = WordStatisticsDialog.this;
                    thM150688e = Result.m150688e(objM150685b);
                    if (thM150688e == null) {
                        bookWordsDto = (BookWordsDto) objM150685b;
                        this.f106982n = wordStatisticsDialog;
                        this.f106980l = bookWordsDto;
                        this.f106981m = 4;
                        if (wordStatisticsDialog.m100957s0(bookWordsDto, this) == objF) {
                            return objF;
                        }
                        wordStatisticsDialog2 = wordStatisticsDialog;
                        this.f106982n = wordStatisticsDialog2;
                        this.f106980l = null;
                        this.f106981m = 5;
                        if (wordStatisticsDialog2.m100936J0(bookWordsDto, this) == objF) {
                            return objF;
                        }
                        wordStatisticsDialog3 = wordStatisticsDialog2;
                        ProgressBar progress4 = wordStatisticsDialog3.m100958v0().f106837m;
                        Intrinsics.m151743i(progress4, "progress");
                        ViewExtensionsKt.m108795p(progress4);
                        ConstraintLayout filter2 = wordStatisticsDialog3.m100958v0().f106827c;
                        Intrinsics.m151743i(filter2, "filter");
                        ViewExtensionsKt.m108797r(filter2);
                        wordStatisticsDialog3.m100930D0();
                    } else if (CoroutineScopeKt.m158415i(r2)) {
                        ProgressBar progress5 = wordStatisticsDialog.m100958v0().f106837m;
                        Intrinsics.m151743i(progress5, "progress");
                        ViewExtensionsKt.m108795p(progress5);
                        if (thM150688e instanceof BookException) {
                            Context contextRequireContext3 = wordStatisticsDialog.requireContext();
                            Intrinsics.m151743i(contextRequireContext3, "requireContext(...)");
                            ContextExtensionsKt.m101034f(contextRequireContext3, ((BookException) thM150688e).getErrorMessage(), 0, 2, null);
                        } else {
                            LoggerKt.m108356c(thM150688e, null, 2, null);
                        }
                    }
                    return Unit.f175455a;
                } catch (Throwable th) {
                    th = th;
                    r3 = r6;
                    Result.Companion companion2 = Result.INSTANCE;
                    objM150685b = Result.m150685b(ResultKt.m150694a(th));
                    r2 = r3;
                }
            } catch (Throwable th2) {
                th = th2;
                Result.Companion companion3 = Result.INSTANCE;
                objM150685b = Result.m150685b(ResultKt.m150694a(th));
                r2 = r3;
            }
        }
    }

    public WordStatisticsDialog() {
        super(R.layout.f106786c);
        final Function0 function0 = null;
        this.wordsCountViewModel = FragmentViewModelLazyKt.m31182c(this, Reflection.m151767b(WordsCountViewModel.class), new Function0<ViewModelStore>() { // from class: com.kursx.smartbook.chapters.statistics.word.WordStatisticsDialog$special$$inlined$activityViewModels$default$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStore invoke() {
                ViewModelStore viewModelStore = this.requireActivity().getViewModelStore();
                Intrinsics.m151743i(viewModelStore, "requireActivity().viewModelStore");
                return viewModelStore;
            }
        }, new Function0<CreationExtras>() { // from class: com.kursx.smartbook.chapters.statistics.word.WordStatisticsDialog$special$$inlined$activityViewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final CreationExtras invoke() {
                CreationExtras creationExtras;
                Function0 function1 = function0;
                if (function1 != null && (creationExtras = (CreationExtras) function1.invoke()) != null) {
                    return creationExtras;
                }
                CreationExtras defaultViewModelCreationExtras = this.requireActivity().getDefaultViewModelCreationExtras();
                Intrinsics.m151743i(defaultViewModelCreationExtras, "requireActivity().defaultViewModelCreationExtras");
                return defaultViewModelCreationExtras;
            }
        }, new Function0<ViewModelProvider.Factory>() { // from class: com.kursx.smartbook.chapters.statistics.word.WordStatisticsDialog$special$$inlined$activityViewModels$default$3
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                ViewModelProvider.Factory defaultViewModelProviderFactory = this.requireActivity().getDefaultViewModelProviderFactory();
                Intrinsics.m151743i(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
                return defaultViewModelProviderFactory;
            }
        });
        this.binding = FragmentViewBindings.m42712e(this, new Function1<WordStatisticsDialog, DialogWordStatisticsBinding>() { // from class: com.kursx.smartbook.chapters.statistics.word.WordStatisticsDialog$special$$inlined$viewBindingFragment$default$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final ViewBinding invoke(Fragment fragment) {
                Intrinsics.m151744j(fragment, "fragment");
                return DialogWordStatisticsBinding.m100866a(fragment.requireView());
            }
        }, UtilsKt.m42738a());
        this.items = CollectionsKt.m151042n();
        this.knownWords = new HashSet();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: C0 */
    public final WordsCountViewModel m100929C0() {
        return (WordsCountViewModel) this.wordsCountViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: D0 */
    public final Job m100930D0() {
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.m151743i(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        return BuildersKt__Builders_commonKt.m158294d(LifecycleOwnerKt.m31350a(viewLifecycleOwner), null, null, new WordStatisticsDialog$initAdapter$1(this, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:30:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:36:0x00be  */
    /* JADX WARN: Code duplicated, block: B:50:0x0110  */
    /* JADX WARN: Code duplicated, block: B:60:0x0154  */
    /* JADX INFO: renamed from: E0 */
    public static final void m100931E0(WordStatisticsDialog wordStatisticsDialog, CompoundButton compoundButton, boolean z2) {
        boolean zAfter;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        String subscriptionEnd;
        String email;
        wordStatisticsDialog.m100930D0();
        if (z2) {
            return;
        }
        PurchasesChecker purchasesCheckerM100962d = wordStatisticsDialog.m100962d();
        Profile profile = purchasesCheckerM100962d.getProfile();
        UserDto userDto = (UserDto) profile.getUser().getValue();
        if (userDto == null || (subscriptionEnd = userDto.getSubscriptionEnd()) == null) {
            zAfter = false;
        } else {
            try {
                zAfter = DateTime.f117260a.m108210k(subscriptionEnd).after(new Date());
            } catch (NumberFormatException e3) {
                UserDto userDto2 = (UserDto) profile.getUser().getValue();
                if (userDto2 == null || (email = userDto2.getEmail()) == null) {
                    email = "email";
                }
                LoggerKt.m108355b(e3, email);
                zAfter = false;
            }
        }
        if (zAfter) {
            z3 = true;
        } else {
            final Product product = Product.SUBSCRIPTION;
            final EncrDataImpl encrDataImplMo108403b = purchasesCheckerM100962d.mo108403b();
            if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.chapters.statistics.word.WordStatisticsDialog$onViewCreated$lambda$0$$inlined$isPremium$1
                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Boolean invoke(PurchasesChecker purchasesChecker) {
                    Intrinsics.m151744j(purchasesChecker, "<this>");
                    return Boolean.valueOf(encrDataImplMo108403b.getPreferences().m119168p(product.mo108387e(), false));
                }
            }.invoke(purchasesCheckerM100962d)).booleanValue()) {
                z3 = true;
            } else {
                final Product product2 = Product.HALF_YEAR_SUBSCRIPTION;
                final EncrDataImpl encrDataImplMo108403b2 = purchasesCheckerM100962d.mo108403b();
                if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.chapters.statistics.word.WordStatisticsDialog$onViewCreated$lambda$0$$inlined$isPremium$2
                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Boolean invoke(PurchasesChecker purchasesChecker) {
                        Intrinsics.m151744j(purchasesChecker, "<this>");
                        return Boolean.valueOf(encrDataImplMo108403b2.getPreferences().m119168p(product2.mo108387e(), false));
                    }
                }.invoke(purchasesCheckerM100962d)).booleanValue()) {
                    z3 = true;
                } else {
                    final Product product3 = Product.YEAR_SUBSCRIPTION;
                    final EncrDataImpl encrDataImplMo108403b3 = purchasesCheckerM100962d.mo108403b();
                    if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.chapters.statistics.word.WordStatisticsDialog$onViewCreated$lambda$0$$inlined$isPremium$3
                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Boolean invoke(PurchasesChecker purchasesChecker) {
                            Intrinsics.m151744j(purchasesChecker, "<this>");
                            return Boolean.valueOf(encrDataImplMo108403b3.getPreferences().m119168p(product3.mo108387e(), false));
                        }
                    }.invoke(purchasesCheckerM100962d)).booleanValue()) {
                        z3 = true;
                    } else {
                        final Product product4 = Product.YEAR_SUBSCRIPTION_1;
                        final EncrDataImpl encrDataImplMo108403b4 = purchasesCheckerM100962d.mo108403b();
                        if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.chapters.statistics.word.WordStatisticsDialog$onViewCreated$lambda$0$$inlined$isPremium$4
                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Boolean invoke(PurchasesChecker purchasesChecker) {
                                Intrinsics.m151744j(purchasesChecker, "<this>");
                                return Boolean.valueOf(encrDataImplMo108403b4.getPreferences().m119168p(product4.mo108387e(), false));
                            }
                        }.invoke(purchasesCheckerM100962d)).booleanValue()) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                    }
                }
            }
        }
        if (!z3) {
            final Product product5 = Product.PREMIUM;
            Product product6 = Product.OFFLINE;
            if (product5 == product6 && purchasesCheckerM100962d.mo108407f().m108431m()) {
                z5 = true;
            } else {
                final EncrDataImpl encrDataImplMo108403b5 = purchasesCheckerM100962d.mo108403b();
                if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.chapters.statistics.word.WordStatisticsDialog$onViewCreated$lambda$0$$inlined$isPremium$5
                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Boolean invoke(PurchasesChecker purchasesChecker) {
                        Intrinsics.m151744j(purchasesChecker, "<this>");
                        return Boolean.valueOf(encrDataImplMo108403b5.getPreferences().m119168p(product5.mo108387e(), false));
                    }
                }.invoke(purchasesCheckerM100962d)).booleanValue() || ((Boolean) purchasesCheckerM100962d.mo108403b().m108259n(product5).invoke(purchasesCheckerM100962d)).booleanValue()) {
                    z5 = true;
                } else {
                    final Profile profile2 = purchasesCheckerM100962d.getProfile();
                    if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.chapters.statistics.word.WordStatisticsDialog$onViewCreated$lambda$0$$inlined$isPremium$6
                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Boolean invoke(PurchasesChecker purchasesChecker) {
                            String purchases;
                            List listO0;
                            Intrinsics.m151744j(purchasesChecker, "<this>");
                            UserDto userDto3 = (UserDto) profile2.getUser().getValue();
                            return Boolean.valueOf((userDto3 == null || (purchases = userDto3.getPurchases()) == null || (listO0 = StringsKt.m157995O0(purchases, new String[]{StringUtils.COMMA}, false, 0, 6, null)) == null) ? false : listO0.contains(product5.mo108386d()));
                        }
                    }.invoke(purchasesCheckerM100962d)).booleanValue()) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                }
            }
            if (!z5) {
                final Product product7 = Product.REWORD_PREMIUM;
                if (product7 == product6 && purchasesCheckerM100962d.mo108407f().m108431m()) {
                    z6 = true;
                } else {
                    final EncrDataImpl encrDataImplMo108403b6 = purchasesCheckerM100962d.mo108403b();
                    if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.chapters.statistics.word.WordStatisticsDialog$onViewCreated$lambda$0$$inlined$isPremium$7
                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Boolean invoke(PurchasesChecker purchasesChecker) {
                            Intrinsics.m151744j(purchasesChecker, "<this>");
                            return Boolean.valueOf(encrDataImplMo108403b6.getPreferences().m119168p(product7.mo108387e(), false));
                        }
                    }.invoke(purchasesCheckerM100962d)).booleanValue() || ((Boolean) purchasesCheckerM100962d.mo108403b().m108259n(product7).invoke(purchasesCheckerM100962d)).booleanValue()) {
                        z6 = true;
                    } else {
                        final Profile profile3 = purchasesCheckerM100962d.getProfile();
                        if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.chapters.statistics.word.WordStatisticsDialog$onViewCreated$lambda$0$$inlined$isPremium$8
                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Boolean invoke(PurchasesChecker purchasesChecker) {
                                String purchases;
                                List listO0;
                                Intrinsics.m151744j(purchasesChecker, "<this>");
                                UserDto userDto3 = (UserDto) profile3.getUser().getValue();
                                return Boolean.valueOf((userDto3 == null || (purchases = userDto3.getPurchases()) == null || (listO0 = StringsKt.m157995O0(purchases, new String[]{StringUtils.COMMA}, false, 0, 6, null)) == null) ? false : listO0.contains(product7.mo108386d()));
                            }
                        }.invoke(purchasesCheckerM100962d)).booleanValue()) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                    }
                }
                z4 = z6;
            }
        }
        if (z4) {
            return;
        }
        PurchasesChecker purchasesCheckerM100962d2 = wordStatisticsDialog.m100962d();
        final Product product8 = Product.WORDS_STATISTICS;
        final EncrDataImpl encrDataImplMo108403b7 = purchasesCheckerM100962d2.mo108403b();
        if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.chapters.statistics.word.WordStatisticsDialog$onViewCreated$lambda$0$$inlined$isPurchased$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(PurchasesChecker purchasesChecker) {
                Intrinsics.m151744j(purchasesChecker, "<this>");
                return Boolean.valueOf(encrDataImplMo108403b7.getPreferences().m119168p(product8.mo108387e(), false));
            }
        }.invoke(purchasesCheckerM100962d2)).booleanValue()) {
            return;
        }
        BuildersKt__Builders_commonKt.m158294d(LifecycleOwnerKt.m31350a(wordStatisticsDialog), null, null, new WordStatisticsDialog$onViewCreated$1$1(wordStatisticsDialog, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: F0 */
    public static final void m100932F0(WordStatisticsDialog wordStatisticsDialog, View view) {
        wordStatisticsDialog.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: G0 */
    public static final void m100933G0(WordStatisticsDialog wordStatisticsDialog, View view) {
        Router.DefaultImpls.m108935d(wordStatisticsDialog.m100959A0(), new Router.BottomSheet.ColorPicker("LEARNT"), null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: H0 */
    public static final void m100934H0(WordStatisticsDialog wordStatisticsDialog, CompoundButton compoundButton, boolean z2) {
        wordStatisticsDialog.m100967y0().mo101293e(z2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: I0 */
    public static final void m100935I0(WordStatisticsDialog wordStatisticsDialog, String str, Bundle bundle) {
        Intrinsics.m151744j(str, "<unused var>");
        Intrinsics.m151744j(bundle, "bundle");
        if (bundle.containsKey("COLOR")) {
            int i3 = bundle.getInt("COLOR");
            ColorPreferences colorPreferencesM100965w0 = wordStatisticsDialog.m100965w0();
            Context contextRequireContext = wordStatisticsDialog.requireContext();
            Intrinsics.m151743i(contextRequireContext, "requireContext(...)");
            colorPreferencesM100965w0.m101012d(ContextExtensionsKt.m101029a(contextRequireContext), i3);
            CardView cardView = wordStatisticsDialog.m100958v0().f106830f;
            ColorPreferences colorPreferencesM100965w1 = wordStatisticsDialog.m100965w0();
            Context contextRequireContext2 = wordStatisticsDialog.requireContext();
            Intrinsics.m151743i(contextRequireContext2, "requireContext(...)");
            cardView.setCardBackgroundColor(colorPreferencesM100965w1.m101011c(ContextExtensionsKt.m101029a(contextRequireContext2)));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: J0 */
    public final Object m100936J0(BookWordsDto bookWordsDto, Continuation continuation) {
        Object objM158288g = BuildersKt.m158288g(Dispatchers.m158453a(), new WordStatisticsDialog$prepareRecyclerData$2(this, bookWordsDto, null), continuation);
        return objM158288g == IntrinsicsKt.m151432f() ? objM158288g : Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: K0 */
    public final Object m100937K0(Continuation continuation) {
        Object objM158288g = BuildersKt.m158288g(Dispatchers.m158455c(), new WordStatisticsDialog$refreshLearntWordsCount$2(this, null), continuation);
        return objM158288g == IntrinsicsKt.m151432f() ? objM158288g : Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r0 */
    public final Object m100956r0(Continuation continuation) {
        Object objM158288g = BuildersKt.m158288g(Dispatchers.m158454b(), new WordStatisticsDialog$configureBook$2(this, null), continuation);
        return objM158288g == IntrinsicsKt.m151432f() ? objM158288g : Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s0 */
    public final Object m100957s0(BookWordsDto bookWordsDto, Continuation continuation) {
        Object objM158288g = BuildersKt.m158288g(Dispatchers.m158455c(), new WordStatisticsDialog$configureWordStatistics$2(this, bookWordsDto, null), continuation);
        return objM158288g == IntrinsicsKt.m151432f() ? objM158288g : Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: v0 */
    public final DialogWordStatisticsBinding m100958v0() {
        return (DialogWordStatisticsBinding) this.binding.getValue(this, f106948y[0]);
    }

    /* JADX INFO: renamed from: A0 */
    public final Router m100959A0() {
        Router router = this.router;
        if (router != null) {
            return router;
        }
        Intrinsics.m151734B("router");
        return null;
    }

    /* JADX INFO: renamed from: B0 */
    public final Provider m100960B0() {
        Provider provider = this.wordCardManagerButtonController;
        if (provider != null) {
            return provider;
        }
        Intrinsics.m151734B("wordCardManagerButtonController");
        return null;
    }

    /* JADX INFO: renamed from: L0 */
    public final void m100961L0(WordStatisticAdapter wordStatisticAdapter) {
        Intrinsics.m151744j(wordStatisticAdapter, "<set-?>");
        this.adapter = wordStatisticAdapter;
    }

    /* JADX INFO: renamed from: d */
    public final PurchasesChecker m100962d() {
        PurchasesChecker purchasesChecker = this.purchasesChecker;
        if (purchasesChecker != null) {
            return purchasesChecker;
        }
        Intrinsics.m151734B("purchasesChecker");
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.m151744j(view, "view");
        m100958v0().f106839o.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.kursx.smartbook.chapters.statistics.word.c
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z2) {
                WordStatisticsDialog.m100931E0(this.f107043a, compoundButton, z2);
            }
        });
        m100958v0().f106826b.setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.chapters.statistics.word.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                WordStatisticsDialog.m100932F0(this.f107044b, view2);
            }
        });
        RecyclerView recyclerView = m100958v0().f106838n;
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(requireContext());
        linearLayoutManager.setOrientation(1);
        recyclerView.setLayoutManager(linearLayoutManager);
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.m151743i(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        BuildersKt__Builders_commonKt.m158294d(LifecycleOwnerKt.m31350a(viewLifecycleOwner), null, null, new C145254(null), 3, null);
        CardView cardView = m100958v0().f106830f;
        ColorPreferences colorPreferencesM100965w0 = m100965w0();
        Context contextRequireContext = requireContext();
        Intrinsics.m151743i(contextRequireContext, "requireContext(...)");
        cardView.setCardBackgroundColor(colorPreferencesM100965w0.m101011c(ContextExtensionsKt.m101029a(contextRequireContext)));
        m100958v0().f106831g.setChecked(m100963t0().m108126i());
        m100958v0().f106830f.setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.chapters.statistics.word.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                WordStatisticsDialog.m100933G0(this.f107045b, view2);
            }
        });
        m100958v0().f106831g.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.kursx.smartbook.chapters.statistics.word.f
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z2) {
                WordStatisticsDialog.m100934H0(this.f107046a, compoundButton, z2);
            }
        });
        requireActivity().getSupportFragmentManager().m30965I1("COLOR", requireActivity(), new FragmentResultListener() { // from class: com.kursx.smartbook.chapters.statistics.word.g
            @Override // androidx.fragment.app.FragmentResultListener
            /* JADX INFO: renamed from: a */
            public final void mo31049a(String str, Bundle bundle) {
                WordStatisticsDialog.m100935I0(this.f107047a, str, bundle);
            }
        });
    }

    /* JADX INFO: renamed from: t0 */
    public final ABTesting m100963t0() {
        ABTesting aBTesting = this.abTesting;
        if (aBTesting != null) {
            return aBTesting;
        }
        Intrinsics.m151734B("abTesting");
        return null;
    }

    /* JADX INFO: renamed from: u0 */
    public final WordStatisticAdapter m100964u0() {
        WordStatisticAdapter wordStatisticAdapter = this.adapter;
        if (wordStatisticAdapter != null) {
            return wordStatisticAdapter;
        }
        Intrinsics.m151734B("adapter");
        return null;
    }

    /* JADX INFO: renamed from: w0 */
    public final ColorPreferences m100965w0() {
        ColorPreferences colorPreferences = this.colorPreferences;
        if (colorPreferences != null) {
            return colorPreferences;
        }
        Intrinsics.m151734B("colorPreferences");
        return null;
    }

    /* JADX INFO: renamed from: x0 */
    public final DatabaseHelper m100966x0() {
        DatabaseHelper databaseHelper = this.dbHelper;
        if (databaseHelper != null) {
            return databaseHelper;
        }
        Intrinsics.m151734B("dbHelper");
        return null;
    }

    /* JADX INFO: renamed from: y0 */
    public final KnownWordsRepository m100967y0() {
        KnownWordsRepository knownWordsRepository = this.knownWordsRepository;
        if (knownWordsRepository != null) {
            return knownWordsRepository;
        }
        Intrinsics.m151734B("knownWordsRepository");
        return null;
    }

    /* JADX INFO: renamed from: z0 */
    public final Preferences m100968z0() {
        Preferences preferences = this.prefs;
        if (preferences != null) {
            return preferences;
        }
        Intrinsics.m151734B("prefs");
        return null;
    }
}
