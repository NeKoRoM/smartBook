package com.kursx.smartbook.trial;

import androidx.compose.runtime.internal.StabilityInferred;
import com.arkivanov.mvikotlin.core.store.Reducer;
import com.arkivanov.mvikotlin.core.store.StoreFactory;
import com.kursx.smartbook.common.Analytics;
import com.kursx.smartbook.common.CommonRouter;
import com.kursx.smartbook.common.RegionManager;
import com.kursx.smartbook.common.RemoteConfig;
import com.kursx.smartbook.entities.ActivateTrialUseCase;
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

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR\u001b\u0010\u0010\u001a\u00020\u000b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001b\u0010\u0014\u001a\u00020\u00118FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\r\u001a\u0004\b\u0012\u0010\u0013R\u001b\u0010\u0019\u001a\u00020\u00158FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\r\u001a\u0004\b\u0017\u0010\u0018R\u001b\u0010\u001d\u001a\u00020\u001a8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\r\u001a\u0004\b\u001b\u0010\u001cR\u001b\u0010!\u001a\u00020\u001e8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\r\u001a\u0004\b\u001f\u0010 R\u001b\u0010%\u001a\u00020\"8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b#\u0010\r\u001a\u0004\b#\u0010$R\u001b\u0010)\u001a\u00020&8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b'\u0010\r\u001a\u0004\b\u0016\u0010(R\u0016\u0010-\u001a\u00020*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R \u00103\u001a\u000e\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u0002000.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102¨\u00064"}, m150671d2 = {"Lcom/kursx/smartbook/trial/TrialStoreFactory;", "Lorg/koin/core/component/KoinComponent;", "Lcom/arkivanov/mvikotlin/core/store/StoreFactory;", "storeFactory", "<init>", "(Lcom/arkivanov/mvikotlin/core/store/StoreFactory;)V", "Lcom/kursx/smartbook/trial/TrialStore;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Lcom/kursx/smartbook/trial/TrialStore;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/arkivanov/mvikotlin/core/store/StoreFactory;", "Lcom/kursx/smartbook/prefs/Preferences;", "c", "Lkotlin/Lazy;", "h", "()Lcom/kursx/smartbook/prefs/Preferences;", "preferences", "Lcom/kursx/smartbook/strings/LanguageString;", "getLanguageString", "()Lcom/kursx/smartbook/strings/LanguageString;", "languageString", "Lcom/kursx/smartbook/common/RegionManager;", "f", "getRegionManager", "()Lcom/kursx/smartbook/common/RegionManager;", "regionManager", "Lcom/kursx/smartbook/common/CommonRouter;", "g", "()Lcom/kursx/smartbook/common/CommonRouter;", "commonRouter", "Lcom/kursx/smartbook/entities/ActivateTrialUseCase;", "e", "()Lcom/kursx/smartbook/entities/ActivateTrialUseCase;", "activateTrialUseCase", "Lcom/kursx/smartbook/common/RemoteConfig;", "i", "()Lcom/kursx/smartbook/common/RemoteConfig;", "remoteConfig", "Lcom/kursx/smartbook/common/Analytics;", "j", "()Lcom/kursx/smartbook/common/Analytics;", "analytics", "", CampaignEx.JSON_KEY_AD_K, "I", "lastPage", "Lcom/arkivanov/mvikotlin/core/store/Reducer;", "Lcom/kursx/smartbook/trial/TrialStore$State;", "Lcom/kursx/smartbook/trial/TrialStore$Message;", "l", "Lcom/arkivanov/mvikotlin/core/store/Reducer;", "reducer", "trial_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class TrialStoreFactory implements KoinComponent {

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
    private final Lazy activateTrialUseCase;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final Lazy remoteConfig;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final Lazy analytics;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private int lastPage;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final Reducer reducer;

    /* JADX WARN: Multi-variable type inference failed */
    public TrialStoreFactory(StoreFactory storeFactory) {
        Intrinsics.m151744j(storeFactory, "storeFactory");
        this.storeFactory = storeFactory;
        KoinPlatformTools koinPlatformTools = KoinPlatformTools.f187486a;
        LazyThreadSafetyMode lazyThreadSafetyModeM165216b = koinPlatformTools.m165216b();
        final Qualifier qualifier = null;
        final Object[] objArr = 0 == true ? 1 : 0;
        this.preferences = LazyKt.m150665a(lazyThreadSafetyModeM165216b, new Function0<Preferences>() { // from class: com.kursx.smartbook.trial.TrialStoreFactory$special$$inlined$inject$default$1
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
        this.languageString = LazyKt.m150665a(lazyThreadSafetyModeM165216b2, new Function0<LanguageString>() { // from class: com.kursx.smartbook.trial.TrialStoreFactory$special$$inlined$inject$default$2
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
        this.regionManager = LazyKt.m150665a(lazyThreadSafetyModeM165216b3, new Function0<RegionManager>() { // from class: com.kursx.smartbook.trial.TrialStoreFactory$special$$inlined$inject$default$3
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
        this.commonRouter = LazyKt.m150665a(lazyThreadSafetyModeM165216b4, new Function0<CommonRouter>() { // from class: com.kursx.smartbook.trial.TrialStoreFactory$special$$inlined$inject$default$4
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
        this.activateTrialUseCase = LazyKt.m150665a(lazyThreadSafetyModeM165216b5, new Function0<ActivateTrialUseCase>() { // from class: com.kursx.smartbook.trial.TrialStoreFactory$special$$inlined$inject$default$5
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KoinComponent koinComponent = this;
                return (koinComponent instanceof KoinScopeComponent ? ((KoinScopeComponent) koinComponent).getScope() : koinComponent.mo101244m().getScopeRegistry().getRootScope()).m165188e(Reflection.m151767b(ActivateTrialUseCase.class), objArr8, objArr9);
            }
        });
        LazyThreadSafetyMode lazyThreadSafetyModeM165216b6 = koinPlatformTools.m165216b();
        final Object[] objArr10 = 0 == true ? 1 : 0;
        final Object[] objArr11 = 0 == true ? 1 : 0;
        this.remoteConfig = LazyKt.m150665a(lazyThreadSafetyModeM165216b6, new Function0<RemoteConfig>() { // from class: com.kursx.smartbook.trial.TrialStoreFactory$special$$inlined$inject$default$6
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KoinComponent koinComponent = this;
                return (koinComponent instanceof KoinScopeComponent ? ((KoinScopeComponent) koinComponent).getScope() : koinComponent.mo101244m().getScopeRegistry().getRootScope()).m165188e(Reflection.m151767b(RemoteConfig.class), objArr10, objArr11);
            }
        });
        LazyThreadSafetyMode lazyThreadSafetyModeM165216b7 = koinPlatformTools.m165216b();
        final Object[] objArr12 = 0 == true ? 1 : 0;
        final Object[] objArr13 = 0 == true ? 1 : 0;
        this.analytics = LazyKt.m150665a(lazyThreadSafetyModeM165216b7, new Function0<Analytics>() { // from class: com.kursx.smartbook.trial.TrialStoreFactory$special$$inlined$inject$default$7
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KoinComponent koinComponent = this;
                return (koinComponent instanceof KoinScopeComponent ? ((KoinScopeComponent) koinComponent).getScope() : koinComponent.mo101244m().getScopeRegistry().getRootScope()).m165188e(Reflection.m151767b(Analytics.class), objArr12, objArr13);
            }
        });
        this.lastPage = 1;
        this.reducer = new Reducer() { // from class: com.kursx.smartbook.trial.t
            @Override // com.arkivanov.mvikotlin.core.store.Reducer
            /* JADX INFO: renamed from: a */
            public final Object mo55244a(Object obj, Object obj2) {
                return TrialStoreFactory.m110956j(this.f121171a, (TrialStore.State) obj, (TrialStore.Message) obj2);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public static final TrialStore.State m110956j(TrialStoreFactory trialStoreFactory, TrialStore.State Reducer, TrialStore.Message message) {
        Intrinsics.m151744j(Reducer, "$this$Reducer");
        Intrinsics.m151744j(message, "message");
        if (message instanceof TrialStore.Message.StartProgress) {
            return TrialStore.State.Loading.f121125a;
        }
        if (message instanceof TrialStore.Message.ShowSuccess) {
            return TrialStore.State.Activated.f121123a;
        }
        if (message instanceof TrialStore.Message.ShowError) {
            return new TrialStore.State.Initial(trialStoreFactory.m110962i().mo101052b("trial_description"));
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: d */
    public final TrialStore m110957d() {
        return new TrialStoreFactory$create$1(this);
    }

    /* JADX INFO: renamed from: e */
    public final ActivateTrialUseCase m110958e() {
        return (ActivateTrialUseCase) this.activateTrialUseCase.getValue();
    }

    /* JADX INFO: renamed from: f */
    public final Analytics m110959f() {
        return (Analytics) this.analytics.getValue();
    }

    /* JADX INFO: renamed from: g */
    public final CommonRouter m110960g() {
        return (CommonRouter) this.commonRouter.getValue();
    }

    /* JADX INFO: renamed from: h */
    public final Preferences m110961h() {
        return (Preferences) this.preferences.getValue();
    }

    /* JADX INFO: renamed from: i */
    public final RemoteConfig m110962i() {
        return (RemoteConfig) this.remoteConfig.getValue();
    }

    @Override // org.koin.core.component.KoinComponent
    /* JADX INFO: renamed from: m */
    public Koin mo101244m() {
        return KoinComponent.DefaultImpls.m164996a(this);
    }
}
