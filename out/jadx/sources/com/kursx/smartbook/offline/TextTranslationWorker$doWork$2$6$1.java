package com.kursx.smartbook.offline;

import com.kursx.smartbook.database.repository.TextTranslationRepository;
import com.kursx.smartbook.entities.Direction;
import com.kursx.smartbook.entities.TextTranslationEntity;
import java.security.NoSuchAlgorithmException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.offline.TextTranslationWorker$doWork$2$6$1", m151441f = "TextTranslationWorker.kt", m151442l = {158, 165}, m151443m = "invokeSuspend")
final class TextTranslationWorker$doWork$2$6$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {

    /* JADX INFO: renamed from: l */
    int f111799l;

    /* JADX INFO: renamed from: m */
    int f111800m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ TextTranslationWorker f111801n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ String f111802o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ Direction f111803p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ Ref.IntRef f111804q;

    /* JADX INFO: renamed from: r */
    final /* synthetic */ float f111805r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TextTranslationWorker$doWork$2$6$1(TextTranslationWorker textTranslationWorker, String str, Direction direction, Ref.IntRef intRef, float f3, Continuation continuation) {
        super(2, continuation);
        this.f111801n = textTranslationWorker;
        this.f111802o = str;
        this.f111803p = direction;
        this.f111804q = intRef;
        this.f111805r = f3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new TextTranslationWorker$doWork$2$6$1(this.f111801n, this.f111802o, this.f111803p, this.f111804q, this.f111805r, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((TextTranslationWorker$doWork$2$6$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0078  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws NoSuchAlgorithmException {
        int i3;
        int i4;
        Object objF = IntrinsicsKt.m151432f();
        int i5 = this.f111800m;
        if (i5 != 0) {
            if (i5 == 1) {
                ResultKt.m150695b(obj);
            } else {
                if (i5 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i4 = this.f111799l;
                ResultKt.m150695b(obj);
            }
            i3 = i4;
            return Boxing.m151433a(i3 == 0);
        }
        ResultKt.m150695b(obj);
        TextTranslationRepository textTranslationRepository = this.f111801n.textTranslationRepository;
        String str = this.f111802o;
        Direction direction = this.f111803p;
        String id = this.f111801n.m104392N().getId();
        this.f111800m = 1;
        obj = textTranslationRepository.m101330c(str, direction, id, this);
        if (obj == objF) {
            return objF;
        }
        TextTranslationEntity textTranslationEntity = (TextTranslationEntity) obj;
        i3 = (textTranslationEntity == null || textTranslationEntity.getTemporary()) ? 0 : 1;
        if (i3 != 0) {
            this.f111804q.f175967b += this.f111802o.length();
            TextTranslationWorker textTranslationWorker = this.f111801n;
            float f3 = (this.f111804q.f175967b * 100) / this.f111805r;
            this.f111799l = i3;
            this.f111800m = 2;
            if (textTranslationWorker.m104393O(f3, this) == objF) {
                return objF;
            }
            i4 = i3;
            i3 = i4;
        }
        return Boxing.m151433a(i3 == 0);
    }
}
