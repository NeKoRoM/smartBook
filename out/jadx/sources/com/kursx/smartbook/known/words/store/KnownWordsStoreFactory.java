package com.kursx.smartbook.known.words.store;

import androidx.compose.runtime.internal.StabilityInferred;
import com.arkivanov.mvikotlin.core.store.Reducer;
import com.arkivanov.mvikotlin.core.store.StoreFactory;
import com.kursx.smartbook.colors.ColorPreferences;
import com.kursx.smartbook.common.CommonPurchaseChecker;
import com.kursx.smartbook.common.CommonRouter;
import com.kursx.smartbook.common.RemoteConfig;
import com.kursx.smartbook.database.repository.KnownWordsRepository;
import com.kursx.smartbook.entities.Direction;
import com.kursx.smartbook.entities.Language;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.prefs.SBKey;
import com.kursx.smartbook.strings.LanguageString;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.ArrayList;
import java.util.HashSet;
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
import org.koin.core.Koin;
import org.koin.core.component.KoinComponent;
import org.koin.core.component.KoinScopeComponent;
import org.koin.core.qualifier.Qualifier;
import org.koin.p423mp.KoinPlatformTools;

/* JADX INFO: loaded from: classes12.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u001b\u0010\u0012\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0017\u001a\u00020\u00138FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u000f\u001a\u0004\b\u0015\u0010\u0016R\u001b\u0010\u001b\u001a\u00020\u00188FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\u000f\u001a\u0004\b\u0019\u0010\u001aR\u001b\u0010 \u001a\u00020\u001c8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u000f\u001a\u0004\b\u001e\u0010\u001fR\u001b\u0010%\u001a\u00020!8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010\u000f\u001a\u0004\b#\u0010$R\u001b\u0010)\u001a\u00020&8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u000f\u001a\u0004\b'\u0010(R\u001b\u0010,\u001a\u00020*8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u000f\u001a\u0004\b\u001d\u0010+R \u00101\u001a\u000e\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020/0-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u00100R\u0014\u00104\u001a\u0002028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\"\u00103¨\u00065"}, m150671d2 = {"Lcom/kursx/smartbook/known/words/store/KnownWordsStoreFactory;", "Lorg/koin/core/component/KoinComponent;", "Lcom/arkivanov/mvikotlin/core/store/StoreFactory;", "storeFactory", "<init>", "(Lcom/arkivanov/mvikotlin/core/store/StoreFactory;)V", "", "language", "Lcom/kursx/smartbook/known/words/store/KnownWordsStore;", "f", "(Ljava/lang/String;)Lcom/kursx/smartbook/known/words/store/KnownWordsStore;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/arkivanov/mvikotlin/core/store/StoreFactory;", "Lcom/kursx/smartbook/database/repository/KnownWordsRepository;", "c", "Lkotlin/Lazy;", "l", "()Lcom/kursx/smartbook/database/repository/KnownWordsRepository;", "repository", "Lcom/kursx/smartbook/strings/LanguageString;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "i", "()Lcom/kursx/smartbook/strings/LanguageString;", "languageString", "Lcom/kursx/smartbook/prefs/Preferences;", "j", "()Lcom/kursx/smartbook/prefs/Preferences;", "preferences", "Lcom/kursx/smartbook/common/CommonPurchaseChecker;", "g", CampaignEx.JSON_KEY_AD_K, "()Lcom/kursx/smartbook/common/CommonPurchaseChecker;", "purchaseChecker", "Lcom/kursx/smartbook/common/CommonRouter;", "h", "getRouter", "()Lcom/kursx/smartbook/common/CommonRouter;", "router", "Lcom/kursx/smartbook/common/RemoteConfig;", "getRemoteConfig", "()Lcom/kursx/smartbook/common/RemoteConfig;", "remoteConfig", "Lcom/kursx/smartbook/colors/ColorPreferences;", "()Lcom/kursx/smartbook/colors/ColorPreferences;", "colorPreferences", "Lcom/arkivanov/mvikotlin/core/store/Reducer;", "Lcom/kursx/smartbook/known/words/store/KnownWordsStore$State;", "Lcom/kursx/smartbook/known/words/store/KnownWordsStore$Message;", "Lcom/arkivanov/mvikotlin/core/store/Reducer;", "reducer", "", "()Z", "highlightSetting", "known_words_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class KnownWordsStoreFactory implements KoinComponent {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final StoreFactory storeFactory;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Lazy repository;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Lazy languageString;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final Lazy preferences;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final Lazy purchaseChecker;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final Lazy router;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final Lazy remoteConfig;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final Lazy colorPreferences;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final Reducer reducer;

    /* JADX WARN: Multi-variable type inference failed */
    public KnownWordsStoreFactory(StoreFactory storeFactory) {
        Intrinsics.m151744j(storeFactory, "storeFactory");
        this.storeFactory = storeFactory;
        KoinPlatformTools koinPlatformTools = KoinPlatformTools.f187486a;
        LazyThreadSafetyMode lazyThreadSafetyModeM165216b = koinPlatformTools.m165216b();
        final Qualifier qualifier = null;
        final Object[] objArr = 0 == true ? 1 : 0;
        this.repository = LazyKt.m150665a(lazyThreadSafetyModeM165216b, new Function0<KnownWordsRepository>() { // from class: com.kursx.smartbook.known.words.store.KnownWordsStoreFactory$special$$inlined$inject$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KoinComponent koinComponent = this;
                return (koinComponent instanceof KoinScopeComponent ? ((KoinScopeComponent) koinComponent).getScope() : koinComponent.mo101244m().getScopeRegistry().getRootScope()).m165188e(Reflection.m151767b(KnownWordsRepository.class), qualifier, objArr);
            }
        });
        LazyThreadSafetyMode lazyThreadSafetyModeM165216b2 = koinPlatformTools.m165216b();
        final Object[] objArr2 = 0 == true ? 1 : 0;
        final Object[] objArr3 = 0 == true ? 1 : 0;
        this.languageString = LazyKt.m150665a(lazyThreadSafetyModeM165216b2, new Function0<LanguageString>() { // from class: com.kursx.smartbook.known.words.store.KnownWordsStoreFactory$special$$inlined$inject$default$2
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
        this.preferences = LazyKt.m150665a(lazyThreadSafetyModeM165216b3, new Function0<Preferences>() { // from class: com.kursx.smartbook.known.words.store.KnownWordsStoreFactory$special$$inlined$inject$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KoinComponent koinComponent = this;
                return (koinComponent instanceof KoinScopeComponent ? ((KoinScopeComponent) koinComponent).getScope() : koinComponent.mo101244m().getScopeRegistry().getRootScope()).m165188e(Reflection.m151767b(Preferences.class), objArr4, objArr5);
            }
        });
        LazyThreadSafetyMode lazyThreadSafetyModeM165216b4 = koinPlatformTools.m165216b();
        final Object[] objArr6 = 0 == true ? 1 : 0;
        final Object[] objArr7 = 0 == true ? 1 : 0;
        this.purchaseChecker = LazyKt.m150665a(lazyThreadSafetyModeM165216b4, new Function0<CommonPurchaseChecker>() { // from class: com.kursx.smartbook.known.words.store.KnownWordsStoreFactory$special$$inlined$inject$default$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KoinComponent koinComponent = this;
                return (koinComponent instanceof KoinScopeComponent ? ((KoinScopeComponent) koinComponent).getScope() : koinComponent.mo101244m().getScopeRegistry().getRootScope()).m165188e(Reflection.m151767b(CommonPurchaseChecker.class), objArr6, objArr7);
            }
        });
        LazyThreadSafetyMode lazyThreadSafetyModeM165216b5 = koinPlatformTools.m165216b();
        final Object[] objArr8 = 0 == true ? 1 : 0;
        final Object[] objArr9 = 0 == true ? 1 : 0;
        this.router = LazyKt.m150665a(lazyThreadSafetyModeM165216b5, new Function0<CommonRouter>() { // from class: com.kursx.smartbook.known.words.store.KnownWordsStoreFactory$special$$inlined$inject$default$5
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KoinComponent koinComponent = this;
                return (koinComponent instanceof KoinScopeComponent ? ((KoinScopeComponent) koinComponent).getScope() : koinComponent.mo101244m().getScopeRegistry().getRootScope()).m165188e(Reflection.m151767b(CommonRouter.class), objArr8, objArr9);
            }
        });
        LazyThreadSafetyMode lazyThreadSafetyModeM165216b6 = koinPlatformTools.m165216b();
        final Object[] objArr10 = 0 == true ? 1 : 0;
        final Object[] objArr11 = 0 == true ? 1 : 0;
        this.remoteConfig = LazyKt.m150665a(lazyThreadSafetyModeM165216b6, new Function0<RemoteConfig>() { // from class: com.kursx.smartbook.known.words.store.KnownWordsStoreFactory$special$$inlined$inject$default$6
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
        this.colorPreferences = LazyKt.m150665a(lazyThreadSafetyModeM165216b7, new Function0<ColorPreferences>() { // from class: com.kursx.smartbook.known.words.store.KnownWordsStoreFactory$special$$inlined$inject$default$7
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KoinComponent koinComponent = this;
                return (koinComponent instanceof KoinScopeComponent ? ((KoinScopeComponent) koinComponent).getScope() : koinComponent.mo101244m().getScopeRegistry().getRootScope()).m165188e(Reflection.m151767b(ColorPreferences.class), objArr12, objArr13);
            }
        });
        this.reducer = new Reducer() { // from class: com.kursx.smartbook.known.words.store.a
            @Override // com.arkivanov.mvikotlin.core.store.Reducer
            /* JADX INFO: renamed from: a */
            public final Object mo55244a(Object obj, Object obj2) {
                return KnownWordsStoreFactory.m103856n(this.f110883a, (KnownWordsStore.State) obj, (KnownWordsStore.Message) obj2);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public final boolean m103854h() {
        return m103860j().m104950k(SBKey.SETTING_HIGHLIGHT_LEARNT.f112717c, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public final KnownWordsRepository m103855l() {
        return (KnownWordsRepository) this.repository.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public static final KnownWordsStore.State m103856n(KnownWordsStoreFactory knownWordsStoreFactory, KnownWordsStore.State Reducer, KnownWordsStore.Message message) {
        Language language;
        Intrinsics.m151744j(Reducer, "$this$Reducer");
        Intrinsics.m151744j(message, "message");
        if (!(message instanceof KnownWordsStore.Message.InitLanguages)) {
            if (message instanceof KnownWordsStore.Message.ShowWords) {
                return KnownWordsStore.State.m103841b(Reducer, false, null, ((KnownWordsStore.Message.ShowWords) message).getWords(), null, false, false, 59, null);
            }
            if (message instanceof KnownWordsStore.Message.ChangeHighlightSetting) {
                return KnownWordsStore.State.m103841b(Reducer, false, null, null, null, ((KnownWordsStore.Message.ChangeHighlightSetting) message).getSetting(), false, 47, null);
            }
            if (message instanceof KnownWordsStore.Message.Loading) {
                return KnownWordsStore.State.m103841b(Reducer, false, null, null, null, false, ((KnownWordsStore.Message.Loading) message).getCom.mbridge.msdk.newreward.player.view.hybrid.util.MRAIDCommunicatorUtil.STATES_LOADING java.lang.String(), 31, null);
            }
            if (message instanceof KnownWordsStore.Message.ShowLanguage) {
                KnownWordsStore.Message.ShowLanguage showLanguage = (KnownWordsStore.Message.ShowLanguage) message;
                return KnownWordsStore.State.m103841b(Reducer, false, new Language(showLanguage.getLanguage(), knownWordsStoreFactory.m103859i().mo104507a(showLanguage.getLanguage())), null, null, false, false, 61, null);
            }
            if (message instanceof KnownWordsStore.Message.Remove) {
                return KnownWordsStore.State.m103841b(Reducer, false, null, CollectionsKt.m151103Q0(Reducer.getWords(), ((KnownWordsStore.Message.Remove) message).getWord()), null, false, false, 59, null);
            }
            if (message instanceof KnownWordsStore.Message.RemoveAll) {
                return KnownWordsStore.State.m103841b(Reducer, false, null, CollectionsKt.m151042n(), null, false, false, 59, null);
            }
            throw new NoWhenBranchMatchedException();
        }
        Language language2 = Reducer.getLanguage();
        if (language2 != null) {
            language = language2;
        } else {
            Direction direction = (Direction) CollectionsKt.m151152w0(((KnownWordsStore.Message.InitLanguages) message).getDirections());
            if (direction != null) {
                language = new Language(direction.getFrom(), knownWordsStoreFactory.m103859i().mo104507a(direction.getFrom()));
            } else {
                language2 = null;
                language = language2;
            }
        }
        List directions = ((KnownWordsStore.Message.InitLanguages) message).getDirections();
        HashSet hashSet = new HashSet();
        ArrayList<Direction> arrayList = new ArrayList();
        for (Object obj : directions) {
            if (hashSet.add(((Direction) obj).getFrom())) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.m151055y(arrayList, 10));
        for (Direction direction2 : arrayList) {
            arrayList2.add(new Language(direction2.getFrom(), knownWordsStoreFactory.m103859i().mo104507a(direction2.getFrom())));
        }
        return KnownWordsStore.State.m103841b(Reducer, false, language, null, arrayList2, false, false, 53, null);
    }

    /* JADX INFO: renamed from: f */
    public final KnownWordsStore m103857f(String language) {
        return new KnownWordsStoreFactory$create$1(this, language);
    }

    /* JADX INFO: renamed from: g */
    public final ColorPreferences m103858g() {
        return (ColorPreferences) this.colorPreferences.getValue();
    }

    /* JADX INFO: renamed from: i */
    public final LanguageString m103859i() {
        return (LanguageString) this.languageString.getValue();
    }

    /* JADX INFO: renamed from: j */
    public final Preferences m103860j() {
        return (Preferences) this.preferences.getValue();
    }

    /* JADX INFO: renamed from: k */
    public final CommonPurchaseChecker m103861k() {
        return (CommonPurchaseChecker) this.purchaseChecker.getValue();
    }

    @Override // org.koin.core.component.KoinComponent
    /* JADX INFO: renamed from: m */
    public Koin mo101244m() {
        return KoinComponent.DefaultImpls.m164996a(this);
    }
}
