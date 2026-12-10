package org.jetbrains.compose.resources;

import com.google.protobuf.DescriptorProtos;
import com.json.C13832nb;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@"}, m150671d2 = {"<anonymous>", "", C13832nb.f102294o, "Lorg/jetbrains/compose/resources/ResourceEnvironment;"}, m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "org.jetbrains.compose.resources.PluralStringResourcesKt$pluralStringResource$pluralStr$3", m151441f = "PluralStringResources.kt", m151442l = {DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER}, m151443m = "invokeSuspend")
final class PluralStringResourcesKt$pluralStringResource$pluralStr$3 extends SuspendLambda implements Function2<ResourceEnvironment, Continuation<? super String>, Object> {

    /* JADX INFO: renamed from: l */
    int f186115l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f186116m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ PluralStringResource f186117n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ int f186118o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ ResourceReader f186119p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PluralStringResourcesKt$pluralStringResource$pluralStr$3(PluralStringResource pluralStringResource, int i3, ResourceReader resourceReader, Continuation continuation) {
        super(2, continuation);
        this.f186117n = pluralStringResource;
        this.f186118o = i3;
        this.f186119p = resourceReader;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        PluralStringResourcesKt$pluralStringResource$pluralStr$3 pluralStringResourcesKt$pluralStringResource$pluralStr$3 = new PluralStringResourcesKt$pluralStringResource$pluralStr$3(this.f186117n, this.f186118o, this.f186119p, continuation);
        pluralStringResourcesKt$pluralStringResource$pluralStr$3.f186116m = obj;
        return pluralStringResourcesKt$pluralStringResource$pluralStr$3;
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object invoke(ResourceEnvironment resourceEnvironment, Continuation continuation) {
        return ((PluralStringResourcesKt$pluralStringResource$pluralStr$3) create(resourceEnvironment, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f186115l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            ResourceEnvironment resourceEnvironment = (ResourceEnvironment) this.f186116m;
            PluralStringResource pluralStringResource = this.f186117n;
            int i4 = this.f186118o;
            ResourceReader resourceReader = this.f186119p;
            this.f186115l = 1;
            obj = PluralStringResourcesKt.m163658d(pluralStringResource, i4, resourceReader, resourceEnvironment, this);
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
