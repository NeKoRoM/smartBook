package com.kursx.smartbook.translation;

import androidx.appcompat.widget.AppCompatImageView;
import com.json.InterfaceC13347c3;
import com.kursx.smartbook.entities.Direction;
import com.kursx.smartbook.server.ServerTranslation;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "Lcom/kursx/smartbook/server/ServerTranslation;", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.translation.TranslationManager$translate$2", m151441f = "TranslationManager.kt", m151442l = {InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 120}, m151443m = "invokeSuspend")
final class TranslationManager$translate$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ServerTranslation>, Object> {

    /* JADX INFO: renamed from: l */
    int f119985l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ TranslationType f119986m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ TranslationManager f119987n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ String f119988o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ Direction f119989p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ AppCompatImageView f119990q;

    /* JADX INFO: renamed from: r */
    final /* synthetic */ String f119991r;

    /* JADX INFO: renamed from: s */
    final /* synthetic */ String f119992s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TranslationManager$translate$2(TranslationType translationType, TranslationManager translationManager, String str, Direction direction, AppCompatImageView appCompatImageView, String str2, String str3, Continuation continuation) {
        super(2, continuation);
        this.f119986m = translationType;
        this.f119987n = translationManager;
        this.f119988o = str;
        this.f119989p = direction;
        this.f119990q = appCompatImageView;
        this.f119991r = str2;
        this.f119992s = str3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new TranslationManager$translate$2(this.f119986m, this.f119987n, this.f119988o, this.f119989p, this.f119990q, this.f119991r, this.f119992s, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((TranslationManager$translate$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f119985l;
        if (i3 != 0) {
            if (i3 == 1) {
                ResultKt.m150695b(obj);
                return (ServerTranslation) obj;
            }
            if (i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
            return (ServerTranslation) obj;
        }
        ResultKt.m150695b(obj);
        TranslationType translationType = this.f119986m;
        if (translationType == TranslationType.Word) {
            TranslationManager translationManager = this.f119987n;
            String str = this.f119988o;
            Direction direction = this.f119989p;
            AppCompatImageView appCompatImageView = this.f119990q;
            String str2 = this.f119991r;
            String str3 = this.f119992s;
            this.f119985l = 1;
            obj = translationManager.m110117O(str, direction, appCompatImageView, str2, str3, this);
            if (obj == objF) {
                return objF;
            }
            return (ServerTranslation) obj;
        }
        TranslationManager translationManager2 = this.f119987n;
        String str4 = this.f119988o;
        Direction direction2 = this.f119989p;
        AppCompatImageView appCompatImageView2 = this.f119990q;
        String str5 = this.f119991r;
        String str6 = this.f119992s;
        this.f119985l = 2;
        obj = translationManager2.m110145K(str4, direction2, translationType, (16 & 8) != 0 ? null : appCompatImageView2, (16 & 16) != 0, (16 & 32) != 0 ? null : str5, (16 & 64) != 0 ? null : str6, this);
        if (obj == objF) {
            return objF;
        }
        return (ServerTranslation) obj;
    }
}
