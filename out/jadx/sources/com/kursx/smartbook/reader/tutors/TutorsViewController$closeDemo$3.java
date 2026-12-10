package com.kursx.smartbook.reader.tutors;

import com.google.android.gms.drive.MetadataChangeSet;
import com.kursx.smartbook.p211db.repository.RecommendationsRepository;
import com.kursx.smartbook.reader.ReaderActivity;
import com.kursx.smartbook.shared.DialogBuilder;
import com.kursx.smartbook.shared.R;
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
import kotlinx.coroutines.DelayKt;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.reader.tutors.TutorsViewController$closeDemo$3", m151441f = "TutorsViewController.kt", m151442l = {123, MetadataChangeSet.CUSTOM_PROPERTY_SIZE_LIMIT_BYTES}, m151443m = "invokeSuspend")
final class TutorsViewController$closeDemo$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f114162l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ TutorsViewController f114163m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TutorsViewController$closeDemo$3(TutorsViewController tutorsViewController, Continuation continuation) {
        super(2, continuation);
        this.f114163m = tutorsViewController;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new TutorsViewController$closeDemo$3(this.f114163m, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((TutorsViewController$closeDemo$3) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0043  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f114162l;
        if (i3 != 0) {
            if (i3 == 1) {
                ResultKt.m150695b(obj);
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
            if (!((Boolean) obj).booleanValue()) {
                DialogBuilder dialogBuilder = DialogBuilder.f117290a;
                ReaderActivity readerActivity = this.f114163m.readerActivity;
                String string = this.f114163m.readerActivity.getString(R.string.f117638T7);
                Intrinsics.m151743i(string, "getString(...)");
                dialogBuilder.m108238l(readerActivity, string);
            }
            return Unit.f175455a;
        }
        ResultKt.m150695b(obj);
        this.f114162l = 1;
        if (DelayKt.m158438b(1000L, this) == objF) {
            return objF;
        }
        RecommendationsRepository recommendationsRepository = this.f114163m.recommendationsRepository;
        this.f114162l = 2;
        obj = recommendationsRepository.mo101628l(this);
        if (obj == objF) {
            return objF;
        }
        if (!((Boolean) obj).booleanValue()) {
            DialogBuilder dialogBuilder2 = DialogBuilder.f117290a;
            ReaderActivity readerActivity2 = this.f114163m.readerActivity;
            String string2 = this.f114163m.readerActivity.getString(R.string.f117638T7);
            Intrinsics.m151743i(string2, "getString(...)");
            dialogBuilder2.m108238l(readerActivity2, string2);
        }
        return Unit.f175455a;
    }
}
