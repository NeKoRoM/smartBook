package com.kursx.smartbook.onboarding;

import com.arkivanov.mvikotlin.core.p039rx.Disposable;
import com.arkivanov.mvikotlin.core.p039rx.Observer;
import com.arkivanov.mvikotlin.core.store.Executor;
import com.arkivanov.mvikotlin.core.store.SimpleBootstrapper;
import com.arkivanov.mvikotlin.core.store.Store;
import com.arkivanov.mvikotlin.core.store.StoreFactory;
import com.kursx.smartbook.prefs.SBKey;
import com.kursx.smartbook.strings.StringRes;
import com.kursx.smartbook.strings.StringResKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u00001\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0002J\u0018\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0003H\u0096\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0007H\u0096\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001e\u0010\u000f\u001a\u00020\u000e2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\fH\u0096\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001e\u0010\u0011\u001a\u00020\u000e2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\fH\u0096\u0001¢\u0006\u0004\b\u0011\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u00048\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m150671d2 = {"com/kursx/smartbook/onboarding/OnboardingStoreFactory$create$1", "Lcom/kursx/smartbook/onboarding/OnboardingStore;", "Lcom/arkivanov/mvikotlin/core/store/Store;", "Lcom/kursx/smartbook/onboarding/OnboardingStore$Intent;", "Lcom/kursx/smartbook/onboarding/OnboardingStore$State;", "Lcom/kursx/smartbook/onboarding/OnboardingStore$Effect;", "intent", "", "e", "(Lcom/kursx/smartbook/onboarding/OnboardingStore$Intent;)V", "dispose", "()V", "Lcom/arkivanov/mvikotlin/core/rx/Observer;", "observer", "Lcom/arkivanov/mvikotlin/core/rx/Disposable;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/arkivanov/mvikotlin/core/rx/Observer;)Lcom/arkivanov/mvikotlin/core/rx/Disposable;", "a", "f", "()Lcom/kursx/smartbook/onboarding/OnboardingStore$State;", "state", "onboarding_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class OnboardingStoreFactory$create$1 implements OnboardingStore, Store<OnboardingStore.Intent, OnboardingStore.State, OnboardingStore.Effect> {

    /* JADX INFO: renamed from: a */
    private final /* synthetic */ Store f112080a;

    OnboardingStoreFactory$create$1(final OnboardingStoreFactory onboardingStoreFactory) {
        Object secondPage;
        StoreFactory storeFactory = onboardingStoreFactory.storeFactory;
        if (onboardingStoreFactory.m104577j().m104958u(SBKey.TO_LANGUAGE_NAME.f112726c) == null) {
            SharedMethods_androidKt.m104605d(StringResKt.m109984b(StringRes.lang_interface, new Object[0]), onboardingStoreFactory.m104577j(), onboardingStoreFactory.m104578k(), onboardingStoreFactory.m104576i());
            secondPage = new OnboardingStore.State.FirstPage(onboardingStoreFactory.lastPage, onboardingStoreFactory.m104576i().mo104507a(onboardingStoreFactory.m104577j().m104959v()), null, 4, null);
        } else {
            onboardingStoreFactory.lastPage = 2;
            secondPage = new OnboardingStore.State.SecondPage(onboardingStoreFactory.lastPage, SharedMethodsKt.m104601a(onboardingStoreFactory.m104577j()), onboardingStoreFactory.m104579l(SharedMethodsKt.m104601a(onboardingStoreFactory.m104577j()), onboardingStoreFactory.m104577j()), null, 8, null);
        }
        this.f112080a = StoreFactory.DefaultImpls.m55252a(storeFactory, "Onboarding", false, secondPage, new SimpleBootstrapper(Unit.f175455a), new Function0() { // from class: com.kursx.smartbook.onboarding.n
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return OnboardingStoreFactory$create$1.m104581d(onboardingStoreFactory);
            }
        }, onboardingStoreFactory.reducer, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final Executor m104581d(OnboardingStoreFactory onboardingStoreFactory) {
        return new OnboardingExecutor(onboardingStoreFactory.m104577j(), onboardingStoreFactory.m104575h(), onboardingStoreFactory.isEInk);
    }

    @Override // com.arkivanov.mvikotlin.core.store.Store
    /* JADX INFO: renamed from: a */
    public Disposable mo55245a(Observer observer) {
        Intrinsics.m151744j(observer, "observer");
        return this.f112080a.mo55245a(observer);
    }

    @Override // com.arkivanov.mvikotlin.core.store.Store
    /* JADX INFO: renamed from: b */
    public Disposable mo55246b(Observer observer) {
        Intrinsics.m151744j(observer, "observer");
        return this.f112080a.mo55246b(observer);
    }

    @Override // com.arkivanov.mvikotlin.core.store.Store
    public void dispose() {
        this.f112080a.dispose();
    }

    @Override // com.arkivanov.mvikotlin.core.store.Store
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public void accept(OnboardingStore.Intent intent) {
        Intrinsics.m151744j(intent, "intent");
        this.f112080a.accept(intent);
    }

    @Override // com.arkivanov.mvikotlin.core.store.Store
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public OnboardingStore.State getState() {
        return (OnboardingStore.State) this.f112080a.getState();
    }
}
