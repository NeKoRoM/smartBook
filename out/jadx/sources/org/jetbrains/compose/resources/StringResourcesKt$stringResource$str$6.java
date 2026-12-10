package org.jetbrains.compose.resources;

import com.json.C13832nb;
import com.json.mediationsdk.utils.IronSourceConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@"}, m150671d2 = {"<anonymous>", "", C13832nb.f102294o, "Lorg/jetbrains/compose/resources/ResourceEnvironment;"}, m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "org.jetbrains.compose.resources.StringResourcesKt$stringResource$str$6", m151441f = "StringResources.kt", m151442l = {IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_INITIALIZED_SUCCESSFULLY_EVENT}, m151443m = "invokeSuspend")
final class StringResourcesKt$stringResource$str$6 extends SuspendLambda implements Function2<ResourceEnvironment, Continuation<? super String>, Object> {

    /* JADX INFO: renamed from: l */
    int f186180l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f186181m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ StringResource f186182n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ List f186183o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ ResourceReader f186184p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    StringResourcesKt$stringResource$str$6(StringResource stringResource, List list, ResourceReader resourceReader, Continuation continuation) {
        super(2, continuation);
        this.f186182n = stringResource;
        this.f186183o = list;
        this.f186184p = resourceReader;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        StringResourcesKt$stringResource$str$6 stringResourcesKt$stringResource$str$6 = new StringResourcesKt$stringResource$str$6(this.f186182n, this.f186183o, this.f186184p, continuation);
        stringResourcesKt$stringResource$str$6.f186181m = obj;
        return stringResourcesKt$stringResource$str$6;
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object invoke(ResourceEnvironment resourceEnvironment, Continuation continuation) {
        return ((StringResourcesKt$stringResource$str$6) create(resourceEnvironment, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f186180l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            ResourceEnvironment resourceEnvironment = (ResourceEnvironment) this.f186181m;
            StringResource stringResource = this.f186182n;
            List list = this.f186183o;
            ResourceReader resourceReader = this.f186184p;
            this.f186180l = 1;
            obj = StringResourcesKt.m163711d(stringResource, list, resourceReader, resourceEnvironment, this);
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
