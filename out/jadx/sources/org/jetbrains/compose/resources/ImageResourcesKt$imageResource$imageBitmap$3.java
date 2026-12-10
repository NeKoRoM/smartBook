package org.jetbrains.compose.resources;

import androidx.compose.p005ui.graphics.ImageBitmap;
import com.json.C13832nb;
import java.util.Iterator;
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
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@"}, m150671d2 = {"<anonymous>", "Landroidx/compose/ui/graphics/ImageBitmap;", C13832nb.f102294o, "Lorg/jetbrains/compose/resources/ResourceEnvironment;"}, m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "org.jetbrains.compose.resources.ImageResourcesKt$imageResource$imageBitmap$3", m151441f = "ImageResources.kt", m151442l = {68}, m151443m = "invokeSuspend")
@SourceDebugExtension
final class ImageResourcesKt$imageResource$imageBitmap$3 extends SuspendLambda implements Function2<ResourceEnvironment, Continuation<? super ImageBitmap>, Object> {

    /* JADX INFO: renamed from: l */
    int f186078l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f186079m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ DrawableResource f186080n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ ResourceEnvironment f186081o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ ResourceReader f186082p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ImageResourcesKt$imageResource$imageBitmap$3(DrawableResource drawableResource, ResourceEnvironment resourceEnvironment, ResourceReader resourceReader, Continuation continuation) {
        super(2, continuation);
        this.f186080n = drawableResource;
        this.f186081o = resourceEnvironment;
        this.f186082p = resourceReader;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        ImageResourcesKt$imageResource$imageBitmap$3 imageResourcesKt$imageResource$imageBitmap$3 = new ImageResourcesKt$imageResource$imageBitmap$3(this.f186080n, this.f186081o, this.f186082p, continuation);
        imageResourcesKt$imageResource$imageBitmap$3.f186079m = obj;
        return imageResourcesKt$imageResource$imageBitmap$3;
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object invoke(ResourceEnvironment resourceEnvironment, Continuation continuation) {
        return ((ImageResourcesKt$imageResource$imageBitmap$3) create(resourceEnvironment, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object next;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f186078l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            ResourceItem resourceItemM163675f = ResourceEnvironmentKt.m163675f(this.f186080n, (ResourceEnvironment) this.f186079m);
            Iterator it = resourceItemM163675f.getQualifiers().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!(((Qualifier) next) instanceof DensityQualifier));
            DensityQualifier densityQualifier = next instanceof DensityQualifier ? (DensityQualifier) next : null;
            final int dpi = densityQualifier != null ? densityQualifier.getDpi() : DensityQualifier.MDPI.getDpi();
            final int dpi2 = this.f186081o.getDensity().getDpi();
            String path = resourceItemM163675f.getPath();
            ResourceReader resourceReader = this.f186082p;
            Function1<byte[], ImageCache> function1 = new Function1<byte[], ImageCache>() { // from class: org.jetbrains.compose.resources.ImageResourcesKt$imageResource$imageBitmap$3$cached$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final ImageCache invoke(byte[] it2) {
                    Intrinsics.m151744j(it2, "it");
                    return new ImageCache.Bitmap(ImageResources_androidKt.m163649a(it2, dpi, dpi2));
                }
            };
            this.f186078l = 1;
            obj = ImageResourcesKt.m163634h(path, path + "-" + dpi2 + "dpi", resourceReader, function1, this);
            if (obj == objF) {
                return objF;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
        }
        Intrinsics.m151742h(obj, "null cannot be cast to non-null type org.jetbrains.compose.resources.ImageCache.Bitmap");
        return ((ImageCache.Bitmap) obj).getBitmap();
    }
}
