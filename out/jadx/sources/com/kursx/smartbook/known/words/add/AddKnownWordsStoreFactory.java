package com.kursx.smartbook.known.words.add;

import androidx.compose.runtime.internal.StabilityInferred;
import com.arkivanov.mvikotlin.core.store.Reducer;
import com.arkivanov.mvikotlin.core.store.StoreFactory;
import com.kursx.smartbook.database.repository.KnownWordsRepository;
import com.kursx.smartbook.prefs.Preferences;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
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
@Metadata(m150670d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u001b\u0010\u0012\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0017\u001a\u00020\u00138FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u000f\u001a\u0004\b\u0015\u0010\u0016R \u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u001a0\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u001b¨\u0006\u001d"}, m150671d2 = {"Lcom/kursx/smartbook/known/words/add/AddKnownWordsStoreFactory;", "Lorg/koin/core/component/KoinComponent;", "Lcom/arkivanov/mvikotlin/core/store/StoreFactory;", "storeFactory", "<init>", "(Lcom/arkivanov/mvikotlin/core/store/StoreFactory;)V", "", "language", "Lcom/kursx/smartbook/known/words/add/AddKnownWordsStore;", "e", "(Ljava/lang/String;)Lcom/kursx/smartbook/known/words/add/AddKnownWordsStore;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/arkivanov/mvikotlin/core/store/StoreFactory;", "Lcom/kursx/smartbook/database/repository/KnownWordsRepository;", "c", "Lkotlin/Lazy;", "g", "()Lcom/kursx/smartbook/database/repository/KnownWordsRepository;", "repository", "Lcom/kursx/smartbook/prefs/Preferences;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "f", "()Lcom/kursx/smartbook/prefs/Preferences;", "preferences", "Lcom/arkivanov/mvikotlin/core/store/Reducer;", "Lcom/kursx/smartbook/known/words/add/AddKnownWordsStore$State;", "Lcom/kursx/smartbook/known/words/add/AddKnownWordsStore$Message;", "Lcom/arkivanov/mvikotlin/core/store/Reducer;", "reducer", "known_words_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class AddKnownWordsStoreFactory implements KoinComponent {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final StoreFactory storeFactory;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Lazy repository;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Lazy preferences;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final Reducer reducer;

    /* JADX WARN: Multi-variable type inference failed */
    public AddKnownWordsStoreFactory(StoreFactory storeFactory) {
        Intrinsics.m151744j(storeFactory, "storeFactory");
        this.storeFactory = storeFactory;
        KoinPlatformTools koinPlatformTools = KoinPlatformTools.f187486a;
        LazyThreadSafetyMode lazyThreadSafetyModeM165216b = koinPlatformTools.m165216b();
        final Qualifier qualifier = null;
        final Object[] objArr = 0 == true ? 1 : 0;
        this.repository = LazyKt.m150665a(lazyThreadSafetyModeM165216b, new Function0<KnownWordsRepository>() { // from class: com.kursx.smartbook.known.words.add.AddKnownWordsStoreFactory$special$$inlined$inject$default$1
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
        this.preferences = LazyKt.m150665a(lazyThreadSafetyModeM165216b2, new Function0<Preferences>() { // from class: com.kursx.smartbook.known.words.add.AddKnownWordsStoreFactory$special$$inlined$inject$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KoinComponent koinComponent = this;
                return (koinComponent instanceof KoinScopeComponent ? ((KoinScopeComponent) koinComponent).getScope() : koinComponent.mo101244m().getScopeRegistry().getRootScope()).m165188e(Reflection.m151767b(Preferences.class), objArr2, objArr3);
            }
        });
        this.reducer = new Reducer() { // from class: com.kursx.smartbook.known.words.add.d
            @Override // com.arkivanov.mvikotlin.core.store.Reducer
            /* JADX INFO: renamed from: a */
            public final Object mo55244a(Object obj, Object obj2) {
                return AddKnownWordsStoreFactory.m103762h((AddKnownWordsStore.State) obj, (AddKnownWordsStore.Message) obj2);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public final KnownWordsRepository m103761g() {
        return (KnownWordsRepository) this.repository.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public static final AddKnownWordsStore.State m103762h(AddKnownWordsStore.State Reducer, AddKnownWordsStore.Message message) {
        Intrinsics.m151744j(Reducer, "$this$Reducer");
        Intrinsics.m151744j(message, "message");
        if (message instanceof AddKnownWordsStore.Message.ShowText) {
            return AddKnownWordsStore.State.m103752b(Reducer, null, ((AddKnownWordsStore.Message.ShowText) message).getText(), false, 5, null);
        }
        if (message instanceof AddKnownWordsStore.Message.Loading) {
            return AddKnownWordsStore.State.m103752b(Reducer, null, null, ((AddKnownWordsStore.Message.Loading) message).getCom.mbridge.msdk.newreward.player.view.hybrid.util.MRAIDCommunicatorUtil.STATES_LOADING java.lang.String(), 3, null);
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: e */
    public final AddKnownWordsStore m103763e(String language) {
        Intrinsics.m151744j(language, "language");
        return new AddKnownWordsStoreFactory$create$1(this, language);
    }

    /* JADX INFO: renamed from: f */
    public final Preferences m103764f() {
        return (Preferences) this.preferences.getValue();
    }

    @Override // org.koin.core.component.KoinComponent
    /* JADX INFO: renamed from: m */
    public Koin mo101244m() {
        return KoinComponent.DefaultImpls.m164996a(this);
    }
}
