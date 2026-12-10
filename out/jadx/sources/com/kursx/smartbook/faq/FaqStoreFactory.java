package com.kursx.smartbook.faq;

import androidx.compose.runtime.internal.StabilityInferred;
import com.arkivanov.mvikotlin.core.store.Reducer;
import com.arkivanov.mvikotlin.core.store.StoreFactory;
import com.kursx.smartbook.common.Analytics;
import com.kursx.smartbook.common.CommonRouter;
import com.kursx.smartbook.common.InstalledFrom;
import com.kursx.smartbook.common.QuestionLinks;
import com.kursx.smartbook.common.RegionManager;
import com.kursx.smartbook.common.RemoteConfig;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.strings.LanguageString;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.koin.core.Koin;
import org.koin.core.component.KoinComponent;
import org.koin.core.component.KoinScopeComponent;
import org.koin.core.qualifier.Qualifier;
import org.koin.p423mp.KoinPlatformTools;

/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR\u001b\u0010\u0010\u001a\u00020\u000b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001b\u0010\u0014\u001a\u00020\u00118FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\r\u001a\u0004\b\u0012\u0010\u0013R\u001b\u0010\u0019\u001a\u00020\u00158FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\r\u001a\u0004\b\u0017\u0010\u0018R\u001b\u0010\u001d\u001a\u00020\u001a8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\r\u001a\u0004\b\u0016\u0010\u001cR\u001b\u0010!\u001a\u00020\u001e8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\r\u001a\u0004\b\u001f\u0010 R\u001b\u0010&\u001a\u00020\"8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b#\u0010\r\u001a\u0004\b$\u0010%R\u001b\u0010)\u001a\u00020'8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010\r\u001a\u0004\b\u001b\u0010(R\u001b\u0010-\u001a\u00020*8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b+\u0010\r\u001a\u0004\b#\u0010,R\u0016\u00101\u001a\u00020.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R \u00107\u001a\u000e\u0012\u0004\u0012\u000203\u0012\u0004\u0012\u000204028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106¨\u00068"}, m150671d2 = {"Lcom/kursx/smartbook/faq/FaqStoreFactory;", "Lorg/koin/core/component/KoinComponent;", "Lcom/arkivanov/mvikotlin/core/store/StoreFactory;", "storeFactory", "<init>", "(Lcom/arkivanov/mvikotlin/core/store/StoreFactory;)V", "Lcom/kursx/smartbook/faq/FaqStore;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Lcom/kursx/smartbook/faq/FaqStore;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/arkivanov/mvikotlin/core/store/StoreFactory;", "Lcom/kursx/smartbook/prefs/Preferences;", "c", "Lkotlin/Lazy;", "h", "()Lcom/kursx/smartbook/prefs/Preferences;", "preferences", "Lcom/kursx/smartbook/strings/LanguageString;", "getLanguageString", "()Lcom/kursx/smartbook/strings/LanguageString;", "languageString", "Lcom/kursx/smartbook/common/RegionManager;", "f", "getRegionManager", "()Lcom/kursx/smartbook/common/RegionManager;", "regionManager", "Lcom/kursx/smartbook/common/CommonRouter;", "g", "()Lcom/kursx/smartbook/common/CommonRouter;", "commonRouter", "Lcom/kursx/smartbook/common/RemoteConfig;", "j", "()Lcom/kursx/smartbook/common/RemoteConfig;", "remoteConfig", "Lcom/kursx/smartbook/common/Analytics;", "i", "e", "()Lcom/kursx/smartbook/common/Analytics;", "analytics", "Lcom/kursx/smartbook/common/InstalledFrom;", "()Lcom/kursx/smartbook/common/InstalledFrom;", "installedFrom", "Lcom/kursx/smartbook/common/QuestionLinks;", CampaignEx.JSON_KEY_AD_K, "()Lcom/kursx/smartbook/common/QuestionLinks;", "questionLinks", "", "l", "I", "lastPage", "Lcom/arkivanov/mvikotlin/core/store/Reducer;", "Lcom/kursx/smartbook/faq/FaqStore$State;", "Lcom/kursx/smartbook/faq/FaqStore$Message;", "m", "Lcom/arkivanov/mvikotlin/core/store/Reducer;", "reducer", "faq_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class FaqStoreFactory implements KoinComponent {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final StoreFactory storeFactory;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Lazy preferences;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Lazy languageString;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final Lazy regionManager;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final Lazy commonRouter;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final Lazy remoteConfig;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final Lazy analytics;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final Lazy installedFrom;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final Lazy questionLinks;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private int lastPage;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final Reducer reducer;

    /* JADX WARN: Multi-variable type inference failed */
    public FaqStoreFactory(StoreFactory storeFactory) {
        Intrinsics.m151744j(storeFactory, "storeFactory");
        this.storeFactory = storeFactory;
        KoinPlatformTools koinPlatformTools = KoinPlatformTools.f187486a;
        LazyThreadSafetyMode lazyThreadSafetyModeM165216b = koinPlatformTools.m165216b();
        final Qualifier qualifier = null;
        final Object[] objArr = 0 == true ? 1 : 0;
        this.preferences = LazyKt.m150665a(lazyThreadSafetyModeM165216b, new Function0<Preferences>() { // from class: com.kursx.smartbook.faq.FaqStoreFactory$special$$inlined$inject$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KoinComponent koinComponent = this;
                return (koinComponent instanceof KoinScopeComponent ? ((KoinScopeComponent) koinComponent).getScope() : koinComponent.mo101244m().getScopeRegistry().getRootScope()).m165188e(Reflection.m151767b(Preferences.class), qualifier, objArr);
            }
        });
        LazyThreadSafetyMode lazyThreadSafetyModeM165216b2 = koinPlatformTools.m165216b();
        final Object[] objArr2 = 0 == true ? 1 : 0;
        final Object[] objArr3 = 0 == true ? 1 : 0;
        this.languageString = LazyKt.m150665a(lazyThreadSafetyModeM165216b2, new Function0<LanguageString>() { // from class: com.kursx.smartbook.faq.FaqStoreFactory$special$$inlined$inject$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KoinComponent koinComponent = this;
                return (koinComponent instanceof KoinScopeComponent ? ((KoinScopeComponent) koinComponent).getScope() : koinComponent.mo101244m().getScopeRegistry().getRootScope()).m165188e(Reflection.m151767b(LanguageString.class), objArr2, objArr3);
            }
        });
        LazyThreadSafetyMode lazyThreadSafetyModeM165216b3 = koinPlatformTools.m165216b();
        final Object[] objArr4 = 0 == true ? 1 : 0;
        final Object[] objArr5 = 0 == true ? 1 : 0;
        this.regionManager = LazyKt.m150665a(lazyThreadSafetyModeM165216b3, new Function0<RegionManager>() { // from class: com.kursx.smartbook.faq.FaqStoreFactory$special$$inlined$inject$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KoinComponent koinComponent = this;
                return (koinComponent instanceof KoinScopeComponent ? ((KoinScopeComponent) koinComponent).getScope() : koinComponent.mo101244m().getScopeRegistry().getRootScope()).m165188e(Reflection.m151767b(RegionManager.class), objArr4, objArr5);
            }
        });
        LazyThreadSafetyMode lazyThreadSafetyModeM165216b4 = koinPlatformTools.m165216b();
        final Object[] objArr6 = 0 == true ? 1 : 0;
        final Object[] objArr7 = 0 == true ? 1 : 0;
        this.commonRouter = LazyKt.m150665a(lazyThreadSafetyModeM165216b4, new Function0<CommonRouter>() { // from class: com.kursx.smartbook.faq.FaqStoreFactory$special$$inlined$inject$default$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KoinComponent koinComponent = this;
                return (koinComponent instanceof KoinScopeComponent ? ((KoinScopeComponent) koinComponent).getScope() : koinComponent.mo101244m().getScopeRegistry().getRootScope()).m165188e(Reflection.m151767b(CommonRouter.class), objArr6, objArr7);
            }
        });
        LazyThreadSafetyMode lazyThreadSafetyModeM165216b5 = koinPlatformTools.m165216b();
        final Object[] objArr8 = 0 == true ? 1 : 0;
        final Object[] objArr9 = 0 == true ? 1 : 0;
        this.remoteConfig = LazyKt.m150665a(lazyThreadSafetyModeM165216b5, new Function0<RemoteConfig>() { // from class: com.kursx.smartbook.faq.FaqStoreFactory$special$$inlined$inject$default$5
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KoinComponent koinComponent = this;
                return (koinComponent instanceof KoinScopeComponent ? ((KoinScopeComponent) koinComponent).getScope() : koinComponent.mo101244m().getScopeRegistry().getRootScope()).m165188e(Reflection.m151767b(RemoteConfig.class), objArr8, objArr9);
            }
        });
        LazyThreadSafetyMode lazyThreadSafetyModeM165216b6 = koinPlatformTools.m165216b();
        final Object[] objArr10 = 0 == true ? 1 : 0;
        final Object[] objArr11 = 0 == true ? 1 : 0;
        this.analytics = LazyKt.m150665a(lazyThreadSafetyModeM165216b6, new Function0<Analytics>() { // from class: com.kursx.smartbook.faq.FaqStoreFactory$special$$inlined$inject$default$6
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KoinComponent koinComponent = this;
                return (koinComponent instanceof KoinScopeComponent ? ((KoinScopeComponent) koinComponent).getScope() : koinComponent.mo101244m().getScopeRegistry().getRootScope()).m165188e(Reflection.m151767b(Analytics.class), objArr10, objArr11);
            }
        });
        LazyThreadSafetyMode lazyThreadSafetyModeM165216b7 = koinPlatformTools.m165216b();
        final Object[] objArr12 = 0 == true ? 1 : 0;
        final Object[] objArr13 = 0 == true ? 1 : 0;
        this.installedFrom = LazyKt.m150665a(lazyThreadSafetyModeM165216b7, new Function0<InstalledFrom>() { // from class: com.kursx.smartbook.faq.FaqStoreFactory$special$$inlined$inject$default$7
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KoinComponent koinComponent = this;
                return (koinComponent instanceof KoinScopeComponent ? ((KoinScopeComponent) koinComponent).getScope() : koinComponent.mo101244m().getScopeRegistry().getRootScope()).m165188e(Reflection.m151767b(InstalledFrom.class), objArr12, objArr13);
            }
        });
        LazyThreadSafetyMode lazyThreadSafetyModeM165216b8 = koinPlatformTools.m165216b();
        final Object[] objArr14 = 0 == true ? 1 : 0;
        final Object[] objArr15 = 0 == true ? 1 : 0;
        this.questionLinks = LazyKt.m150665a(lazyThreadSafetyModeM165216b8, new Function0<QuestionLinks>() { // from class: com.kursx.smartbook.faq.FaqStoreFactory$special$$inlined$inject$default$8
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KoinComponent koinComponent = this;
                return (koinComponent instanceof KoinScopeComponent ? ((KoinScopeComponent) koinComponent).getScope() : koinComponent.mo101244m().getScopeRegistry().getRootScope()).m165188e(Reflection.m151767b(QuestionLinks.class), objArr14, objArr15);
            }
        });
        this.lastPage = 1;
        this.reducer = new Reducer() { // from class: com.kursx.smartbook.faq.o
            @Override // com.arkivanov.mvikotlin.core.store.Reducer
            /* JADX INFO: renamed from: a */
            public final Object mo55244a(Object obj, Object obj2) {
                return FaqStoreFactory.m102851k((FaqStore.State) obj, (FaqStore.Message) obj2);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public static final FaqStore.State m102851k(FaqStore.State Reducer, FaqStore.Message message) {
        Intrinsics.m151744j(Reducer, "$this$Reducer");
        Intrinsics.m151744j(message, "message");
        if (message instanceof FaqStore.Message.ShowAbout) {
            return FaqStore.State.About.f109454a;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: d */
    public final FaqStore m102852d() {
        return new FaqStoreFactory$create$1(this);
    }

    /* JADX INFO: renamed from: e */
    public final Analytics m102853e() {
        return (Analytics) this.analytics.getValue();
    }

    /* JADX INFO: renamed from: f */
    public final CommonRouter m102854f() {
        return (CommonRouter) this.commonRouter.getValue();
    }

    /* JADX INFO: renamed from: g */
    public final InstalledFrom m102855g() {
        return (InstalledFrom) this.installedFrom.getValue();
    }

    /* JADX INFO: renamed from: h */
    public final Preferences m102856h() {
        return (Preferences) this.preferences.getValue();
    }

    /* JADX INFO: renamed from: i */
    public final QuestionLinks m102857i() {
        return (QuestionLinks) this.questionLinks.getValue();
    }

    /* JADX INFO: renamed from: j */
    public final RemoteConfig m102858j() {
        return (RemoteConfig) this.remoteConfig.getValue();
    }

    @Override // org.koin.core.component.KoinComponent
    /* JADX INFO: renamed from: m */
    public Koin mo101244m() {
        return KoinComponent.DefaultImpls.m164996a(this);
    }
}
