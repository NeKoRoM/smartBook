package com.kursx.smartbook.offline;

import com.kursx.smartbook.database.repository.NotTranslatableRepository;
import com.kursx.smartbook.database.repository.OfflineTranslationRepository;
import com.kursx.smartbook.database.repository.TextTranslationRepository;
import com.kursx.smartbook.entities.Direction;
import com.kursx.smartbook.p211db.BookException;
import com.kursx.smartbook.shared.files.Files;
import com.kursx.smartbook.words.count.BookWordsDto;
import com.kursx.smartbook.words.count.WordsCountViewModel;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.offline.OfflineLoaderDialog$onViewCreated$3$1$1", m151441f = "OfflineLoaderDialog.kt", m151442l = {285, 288, 289, 290}, m151443m = "invokeSuspend")
final class OfflineLoaderDialog$onViewCreated$3$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f111682l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ OfflineLoaderDialog f111683m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ Direction f111684n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    OfflineLoaderDialog$onViewCreated$3$1$1(OfflineLoaderDialog offlineLoaderDialog, Direction direction, Continuation continuation) {
        super(2, continuation);
        this.f111683m = offlineLoaderDialog;
        this.f111684n = direction;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new OfflineLoaderDialog$onViewCreated$3$1$1(this.f111683m, this.f111684n, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((OfflineLoaderDialog$onViewCreated$3$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0081 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:30:0x0090 A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        NotTranslatableRepository notTranslatableRepositoryM104290I0;
        Set setKeySet;
        Direction direction;
        TextTranslationRepository textTranslationRepositoryM104300S0;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f111682l;
        try {
            if (i3 != 0) {
                if (i3 == 1) {
                    ResultKt.m150695b(obj);
                } else if (i3 == 2) {
                    ResultKt.m150695b(obj);
                    notTranslatableRepositoryM104290I0 = this.f111683m.m104290I0();
                    setKeySet = ((BookWordsDto) obj).getWordsCount().keySet();
                    Intrinsics.m151743i(setKeySet, "<get-keys>(...)");
                    direction = this.f111684n;
                    this.f111682l = 3;
                    if (notTranslatableRepositoryM104290I0.m101308b(setKeySet, direction, this) == objF) {
                        return objF;
                    }
                    textTranslationRepositoryM104300S0 = this.f111683m.m104300S0();
                    this.f111682l = 4;
                    if (textTranslationRepositoryM104300S0.m101328a(this) == objF) {
                        return objF;
                    }
                } else if (i3 == 3) {
                    ResultKt.m150695b(obj);
                    textTranslationRepositoryM104300S0 = this.f111683m.m104300S0();
                    this.f111682l = 4;
                    if (textTranslationRepositoryM104300S0.m101328a(this) == objF) {
                        return objF;
                    }
                } else {
                    if (i3 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m150695b(obj);
                }
                this.f111683m.m104288F0().m110782d();
                return Unit.f175455a;
            }
            ResultKt.m150695b(obj);
            OfflineTranslationRepository offlineTranslationRepositoryM104291J0 = this.f111683m.m104291J0();
            this.f111682l = 1;
            if (offlineTranslationRepositoryM104291J0.m101314a(this) == objF) {
                return objF;
            }
            Files.f118226a.m108811d(this.f111683m.m104283A0().getWordsDir());
            WordsCountViewModel wordsCountViewModelM104239V0 = this.f111683m.m104239V0();
            this.f111682l = 2;
            obj = wordsCountViewModelM104239V0.m111207p(this);
            if (obj == objF) {
                return objF;
            }
            notTranslatableRepositoryM104290I0 = this.f111683m.m104290I0();
            setKeySet = ((BookWordsDto) obj).getWordsCount().keySet();
            Intrinsics.m151743i(setKeySet, "<get-keys>(...)");
            direction = this.f111684n;
            this.f111682l = 3;
            if (notTranslatableRepositoryM104290I0.m101308b(setKeySet, direction, this) == objF) {
                return objF;
            }
            textTranslationRepositoryM104300S0 = this.f111683m.m104300S0();
            this.f111682l = 4;
            if (textTranslationRepositoryM104300S0.m101328a(this) == objF) {
                return objF;
            }
        } catch (BookException e3) {
            e3.printStackTrace();
        }
        this.f111683m.m104288F0().m110782d();
        return Unit.f175455a;
    }
}
