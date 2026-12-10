package org.jetbrains.compose.resources;

import androidx.compose.p005ui.graphics.ImageBitmap;
import androidx.compose.p005ui.graphics.ImageBitmapKt;
import androidx.compose.p005ui.graphics.painter.BitmapPainter;
import androidx.compose.p005ui.graphics.painter.Painter;
import androidx.compose.p005ui.graphics.vector.ImageVector;
import androidx.compose.p005ui.platform.CompositionLocalsKt;
import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.p005ui.unit.Density;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.State;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a<\u0010\u000e\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\b2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nH\u0082@¢\u0006\u0004\b\u000e\u0010\u000f\"\u001b\u0010\u0015\u001a\u00020\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u001b\u0010\u0019\u001a\u00020\u00028BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0012\u001a\u0004\b\u0017\u0010\u0018\"\u001b\u0010\u001e\u001a\u00020\u001a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u0012\u001a\u0004\b\u001c\u0010\u001d\" \u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\f0\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!¨\u0006&²\u0006\f\u0010#\u001a\u00020\u00108\nX\u008a\u0084\u0002²\u0006\f\u0010$\u001a\u00020\u00028\nX\u008a\u0084\u0002²\u0006\f\u0010%\u001a\u00020\u001a8\nX\u008a\u0084\u0002"}, m150671d2 = {"Lorg/jetbrains/compose/resources/DrawableResource;", "resource", "Landroidx/compose/ui/graphics/vector/ImageVector;", "i", "(Lorg/jetbrains/compose/resources/DrawableResource;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/graphics/vector/ImageVector;", "", "path", "cacheKey", "Lorg/jetbrains/compose/resources/ResourceReader;", "resourceReader", "Lkotlin/Function1;", "", "Lorg/jetbrains/compose/resources/ImageCache;", "decode", "h", "(Ljava/lang/String;Ljava/lang/String;Lorg/jetbrains/compose/resources/ResourceReader;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/ui/graphics/ImageBitmap;", "a", "Lkotlin/Lazy;", "e", "()Landroidx/compose/ui/graphics/ImageBitmap;", "emptyImageBitmap", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "f", "()Landroidx/compose/ui/graphics/vector/ImageVector;", "emptyImageVector", "Landroidx/compose/ui/graphics/painter/Painter;", "c", "g", "()Landroidx/compose/ui/graphics/painter/Painter;", "emptySvgPainter", "Lorg/jetbrains/compose/resources/AsyncCache;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lorg/jetbrains/compose/resources/AsyncCache;", "imageCache", "imageBitmap", "imageVector", "svgPainter", "library_release"}, m150672k = 2, m150673mv = {1, 9, 0}, m150675xi = 48)
@SourceDebugExtension
public final class ImageResourcesKt {

    /* JADX INFO: renamed from: a */
    private static final Lazy f186070a = LazyKt.m150666b(new Function0<ImageBitmap>() { // from class: org.jetbrains.compose.resources.ImageResourcesKt$emptyImageBitmap$2
        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ImageBitmap invoke() {
            return ImageBitmapKt.m17959b(1, 1, 0, false, null, 28, null);
        }
    });

    /* JADX INFO: renamed from: b */
    private static final Lazy f186071b = LazyKt.m150666b(new Function0<ImageVector>() { // from class: org.jetbrains.compose.resources.ImageResourcesKt$emptyImageVector$2
        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ImageVector invoke() {
            float f3 = 1;
            return new ImageVector.Builder("emptyImageVector", C1840Dp.m23553h(f3), C1840Dp.m23553h(f3), 1.0f, 1.0f, 0L, 0, false, 224, null).m18833f();
        }
    });

    /* JADX INFO: renamed from: c */
    private static final Lazy f186072c = LazyKt.m150666b(new Function0<BitmapPainter>() { // from class: org.jetbrains.compose.resources.ImageResourcesKt$emptySvgPainter$2
        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final BitmapPainter invoke() {
            return new BitmapPainter(ImageResourcesKt.m163631e(), 0L, 0L, 6, null);
        }
    });

    /* JADX INFO: renamed from: d */
    private static final AsyncCache f186073d = new AsyncCache();

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static final ImageBitmap m163631e() {
        return (ImageBitmap) f186070a.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static final ImageVector m163632f() {
        return (ImageVector) f186071b.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static final Painter m163633g() {
        return (Painter) f186072c.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public static final Object m163634h(String str, String str2, ResourceReader resourceReader, Function1 function1, Continuation continuation) {
        return f186073d.m163617c(str2, new ImageResourcesKt$loadImage$2(function1, resourceReader, str, null), continuation);
    }

    /* JADX INFO: renamed from: i */
    public static final ImageVector m163635i(DrawableResource resource, Composer composer, int i3) {
        Intrinsics.m151744j(resource, "resource");
        composer.mo14936q(-1394399862);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-1394399862, i3, -1, "org.jetbrains.compose.resources.vectorResource (ImageResources.kt:86)");
        }
        ResourceReader resourceReaderM163690a = ResourceReader_androidKt.m163690a(ResourceReaderKt.m163688b(), composer, 6);
        Density density = (Density) composer.mo14900C(CompositionLocalsKt.m21159e());
        ImageVector imageVectorM163636j = m163636j(ResourceState_blockingKt.m163700a(resource, resourceReaderM163690a, density, new Function0<ImageVector>() { // from class: org.jetbrains.compose.resources.ImageResourcesKt$vectorResource$imageVector$2
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final ImageVector invoke() {
                return ImageResourcesKt.m163632f();
            }
        }, new ImageResourcesKt$vectorResource$imageVector$3(resource, resourceReaderM163690a, density, null), composer, (i3 & 14) | 35840));
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        composer.mo14933n();
        return imageVectorM163636j;
    }

    /* JADX INFO: renamed from: j */
    private static final ImageVector m163636j(State state) {
        return (ImageVector) state.getValue();
    }
}
