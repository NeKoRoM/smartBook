package com.arkivanov.mvikotlin.main.store;

import com.arkivanov.mvikotlin.core.p039rx.Disposable;
import com.arkivanov.mvikotlin.core.p039rx.Observer;
import com.arkivanov.mvikotlin.core.p039rx.ObserverKt;
import com.arkivanov.mvikotlin.core.p039rx.internal.BehaviorSubject;
import com.arkivanov.mvikotlin.core.p039rx.internal.BehaviorSubjectKt;
import com.arkivanov.mvikotlin.core.p039rx.internal.PublishSubject;
import com.arkivanov.mvikotlin.core.p039rx.internal.PublishSubjectKt;
import com.arkivanov.mvikotlin.core.store.Bootstrapper;
import com.arkivanov.mvikotlin.core.store.Executor;
import com.arkivanov.mvikotlin.core.store.Reducer;
import com.arkivanov.mvikotlin.core.store.Store;
import com.arkivanov.mvikotlin.core.utils.MainThreadAssertKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\n\b\u0000\u0018\u0000*\n\b\u0000\u0010\u0002 \u0000*\u00020\u0001*\n\b\u0001\u0010\u0003 \u0000*\u00020\u0001*\n\b\u0002\u0010\u0004 \u0000*\u00020\u0001*\n\b\u0003\u0010\u0005 \u0001*\u00020\u0001*\b\b\u0004\u0010\u0006*\u00020\u00012\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0003\u0012\u0004\u0012\u00028\u00040\u0007BY\u0012\u0006\u0010\b\u001a\u00028\u0003\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\t\u0012$\u0010\f\u001a \u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u0003\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00040\u000b\u0012\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00028\u0003\u0012\u0004\u0012\u00028\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00028\u0001H\u0002¢\u0006\u0004\b\u0016\u0010\u0014J\u000f\u0010\u0017\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u001c\u001a\u00020\u001b2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00030\u0019H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u001d\u0010\u001e\u001a\u00020\u001b2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00040\u0019H\u0016¢\u0006\u0004\b\u001e\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u001f\u0010\u0014J\u000f\u0010 \u001a\u00020\u0012H\u0016¢\u0006\u0004\b \u0010\u0018R\u001c\u0010\n\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\t8\bX\u0088\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010!R2\u0010\f\u001a \u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u0003\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00040\u000b8\bX\u0088\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\"R \u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00028\u0003\u0012\u0004\u0012\u00028\u00020\r8\bX\u0088\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00028\u00000%8\bX\u0088\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u001a\u0010*\u001a\b\u0012\u0004\u0012\u00028\u00010%8\bX\u0088\u0004¢\u0006\u0006\n\u0004\b)\u0010'R\u001a\u0010.\u001a\b\u0012\u0004\u0012\u00028\u00030+8\bX\u0088\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u001a\u00100\u001a\b\u0012\u0004\u0012\u00028\u00040%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010'R\u0016\u00104\u001a\u0002018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0014\u00107\u001a\u00028\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b5\u00106R\u0014\u0010:\u001a\u0002018VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b8\u00109¨\u0006;"}, m150671d2 = {"Lcom/arkivanov/mvikotlin/main/store/DefaultStore;", "", "Intent", "Action", "Message", "State", "Label", "Lcom/arkivanov/mvikotlin/core/store/Store;", "initialState", "Lcom/arkivanov/mvikotlin/core/store/Bootstrapper;", "bootstrapper", "Lcom/arkivanov/mvikotlin/core/store/Executor;", "executor", "Lcom/arkivanov/mvikotlin/core/store/Reducer;", "reducer", "<init>", "(Ljava/lang/Object;Lcom/arkivanov/mvikotlin/core/store/Bootstrapper;Lcom/arkivanov/mvikotlin/core/store/Executor;Lcom/arkivanov/mvikotlin/core/store/Reducer;)V", "intent", "", "l", "(Ljava/lang/Object;)V", "action", CampaignEx.JSON_KEY_AD_K, "i", "()V", "Lcom/arkivanov/mvikotlin/core/rx/Observer;", "observer", "Lcom/arkivanov/mvikotlin/core/rx/Disposable;", "a", "(Lcom/arkivanov/mvikotlin/core/rx/Observer;)Lcom/arkivanov/mvikotlin/core/rx/Disposable;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "accept", "dispose", "Lcom/arkivanov/mvikotlin/core/store/Bootstrapper;", "Lcom/arkivanov/mvikotlin/core/store/Executor;", "c", "Lcom/arkivanov/mvikotlin/core/store/Reducer;", "Lcom/arkivanov/mvikotlin/core/rx/internal/PublishSubject;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/arkivanov/mvikotlin/core/rx/internal/PublishSubject;", "intentSubject", "e", "actionSubject", "Lcom/arkivanov/mvikotlin/core/rx/internal/BehaviorSubject;", "f", "Lcom/arkivanov/mvikotlin/core/rx/internal/BehaviorSubject;", "stateSubject", "g", "labelSubject", "", "h", "Z", "isInitialized", "getState", "()Ljava/lang/Object;", "state", "j", "()Z", "isDisposed", "mvikotlin-main_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
@SourceDebugExtension
public final class DefaultStore<Intent, Action, Message, State, Label> implements Store<Intent, State, Label> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Bootstrapper bootstrapper;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Executor executor;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Reducer reducer;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final PublishSubject intentSubject;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final PublishSubject actionSubject;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final BehaviorSubject stateSubject;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final PublishSubject labelSubject;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private boolean isInitialized;

    public DefaultStore(Object initialState, Bootstrapper bootstrapper, Executor executor, Reducer reducer) {
        Intrinsics.m151744j(initialState, "initialState");
        Intrinsics.m151744j(executor, "executor");
        Intrinsics.m151744j(reducer, "reducer");
        this.bootstrapper = bootstrapper;
        this.executor = executor;
        this.reducer = reducer;
        this.intentSubject = PublishSubjectKt.m55236a();
        this.actionSubject = PublishSubjectKt.m55236a();
        this.stateSubject = BehaviorSubjectKt.m55235a(initialState);
        this.labelSubject = PublishSubjectKt.m55236a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public final void m55311k(Object action) {
        if (m55314j()) {
            return;
        }
        this.executor.mo55239b(action);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public final void m55312l(Object intent) {
        if (m55314j()) {
            return;
        }
        this.executor.mo55240c(intent);
    }

    @Override // com.arkivanov.mvikotlin.core.store.Store
    /* JADX INFO: renamed from: a */
    public Disposable mo55245a(Observer observer) {
        Intrinsics.m151744j(observer, "observer");
        return this.stateSubject.mo55226a(observer);
    }

    @Override // com.arkivanov.mvikotlin.core.store.Store
    public void accept(Object intent) {
        Intrinsics.m151744j(intent, "intent");
        MainThreadAssertKt.m55260a();
        this.intentSubject.onNext(intent);
    }

    @Override // com.arkivanov.mvikotlin.core.store.Store
    /* JADX INFO: renamed from: b */
    public Disposable mo55246b(Observer observer) {
        Intrinsics.m151744j(observer, "observer");
        return this.labelSubject.mo55226a(observer);
    }

    @Override // com.arkivanov.mvikotlin.core.store.Store
    public void dispose() {
        MainThreadAssertKt.m55260a();
        if (m55314j()) {
            return;
        }
        Bootstrapper bootstrapper = this.bootstrapper;
        if (bootstrapper != null) {
            bootstrapper.dispose();
        }
        this.executor.dispose();
        this.intentSubject.onComplete();
        this.stateSubject.onComplete();
        this.labelSubject.onComplete();
    }

    @Override // com.arkivanov.mvikotlin.core.store.Store
    public Object getState() {
        return this.stateSubject.getValue();
    }

    /* JADX INFO: renamed from: i */
    public void m55313i() {
        MainThreadAssertKt.m55260a();
        if (this.isInitialized) {
            return;
        }
        this.isInitialized = true;
        this.intentSubject.mo55226a(ObserverKt.m55216b(null, new DefaultStore$init$1(this), 1, null));
        this.actionSubject.mo55226a(ObserverKt.m55216b(null, new DefaultStore$init$2(this), 1, null));
        this.executor.mo55238a(new Executor.Callbacks<State, Message, Action, Label>() { // from class: com.arkivanov.mvikotlin.main.store.DefaultStore$init$3
            @Override // com.arkivanov.mvikotlin.core.store.Executor.Callbacks
            /* JADX INFO: renamed from: a */
            public void mo55242a(Object message) {
                Intrinsics.m151744j(message, "message");
                MainThreadAssertKt.m55260a();
                DefaultStore defaultStore = this.f61966a;
                if (defaultStore.m55314j()) {
                    return;
                }
                defaultStore.stateSubject.onNext(defaultStore.reducer.mo55244a(defaultStore.stateSubject.getValue(), message));
            }

            @Override // com.arkivanov.mvikotlin.core.store.Executor.Callbacks
            /* JADX INFO: renamed from: b */
            public void mo55243b(Object label) {
                Intrinsics.m151744j(label, "label");
                MainThreadAssertKt.m55260a();
                this.f61966a.labelSubject.onNext(label);
            }

            @Override // com.arkivanov.mvikotlin.core.store.Executor.Callbacks
            public Object getState() {
                return this.f61966a.stateSubject.getValue();
            }
        });
        Bootstrapper bootstrapper = this.bootstrapper;
        if (bootstrapper != null) {
            bootstrapper.mo55237a(new Function1<Action, Unit>() { // from class: com.arkivanov.mvikotlin.main.store.DefaultStore$init$4
                {
                    super(1);
                }

                /* JADX INFO: renamed from: b */
                public final void m55317b(Object action) {
                    Intrinsics.m151744j(action, "action");
                    MainThreadAssertKt.m55260a();
                    this.f61967g.actionSubject.onNext(action);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    m55317b(obj);
                    return Unit.f175455a;
                }
            });
        }
        Bootstrapper bootstrapper2 = this.bootstrapper;
        if (bootstrapper2 != null) {
            bootstrapper2.invoke();
        }
    }

    /* JADX INFO: renamed from: j */
    public boolean m55314j() {
        return !this.stateSubject.isActive();
    }
}
