package com.kursx.smartbook.known.words.add;

import com.arkivanov.mvikotlin.core.p039rx.Disposable;
import com.arkivanov.mvikotlin.core.p039rx.Observer;
import com.arkivanov.mvikotlin.core.store.Executor;
import com.arkivanov.mvikotlin.core.store.SimpleBootstrapper;
import com.arkivanov.mvikotlin.core.store.Store;
import com.arkivanov.mvikotlin.core.store.StoreFactory;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u00001\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0002J\u0018\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0003H\u0096\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0007H\u0096\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001e\u0010\u000f\u001a\u00020\u000e2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\fH\u0096\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001e\u0010\u0011\u001a\u00020\u000e2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\fH\u0096\u0001¢\u0006\u0004\b\u0011\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u00048\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m150671d2 = {"com/kursx/smartbook/known/words/add/AddKnownWordsStoreFactory$create$1", "Lcom/kursx/smartbook/known/words/add/AddKnownWordsStore;", "Lcom/arkivanov/mvikotlin/core/store/Store;", "Lcom/kursx/smartbook/known/words/add/AddKnownWordsStore$Intent;", "Lcom/kursx/smartbook/known/words/add/AddKnownWordsStore$State;", "Lcom/kursx/smartbook/known/words/add/AddKnownWordsStore$Label;", "intent", "", "e", "(Lcom/kursx/smartbook/known/words/add/AddKnownWordsStore$Intent;)V", "dispose", "()V", "Lcom/arkivanov/mvikotlin/core/rx/Observer;", "observer", "Lcom/arkivanov/mvikotlin/core/rx/Disposable;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/arkivanov/mvikotlin/core/rx/Observer;)Lcom/arkivanov/mvikotlin/core/rx/Disposable;", "a", "f", "()Lcom/kursx/smartbook/known/words/add/AddKnownWordsStore$State;", "state", "known_words_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class AddKnownWordsStoreFactory$create$1 implements AddKnownWordsStore, Store<AddKnownWordsStore.Intent, AddKnownWordsStore.State, AddKnownWordsStore.Label> {

    /* JADX INFO: renamed from: a */
    private final /* synthetic */ Store f110748a;

    AddKnownWordsStoreFactory$create$1(final AddKnownWordsStoreFactory addKnownWordsStoreFactory, String str) {
        this.f110748a = StoreFactory.DefaultImpls.m55252a(addKnownWordsStoreFactory.storeFactory, "AddKnownWords", false, new AddKnownWordsStore.State(str, "", false, 4, null), new SimpleBootstrapper(Unit.f175455a), new Function0() { // from class: com.kursx.smartbook.known.words.add.e
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AddKnownWordsStoreFactory$create$1.m103766d(addKnownWordsStoreFactory);
            }
        }, addKnownWordsStoreFactory.reducer, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final Executor m103766d(AddKnownWordsStoreFactory addKnownWordsStoreFactory) {
        return new AddKnownWordsExecutor(addKnownWordsStoreFactory.m103761g(), addKnownWordsStoreFactory.m103764f());
    }

    @Override // com.arkivanov.mvikotlin.core.store.Store
    /* JADX INFO: renamed from: a */
    public Disposable mo55245a(Observer observer) {
        Intrinsics.m151744j(observer, "observer");
        return this.f110748a.mo55245a(observer);
    }

    @Override // com.arkivanov.mvikotlin.core.store.Store
    /* JADX INFO: renamed from: b */
    public Disposable mo55246b(Observer observer) {
        Intrinsics.m151744j(observer, "observer");
        return this.f110748a.mo55246b(observer);
    }

    @Override // com.arkivanov.mvikotlin.core.store.Store
    public void dispose() {
        this.f110748a.dispose();
    }

    @Override // com.arkivanov.mvikotlin.core.store.Store
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public void accept(AddKnownWordsStore.Intent intent) {
        Intrinsics.m151744j(intent, "intent");
        this.f110748a.accept(intent);
    }

    @Override // com.arkivanov.mvikotlin.core.store.Store
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public AddKnownWordsStore.State getState() {
        return (AddKnownWordsStore.State) this.f110748a.getState();
    }
}
