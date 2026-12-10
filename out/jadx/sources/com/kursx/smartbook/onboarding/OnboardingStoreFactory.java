package com.kursx.smartbook.onboarding;

import androidx.compose.runtime.internal.StabilityInferred;
import com.arkivanov.mvikotlin.core.store.Reducer;
import com.arkivanov.mvikotlin.core.store.StoreFactory;
import com.json.C13832nb;
import com.kursx.smartbook.common.CommonRouter;
import com.kursx.smartbook.common.Constants;
import com.kursx.smartbook.common.RegionManager;
import com.kursx.smartbook.common.RemoteConfig;
import com.kursx.smartbook.entities.CheckableItem;
import com.kursx.smartbook.p225ui.picker.language.LanguagePickerState;
import com.kursx.smartbook.prefs.AdvancedPreferences;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.prefs.SBKey;
import com.kursx.smartbook.strings.LanguageString;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.koin.core.Koin;
import org.koin.core.component.KoinComponent;
import org.koin.core.component.KoinScopeComponent;
import org.koin.core.qualifier.Qualifier;
import org.koin.p423mp.KoinPlatformTools;

/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ#\u0010\u0013\u001a\u00020\u00042\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\b2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001b\u0010\u0012\u001a\u00020\u00118FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001b\u0010!\u001a\u00020\u001d8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u001a\u001a\u0004\b\u001f\u0010 R\u001b\u0010%\u001a\u00020\"8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u001a\u001a\u0004\b#\u0010$R\u001b\u0010)\u001a\u00020&8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b'\u0010\u001a\u001a\u0004\b'\u0010(R\u001b\u0010-\u001a\u00020*8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010\u001a\u001a\u0004\b+\u0010,R\u0016\u00100\u001a\u00020.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010/R \u00105\u001a\u000e\u0012\u0004\u0012\u000202\u0012\u0004\u0012\u000203018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u00104¨\u00066"}, m150671d2 = {"Lcom/kursx/smartbook/onboarding/OnboardingStoreFactory;", "Lorg/koin/core/component/KoinComponent;", "Lcom/arkivanov/mvikotlin/core/store/StoreFactory;", "storeFactory", "", "isEInk", "<init>", "(Lcom/arkivanov/mvikotlin/core/store/StoreFactory;Z)V", "", "", C13832nb.f102296q, "()Ljava/util/List;", "Lcom/kursx/smartbook/onboarding/OnboardingStore;", "g", "()Lcom/kursx/smartbook/onboarding/OnboardingStore;", "Lcom/kursx/smartbook/entities/CheckableItem;", "languages", "Lcom/kursx/smartbook/prefs/Preferences;", "preferences", "l", "(Ljava/util/List;Lcom/kursx/smartbook/prefs/Preferences;)Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/arkivanov/mvikotlin/core/store/StoreFactory;", "c", "Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lkotlin/Lazy;", "j", "()Lcom/kursx/smartbook/prefs/Preferences;", "Lcom/kursx/smartbook/strings/LanguageString;", "f", "i", "()Lcom/kursx/smartbook/strings/LanguageString;", "languageString", "Lcom/kursx/smartbook/common/RegionManager;", CampaignEx.JSON_KEY_AD_K, "()Lcom/kursx/smartbook/common/RegionManager;", "regionManager", "Lcom/kursx/smartbook/common/CommonRouter;", "h", "()Lcom/kursx/smartbook/common/CommonRouter;", "commonRouter", "Lcom/kursx/smartbook/common/RemoteConfig;", "getRemoteConfig", "()Lcom/kursx/smartbook/common/RemoteConfig;", "remoteConfig", "", "I", "lastPage", "Lcom/arkivanov/mvikotlin/core/store/Reducer;", "Lcom/kursx/smartbook/onboarding/OnboardingStore$State;", "Lcom/kursx/smartbook/onboarding/OnboardingStore$Message;", "Lcom/arkivanov/mvikotlin/core/store/Reducer;", "reducer", "onboarding_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class OnboardingStoreFactory implements KoinComponent {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final StoreFactory storeFactory;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final boolean isEInk;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Lazy preferences;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final Lazy languageString;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final Lazy regionManager;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final Lazy commonRouter;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final Lazy remoteConfig;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private int lastPage;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final Reducer reducer;

    /* JADX WARN: Multi-variable type inference failed */
    public OnboardingStoreFactory(StoreFactory storeFactory, boolean z2) {
        Intrinsics.m151744j(storeFactory, "storeFactory");
        this.storeFactory = storeFactory;
        this.isEInk = z2;
        KoinPlatformTools koinPlatformTools = KoinPlatformTools.f187486a;
        LazyThreadSafetyMode lazyThreadSafetyModeM165216b = koinPlatformTools.m165216b();
        final Qualifier qualifier = null;
        final Object[] objArr = 0 == true ? 1 : 0;
        this.preferences = LazyKt.m150665a(lazyThreadSafetyModeM165216b, new Function0<Preferences>() { // from class: com.kursx.smartbook.onboarding.OnboardingStoreFactory$special$$inlined$inject$default$1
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
        this.languageString = LazyKt.m150665a(lazyThreadSafetyModeM165216b2, new Function0<LanguageString>() { // from class: com.kursx.smartbook.onboarding.OnboardingStoreFactory$special$$inlined$inject$default$2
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
        this.regionManager = LazyKt.m150665a(lazyThreadSafetyModeM165216b3, new Function0<RegionManager>() { // from class: com.kursx.smartbook.onboarding.OnboardingStoreFactory$special$$inlined$inject$default$3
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
        this.commonRouter = LazyKt.m150665a(lazyThreadSafetyModeM165216b4, new Function0<CommonRouter>() { // from class: com.kursx.smartbook.onboarding.OnboardingStoreFactory$special$$inlined$inject$default$4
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
        this.remoteConfig = LazyKt.m150665a(lazyThreadSafetyModeM165216b5, new Function0<RemoteConfig>() { // from class: com.kursx.smartbook.onboarding.OnboardingStoreFactory$special$$inlined$inject$default$5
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
        this.lastPage = 1;
        this.reducer = new Reducer() { // from class: com.kursx.smartbook.onboarding.m
            @Override // com.arkivanov.mvikotlin.core.store.Reducer
            /* JADX INFO: renamed from: a */
            public final Object mo55244a(Object obj, Object obj2) {
                return OnboardingStoreFactory.m104573o(this.f112118a, (OnboardingStore.State) obj, (OnboardingStore.Message) obj2);
            }
        };
    }

    /* JADX INFO: renamed from: n */
    private final List m104572n() {
        List listO0 = StringsKt.m157995O0(m104577j().m104947h(SBKey.LANGUAGE_SELECTION_HISTORY.f112607c, CollectionsKt.m151091E0(CollectionsKt.m151109W0(Constants.f107059a.m101028a()), StringUtils.COMMA, null, null, 0, null, null, 62, null)), new String[]{StringUtils.COMMA}, false, 0, 6, null);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listO0) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        return CollectionsKt.m151121g1(arrayList, 5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public static final OnboardingStore.State m104573o(OnboardingStoreFactory onboardingStoreFactory, OnboardingStore.State Reducer, OnboardingStore.Message message) {
        Object next;
        List listR1;
        Intrinsics.m151744j(Reducer, "$this$Reducer");
        Intrinsics.m151744j(message, "message");
        if (message instanceof OnboardingStore.Message.OpenFirstPage) {
            return new OnboardingStore.State.FirstPage(onboardingStoreFactory.lastPage, onboardingStoreFactory.m104576i().mo104507a(onboardingStoreFactory.m104577j().m104959v()), null, 4, null);
        }
        if (message instanceof OnboardingStore.Message.OpenSecondPage) {
            onboardingStoreFactory.lastPage = Math.max(2, onboardingStoreFactory.lastPage);
            List listM104601a = SharedMethodsKt.m104601a(onboardingStoreFactory.m104577j());
            return new OnboardingStore.State.SecondPage(onboardingStoreFactory.lastPage, listM104601a, onboardingStoreFactory.m104579l(listM104601a, onboardingStoreFactory.m104577j()), null, 8, null);
        }
        if (message instanceof OnboardingStore.Message.OpenThirdPage) {
            AdvancedPreferences advancedPreferences = new AdvancedPreferences(onboardingStoreFactory.m104577j(), null);
            onboardingStoreFactory.lastPage = Math.max(3, onboardingStoreFactory.lastPage);
            return new OnboardingStore.State.ThirdPage(onboardingStoreFactory.lastPage, advancedPreferences.m104864h());
        }
        if (message instanceof OnboardingStore.Message.AddSourceLanguage) {
            OnboardingStore.State.SecondPage secondPage = (OnboardingStore.State.SecondPage) Reducer;
            Iterator it = secondPage.getLanguages().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.m151739e(((CheckableItem) next).getValue(), ((OnboardingStore.Message.AddSourceLanguage) message).getLanguage()));
            CheckableItem checkableItem = (CheckableItem) next;
            if (checkableItem == null) {
                listR1 = CollectionsKt.m151143r1(secondPage.getLanguages());
                listR1.add(0, new CheckableItem(((OnboardingStore.Message.AddSourceLanguage) message).getLanguage(), true));
            } else {
                listR1 = CollectionsKt.m151143r1(secondPage.getLanguages());
                listR1.set(secondPage.getLanguages().indexOf(checkableItem), CheckableItem.m102597b(checkableItem, null, true, 1, null));
            }
            List list = listR1;
            return OnboardingStore.State.SecondPage.m104558d(secondPage, 0, list, onboardingStoreFactory.m104579l(list, onboardingStoreFactory.m104577j()), null, 9, null);
        }
        if (message instanceof OnboardingStore.Message.CheckChanged) {
            OnboardingStore.State.SecondPage secondPage2 = (OnboardingStore.State.SecondPage) Reducer;
            List listR2 = CollectionsKt.m151143r1(secondPage2.getLanguages());
            OnboardingStore.Message.CheckChanged checkChanged = (OnboardingStore.Message.CheckChanged) message;
            listR2.set(checkChanged.getIndex(), CheckableItem.m102597b((CheckableItem) listR2.get(checkChanged.getIndex()), null, !((CheckableItem) listR2.get(checkChanged.getIndex())).getChecked(), 1, null));
            return OnboardingStore.State.SecondPage.m104558d(secondPage2, 0, listR2, onboardingStoreFactory.m104579l(listR2, onboardingStoreFactory.m104577j()), null, 9, null);
        }
        if (message instanceof OnboardingStore.Message.ChangePagesMode) {
            return OnboardingStore.State.ThirdPage.m104563d((OnboardingStore.State.ThirdPage) Reducer, 0, ((OnboardingStore.Message.ChangePagesMode) message).getCom.ironsource.v8.a.s java.lang.String(), 1, null);
        }
        if (message instanceof OnboardingStore.Message.HideLanguagePicker) {
            if (Reducer instanceof OnboardingStore.State.FirstPage) {
                return OnboardingStore.State.FirstPage.m104554d((OnboardingStore.State.FirstPage) Reducer, 0, null, null, 3, null);
            }
            return Reducer instanceof OnboardingStore.State.SecondPage ? OnboardingStore.State.SecondPage.m104558d((OnboardingStore.State.SecondPage) Reducer, 0, null, false, null, 7, null) : Reducer;
        }
        if (!(message instanceof OnboardingStore.Message.ShowLanguagePicker)) {
            throw new NoWhenBranchMatchedException();
        }
        if (Reducer instanceof OnboardingStore.State.FirstPage) {
            return OnboardingStore.State.FirstPage.m104554d((OnboardingStore.State.FirstPage) Reducer, 0, null, new LanguagePickerState(onboardingStoreFactory.m104572n(), onboardingStoreFactory.m104576i().getKeys()), 3, null);
        }
        return Reducer instanceof OnboardingStore.State.SecondPage ? OnboardingStore.State.SecondPage.m104558d((OnboardingStore.State.SecondPage) Reducer, 0, null, false, new LanguagePickerState(onboardingStoreFactory.m104572n(), onboardingStoreFactory.m104576i().getKeys()), 7, null) : Reducer;
    }

    /* JADX INFO: renamed from: g */
    public final OnboardingStore m104574g() {
        return new OnboardingStoreFactory$create$1(this);
    }

    /* JADX INFO: renamed from: h */
    public final CommonRouter m104575h() {
        return (CommonRouter) this.commonRouter.getValue();
    }

    /* JADX INFO: renamed from: i */
    public final LanguageString m104576i() {
        return (LanguageString) this.languageString.getValue();
    }

    /* JADX INFO: renamed from: j */
    public final Preferences m104577j() {
        return (Preferences) this.preferences.getValue();
    }

    /* JADX INFO: renamed from: k */
    public final RegionManager m104578k() {
        return (RegionManager) this.regionManager.getValue();
    }

    /* JADX INFO: renamed from: l */
    public final boolean m104579l(List languages, Preferences preferences) {
        Intrinsics.m151744j(languages, "languages");
        Intrinsics.m151744j(preferences, "preferences");
        ArrayList arrayList = new ArrayList();
        for (Object obj : languages) {
            if (((CheckableItem) obj).getChecked()) {
                arrayList.add(obj);
            }
        }
        return arrayList.size() == 1 && Intrinsics.m151739e(((CheckableItem) CollectionsKt.m151148u0(arrayList)).getValue(), preferences.m104959v());
    }

    @Override // org.koin.core.component.KoinComponent
    /* JADX INFO: renamed from: m */
    public Koin mo101244m() {
        return KoinComponent.DefaultImpls.m164996a(this);
    }
}
