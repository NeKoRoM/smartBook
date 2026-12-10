package org.jetbrains.compose.resources;

import com.json.C13832nb;
import io.appmetrica.analytics.impl.C24020c9;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\u008a@"}, m150671d2 = {"<anonymous>", "", "", C13832nb.f102294o, "Lorg/jetbrains/compose/resources/ResourceEnvironment;"}, m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "org.jetbrains.compose.resources.StringArrayResourcesKt$stringArrayResource$array$3", m151441f = "StringArrayResources.kt", m151442l = {C24020c9.f164483J}, m151443m = "invokeSuspend")
final class StringArrayResourcesKt$stringArrayResource$array$3 extends SuspendLambda implements Function2<ResourceEnvironment, Continuation<? super List<? extends String>>, Object> {

    /* JADX INFO: renamed from: l */
    int f186161l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f186162m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ StringArrayResource f186163n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ ResourceReader f186164o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    StringArrayResourcesKt$stringArrayResource$array$3(StringArrayResource stringArrayResource, ResourceReader resourceReader, Continuation continuation) {
        super(2, continuation);
        this.f186163n = stringArrayResource;
        this.f186164o = resourceReader;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        StringArrayResourcesKt$stringArrayResource$array$3 stringArrayResourcesKt$stringArrayResource$array$3 = new StringArrayResourcesKt$stringArrayResource$array$3(this.f186163n, this.f186164o, continuation);
        stringArrayResourcesKt$stringArrayResource$array$3.f186162m = obj;
        return stringArrayResourcesKt$stringArrayResource$array$3;
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object invoke(ResourceEnvironment resourceEnvironment, Continuation continuation) {
        return ((StringArrayResourcesKt$stringArrayResource$array$3) create(resourceEnvironment, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f186161l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            ResourceEnvironment resourceEnvironment = (ResourceEnvironment) this.f186162m;
            StringArrayResource stringArrayResource = this.f186163n;
            ResourceReader resourceReader = this.f186164o;
            this.f186161l = 1;
            obj = StringArrayResourcesKt.m163703b(stringArrayResource, resourceReader, resourceEnvironment, this);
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
