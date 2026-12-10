package com.yandex.div.core.view2;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.div.core.DecodeBase64ImageTask;
import com.yandex.div.core.Div2ImageStubProvider;
import com.yandex.div.core.dagger.DivScope;
import com.yandex.div.core.util.ImageRepresentation;
import com.yandex.div.core.view2.divs.widgets.LoadableImage;
import com.yandex.div.core.view2.errors.ErrorCollector;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0011\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J=\u0010\u0012\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0014\u0010\u0011\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0012\u0004\u0012\u00020\u00100\u000eH\u0012¢\u0006\u0004\b\u0012\u0010\u0013J7\u0010\u0015\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0014*\u00020\b2\u0006\u0010\r\u001a\u00020\f2\u0014\u0010\u0011\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0012\u0004\u0012\u00020\u00100\u000eH\u0012¢\u0006\u0004\b\u0015\u0010\u0016Je\u0010 \u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u00182\b\u0010\u001a\u001a\u0004\u0018\u00010\b2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\r\u001a\u00020\f2\u0014\u0010\u001e\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u001d\u0012\u0004\u0012\u00020\u00100\u000e2\u0014\u0010\u001f\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0012\u0004\u0012\u00020\u00100\u000eH\u0017¢\u0006\u0004\b \u0010!R\u0014\u0010\u0003\u001a\u00020\u00028\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010\u0005\u001a\u00020\u00048\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b \u0010$¨\u0006%"}, m150671d2 = {"Lcom/yandex/div/core/view2/DivPlaceholderLoader;", "", "Lcom/yandex/div/core/Div2ImageStubProvider;", "imageStubProvider", "Ljava/util/concurrent/ExecutorService;", "executorService", "<init>", "(Lcom/yandex/div/core/Div2ImageStubProvider;Ljava/util/concurrent/ExecutorService;)V", "", "preview", "Lcom/yandex/div/core/view2/divs/widgets/LoadableImage;", "loadableImage", "", "synchronous", "Lkotlin/Function1;", "Lcom/yandex/div/core/util/ImageRepresentation;", "", "onDecoded", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Ljava/lang/String;Lcom/yandex/div/core/view2/divs/widgets/LoadableImage;ZLkotlin/jvm/functions/Function1;)V", "Ljava/util/concurrent/Future;", "c", "(Ljava/lang/String;ZLkotlin/jvm/functions/Function1;)Ljava/util/concurrent/Future;", "imageView", "Lcom/yandex/div/core/view2/errors/ErrorCollector;", "errorCollector", "currentPreview", "", "currentPlaceholderColor", "Landroid/graphics/drawable/Drawable;", "onSetPlaceholder", "onSetPreview", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/yandex/div/core/view2/divs/widgets/LoadableImage;Lcom/yandex/div/core/view2/errors/ErrorCollector;Ljava/lang/String;IZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "a", "Lcom/yandex/div/core/Div2ImageStubProvider;", "Ljava/util/concurrent/ExecutorService;", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@DivScope
@SourceDebugExtension
public class DivPlaceholderLoader {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Div2ImageStubProvider imageStubProvider;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final ExecutorService executorService;

    public DivPlaceholderLoader(Div2ImageStubProvider imageStubProvider, ExecutorService executorService) {
        Intrinsics.m151744j(imageStubProvider, "imageStubProvider");
        Intrinsics.m151744j(executorService, "executorService");
        this.imageStubProvider = imageStubProvider;
        this.executorService = executorService;
    }

    /* JADX INFO: renamed from: c */
    private Future m121082c(String str, boolean z2, Function1 function1) {
        DecodeBase64ImageTask decodeBase64ImageTask = new DecodeBase64ImageTask(str, z2, function1);
        if (!z2) {
            return this.executorService.submit(decodeBase64ImageTask);
        }
        decodeBase64ImageTask.run();
        return null;
    }

    /* JADX INFO: renamed from: d */
    private void m121083d(String preview, final LoadableImage loadableImage, boolean synchronous, final Function1 onDecoded) {
        Future loadingTask = loadableImage.getLoadingTask();
        if (loadingTask != null) {
            loadingTask.cancel(true);
        }
        Future futureM121082c = m121082c(preview, synchronous, new Function1<ImageRepresentation, Unit>() { // from class: com.yandex.div.core.view2.DivPlaceholderLoader$enqueueDecoding$future$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m121086b(ImageRepresentation imageRepresentation) {
                onDecoded.invoke(imageRepresentation);
                loadableImage.mo122359g();
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m121086b((ImageRepresentation) obj);
                return Unit.f175455a;
            }
        });
        if (futureM121082c != null) {
            loadableImage.mo122360k(futureM121082c);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m121084b(LoadableImage imageView, final ErrorCollector errorCollector, String currentPreview, final int currentPlaceholderColor, boolean synchronous, final Function1 onSetPlaceholder, final Function1 onSetPreview) {
        Unit unit;
        Intrinsics.m151744j(imageView, "imageView");
        Intrinsics.m151744j(errorCollector, "errorCollector");
        Intrinsics.m151744j(onSetPlaceholder, "onSetPlaceholder");
        Intrinsics.m151744j(onSetPreview, "onSetPreview");
        if (currentPreview != null) {
            m121083d(currentPreview, imageView, synchronous, new Function1<ImageRepresentation, Unit>() { // from class: com.yandex.div.core.view2.DivPlaceholderLoader$applyPlaceholder$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* JADX INFO: renamed from: b */
                public final void m121085b(ImageRepresentation imageRepresentation) {
                    if (imageRepresentation != null) {
                        onSetPreview.invoke(imageRepresentation);
                    } else {
                        errorCollector.m122381f(new Throwable("Preview doesn't contain base64 image"));
                        onSetPlaceholder.invoke(this.imageStubProvider.mo119944a(currentPlaceholderColor));
                    }
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    m121085b((ImageRepresentation) obj);
                    return Unit.f175455a;
                }
            });
            unit = Unit.f175455a;
        } else {
            unit = null;
        }
        if (unit == null) {
            onSetPlaceholder.invoke(this.imageStubProvider.mo119944a(currentPlaceholderColor));
        }
    }
}
