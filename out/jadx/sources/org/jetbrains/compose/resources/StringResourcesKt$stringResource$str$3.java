package org.jetbrains.compose.resources;

import com.google.api.Service;
import com.json.C13832nb;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@"}, m150671d2 = {"<anonymous>", "", C13832nb.f102294o, "Lorg/jetbrains/compose/resources/ResourceEnvironment;"}, m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "org.jetbrains.compose.resources.StringResourcesKt$stringResource$str$3", m151441f = "StringResources.kt", m151442l = {Service.MONITORING_FIELD_NUMBER}, m151443m = "invokeSuspend")
final class StringResourcesKt$stringResource$str$3 extends SuspendLambda implements Function2<ResourceEnvironment, Continuation<? super String>, Object> {

    /* JADX INFO: renamed from: l */
    int f186175l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f186176m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ StringResource f186177n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ ResourceReader f186178o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    StringResourcesKt$stringResource$str$3(StringResource stringResource, ResourceReader resourceReader, Continuation continuation) {
        super(2, continuation);
        this.f186177n = stringResource;
        this.f186178o = resourceReader;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        StringResourcesKt$stringResource$str$3 stringResourcesKt$stringResource$str$3 = new StringResourcesKt$stringResource$str$3(this.f186177n, this.f186178o, continuation);
        stringResourcesKt$stringResource$str$3.f186176m = obj;
        return stringResourcesKt$stringResource$str$3;
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object invoke(ResourceEnvironment resourceEnvironment, Continuation continuation) {
        return ((StringResourcesKt$stringResource$str$3) create(resourceEnvironment, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f186175l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            ResourceEnvironment resourceEnvironment = (ResourceEnvironment) this.f186176m;
            StringResource stringResource = this.f186177n;
            ResourceReader resourceReader = this.f186178o;
            this.f186175l = 1;
            obj = StringResourcesKt.m163712e(stringResource, resourceReader, resourceEnvironment, this);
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
