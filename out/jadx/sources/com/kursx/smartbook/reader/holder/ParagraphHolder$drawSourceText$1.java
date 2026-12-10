package com.kursx.smartbook.reader.holder;

import com.kursx.smartbook.p211db.table.EmphasisEntity;
import com.kursx.smartbook.server.EmphasisM;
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

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.reader.holder.ParagraphHolder$drawSourceText$1", m151441f = "ParagraphHolder.kt", m151442l = {312, 313, 315}, m151443m = "invokeSuspend")
final class ParagraphHolder$drawSourceText$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f113458l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f113459m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ ParagraphHolder f113460n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ String f113461o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ int f113462p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ Object f113463q;

    /* JADX INFO: renamed from: r */
    final /* synthetic */ boolean f113464r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ParagraphHolder$drawSourceText$1(ParagraphHolder paragraphHolder, String str, int i3, Object obj, boolean z2, Continuation continuation) {
        super(2, continuation);
        this.f113460n = paragraphHolder;
        this.f113461o = str;
        this.f113462p = i3;
        this.f113463q = obj;
        this.f113464r = z2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        ParagraphHolder$drawSourceText$1 paragraphHolder$drawSourceText$1 = new ParagraphHolder$drawSourceText$1(this.f113460n, this.f113461o, this.f113462p, this.f113463q, this.f113464r, continuation);
        paragraphHolder$drawSourceText$1.f113459m = obj;
        return paragraphHolder$drawSourceText$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((ParagraphHolder$drawSourceText$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0080 A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope;
        ParagraphHolder paragraphHolder;
        String response;
        int i3;
        Object obj2;
        boolean z2;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = this.f113458l;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            CoroutineScope coroutineScope2 = (CoroutineScope) this.f113459m;
            if (this.f113460n.getCommonData().getIsEmphasisesEnabled() && Intrinsics.m151739e(this.f113460n.getReaderUIState().getChapterModel().getSourceLanguage(), "ru")) {
                EmphasisM emphasisM = this.f113460n.emphasisM;
                String str = this.f113461o;
                this.f113459m = coroutineScope2;
                this.f113458l = 1;
                obj = emphasisM.mo104213b(str, true, this);
                if (obj == objF) {
                    return objF;
                }
                coroutineScope = coroutineScope2;
                paragraphHolder = this.f113460n;
                response = ((EmphasisEntity) obj).getResponse();
                i3 = this.f113462p;
                obj2 = this.f113463q;
                z2 = this.f113464r;
                this.f113459m = null;
                this.f113458l = 2;
                if (paragraphHolder.mo105526m0(response, i3, obj2, z2, coroutineScope, this) == objF) {
                    return objF;
                }
            } else {
                ParagraphHolder paragraphHolder2 = this.f113460n;
                String str2 = this.f113461o;
                int i5 = this.f113462p;
                Object obj3 = this.f113463q;
                boolean z3 = this.f113464r;
                this.f113458l = 3;
                if (paragraphHolder2.mo105526m0(str2, i5, obj3, z3, coroutineScope2, this) == objF) {
                    return objF;
                }
            }
        } else if (i4 == 1) {
            CoroutineScope coroutineScope3 = (CoroutineScope) this.f113459m;
            ResultKt.m150695b(obj);
            coroutineScope = coroutineScope3;
            paragraphHolder = this.f113460n;
            response = ((EmphasisEntity) obj).getResponse();
            i3 = this.f113462p;
            obj2 = this.f113463q;
            z2 = this.f113464r;
            this.f113459m = null;
            this.f113458l = 2;
            if (paragraphHolder.mo105526m0(response, i3, obj2, z2, coroutineScope, this) == objF) {
                return objF;
            }
        } else {
            if (i4 != 2 && i4 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
        }
        return Unit.f175455a;
    }
}
