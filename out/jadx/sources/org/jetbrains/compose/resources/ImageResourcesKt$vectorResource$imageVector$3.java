package org.jetbrains.compose.resources;

import androidx.compose.p005ui.graphics.vector.ImageVector;
import androidx.compose.p005ui.unit.Density;
import com.json.C13832nb;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.compose.resources.vector.XmlVectorParserKt;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@"}, m150671d2 = {"<anonymous>", "Landroidx/compose/ui/graphics/vector/ImageVector;", C13832nb.f102294o, "Lorg/jetbrains/compose/resources/ResourceEnvironment;"}, m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "org.jetbrains.compose.resources.ImageResourcesKt$vectorResource$imageVector$3", m151441f = "ImageResources.kt", m151442l = {92}, m151443m = "invokeSuspend")
final class ImageResourcesKt$vectorResource$imageVector$3 extends SuspendLambda implements Function2<ResourceEnvironment, Continuation<? super ImageVector>, Object> {

    /* JADX INFO: renamed from: l */
    int f186098l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f186099m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ DrawableResource f186100n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ ResourceReader f186101o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ Density f186102p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ImageResourcesKt$vectorResource$imageVector$3(DrawableResource drawableResource, ResourceReader resourceReader, Density density, Continuation continuation) {
        super(2, continuation);
        this.f186100n = drawableResource;
        this.f186101o = resourceReader;
        this.f186102p = density;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        ImageResourcesKt$vectorResource$imageVector$3 imageResourcesKt$vectorResource$imageVector$3 = new ImageResourcesKt$vectorResource$imageVector$3(this.f186100n, this.f186101o, this.f186102p, continuation);
        imageResourcesKt$vectorResource$imageVector$3.f186099m = obj;
        return imageResourcesKt$vectorResource$imageVector$3;
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object invoke(ResourceEnvironment resourceEnvironment, Continuation continuation) {
        return ((ImageResourcesKt$vectorResource$imageVector$3) create(resourceEnvironment, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f186098l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            String path = ResourceEnvironmentKt.m163675f(this.f186100n, (ResourceEnvironment) this.f186099m).getPath();
            ResourceReader resourceReader = this.f186101o;
            final Density density = this.f186102p;
            Function1<byte[], ImageCache> function1 = new Function1<byte[], ImageCache>() { // from class: org.jetbrains.compose.resources.ImageResourcesKt$vectorResource$imageVector$3$cached$1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final ImageCache invoke(byte[] it) {
                    Intrinsics.m151744j(it, "it");
                    return new ImageCache.Vector(XmlVectorParserKt.m163793q(ImageResources_jvmAndAndroidKt.m163652a(it), density));
                }
            };
            this.f186098l = 1;
            obj = ImageResourcesKt.m163634h(path, path, resourceReader, function1, this);
            if (obj == objF) {
                return objF;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
        }
        Intrinsics.m151742h(obj, "null cannot be cast to non-null type org.jetbrains.compose.resources.ImageCache.Vector");
        return ((ImageCache.Vector) obj).getVector();
    }
}
