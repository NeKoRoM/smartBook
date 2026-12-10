package org.jetbrains.compose.resources;

import com.json.C13832nb;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@"}, m150671d2 = {"<anonymous>", "", C13832nb.f102294o, "Lorg/jetbrains/compose/resources/ResourceEnvironment;"}, m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "org.jetbrains.compose.resources.PluralStringResourcesKt$pluralStringResource$pluralStr$6", m151441f = "PluralStringResources.kt", m151442l = {99}, m151443m = "invokeSuspend")
final class PluralStringResourcesKt$pluralStringResource$pluralStr$6 extends SuspendLambda implements Function2<ResourceEnvironment, Continuation<? super String>, Object> {

    /* JADX INFO: renamed from: l */
    int f186121l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f186122m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ PluralStringResource f186123n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ int f186124o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ List f186125p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ ResourceReader f186126q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PluralStringResourcesKt$pluralStringResource$pluralStr$6(PluralStringResource pluralStringResource, int i3, List list, ResourceReader resourceReader, Continuation continuation) {
        super(2, continuation);
        this.f186123n = pluralStringResource;
        this.f186124o = i3;
        this.f186125p = list;
        this.f186126q = resourceReader;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        PluralStringResourcesKt$pluralStringResource$pluralStr$6 pluralStringResourcesKt$pluralStringResource$pluralStr$6 = new PluralStringResourcesKt$pluralStringResource$pluralStr$6(this.f186123n, this.f186124o, this.f186125p, this.f186126q, continuation);
        pluralStringResourcesKt$pluralStringResource$pluralStr$6.f186122m = obj;
        return pluralStringResourcesKt$pluralStringResource$pluralStr$6;
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object invoke(ResourceEnvironment resourceEnvironment, Continuation continuation) {
        return ((PluralStringResourcesKt$pluralStringResource$pluralStr$6) create(resourceEnvironment, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f186121l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            ResourceEnvironment resourceEnvironment = (ResourceEnvironment) this.f186122m;
            PluralStringResource pluralStringResource = this.f186123n;
            int i4 = this.f186124o;
            List list = this.f186125p;
            ResourceReader resourceReader = this.f186126q;
            this.f186121l = 1;
            obj = PluralStringResourcesKt.m163657c(pluralStringResource, i4, list, resourceReader, resourceEnvironment, this);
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
