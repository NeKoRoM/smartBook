package com.kursx.smartbook.offline;

import androidx.core.app.NotificationCompat;
import androidx.work.Data;
import androidx.work.ListenableWorker;
import com.json.C13371cr;
import com.kursx.smartbook.database.repository.OfflineTranslationRepository;
import com.kursx.smartbook.entities.Direction;
import com.kursx.smartbook.entities.TextTranslator;
import com.kursx.smartbook.entities.Translator;
import com.kursx.smartbook.server.ExtensionsKt;
import com.kursx.smartbook.server.ServerTranslation;
import com.kursx.smartbook.server.exception.AllDomainsException;
import com.kursx.smartbook.server.exception.CheckInternetConnection;
import com.kursx.smartbook.server.exception.RepositoryExtensionsKt;
import com.kursx.smartbook.server.exception.ReversoStatusException;
import com.kursx.smartbook.server.exception.TranslationException;
import com.kursx.smartbook.shared.LoggerKt;
import com.kursx.smartbook.strings.StringRes;
import com.kursx.smartbook.strings.StringResKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import retrofit2.HttpException;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0003\n\u0002\b\u000b\u0018\u00002\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00020\u0001B-\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J)\u0010\u0015\u001a\u00020\u00112\u0018\u0010\u0018\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0002H\u0016¢\u0006\u0004\b\u0015\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\"R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$¨\u0006%"}, m150671d2 = {"Lcom/kursx/smartbook/offline/OfflineDictionarySaver;", "Lio/reactivex/Observer;", "Lkotlin/Pair;", "Lcom/kursx/smartbook/entities/Translator;", "", "Lcom/kursx/smartbook/server/ServerTranslation;", "Lcom/kursx/smartbook/offline/WordTranslationWorker;", NotificationCompat.CATEGORY_SERVICE, "Lcom/kursx/smartbook/entities/Direction;", "direction", "Lcom/kursx/smartbook/database/repository/OfflineTranslationRepository;", "repository", "Lkotlin/coroutines/Continuation;", "Landroidx/work/ListenableWorker$Result;", "continuation", "<init>", "(Lcom/kursx/smartbook/offline/WordTranslationWorker;Lcom/kursx/smartbook/entities/Direction;Lcom/kursx/smartbook/database/repository/OfflineTranslationRepository;Lkotlin/coroutines/Continuation;)V", "", "onComplete", "()V", "Lio/reactivex/disposables/Disposable;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "a", "(Lio/reactivex/disposables/Disposable;)V", C13371cr.f99728n, "(Lkotlin/Pair;)V", "", "e", "onError", "(Ljava/lang/Throwable;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/kursx/smartbook/offline/WordTranslationWorker;", "c", "Lcom/kursx/smartbook/entities/Direction;", "Lcom/kursx/smartbook/database/repository/OfflineTranslationRepository;", "f", "Lkotlin/coroutines/Continuation;", "offline_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class OfflineDictionarySaver implements Observer<Pair<? extends Translator, ? extends List<? extends ServerTranslation>>> {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final WordTranslationWorker service;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Direction direction;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final OfflineTranslationRepository repository;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final Continuation continuation;

    /* JADX INFO: renamed from: com.kursx.smartbook.offline.OfflineDictionarySaver$onNext$1 */
    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.kursx.smartbook.offline.OfflineDictionarySaver$onNext$1", m151441f = "OfflineDictionarySaver.kt", m151442l = {42}, m151443m = "invokeSuspend")
    static final class C149901 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        int f111583l;

        /* JADX INFO: renamed from: n */
        final /* synthetic */ ServerTranslation f111585n;

        /* JADX INFO: renamed from: o */
        final /* synthetic */ Pair f111586o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C149901(ServerTranslation serverTranslation, Pair pair, Continuation continuation) {
            super(2, continuation);
            this.f111585n = serverTranslation;
            this.f111586o = pair;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return OfflineDictionarySaver.this.new C149901(this.f111585n, this.f111586o, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C149901) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f111583l;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                OfflineTranslationRepository offlineTranslationRepository = OfflineDictionarySaver.this.repository;
                ServerTranslation serverTranslation = this.f111585n;
                Direction direction = OfflineDictionarySaver.this.direction;
                Translator translator = CollectionsKt.m151126j0(Translator.INSTANCE.m102634h(), this.f111586o.m150681e()) ? TextTranslator.Text : (Translator) this.f111586o.m150681e();
                this.f111583l = 1;
                if (RepositoryExtensionsKt.m106300a(offlineTranslationRepository, serverTranslation, direction, translator, this) == objF) {
                    return objF;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
            return Unit.f175455a;
        }
    }

    public OfflineDictionarySaver(WordTranslationWorker service, Direction direction, OfflineTranslationRepository repository, Continuation continuation) {
        Intrinsics.m151744j(service, "service");
        Intrinsics.m151744j(direction, "direction");
        Intrinsics.m151744j(repository, "repository");
        Intrinsics.m151744j(continuation, "continuation");
        this.service = service;
        this.direction = direction;
        this.repository = repository;
        this.continuation = continuation;
    }

    @Override // io.reactivex.Observer
    /* JADX INFO: renamed from: a */
    public void mo104236a(Disposable d3) {
        Intrinsics.m151744j(d3, "d");
        this.service.m104483N(d3);
    }

    @Override // io.reactivex.Observer
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public void onNext(Pair response) {
        Intrinsics.m151744j(response, "response");
        Iterator it = ((List) response.m150682f()).iterator();
        while (it.hasNext()) {
            BuildersKt__BuildersKt.m158290b(null, new C149901((ServerTranslation) it.next(), response, null), 1, null);
        }
    }

    @Override // io.reactivex.Observer
    public void onComplete() {
    }

    @Override // io.reactivex.Observer
    public void onError(Throwable e3) throws Throwable {
        String strInvoke;
        Intrinsics.m151744j(e3, "e");
        if (e3 instanceof AllDomainsException) {
            AllDomainsException allDomainsException = (AllDomainsException) e3;
            if (!allDomainsException.m106276f()) {
                LoggerKt.m108356c(e3, null, 2, null);
            }
            strInvoke = allDomainsException.m106277p(this.service.getStringResource());
        } else if (e3 instanceof ReversoStatusException) {
            strInvoke = "Reverso Context blocked your IP address. Please, try again later.";
        } else if (e3 instanceof HttpException) {
            HttpException httpException = (HttpException) e3;
            String strM106056c = ExtensionsKt.m106056c(httpException, this.service.getStringResource());
            if (strM106056c == null) {
                strInvoke = "http error " + httpException.m165455a() + ": " + httpException.m165456c();
            } else {
                strInvoke = strM106056c;
            }
        } else if (e3 instanceof TranslationException) {
            TranslationException translationException = (TranslationException) e3;
            if (translationException instanceof TranslationException.TooLongText) {
                strInvoke = this.service.getStringResource().invoke(com.kursx.smartbook.shared.R.string.f117922z, new Object[0]);
            } else if (translationException instanceof TranslationException.SameLanguage) {
                strInvoke = this.service.getStringResource().invoke(com.kursx.smartbook.shared.R.string.f117496E0, new Object[0]);
            } else {
                if (!(translationException instanceof TranslationException.AppUpdateNeeded)) {
                    throw new NoWhenBranchMatchedException();
                }
                strInvoke = StringResKt.m109984b(StringRes.update_application, new Object[0]);
            }
        } else if (e3 instanceof CheckInternetConnection) {
            strInvoke = this.service.getStringResource().invoke(com.kursx.smartbook.shared.R.string.f117657W, new Object[0]);
        } else {
            LoggerKt.m108356c(e3, null, 2, null);
            strInvoke = this.service.getStringResource().invoke(com.kursx.smartbook.shared.R.string.f117657W, new Object[0]) + "\n" + e3.getLocalizedMessage();
        }
        Data dataM41880a = new Data.Builder().m41883d(MapsKt.m151196g(TuplesKt.m150704a("e", strInvoke))).m41880a();
        Intrinsics.m151743i(dataM41880a, "build(...)");
        try {
            Continuation continuation = this.continuation;
            Result.Companion companion = Result.INSTANCE;
            continuation.resumeWith(Result.m150685b(ListenableWorker.Result.m41898b(dataM41880a)));
        } catch (IllegalStateException e4) {
            e4.printStackTrace();
        }
    }
}
