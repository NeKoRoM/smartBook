package org.jetbrains.compose.resources;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, m150671d2 = {"<anonymous>", "Lorg/jetbrains/compose/resources/ImageCache;"}, m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "org.jetbrains.compose.resources.ImageResourcesKt$loadImage$2", m151441f = "ImageResources.kt", m151442l = {158}, m151443m = "invokeSuspend")
final class ImageResourcesKt$loadImage$2 extends SuspendLambda implements Function1<Continuation<? super ImageCache>, Object> {

    /* JADX INFO: renamed from: l */
    Object f186085l;

    /* JADX INFO: renamed from: m */
    int f186086m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ Function1 f186087n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ ResourceReader f186088o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ String f186089p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ImageResourcesKt$loadImage$2(Function1 function1, ResourceReader resourceReader, String str, Continuation continuation) {
        super(1, continuation);
        this.f186087n = function1;
        this.f186088o = resourceReader;
        this.f186089p = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new ImageResourcesKt$loadImage$2(this.f186087n, this.f186088o, this.f186089p, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation continuation) {
        return ((ImageResourcesKt$loadImage$2) create(continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Function1 function1;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f186086m;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            Function1 function2 = this.f186087n;
            ResourceReader resourceReader = this.f186088o;
            String str = this.f186089p;
            this.f186085l = function2;
            this.f186086m = 1;
            Object objMo163686b = resourceReader.mo163686b(str, this);
            if (objMo163686b == objF) {
                return objF;
            }
            function1 = function2;
            obj = objMo163686b;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            function1 = (Function1) this.f186085l;
            ResultKt.m150695b(obj);
        }
        return function1.invoke(obj);
    }
}
