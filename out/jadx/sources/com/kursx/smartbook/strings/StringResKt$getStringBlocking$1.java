package com.kursx.smartbook.strings;

import com.json.mediationsdk.utils.IronSourceConstants;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.strings.StringResKt$getStringBlocking$1", m151441f = "StringRes.kt", m151442l = {IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_NOT_EXIST}, m151443m = "invokeSuspend")
final class StringResKt$getStringBlocking$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {

    /* JADX INFO: renamed from: l */
    int f119641l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ StringRes f119642m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ Object[] f119643n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    StringResKt$getStringBlocking$1(StringRes stringRes, Object[] objArr, Continuation continuation) {
        super(2, continuation);
        this.f119642m = stringRes;
        this.f119643n = objArr;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new StringResKt$getStringBlocking$1(this.f119642m, this.f119643n, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((StringResKt$getStringBlocking$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f119641l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            StringRes stringRes = this.f119642m;
            Object[] objArr = this.f119643n;
            Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
            this.f119641l = 1;
            obj = StringResKt.m109983a(stringRes, objArrCopyOf, this);
            if (obj == objF) {
                return objF;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
        }
        return obj;
    }
}
