package com.kursx.smartbook.dictionary;

import com.kursx.smartbook.p211db.dao.p213sd.SDWordsDao;
import com.kursx.smartbook.p211db.model.EnWord;
import com.kursx.smartbook.p211db.model.Word;
import com.kursx.smartbook.shared.dto.WordCard;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.dictionary.SDSynchronization$synchronize$2", m151441f = "SDSynchronization.kt", m151442l = {}, m151443m = "invokeSuspend")
final class SDSynchronization$synchronize$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f108738l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ SDSynchronization f108739m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SDSynchronization$synchronize$2(SDSynchronization sDSynchronization, Continuation continuation) {
        super(2, continuation);
        this.f108739m = sDSynchronization;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new SDSynchronization$synchronize$2(this.f108739m, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((SDSynchronization$synchronize$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.m151432f();
        if (this.f108738l != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m150695b(obj);
        for (EnWord enWord : this.f108739m.getSbEnDao().m101504B()) {
            SDWordsDao sdEnDao = this.f108739m.getSdEnDao();
            WordCard wordCard = enWord.toWordCard();
            String tags = enWord.getTags();
            List listO0 = tags != null ? StringsKt.m157995O0(tags, new String[]{Word.TAGS_SPLITTER}, false, 0, 6, null) : null;
            if (listO0 == null) {
                listO0 = CollectionsKt.m151042n();
            }
            sdEnDao.mo101478c(wordCard, listO0);
        }
        return Unit.f175455a;
    }
}
