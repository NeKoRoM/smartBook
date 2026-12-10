package com.kursx.smartbook.faq;

import com.arkivanov.mvikotlin.core.p039rx.Disposable;
import com.arkivanov.mvikotlin.core.p039rx.Observer;
import com.arkivanov.mvikotlin.core.store.Executor;
import com.arkivanov.mvikotlin.core.store.SimpleBootstrapper;
import com.arkivanov.mvikotlin.core.store.Store;
import com.arkivanov.mvikotlin.core.store.StoreFactory;
import com.kursx.smartbook.common.InstalledFrom;
import com.kursx.smartbook.strings.StringRes;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u00001\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0002J\u0018\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0003H\u0096\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0007H\u0096\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001e\u0010\u000f\u001a\u00020\u000e2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\fH\u0096\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001e\u0010\u0011\u001a\u00020\u000e2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\fH\u0096\u0001¢\u0006\u0004\b\u0011\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u00048\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m150671d2 = {"com/kursx/smartbook/faq/FaqStoreFactory$create$1", "Lcom/kursx/smartbook/faq/FaqStore;", "Lcom/arkivanov/mvikotlin/core/store/Store;", "Lcom/kursx/smartbook/faq/FaqStore$Intent;", "Lcom/kursx/smartbook/faq/FaqStore$State;", "Lcom/kursx/smartbook/faq/FaqStore$Effect;", "intent", "", "e", "(Lcom/kursx/smartbook/faq/FaqStore$Intent;)V", "dispose", "()V", "Lcom/arkivanov/mvikotlin/core/rx/Observer;", "observer", "Lcom/arkivanov/mvikotlin/core/rx/Disposable;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/arkivanov/mvikotlin/core/rx/Observer;)Lcom/arkivanov/mvikotlin/core/rx/Disposable;", "a", "f", "()Lcom/kursx/smartbook/faq/FaqStore$State;", "state", "faq_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class FaqStoreFactory$create$1 implements FaqStore, Store<FaqStore.Intent, FaqStore.State, FaqStore.Effect> {

    /* JADX INFO: renamed from: a */
    private final /* synthetic */ Store f109469a;

    FaqStoreFactory$create$1(final FaqStoreFactory faqStoreFactory) {
        StoreFactory storeFactory = faqStoreFactory.storeFactory;
        InstalledFrom.Store store = (InstalledFrom.Store) faqStoreFactory.m102855g().invoke();
        List listQ = CollectionsKt.m151045q(TuplesKt.m150704a(StringRes.faq_automatic_translation, faqStoreFactory.m102857i().mo101049a("faq_auto_translation")), TuplesKt.m150704a(StringRes.faq_pronunciation, faqStoreFactory.m102857i().mo101049a("faq_fix_pronunciation")));
        ArrayList<Pair> arrayList = new ArrayList();
        for (Object obj : listQ) {
            if (((Pair) obj).m150682f() != null) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.m151055y(arrayList, 10));
        for (Pair pair : arrayList) {
            Object objM150681e = pair.m150681e();
            Object objM150682f = pair.m150682f();
            Intrinsics.m151741g(objM150682f);
            arrayList2.add(TuplesKt.m150704a(objM150681e, objM150682f));
        }
        this.f109469a = StoreFactory.DefaultImpls.m55252a(storeFactory, "Faq", false, new FaqStore.State.Faq(store, arrayList2), new SimpleBootstrapper(Unit.f175455a), new Function0() { // from class: com.kursx.smartbook.faq.p
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return FaqStoreFactory$create$1.m102860d(faqStoreFactory);
            }
        }, faqStoreFactory.reducer, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final Executor m102860d(FaqStoreFactory faqStoreFactory) {
        return new FaqExecutor(faqStoreFactory.m102858j(), faqStoreFactory.m102856h(), faqStoreFactory.m102854f(), faqStoreFactory.m102853e());
    }

    @Override // com.arkivanov.mvikotlin.core.store.Store
    /* JADX INFO: renamed from: a */
    public Disposable mo55245a(Observer observer) {
        Intrinsics.m151744j(observer, "observer");
        return this.f109469a.mo55245a(observer);
    }

    @Override // com.arkivanov.mvikotlin.core.store.Store
    /* JADX INFO: renamed from: b */
    public Disposable mo55246b(Observer observer) {
        Intrinsics.m151744j(observer, "observer");
        return this.f109469a.mo55246b(observer);
    }

    @Override // com.arkivanov.mvikotlin.core.store.Store
    public void dispose() {
        this.f109469a.dispose();
    }

    @Override // com.arkivanov.mvikotlin.core.store.Store
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public void accept(FaqStore.Intent intent) {
        Intrinsics.m151744j(intent, "intent");
        this.f109469a.accept(intent);
    }

    @Override // com.arkivanov.mvikotlin.core.store.Store
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public FaqStore.State getState() {
        return (FaqStore.State) this.f109469a.getState();
    }
}
